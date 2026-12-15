// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class al4 implements sf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ al4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v121, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    @Override // sf9
    public final void c(int i, View view) {
        om3 om3Var;
        ri7 ri7Var;
        int i2;
        int i3;
        String str;
        kd kdVar;
        int i4;
        List list;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        pu8 pu8Var;
        TLRPC.Document document;
        u89 u89Var;
        byte b = this.a;
        int i7 = 3;
        byte b2 = 9;
        boolean z3 = true;
        ?? r13 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                bl4 bl4Var = (bl4) obj;
                ow2 ow2Var = bl4Var.p1;
                ArrayList arrayList = ((bl4) bl4Var.j1.e).q1;
                ri7 ri7Var2 = i < arrayList.size() ? (ri7) arrayList.get(i) : null;
                boolean z4 = view instanceof py0 ? ((py0) view).e : false;
                om3 om3Var2 = (om3) ((ui2) ow2Var.b).b;
                ArrayList arrayList2 = om3Var2.K2;
                ArrayList y0 = bl4.y0(om3Var2, ri7Var2, arrayList2, true, false);
                if (!z4) {
                    int size = y0.size() + (ri7Var2 != null ? ri7Var2.h.size() : 0);
                    if ((size > om3Var2.getMessagesController().n4.k1.f() && !om3Var2.getUserConfig().p()) || size > om3Var2.getMessagesController().n4.l1.f()) {
                        Context context = om3Var2.fragmentView.getContext();
                        i2 = ((e) om3Var2).currentAccount;
                        om3Var2.showDialog(new cb6(4, i2, null, context, om3Var2));
                        bl4Var.dismiss();
                        return;
                    }
                }
                if (ri7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = ri7Var2.j;
                    if (z4) {
                        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                            ri7Var2.i.add((Long) arrayList2.get(i8));
                            ri7Var2.h.remove(arrayList2.get(i8));
                        }
                        ri7 ri7Var3 = ri7Var2;
                        nj4.A0(ri7Var3, ri7Var2.g, ri7Var2.b, ri7Var2.c, ri7Var2.n, ri7Var2.m, ri7Var2.h, ri7Var2.i, longSparseIntArray, false, false, true, true, false, om3Var2, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView w3 = om3Var2.w3();
                        if (w3 != null) {
                            w3.k(longValue, 21, Integer.valueOf(arrayList2.size()), ri7Var3, null, null);
                        }
                        om3Var = om3Var2;
                    } else {
                        if (y0.isEmpty()) {
                            ri7Var = ri7Var2;
                        } else {
                            for (int i9 = 0; i9 < y0.size(); i9++) {
                                ri7Var2.i.remove(y0.get(i9));
                            }
                            ri7Var2.h.addAll(y0);
                            ri7Var = ri7Var2;
                            nj4.A0(ri7Var, ri7Var2.g, ri7Var2.b, ri7Var2.c, ri7Var2.n, ri7Var2.m, ri7Var2.h, ri7Var2.i, longSparseIntArray, false, false, true, true, false, om3Var2, null);
                        }
                        om3Var = om3Var2;
                        long longValue2 = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        UndoView w32 = om3Var.w3();
                        if (w32 != null) {
                            w32.k(longValue2, 20, Integer.valueOf(y0.size()), ri7Var, null, null);
                        }
                    }
                } else {
                    om3Var = om3Var2;
                    om3Var.presentFragment(new nj4(null, y0));
                }
                om3Var.A3(true);
                bl4Var.dismiss();
                return;
            case 1:
                jp4 jp4Var = (jp4) obj;
                Runnable runnable = ((bp4) jp4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    jp4Var.c(false);
                    return;
                }
                return;
            case 2:
                nr4 nr4Var = (nr4) obj;
                ArrayList arrayList3 = nr4Var.X1;
                ArrayList arrayList4 = nr4Var.Z1;
                if (!(view instanceof kj5) || (i3 = (i - 1) - nr4Var.i2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = si3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((kj5) view).c(true, true);
                } else {
                    if (nr4Var.Y1.contains(Long.valueOf(n))) {
                        int i10 = -nr4Var.t2;
                        nr4Var.t2 = i10;
                        bm.D3(i10, view, null);
                        gy0.E.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = nr4Var.n1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(-n));
                            String M02 = bf2.V(M0) ? ii6.M0(2131750630, null) : ii6.M0(2131750631, null);
                            arrayList5.add(M0);
                            str = M02;
                        }
                        if (nr4Var.u2 != n || System.currentTimeMillis() - nr4Var.v2 > 1500) {
                            nr4Var.u2 = n;
                            nr4Var.v2 = System.currentTimeMillis();
                            e41 g = new m41(nr4Var.b2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((kj5) view).c(false, true);
                }
                nr4Var.X0(true);
                nr4Var.Y0();
                nr4Var.T0(false);
                return;
            case 3:
                z05 z05Var = (z05) obj;
                ?? r3 = z05Var.j1;
                HashSet hashSet = z05Var.k1;
                if (z05Var.K1 || (view instanceof u05)) {
                    return;
                }
                if (i != 0) {
                    v05 v05Var = (v05) r3.get(i - 1);
                    if (!hashSet.remove(Long.valueOf(v05Var.a))) {
                        if (hashSet.size() >= z05Var.n1) {
                            bm.D3(-3.0f, view, null);
                            try {
                                view.performHapticFeedback(3);
                            } catch (Throwable unused) {
                            }
                            String str2 = z05Var.o1;
                            if (str2 == null || (kdVar = z05Var.E1) == null) {
                                return;
                            }
                            new m41(kdVar, z05Var.H0).Q(R.raw.chats_infotip, 36, str2).j();
                            return;
                        }
                        hashSet.add(Long.valueOf(v05Var.a));
                    }
                } else {
                    if (z05Var.n1 != Integer.MAX_VALUE) {
                        return;
                    }
                    boolean y02 = z05Var.y0();
                    int size2 = r3.size();
                    while (r13 < size2) {
                        Object obj2 = r3.get(r13);
                        r13++;
                        Long valueOf = Long.valueOf(((v05) obj2).a);
                        if (y02) {
                            hashSet.remove(valueOf);
                        } else {
                            hashSet.add(valueOf);
                        }
                    }
                }
                z05Var.C0();
                return;
            case 4:
                mj5 mj5Var = (mj5) obj;
                if (mj5Var.getParentActivity() != null) {
                    if (i == mj5Var.n || i == 0) {
                        if (mj5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", mj5Var.f.link));
                                m41.j(mj5Var).j();
                                return;
                            } catch (Exception e) {
                                cg4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != mj5Var.s) {
                        if (i == mj5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mj5Var.getParentActivity());
                            alertDialog$Builder.a.U = ii6.M0(2131745665, null);
                            alertDialog$Builder.a.S = ii6.M0(2131745662, null);
                            alertDialog$Builder.j(ii6.M0(2131745663, null), new a65(mj5Var, b2));
                            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                            mj5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (mj5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", mj5Var.f.link);
                            mj5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, ii6.M0(2131748831, null)), 500);
                            return;
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                ((xj5) obj).g0(i, view);
                return;
            case 6:
                ck5 ck5Var = (ck5) obj;
                if (i == ck5Var.Y1) {
                    ck5Var.W1.a.V0(true);
                    ck5Var.dismiss();
                    return;
                } else {
                    if (view instanceof fq6) {
                        fq6 fq6Var = (fq6) view;
                        if (ck5Var.V1.contains(Long.valueOf(fq6Var.getUserId()))) {
                            return;
                        }
                        ck5Var.W1.a.Z0(fq6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 7:
                ((ty5) obj).f0(i, view);
                return;
            case 8:
                zk8 zk8Var = (zk8) obj;
                k48 k48Var = (k48) k48.a().get(i);
                zk8Var.V0.setTypeface(k48Var.a);
                rf8 e3 = rf8.e(zk8Var.q1);
                String str3 = k48Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                h74 h74Var = zk8Var.t0;
                if (h74Var instanceof yvb) {
                    ((yvb) h74Var).setTypeface(k48Var);
                }
                zk8Var.v0(false);
                return;
            case 9:
                ((LanguageSelectActivity) obj).j0(i, view);
                return;
            case 10:
                cb6 cb6Var = (cb6) obj;
                HashSet hashSet2 = cb6Var.p2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    cb6Var.q1();
                    return;
                }
                if (view instanceof kj5) {
                    if (cb6Var.P1 || !((i4 = cb6Var.Y1) == 11 || i4 == 34)) {
                        kj5 kj5Var = (kj5) view;
                        Object object = kj5Var.getObject();
                        if (!kj5Var.P) {
                            if (hashSet2.contains(object)) {
                                hashSet2.remove(object);
                            } else {
                                hashSet2.add(object);
                            }
                            kj5Var.c(hashSet2.contains(object), true);
                            cb6Var.q1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i11 = -cb6Var.L2;
                            cb6Var.L2 = i11;
                            bm.D3(i11, kj5Var, null);
                            gy0.E.a();
                            String l = j >= 0 ? tlc.l(mj7.s1(cb6Var.a).X1(Long.valueOf(j))) : "";
                            boolean N3 = mj7.s1(cb6Var.a).N3();
                            ViewGroup viewGroup = cb6Var.b;
                            (N3 ? new m41((FrameLayout) viewGroup, cb6Var.H0).Q(R.raw.star_premium_2, 36, bm.V2(ii6.a0(null, null, 2131743318, l))) : new m41((FrameLayout) viewGroup, cb6Var.H0).K(R.raw.star_premium_2, bm.V2(ii6.a0(null, null, 2131743318, l)), ii6.M0(2131743317, null), new ma6(cb6Var, r13))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 11:
            case 12:
                ((z67) obj).h(view);
                return;
            case 13:
                ((cd7) obj).onBackPressed();
                return;
            case 14:
                md7 md7Var = (md7) obj;
                int i12 = md7Var.J;
                if (i < i12 || i >= md7Var.K) {
                    return;
                }
                bb7 bb7Var = (bb7) md7Var.y.get(i - i12);
                if (bb7Var.y4()) {
                    if (md7Var.e0(bb7Var)) {
                        return;
                    }
                    md7Var.getOrCreateStoryViewer().J(md7Var.getParentActivity(), bb7Var.l, kgb.a(md7Var.f));
                    return;
                }
                long B0 = bb7.B0(bb7Var.k);
                Bundle bundle = new Bundle();
                if (si3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", bb7Var.f1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (md7Var.getMessagesController().C(bundle, md7Var, null, null)) {
                    md7Var.presentFragment(new gw1(bundle));
                    return;
                }
                return;
            case 15:
                t38 t38Var = (t38) obj;
                t38Var.k3.accept(Integer.valueOf(t38Var.j3.b(i)));
                rf8 rf8Var = t38Var.j3;
                rf8Var.c.put(Integer.valueOf(rf8Var.f), Integer.valueOf(rf8Var.b(i)));
                rf8Var.e = true;
                return;
            case 16:
                blb blbVar = (blb) obj;
                k48 k48Var2 = (k48) k48.a().get(i);
                blbVar.M0.setTypeface(k48Var2.a);
                rf8 e4 = rf8.e(blbVar.g1);
                String str4 = k48Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                h74 h74Var2 = blbVar.k0;
                if (h74Var2 instanceof yvb) {
                    ((yvb) h74Var2).setTypeface(k48Var2);
                }
                blbVar.J0(false);
                return;
            case 17:
                ((PasscodeActivity) obj).t0(i, view);
                return;
            case 18:
                xc8 xc8Var = (xc8) obj;
                xc8Var.a(i, true);
                jc8 jc8Var = xc8Var.h;
                if (jc8Var != null) {
                    jc8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 19:
                ai8 ai8Var = (ai8) obj;
                ArrayList arrayList6 = ai8Var.n;
                ArrayList arrayList7 = ai8Var.f;
                ju6 ju6Var = ai8Var.K;
                if (ju6Var == null) {
                    boolean isEmpty = arrayList7.isEmpty();
                    list = arrayList7;
                    if (isEmpty) {
                        if (i < arrayList6.size()) {
                            String str5 = (String) arrayList6.get(i);
                            zh8 zh8Var = ai8Var.u0;
                            if (zh8Var != null) {
                                zh8Var.n(str5);
                                return;
                            }
                            ai8Var.Q.getSearchField().setText(str5);
                            ai8Var.Q.getSearchField().setSelection(str5.length());
                            ai8Var.h0(ai8Var.Q.getSearchField());
                            return;
                        }
                        if (i == arrayList6.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ai8Var.getParentActivity());
                            alertDialog$Builder2.a.S = ii6.M0(2131752015, null);
                            alertDialog$Builder2.a.U = ii6.M0(2131752020, null);
                            alertDialog$Builder2.j(ii6.M0(2131752058, null), new th8(ai8Var, r13));
                            alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                            de deVar = alertDialog$Builder2.a;
                            ai8Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                gzb.X(textView, eyb.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    ix4 ix4Var = ju6Var.f;
                    list = ix4Var != null ? new cy4(Collections.EMPTY_LIST, ix4Var.e, ju6Var.g) : new ArrayList(ju6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                t7 t7Var = ai8Var.Q;
                if (t7Var != null) {
                    bm.w1(t7Var.getSearchField());
                }
                if (ai8Var.Z) {
                    ai8Var.g0(view, list.get(i));
                    return;
                }
                byte b3 = ai8Var.U;
                if (b3 == 1 || b3 == 3) {
                    i5 = 1;
                } else {
                    if (b3 != 2) {
                        i7 = 10;
                        if (b3 != 10) {
                            if (ai8Var.V == null) {
                                i7 = 4;
                            } else {
                                i5 = 0;
                            }
                        }
                    }
                    i5 = i7;
                }
                PhotoViewer.r0().T1(null, ai8Var, null);
                PhotoViewer r0 = PhotoViewer.r0();
                int i13 = ai8Var.I;
                boolean z5 = ai8Var.J;
                r0.h = i13;
                r0.n = z5;
                PhotoViewer.r0().o1(list, i, i5, ai8Var.m0, ai8Var.y0, ai8Var.V);
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!photoViewer.g7.isEmpty() && (i6 = photoViewer.O4) >= 0 && i6 < photoViewer.g7.size()) {
                    Object obj3 = photoViewer.g7.get(photoViewer.O4);
                    if (obj3 instanceof mu6) {
                        ((mu6) obj3).s = photoViewer.l0();
                    }
                }
                photoViewer.j5 = true;
                int indexOf = photoViewer.g7.indexOf(view.getTag());
                if (indexOf >= 0) {
                    photoViewer.O4 = -1;
                    photoViewer.K1(indexOf);
                }
                photoViewer.j5 = false;
                return;
            case 21:
                rq8 rq8Var = (rq8) obj;
                boolean[] zArr = rq8Var.x;
                if (i == rq8Var.p0) {
                    rq8Var.i0();
                    return;
                }
                if (view instanceof cvb) {
                    cvb cvbVar = (cvb) view;
                    boolean z6 = rq8Var.M;
                    fpb fpbVar = rq8Var.R;
                    if (fpbVar != null) {
                        fpbVar.f();
                    }
                    if (rq8Var.J) {
                        int i14 = -rq8Var.P;
                        rq8Var.P = i14;
                        bm.D3(i14, cvbVar, null);
                        gy0.E.a();
                        return;
                    }
                    if (i == rq8Var.s0) {
                        z = !rq8Var.H;
                        rq8Var.H = z;
                    } else {
                        int i15 = rq8Var.v0;
                        if (i == i15) {
                            z = !rq8Var.I;
                            rq8Var.I = z;
                        } else {
                            if (i == rq8Var.w0) {
                                z2 = !rq8Var.K;
                                rq8Var.K = z2;
                                rq8Var.w0();
                                int i16 = rq8Var.v0;
                                if (i16 >= 0 && i15 < 0) {
                                    rq8Var.b.i(i16);
                                } else if (i15 >= 0 && i16 < 0) {
                                    rq8Var.b.s(i15);
                                }
                            } else if (i == rq8Var.t0) {
                                boolean z7 = rq8Var.L;
                                z2 = !z7;
                                rq8Var.L = z2;
                                if (!z7 && rq8Var.M) {
                                    int i17 = rq8Var.k0;
                                    rq8Var.M = false;
                                    rq8Var.w0();
                                    fh9 M = rq8Var.c.M(rq8Var.u0);
                                    if (M != null) {
                                        ((cvb) M.a).setChecked(false);
                                    } else {
                                        rq8Var.b.g(rq8Var.u0);
                                    }
                                    rq8Var.b.q(i17, 2);
                                }
                            } else {
                                if (rq8Var.O != 0) {
                                    return;
                                }
                                z = !rq8Var.M;
                                rq8Var.M = z;
                                int i18 = rq8Var.k0;
                                rq8Var.w0();
                                boolean z8 = rq8Var.M;
                                pq8 pq8Var = rq8Var.b;
                                if (z8) {
                                    pq8Var.p(rq8Var.k0, 2);
                                } else {
                                    pq8Var.q(i18, 2);
                                }
                                if (rq8Var.M && rq8Var.L) {
                                    rq8Var.L = false;
                                    fh9 M2 = rq8Var.c.M(rq8Var.t0);
                                    if (M2 != null) {
                                        ((cvb) M2.a).setChecked(false);
                                    } else {
                                        rq8Var.b.g(rq8Var.t0);
                                    }
                                }
                                if (rq8Var.M) {
                                    int i19 = 0;
                                    boolean z9 = false;
                                    while (i19 < zArr.length) {
                                        if (z9) {
                                            zArr[i19] = false;
                                        } else if (zArr[i19]) {
                                            z9 = true;
                                        }
                                        i19++;
                                        z9 = z9;
                                    }
                                }
                            }
                            z = z2;
                        }
                    }
                    if (rq8Var.N && !rq8Var.M) {
                        rq8Var.c.getChildCount();
                        rq8Var.h.a();
                    }
                    for (int i20 = rq8Var.o0; i20 < rq8Var.o0 + rq8Var.E; i20++) {
                        fh9 M3 = rq8Var.c.M(i20);
                        if (M3 != null) {
                            View view2 = M3.a;
                            if (view2 instanceof uq8) {
                                uq8 uq8Var = (uq8) view2;
                                uq8Var.n(rq8Var.M, true);
                                uq8Var.r.a(zArr[i20 - rq8Var.o0], z6);
                                if (uq8Var.getTop() > bm.M(40.0f) && i == rq8Var.u0 && !rq8Var.N) {
                                    rq8Var.h.c(uq8Var.getCheckBox());
                                    rq8Var.N = true;
                                }
                            }
                        }
                    }
                    cvbVar.setChecked(z);
                    rq8Var.l0();
                    return;
                }
                return;
            case 22:
                ((PremiumPreviewFragment) obj).u0(i, view);
                return;
            case 23:
                nu8 nu8Var = (nu8) obj;
                PremiumPreviewFragment premiumPreviewFragment = nu8Var.n;
                ArrayList arrayList8 = premiumPreviewFragment.d;
                ku8 ku8Var = nu8Var.e;
                if (view.isEnabled() && (view instanceof bv8)) {
                    bv8 bv8Var = (bv8) view;
                    premiumPreviewFragment.e = arrayList8.indexOf(bv8Var.getTier());
                    premiumPreviewFragment.z0(true);
                    bv8Var.c(true, true);
                    for (int i21 = 0; i21 < ku8Var.getChildCount(); i21++) {
                        View childAt = ku8Var.getChildAt(i21);
                        if (childAt instanceof bv8) {
                            bv8 bv8Var2 = (bv8) childAt;
                            if (bv8Var2.getTier() != bv8Var.getTier()) {
                                bv8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i22 = 0; i22 < ku8Var.getHiddenChildCount(); i22++) {
                        View Y = ku8Var.Y(i22);
                        if (Y instanceof bv8) {
                            bv8 bv8Var3 = (bv8) Y;
                            if (bv8Var3.getTier() != bv8Var.getTier()) {
                                bv8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < ku8Var.getCachedChildCount(); i23++) {
                        View R = ku8Var.R(i23);
                        if (R instanceof bv8) {
                            bv8 bv8Var4 = (bv8) R;
                            if (bv8Var4.getTier() != bv8Var.getTier()) {
                                bv8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < ku8Var.getAttachedScrapChildCount(); i24++) {
                        View Q = ku8Var.Q(i24);
                        if (Q instanceof bv8) {
                            bv8 bv8Var5 = (bv8) Q;
                            if (bv8Var5.getTier() != bv8Var.getTier()) {
                                bv8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (premiumPreviewFragment.getUserConfig().p() && ((pu8Var = premiumPreviewFragment.f) == null || pu8Var.a.months >= ((pu8) arrayList8.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.q0)) {
                        z3 = false;
                    }
                    bm.U3(frameLayout, z3);
                    return;
                }
                return;
            case 24:
                mt8 mt8Var = (mt8) obj;
                if (view != null) {
                    mt8Var.G1(view, true);
                    mt8Var.m3 = false;
                    mt8Var.B0(0, view.getTop() - ((mt8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), bm.H);
                    return;
                }
                return;
            case 25:
                ((PrivacyControlActivity) obj).I0(i, view);
                return;
            case 26:
                rw8 rw8Var = (rw8) obj;
                ?? r1 = rw8Var.E;
                if (i == rw8Var.x) {
                    de deVar2 = dk.L(rw8Var.getParentActivity(), ii6.M0(2131747555, null), ii6.M0(2131747556, null), ii6.M0(2131751557, null), new ln6((Object) rw8Var, (byte) 16), null).a;
                    deVar2.show();
                    deVar2.i();
                    return;
                }
                if (i != rw8Var.f) {
                    if (i < rw8Var.r || i >= rw8Var.s) {
                        return;
                    }
                    if (r1 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", rw8Var.getMessagesController().z0.keyAt(i - rw8Var.r));
                    rw8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (r1 != 1) {
                    Bundle j2 = zu2.j("isNeverShare", true);
                    if (r1 == 2) {
                        j2.putInt("chatAddType", 2);
                    }
                    cj5 cj5Var = new cj5(j2);
                    cj5Var.x = new ow8(rw8Var);
                    rw8Var.presentFragment(cj5Var);
                    return;
                }
                xi3 xi3Var = new xi3(null);
                xi3Var.d = new Paint();
                xi3Var.f = new wi3[2];
                xi3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                om3 om3Var3 = new om3(bundle3);
                xi3Var.a = om3Var3;
                om3Var3.E2 = new ti3(xi3Var);
                om3Var3.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                xi3Var.b = contactsActivity;
                contactsActivity.V = new ti3(xi3Var);
                contactsActivity.onFragmentCreate();
                rw8Var.presentFragment(xi3Var);
                return;
            case 27:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).K2(i);
                return;
            case 28:
                ((ProxyListActivity) obj).h0(i, view);
                return;
            default:
                t89 t89Var = (t89) obj;
                if (!(view instanceof b89) || (document = ((b89) view).e) == null) {
                    return;
                }
                long j3 = document.id;
                if (j3 != 0) {
                    w89 w89Var = t89Var.a;
                    if (w89Var.d != null) {
                        if (!w89Var.getUserConfig().p() && ((u89Var = w89Var.h) == null || !u89Var.I.contains(Long.valueOf(j3)))) {
                            k99 k99Var = w89Var.d;
                            k99Var.getClass();
                            k99Var.d1(0, ii6.M0(2131746117, null), ii6.M0(2131746115, null));
                            k99Var.i0();
                            return;
                        }
                        k99 k99Var2 = w89Var.d;
                        k99Var2.getClass();
                        String str6 = "c:" + j3;
                        HashMap hashMap = k99Var2.K;
                        if (!hashMap.containsKey(str6)) {
                            qm l2 = qm.l(k99Var2.b, 2, document);
                            l2.b(k99Var2);
                            hashMap.put(str6, l2);
                        }
                        if (!str6.startsWith("c:")) {
                            str6 = str6.replace("️", "");
                        }
                        ArrayList arrayList9 = k99Var2.J;
                        int indexOf2 = arrayList9.indexOf(str6);
                        if (indexOf2 >= 0) {
                            arrayList9.remove(indexOf2);
                        } else {
                            if (arrayList9.size() >= 6) {
                                arrayList9.remove(0);
                            }
                            arrayList9.add(str6);
                        }
                        k99Var2.c();
                        k99Var2.i0();
                        u89 u89Var2 = w89Var.h;
                        if (u89Var2 != null) {
                            ArrayList a = u89Var2.a();
                            a.remove(Long.valueOf(j3));
                            a.add(0, Long.valueOf(j3));
                            while (a.size() > 21) {
                                jo4.v(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i25 = 0; i25 < a.size(); i25++) {
                                if (i25 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i25));
                            }
                            mj7.s1(u89Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            u89Var2.K = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
