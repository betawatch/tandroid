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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class al4 implements uf9 {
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
    @Override // uf9
    public final void c(int i, View view) {
        om3 om3Var;
        ti7 ti7Var;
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
        ru8 ru8Var;
        TLRPC.Document document;
        w89 w89Var;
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
                ti7 ti7Var2 = i < arrayList.size() ? (ti7) arrayList.get(i) : null;
                boolean z4 = view instanceof py0 ? ((py0) view).e : false;
                om3 om3Var2 = (om3) ((ui2) ow2Var.b).b;
                ArrayList arrayList2 = om3Var2.K2;
                ArrayList y0 = bl4.y0(om3Var2, ti7Var2, arrayList2, true, false);
                if (!z4) {
                    int size = y0.size() + (ti7Var2 != null ? ti7Var2.h.size() : 0);
                    if ((size > om3Var2.getMessagesController().n4.k1.f() && !om3Var2.getUserConfig().p()) || size > om3Var2.getMessagesController().n4.l1.f()) {
                        Context context = om3Var2.fragmentView.getContext();
                        i2 = ((e) om3Var2).currentAccount;
                        om3Var2.showDialog(new eb6(4, i2, null, context, om3Var2));
                        bl4Var.dismiss();
                        return;
                    }
                }
                if (ti7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = ti7Var2.j;
                    if (z4) {
                        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                            ti7Var2.i.add((Long) arrayList2.get(i8));
                            ti7Var2.h.remove(arrayList2.get(i8));
                        }
                        ti7 ti7Var3 = ti7Var2;
                        nj4.A0(ti7Var3, ti7Var2.g, ti7Var2.b, ti7Var2.c, ti7Var2.n, ti7Var2.m, ti7Var2.h, ti7Var2.i, longSparseIntArray, false, false, true, true, false, om3Var2, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView w3 = om3Var2.w3();
                        if (w3 != null) {
                            w3.k(longValue, 21, Integer.valueOf(arrayList2.size()), ti7Var3, null, null);
                        }
                        om3Var = om3Var2;
                    } else {
                        if (y0.isEmpty()) {
                            ti7Var = ti7Var2;
                        } else {
                            for (int i9 = 0; i9 < y0.size(); i9++) {
                                ti7Var2.i.remove(y0.get(i9));
                            }
                            ti7Var2.h.addAll(y0);
                            ti7Var = ti7Var2;
                            nj4.A0(ti7Var, ti7Var2.g, ti7Var2.b, ti7Var2.c, ti7Var2.n, ti7Var2.m, ti7Var2.h, ti7Var2.i, longSparseIntArray, false, false, true, true, false, om3Var2, null);
                        }
                        om3Var = om3Var2;
                        long longValue2 = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        UndoView w32 = om3Var.w3();
                        if (w32 != null) {
                            w32.k(longValue2, 20, Integer.valueOf(y0.size()), ti7Var, null, null);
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
                if (!(view instanceof mj5) || (i3 = (i - 1) - nr4Var.i2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = si3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((mj5) view).c(true, true);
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
                            String M02 = bf2.V(M0) ? ki6.M0(2131750630, null) : ki6.M0(2131750631, null);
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
                    ((mj5) view).c(false, true);
                }
                nr4Var.X0(true);
                nr4Var.Y0();
                nr4Var.T0(false);
                return;
            case 3:
                b15 b15Var = (b15) obj;
                ?? r3 = b15Var.j1;
                HashSet hashSet = b15Var.k1;
                if (b15Var.K1 || (view instanceof w05)) {
                    return;
                }
                if (i != 0) {
                    x05 x05Var = (x05) r3.get(i - 1);
                    if (!hashSet.remove(Long.valueOf(x05Var.a))) {
                        if (hashSet.size() >= b15Var.n1) {
                            bm.D3(-3.0f, view, null);
                            try {
                                view.performHapticFeedback(3);
                            } catch (Throwable unused) {
                            }
                            String str2 = b15Var.o1;
                            if (str2 == null || (kdVar = b15Var.E1) == null) {
                                return;
                            }
                            new m41(kdVar, b15Var.H0).Q(R.raw.chats_infotip, 36, str2).j();
                            return;
                        }
                        hashSet.add(Long.valueOf(x05Var.a));
                    }
                } else {
                    if (b15Var.n1 != Integer.MAX_VALUE) {
                        return;
                    }
                    boolean y02 = b15Var.y0();
                    int size2 = r3.size();
                    while (r13 < size2) {
                        Object obj2 = r3.get(r13);
                        r13++;
                        Long valueOf = Long.valueOf(((x05) obj2).a);
                        if (y02) {
                            hashSet.remove(valueOf);
                        } else {
                            hashSet.add(valueOf);
                        }
                    }
                }
                b15Var.C0();
                return;
            case 4:
                oj5 oj5Var = (oj5) obj;
                if (oj5Var.getParentActivity() != null) {
                    if (i == oj5Var.n || i == 0) {
                        if (oj5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", oj5Var.f.link));
                                m41.j(oj5Var).j();
                                return;
                            } catch (Exception e) {
                                cg4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != oj5Var.s) {
                        if (i == oj5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(oj5Var.getParentActivity());
                            alertDialog$Builder.a.U = ki6.M0(2131745665, null);
                            alertDialog$Builder.a.S = ki6.M0(2131745662, null);
                            alertDialog$Builder.j(ki6.M0(2131745663, null), new c65(oj5Var, b2));
                            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                            oj5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (oj5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", oj5Var.f.link);
                            oj5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131748831, null)), 500);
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
                ((zj5) obj).g0(i, view);
                return;
            case 6:
                ek5 ek5Var = (ek5) obj;
                if (i == ek5Var.Y1) {
                    ek5Var.W1.a.V0(true);
                    ek5Var.dismiss();
                    return;
                } else {
                    if (view instanceof hq6) {
                        hq6 hq6Var = (hq6) view;
                        if (ek5Var.V1.contains(Long.valueOf(hq6Var.getUserId()))) {
                            return;
                        }
                        ek5Var.W1.a.Z0(hq6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 7:
                ((vy5) obj).f0(i, view);
                return;
            case 8:
                bl8 bl8Var = (bl8) obj;
                m48 m48Var = (m48) m48.a().get(i);
                bl8Var.V0.setTypeface(m48Var.a);
                tf8 e3 = tf8.e(bl8Var.q1);
                String str3 = m48Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                h74 h74Var = bl8Var.t0;
                if (h74Var instanceof awb) {
                    ((awb) h74Var).setTypeface(m48Var);
                }
                bl8Var.v0(false);
                return;
            case 9:
                ((LanguageSelectActivity) obj).j0(i, view);
                return;
            case 10:
                eb6 eb6Var = (eb6) obj;
                HashSet hashSet2 = eb6Var.p2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    eb6Var.q1();
                    return;
                }
                if (view instanceof mj5) {
                    if (eb6Var.P1 || !((i4 = eb6Var.Y1) == 11 || i4 == 34)) {
                        mj5 mj5Var = (mj5) view;
                        Object object = mj5Var.getObject();
                        if (!mj5Var.P) {
                            if (hashSet2.contains(object)) {
                                hashSet2.remove(object);
                            } else {
                                hashSet2.add(object);
                            }
                            mj5Var.c(hashSet2.contains(object), true);
                            eb6Var.q1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i11 = -eb6Var.L2;
                            eb6Var.L2 = i11;
                            bm.D3(i11, mj5Var, null);
                            gy0.E.a();
                            String l = j >= 0 ? wlc.l(oj7.s1(eb6Var.a).X1(Long.valueOf(j))) : "";
                            boolean N3 = oj7.s1(eb6Var.a).N3();
                            ViewGroup viewGroup = eb6Var.b;
                            (N3 ? new m41((FrameLayout) viewGroup, eb6Var.H0).Q(R.raw.star_premium_2, 36, bm.V2(ki6.a0(null, null, 2131743318, l))) : new m41((FrameLayout) viewGroup, eb6Var.H0).K(R.raw.star_premium_2, bm.V2(ki6.a0(null, null, 2131743318, l)), ki6.M0(2131743317, null), new oa6(eb6Var, r13))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 11:
            case 12:
                ((b77) obj).h(view);
                return;
            case 13:
                ((ed7) obj).onBackPressed();
                return;
            case 14:
                od7 od7Var = (od7) obj;
                int i12 = od7Var.J;
                if (i < i12 || i >= od7Var.K) {
                    return;
                }
                db7 db7Var = (db7) od7Var.y.get(i - i12);
                if (db7Var.y4()) {
                    if (od7Var.e0(db7Var)) {
                        return;
                    }
                    od7Var.getOrCreateStoryViewer().J(od7Var.getParentActivity(), db7Var.l, mgb.a(od7Var.f));
                    return;
                }
                long B0 = db7.B0(db7Var.k);
                Bundle bundle = new Bundle();
                if (si3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", db7Var.f1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (od7Var.getMessagesController().C(bundle, od7Var, null, null)) {
                    od7Var.presentFragment(new gw1(bundle));
                    return;
                }
                return;
            case 15:
                v38 v38Var = (v38) obj;
                v38Var.k3.accept(Integer.valueOf(v38Var.j3.b(i)));
                tf8 tf8Var = v38Var.j3;
                tf8Var.c.put(Integer.valueOf(tf8Var.f), Integer.valueOf(tf8Var.b(i)));
                tf8Var.e = true;
                return;
            case 16:
                dlb dlbVar = (dlb) obj;
                m48 m48Var2 = (m48) m48.a().get(i);
                dlbVar.M0.setTypeface(m48Var2.a);
                tf8 e4 = tf8.e(dlbVar.g1);
                String str4 = m48Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                h74 h74Var2 = dlbVar.k0;
                if (h74Var2 instanceof awb) {
                    ((awb) h74Var2).setTypeface(m48Var2);
                }
                dlbVar.J0(false);
                return;
            case 17:
                ((PasscodeActivity) obj).t0(i, view);
                return;
            case 18:
                zc8 zc8Var = (zc8) obj;
                zc8Var.a(i, true);
                lc8 lc8Var = zc8Var.h;
                if (lc8Var != null) {
                    lc8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 19:
                ci8 ci8Var = (ci8) obj;
                ArrayList arrayList6 = ci8Var.n;
                ArrayList arrayList7 = ci8Var.f;
                lu6 lu6Var = ci8Var.K;
                if (lu6Var == null) {
                    boolean isEmpty = arrayList7.isEmpty();
                    list = arrayList7;
                    if (isEmpty) {
                        if (i < arrayList6.size()) {
                            String str5 = (String) arrayList6.get(i);
                            bi8 bi8Var = ci8Var.u0;
                            if (bi8Var != null) {
                                bi8Var.n(str5);
                                return;
                            }
                            ci8Var.Q.getSearchField().setText(str5);
                            ci8Var.Q.getSearchField().setSelection(str5.length());
                            ci8Var.h0(ci8Var.Q.getSearchField());
                            return;
                        }
                        if (i == arrayList6.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ci8Var.getParentActivity());
                            alertDialog$Builder2.a.S = ki6.M0(2131752015, null);
                            alertDialog$Builder2.a.U = ki6.M0(2131752020, null);
                            alertDialog$Builder2.j(ki6.M0(2131752058, null), new vh8(ci8Var, r13));
                            alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
                            de deVar = alertDialog$Builder2.a;
                            ci8Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                izb.X(textView, gyb.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    kx4 kx4Var = lu6Var.f;
                    list = kx4Var != null ? new ey4(Collections.EMPTY_LIST, kx4Var.e, lu6Var.g) : new ArrayList(lu6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                t7 t7Var = ci8Var.Q;
                if (t7Var != null) {
                    bm.w1(t7Var.getSearchField());
                }
                if (ci8Var.Z) {
                    ci8Var.g0(view, list.get(i));
                    return;
                }
                byte b3 = ci8Var.U;
                if (b3 == 1 || b3 == 3) {
                    i5 = 1;
                } else {
                    if (b3 != 2) {
                        i7 = 10;
                        if (b3 != 10) {
                            if (ci8Var.V == null) {
                                i7 = 4;
                            } else {
                                i5 = 0;
                            }
                        }
                    }
                    i5 = i7;
                }
                PhotoViewer.r0().T1(null, ci8Var, null);
                PhotoViewer r0 = PhotoViewer.r0();
                int i13 = ci8Var.I;
                boolean z5 = ci8Var.J;
                r0.h = i13;
                r0.n = z5;
                PhotoViewer.r0().o1(list, i, i5, ci8Var.m0, ci8Var.y0, ci8Var.V);
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!photoViewer.g7.isEmpty() && (i6 = photoViewer.O4) >= 0 && i6 < photoViewer.g7.size()) {
                    Object obj3 = photoViewer.g7.get(photoViewer.O4);
                    if (obj3 instanceof ou6) {
                        ((ou6) obj3).s = photoViewer.l0();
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
                tq8 tq8Var = (tq8) obj;
                boolean[] zArr = tq8Var.x;
                if (i == tq8Var.p0) {
                    tq8Var.i0();
                    return;
                }
                if (view instanceof evb) {
                    evb evbVar = (evb) view;
                    boolean z6 = tq8Var.M;
                    hpb hpbVar = tq8Var.R;
                    if (hpbVar != null) {
                        hpbVar.f();
                    }
                    if (tq8Var.J) {
                        int i14 = -tq8Var.P;
                        tq8Var.P = i14;
                        bm.D3(i14, evbVar, null);
                        gy0.E.a();
                        return;
                    }
                    if (i == tq8Var.s0) {
                        z = !tq8Var.H;
                        tq8Var.H = z;
                    } else {
                        int i15 = tq8Var.v0;
                        if (i == i15) {
                            z = !tq8Var.I;
                            tq8Var.I = z;
                        } else {
                            if (i == tq8Var.w0) {
                                z2 = !tq8Var.K;
                                tq8Var.K = z2;
                                tq8Var.w0();
                                int i16 = tq8Var.v0;
                                if (i16 >= 0 && i15 < 0) {
                                    tq8Var.b.i(i16);
                                } else if (i15 >= 0 && i16 < 0) {
                                    tq8Var.b.s(i15);
                                }
                            } else if (i == tq8Var.t0) {
                                boolean z7 = tq8Var.L;
                                z2 = !z7;
                                tq8Var.L = z2;
                                if (!z7 && tq8Var.M) {
                                    int i17 = tq8Var.k0;
                                    tq8Var.M = false;
                                    tq8Var.w0();
                                    hh9 M = tq8Var.c.M(tq8Var.u0);
                                    if (M != null) {
                                        ((evb) M.a).setChecked(false);
                                    } else {
                                        tq8Var.b.g(tq8Var.u0);
                                    }
                                    tq8Var.b.q(i17, 2);
                                }
                            } else {
                                if (tq8Var.O != 0) {
                                    return;
                                }
                                z = !tq8Var.M;
                                tq8Var.M = z;
                                int i18 = tq8Var.k0;
                                tq8Var.w0();
                                boolean z8 = tq8Var.M;
                                rq8 rq8Var = tq8Var.b;
                                if (z8) {
                                    rq8Var.p(tq8Var.k0, 2);
                                } else {
                                    rq8Var.q(i18, 2);
                                }
                                if (tq8Var.M && tq8Var.L) {
                                    tq8Var.L = false;
                                    hh9 M2 = tq8Var.c.M(tq8Var.t0);
                                    if (M2 != null) {
                                        ((evb) M2.a).setChecked(false);
                                    } else {
                                        tq8Var.b.g(tq8Var.t0);
                                    }
                                }
                                if (tq8Var.M) {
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
                    if (tq8Var.N && !tq8Var.M) {
                        tq8Var.c.getChildCount();
                        tq8Var.h.a();
                    }
                    for (int i20 = tq8Var.o0; i20 < tq8Var.o0 + tq8Var.E; i20++) {
                        hh9 M3 = tq8Var.c.M(i20);
                        if (M3 != null) {
                            View view2 = M3.a;
                            if (view2 instanceof wq8) {
                                wq8 wq8Var = (wq8) view2;
                                wq8Var.n(tq8Var.M, true);
                                wq8Var.r.a(zArr[i20 - tq8Var.o0], z6);
                                if (wq8Var.getTop() > bm.M(40.0f) && i == tq8Var.u0 && !tq8Var.N) {
                                    tq8Var.h.c(wq8Var.getCheckBox());
                                    tq8Var.N = true;
                                }
                            }
                        }
                    }
                    evbVar.setChecked(z);
                    tq8Var.l0();
                    return;
                }
                return;
            case 22:
                ((PremiumPreviewFragment) obj).u0(i, view);
                return;
            case 23:
                pu8 pu8Var = (pu8) obj;
                PremiumPreviewFragment premiumPreviewFragment = pu8Var.n;
                ArrayList arrayList8 = premiumPreviewFragment.d;
                mu8 mu8Var = pu8Var.e;
                if (view.isEnabled() && (view instanceof dv8)) {
                    dv8 dv8Var = (dv8) view;
                    premiumPreviewFragment.e = arrayList8.indexOf(dv8Var.getTier());
                    premiumPreviewFragment.z0(true);
                    dv8Var.c(true, true);
                    for (int i21 = 0; i21 < mu8Var.getChildCount(); i21++) {
                        View childAt = mu8Var.getChildAt(i21);
                        if (childAt instanceof dv8) {
                            dv8 dv8Var2 = (dv8) childAt;
                            if (dv8Var2.getTier() != dv8Var.getTier()) {
                                dv8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i22 = 0; i22 < mu8Var.getHiddenChildCount(); i22++) {
                        View Y = mu8Var.Y(i22);
                        if (Y instanceof dv8) {
                            dv8 dv8Var3 = (dv8) Y;
                            if (dv8Var3.getTier() != dv8Var.getTier()) {
                                dv8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < mu8Var.getCachedChildCount(); i23++) {
                        View R = mu8Var.R(i23);
                        if (R instanceof dv8) {
                            dv8 dv8Var4 = (dv8) R;
                            if (dv8Var4.getTier() != dv8Var.getTier()) {
                                dv8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < mu8Var.getAttachedScrapChildCount(); i24++) {
                        View Q = mu8Var.Q(i24);
                        if (Q instanceof dv8) {
                            dv8 dv8Var5 = (dv8) Q;
                            if (dv8Var5.getTier() != dv8Var.getTier()) {
                                dv8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (premiumPreviewFragment.getUserConfig().p() && ((ru8Var = premiumPreviewFragment.f) == null || ru8Var.a.months >= ((ru8) arrayList8.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.q0)) {
                        z3 = false;
                    }
                    bm.U3(frameLayout, z3);
                    return;
                }
                return;
            case 24:
                ot8 ot8Var = (ot8) obj;
                if (view != null) {
                    ot8Var.G1(view, true);
                    ot8Var.m3 = false;
                    ot8Var.B0(0, view.getTop() - ((ot8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), bm.H);
                    return;
                }
                return;
            case 25:
                ((PrivacyControlActivity) obj).I0(i, view);
                return;
            case 26:
                tw8 tw8Var = (tw8) obj;
                ?? r1 = tw8Var.E;
                if (i == tw8Var.x) {
                    de deVar2 = dk.L(tw8Var.getParentActivity(), ki6.M0(2131747555, null), ki6.M0(2131747556, null), ki6.M0(2131751557, null), new nn6((Object) tw8Var, (byte) 16), null).a;
                    deVar2.show();
                    deVar2.i();
                    return;
                }
                if (i != tw8Var.f) {
                    if (i < tw8Var.r || i >= tw8Var.s) {
                        return;
                    }
                    if (r1 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", tw8Var.getMessagesController().z0.keyAt(i - tw8Var.r));
                    tw8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (r1 != 1) {
                    Bundle j2 = zu2.j("isNeverShare", true);
                    if (r1 == 2) {
                        j2.putInt("chatAddType", 2);
                    }
                    ej5 ej5Var = new ej5(j2);
                    ej5Var.x = new qw8(tw8Var);
                    tw8Var.presentFragment(ej5Var);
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
                tw8Var.presentFragment(xi3Var);
                return;
            case 27:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).K2(i);
                return;
            case 28:
                ((ProxyListActivity) obj).h0(i, view);
                return;
            default:
                v89 v89Var = (v89) obj;
                if (!(view instanceof d89) || (document = ((d89) view).e) == null) {
                    return;
                }
                long j3 = document.id;
                if (j3 != 0) {
                    y89 y89Var = v89Var.a;
                    if (y89Var.d != null) {
                        if (!y89Var.getUserConfig().p() && ((w89Var = y89Var.h) == null || !w89Var.I.contains(Long.valueOf(j3)))) {
                            m99 m99Var = y89Var.d;
                            m99Var.getClass();
                            m99Var.d1(0, ki6.M0(2131746117, null), ki6.M0(2131746115, null));
                            m99Var.i0();
                            return;
                        }
                        m99 m99Var2 = y89Var.d;
                        m99Var2.getClass();
                        String str6 = "c:" + j3;
                        HashMap hashMap = m99Var2.K;
                        if (!hashMap.containsKey(str6)) {
                            qm l2 = qm.l(m99Var2.b, 2, document);
                            l2.b(m99Var2);
                            hashMap.put(str6, l2);
                        }
                        if (!str6.startsWith("c:")) {
                            str6 = str6.replace("️", "");
                        }
                        ArrayList arrayList9 = m99Var2.J;
                        int indexOf2 = arrayList9.indexOf(str6);
                        if (indexOf2 >= 0) {
                            arrayList9.remove(indexOf2);
                        } else {
                            if (arrayList9.size() >= 6) {
                                arrayList9.remove(0);
                            }
                            arrayList9.add(str6);
                        }
                        m99Var2.c();
                        m99Var2.i0();
                        w89 w89Var2 = y89Var.h;
                        if (w89Var2 != null) {
                            ArrayList a = w89Var2.a();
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
                            oj7.s1(w89Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            w89Var2.K = true;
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
