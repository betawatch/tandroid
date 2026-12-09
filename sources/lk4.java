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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk4 implements ve9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v121, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    @Override // ve9
    public final void d(int i, View view) {
        bm3 bm3Var;
        di7 di7Var;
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
        vt8 vt8Var;
        TLRPC.Document document;
        y79 y79Var;
        byte b = this.a;
        int i7 = 3;
        byte b2 = 10;
        boolean z3 = true;
        ?? r13 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                mk4 mk4Var = (mk4) obj;
                nv2 nv2Var = mk4Var.p1;
                ArrayList arrayList = ((mk4) mk4Var.j1.e).q1;
                di7 di7Var2 = i < arrayList.size() ? (di7) arrayList.get(i) : null;
                boolean z4 = view instanceof py0 ? ((py0) view).e : false;
                bm3 bm3Var2 = (bm3) ((op2) nv2Var.b).b;
                ArrayList arrayList2 = bm3Var2.K2;
                ArrayList y0 = mk4.y0(bm3Var2, di7Var2, arrayList2, true, false);
                if (!z4) {
                    int size = y0.size() + (di7Var2 != null ? di7Var2.h.size() : 0);
                    if ((size > bm3Var2.getMessagesController().n4.m1.f() && !bm3Var2.getUserConfig().p()) || size > bm3Var2.getMessagesController().n4.n1.f()) {
                        Context context = bm3Var2.fragmentView.getContext();
                        i2 = ((e) bm3Var2).currentAccount;
                        bm3Var2.showDialog(new fa6(4, i2, null, context, bm3Var2));
                        mk4Var.dismiss();
                        return;
                    }
                }
                if (di7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = di7Var2.j;
                    if (z4) {
                        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                            di7Var2.i.add((Long) arrayList2.get(i8));
                            di7Var2.h.remove(arrayList2.get(i8));
                        }
                        di7 di7Var3 = di7Var2;
                        zi4.z0(di7Var3, di7Var2.g, di7Var2.b, di7Var2.c, di7Var2.n, di7Var2.m, di7Var2.h, di7Var2.i, longSparseIntArray, false, false, true, true, false, bm3Var2, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView v3 = bm3Var2.v3();
                        if (v3 != null) {
                            v3.k(longValue, 21, Integer.valueOf(arrayList2.size()), di7Var3, null, null);
                        }
                        bm3Var = bm3Var2;
                    } else {
                        if (y0.isEmpty()) {
                            di7Var = di7Var2;
                        } else {
                            for (int i9 = 0; i9 < y0.size(); i9++) {
                                di7Var2.i.remove(y0.get(i9));
                            }
                            di7Var2.h.addAll(y0);
                            di7Var = di7Var2;
                            zi4.z0(di7Var, di7Var2.g, di7Var2.b, di7Var2.c, di7Var2.n, di7Var2.m, di7Var2.h, di7Var2.i, longSparseIntArray, false, false, true, true, false, bm3Var2, null);
                        }
                        bm3Var = bm3Var2;
                        long longValue2 = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        UndoView v32 = bm3Var.v3();
                        if (v32 != null) {
                            v32.k(longValue2, 20, Integer.valueOf(y0.size()), di7Var, null, null);
                        }
                    }
                } else {
                    bm3Var = bm3Var2;
                    bm3Var.presentFragment(new zi4(null, y0));
                }
                bm3Var.z3(true);
                mk4Var.dismiss();
                return;
            case 1:
                uo4 uo4Var = (uo4) obj;
                Runnable runnable = ((lo4) uo4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    uo4Var.c(false);
                    return;
                }
                return;
            case 2:
                zq4 zq4Var = (zq4) obj;
                ArrayList arrayList3 = zq4Var.X1;
                ArrayList arrayList4 = zq4Var.Z1;
                if (!(view instanceof ni5) || (i3 = (i - 1) - zq4Var.i2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = gi3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((ni5) view).c(true, true);
                } else {
                    if (zq4Var.Y1.contains(Long.valueOf(n))) {
                        int i10 = -zq4Var.t2;
                        zq4Var.t2 = i10;
                        bm.D3(i10, view, null);
                        gy0.E.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = zq4Var.n1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(-n));
                            String M02 = we2.V(M0) ? kh6.M0(2131750629, null) : kh6.M0(2131750630, null);
                            arrayList5.add(M0);
                            str = M02;
                        }
                        if (zq4Var.u2 != n || System.currentTimeMillis() - zq4Var.v2 > 1500) {
                            zq4Var.u2 = n;
                            zq4Var.v2 = System.currentTimeMillis();
                            e41 g = new m41(zq4Var.b2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((ni5) view).c(false, true);
                }
                zq4Var.X0(true);
                zq4Var.Y0();
                zq4Var.T0(false);
                return;
            case 3:
                g05 g05Var = (g05) obj;
                ?? r3 = g05Var.j1;
                HashSet hashSet = g05Var.k1;
                if (g05Var.J1 || (view instanceof b05)) {
                    return;
                }
                if (i != 0) {
                    c05 c05Var = (c05) r3.get(i - 1);
                    if (!hashSet.remove(Long.valueOf(c05Var.a))) {
                        if (hashSet.size() >= g05Var.m1) {
                            bm.D3(-3.0f, view, null);
                            try {
                                view.performHapticFeedback(3);
                            } catch (Throwable unused) {
                            }
                            String str2 = g05Var.n1;
                            if (str2 == null || (kdVar = g05Var.D1) == null) {
                                return;
                            }
                            new m41(kdVar, g05Var.H0).Q(R.raw.chats_infotip, 36, str2).j();
                            return;
                        }
                        hashSet.add(Long.valueOf(c05Var.a));
                    }
                } else {
                    if (g05Var.m1 != Integer.MAX_VALUE) {
                        return;
                    }
                    boolean y02 = g05Var.y0();
                    int size2 = r3.size();
                    while (r13 < size2) {
                        Object obj2 = r3.get(r13);
                        r13++;
                        Long valueOf = Long.valueOf(((c05) obj2).a);
                        if (y02) {
                            hashSet.remove(valueOf);
                        } else {
                            hashSet.add(valueOf);
                        }
                    }
                }
                g05Var.C0();
                return;
            case 4:
                pi5 pi5Var = (pi5) obj;
                if (pi5Var.getParentActivity() != null) {
                    if (i == pi5Var.n || i == 0) {
                        if (pi5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", pi5Var.f.link));
                                m41.j(pi5Var).j();
                                return;
                            } catch (Exception e) {
                                mf4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != pi5Var.s) {
                        if (i == pi5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pi5Var.getParentActivity());
                            alertDialog$Builder.a.U = kh6.M0(2131745689, null);
                            alertDialog$Builder.a.S = kh6.M0(2131745686, null);
                            alertDialog$Builder.j(kh6.M0(2131745687, null), new c35(pi5Var, b2));
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            pi5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (pi5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", pi5Var.f.link);
                            pi5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, kh6.M0(2131748848, null)), 500);
                            return;
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                ((aj5) obj).f0(i, view);
                return;
            case 6:
                fj5 fj5Var = (fj5) obj;
                if (i == fj5Var.Y1) {
                    fj5Var.W1.a.V0(true);
                    fj5Var.dismiss();
                    return;
                } else {
                    if (view instanceof jp6) {
                        jp6 jp6Var = (jp6) view;
                        if (fj5Var.V1.contains(Long.valueOf(jp6Var.getUserId()))) {
                            return;
                        }
                        fj5Var.W1.a.Z0(jp6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 7:
                ((wx5) obj).e0(i, view);
                return;
            case 8:
                ek8 ek8Var = (ek8) obj;
                o38 o38Var = (o38) o38.a().get(i);
                ek8Var.U0.setTypeface(o38Var.a);
                ue8 e3 = ue8.e(ek8Var.p1);
                String str3 = o38Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                r64 r64Var = ek8Var.s0;
                if (r64Var instanceof gub) {
                    ((gub) r64Var).setTypeface(o38Var);
                }
                ek8Var.v0(false);
                return;
            case 9:
                ((LanguageSelectActivity) obj).i0(i, view);
                return;
            case 10:
                fa6 fa6Var = (fa6) obj;
                HashSet hashSet2 = fa6Var.p2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    fa6Var.q1();
                    return;
                }
                if (view instanceof ni5) {
                    if (fa6Var.P1 || !((i4 = fa6Var.Y1) == 11 || i4 == 34)) {
                        ni5 ni5Var = (ni5) view;
                        Object object = ni5Var.getObject();
                        if (!ni5Var.P) {
                            if (hashSet2.contains(object)) {
                                hashSet2.remove(object);
                            } else {
                                hashSet2.add(object);
                            }
                            ni5Var.c(hashSet2.contains(object), true);
                            fa6Var.q1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i11 = -fa6Var.L2;
                            fa6Var.L2 = i11;
                            bm.D3(i11, ni5Var, null);
                            gy0.E.a();
                            String l = j >= 0 ? bkc.l(xi7.s1(fa6Var.a).X1(Long.valueOf(j))) : "";
                            boolean N3 = xi7.s1(fa6Var.a).N3();
                            ViewGroup viewGroup = fa6Var.b;
                            (N3 ? new m41((FrameLayout) viewGroup, fa6Var.H0).Q(R.raw.star_premium_2, 36, bm.V2(kh6.a0(null, null, 2131743348, l))) : new m41((FrameLayout) viewGroup, fa6Var.H0).K(R.raw.star_premium_2, bm.V2(kh6.a0(null, null, 2131743348, l)), kh6.M0(2131743347, null), new p96(fa6Var, r13))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 11:
            case 12:
                ((m67) obj).h(view);
                return;
            case 13:
                ((pc7) obj).onBackPressed();
                return;
            case 14:
                zc7 zc7Var = (zc7) obj;
                int i12 = zc7Var.J;
                if (i < i12 || i >= zc7Var.K) {
                    return;
                }
                pa7 pa7Var = (pa7) zc7Var.y.get(i - i12);
                if (pa7Var.x4()) {
                    if (zc7Var.d0(pa7Var)) {
                        return;
                    }
                    zc7Var.getOrCreateStoryViewer().J(zc7Var.getParentActivity(), pa7Var.l, zeb.a(zc7Var.f));
                    return;
                }
                long B0 = pa7.B0(pa7Var.k);
                Bundle bundle = new Bundle();
                if (gi3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", pa7Var.f1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (zc7Var.getMessagesController().C(bundle, zc7Var, null, null)) {
                    zc7Var.presentFragment(new kw1(bundle));
                    return;
                }
                return;
            case 15:
                y28 y28Var = (y28) obj;
                y28Var.k3.accept(Integer.valueOf(y28Var.j3.b(i)));
                ue8 ue8Var = y28Var.j3;
                ue8Var.c.put(Integer.valueOf(ue8Var.f), Integer.valueOf(ue8Var.b(i)));
                ue8Var.e = true;
                return;
            case 16:
                kjb kjbVar = (kjb) obj;
                o38 o38Var2 = (o38) o38.a().get(i);
                kjbVar.L0.setTypeface(o38Var2.a);
                ue8 e4 = ue8.e(kjbVar.f1);
                String str4 = o38Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                r64 r64Var2 = kjbVar.j0;
                if (r64Var2 instanceof gub) {
                    ((gub) r64Var2).setTypeface(o38Var2);
                }
                kjbVar.J0(false);
                return;
            case 17:
                ((PasscodeActivity) obj).s0(i, view);
                return;
            case 18:
                ac8 ac8Var = (ac8) obj;
                ac8Var.a(i, true);
                mb8 mb8Var = ac8Var.h;
                if (mb8Var != null) {
                    mb8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 19:
                eh8 eh8Var = (eh8) obj;
                ArrayList arrayList6 = eh8Var.n;
                ArrayList arrayList7 = eh8Var.f;
                xt6 xt6Var = eh8Var.K;
                if (xt6Var == null) {
                    boolean isEmpty = arrayList7.isEmpty();
                    list = arrayList7;
                    if (isEmpty) {
                        if (i < arrayList6.size()) {
                            String str5 = (String) arrayList6.get(i);
                            dh8 dh8Var = eh8Var.u0;
                            if (dh8Var != null) {
                                dh8Var.u(str5);
                                return;
                            }
                            eh8Var.Q.getSearchField().setText(str5);
                            eh8Var.Q.getSearchField().setSelection(str5.length());
                            eh8Var.g0(eh8Var.Q.getSearchField());
                            return;
                        }
                        if (i == arrayList6.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eh8Var.getParentActivity());
                            alertDialog$Builder2.a.S = kh6.M0(2131752014, null);
                            alertDialog$Builder2.a.U = kh6.M0(2131752019, null);
                            alertDialog$Builder2.j(kh6.M0(2131752057, null), new xg8(eh8Var, r13));
                            alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                            de deVar = alertDialog$Builder2.a;
                            eh8Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                lxb.X(textView, nwb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    uw4 uw4Var = xt6Var.f;
                    list = uw4Var != null ? new nx4(Collections.EMPTY_LIST, uw4Var.e, xt6Var.g) : new ArrayList(xt6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                t7 t7Var = eh8Var.Q;
                if (t7Var != null) {
                    bm.w1(t7Var.getSearchField());
                }
                if (eh8Var.Z) {
                    eh8Var.f0(view, list.get(i));
                    return;
                }
                byte b3 = eh8Var.U;
                if (b3 == 1 || b3 == 3) {
                    i5 = 1;
                } else {
                    if (b3 != 2) {
                        if (b3 == 10) {
                            i5 = 10;
                        } else if (eh8Var.V == null) {
                            i7 = 4;
                        } else {
                            i5 = 0;
                        }
                    }
                    i5 = i7;
                }
                PhotoViewer.r0().T1(null, eh8Var, null);
                PhotoViewer r0 = PhotoViewer.r0();
                int i13 = eh8Var.I;
                boolean z5 = eh8Var.J;
                r0.h = i13;
                r0.n = z5;
                PhotoViewer.r0().o1(list, i, i5, eh8Var.m0, eh8Var.y0, eh8Var.V);
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (!photoViewer.g7.isEmpty() && (i6 = photoViewer.O4) >= 0 && i6 < photoViewer.g7.size()) {
                    Object obj3 = photoViewer.g7.get(photoViewer.O4);
                    if (obj3 instanceof au6) {
                        ((au6) obj3).s = photoViewer.l0();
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
                xp8 xp8Var = (xp8) obj;
                boolean[] zArr = xp8Var.x;
                if (i == xp8Var.p0) {
                    xp8Var.h0();
                    return;
                }
                if (view instanceof ktb) {
                    ktb ktbVar = (ktb) view;
                    boolean z6 = xp8Var.M;
                    nnb nnbVar = xp8Var.R;
                    if (nnbVar != null) {
                        nnbVar.f();
                    }
                    if (xp8Var.J) {
                        int i14 = -xp8Var.P;
                        xp8Var.P = i14;
                        bm.D3(i14, ktbVar, null);
                        gy0.E.a();
                        return;
                    }
                    if (i == xp8Var.s0) {
                        z = !xp8Var.H;
                        xp8Var.H = z;
                    } else {
                        int i15 = xp8Var.v0;
                        if (i == i15) {
                            z = !xp8Var.I;
                            xp8Var.I = z;
                        } else {
                            if (i == xp8Var.w0) {
                                z2 = !xp8Var.K;
                                xp8Var.K = z2;
                                xp8Var.v0();
                                int i16 = xp8Var.v0;
                                if (i16 >= 0 && i15 < 0) {
                                    xp8Var.b.i(i16);
                                } else if (i15 >= 0 && i16 < 0) {
                                    xp8Var.b.s(i15);
                                }
                            } else if (i == xp8Var.t0) {
                                boolean z7 = xp8Var.L;
                                z2 = !z7;
                                xp8Var.L = z2;
                                if (!z7 && xp8Var.M) {
                                    int i17 = xp8Var.k0;
                                    xp8Var.M = false;
                                    xp8Var.v0();
                                    ig9 L = xp8Var.c.L(xp8Var.u0);
                                    if (L != null) {
                                        ((ktb) L.a).setChecked(false);
                                    } else {
                                        xp8Var.b.g(xp8Var.u0);
                                    }
                                    xp8Var.b.q(i17, 2);
                                }
                            } else {
                                if (xp8Var.O != 0) {
                                    return;
                                }
                                z = !xp8Var.M;
                                xp8Var.M = z;
                                int i18 = xp8Var.k0;
                                xp8Var.v0();
                                boolean z8 = xp8Var.M;
                                vp8 vp8Var = xp8Var.b;
                                if (z8) {
                                    vp8Var.p(xp8Var.k0, 2);
                                } else {
                                    vp8Var.q(i18, 2);
                                }
                                if (xp8Var.M && xp8Var.L) {
                                    xp8Var.L = false;
                                    ig9 L2 = xp8Var.c.L(xp8Var.t0);
                                    if (L2 != null) {
                                        ((ktb) L2.a).setChecked(false);
                                    } else {
                                        xp8Var.b.g(xp8Var.t0);
                                    }
                                }
                                if (xp8Var.M) {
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
                    if (xp8Var.N && !xp8Var.M) {
                        xp8Var.c.getChildCount();
                        xp8Var.h.a();
                    }
                    for (int i20 = xp8Var.o0; i20 < xp8Var.o0 + xp8Var.E; i20++) {
                        ig9 L3 = xp8Var.c.L(i20);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof aq8) {
                                aq8 aq8Var = (aq8) view2;
                                aq8Var.n(xp8Var.M, true);
                                aq8Var.r.a(zArr[i20 - xp8Var.o0], z6);
                                if (aq8Var.getTop() > bm.M(40.0f) && i == xp8Var.u0 && !xp8Var.N) {
                                    xp8Var.h.c(aq8Var.getCheckBox());
                                    xp8Var.N = true;
                                }
                            }
                        }
                    }
                    ktbVar.setChecked(z);
                    xp8Var.k0();
                    return;
                }
                return;
            case 22:
                ((PremiumPreviewFragment) obj).t0(i, view);
                return;
            case 23:
                tt8 tt8Var = (tt8) obj;
                PremiumPreviewFragment premiumPreviewFragment = tt8Var.n;
                ArrayList arrayList8 = premiumPreviewFragment.d;
                qt8 qt8Var = tt8Var.e;
                if (view.isEnabled() && (view instanceof hu8)) {
                    hu8 hu8Var = (hu8) view;
                    premiumPreviewFragment.e = arrayList8.indexOf(hu8Var.getTier());
                    premiumPreviewFragment.y0(true);
                    hu8Var.c(true, true);
                    for (int i21 = 0; i21 < qt8Var.getChildCount(); i21++) {
                        View childAt = qt8Var.getChildAt(i21);
                        if (childAt instanceof hu8) {
                            hu8 hu8Var2 = (hu8) childAt;
                            if (hu8Var2.getTier() != hu8Var.getTier()) {
                                hu8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i22 = 0; i22 < qt8Var.getHiddenChildCount(); i22++) {
                        View X = qt8Var.X(i22);
                        if (X instanceof hu8) {
                            hu8 hu8Var3 = (hu8) X;
                            if (hu8Var3.getTier() != hu8Var.getTier()) {
                                hu8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < qt8Var.getCachedChildCount(); i23++) {
                        View Q = qt8Var.Q(i23);
                        if (Q instanceof hu8) {
                            hu8 hu8Var4 = (hu8) Q;
                            if (hu8Var4.getTier() != hu8Var.getTier()) {
                                hu8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < qt8Var.getAttachedScrapChildCount(); i24++) {
                        View P = qt8Var.P(i24);
                        if (P instanceof hu8) {
                            hu8 hu8Var5 = (hu8) P;
                            if (hu8Var5.getTier() != hu8Var.getTier()) {
                                hu8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (premiumPreviewFragment.getUserConfig().p() && ((vt8Var = premiumPreviewFragment.f) == null || vt8Var.a.months >= ((vt8) arrayList8.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.q0)) {
                        z3 = false;
                    }
                    bm.U3(frameLayout, z3);
                    return;
                }
                return;
            case 24:
                ss8 ss8Var = (ss8) obj;
                if (view != null) {
                    ss8Var.G1(view, true);
                    ss8Var.m3 = false;
                    ss8Var.A0(0, view.getTop() - ((ss8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), bm.H);
                    return;
                }
                return;
            case 25:
                ((PrivacyControlActivity) obj).H0(i, view);
                return;
            case 26:
                xv8 xv8Var = (xv8) obj;
                ?? r1 = xv8Var.E;
                if (i == xv8Var.x) {
                    de deVar2 = dk.L(xv8Var.getParentActivity(), kh6.M0(2131747579, null), kh6.M0(2131747580, null), kh6.M0(2131751556, null), new lm6((Object) xv8Var, (byte) 17), null).a;
                    deVar2.show();
                    deVar2.i();
                    return;
                }
                if (i != xv8Var.f) {
                    if (i < xv8Var.r || i >= xv8Var.s) {
                        return;
                    }
                    if (r1 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", xv8Var.getMessagesController().z0.keyAt(i - xv8Var.r));
                    xv8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (r1 != 1) {
                    Bundle k = lu2.k("isNeverShare", true);
                    if (r1 == 2) {
                        k.putInt("chatAddType", 2);
                    }
                    ei5 ei5Var = new ei5(k);
                    ei5Var.x = new uv8(xv8Var);
                    xv8Var.presentFragment(ei5Var);
                    return;
                }
                li3 li3Var = new li3(null);
                li3Var.d = new Paint();
                li3Var.f = new ki3[2];
                li3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                bm3 bm3Var3 = new bm3(bundle3);
                li3Var.a = bm3Var3;
                bm3Var3.E2 = new hi3(li3Var);
                bm3Var3.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                li3Var.b = contactsActivity;
                contactsActivity.V = new hi3(li3Var);
                contactsActivity.onFragmentCreate();
                xv8Var.presentFragment(li3Var);
                return;
            case 27:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).J2(i);
                return;
            case 28:
                ((ProxyListActivity) obj).g0(i, view);
                return;
            default:
                x79 x79Var = (x79) obj;
                if (!(view instanceof g79) || (document = ((g79) view).e) == null) {
                    return;
                }
                long j2 = document.id;
                if (j2 != 0) {
                    a89 a89Var = x79Var.a;
                    if (a89Var.d != null) {
                        if (!a89Var.getUserConfig().p() && ((y79Var = a89Var.h) == null || !y79Var.I.contains(Long.valueOf(j2)))) {
                            o89 o89Var = a89Var.d;
                            o89Var.getClass();
                            o89Var.d1(0, kh6.M0(2131746141, null), kh6.M0(2131746139, null));
                            o89Var.i0();
                            return;
                        }
                        o89 o89Var2 = a89Var.d;
                        o89Var2.getClass();
                        String str6 = "c:" + j2;
                        HashMap hashMap = o89Var2.K;
                        if (!hashMap.containsKey(str6)) {
                            qm l2 = qm.l(o89Var2.b, 2, document);
                            l2.b(o89Var2);
                            hashMap.put(str6, l2);
                        }
                        if (!str6.startsWith("c:")) {
                            str6 = str6.replace("️", "");
                        }
                        ArrayList arrayList9 = o89Var2.J;
                        int indexOf2 = arrayList9.indexOf(str6);
                        if (indexOf2 >= 0) {
                            arrayList9.remove(indexOf2);
                        } else {
                            if (arrayList9.size() >= 6) {
                                arrayList9.remove(0);
                            }
                            arrayList9.add(str6);
                        }
                        o89Var2.c();
                        o89Var2.i0();
                        y79 y79Var2 = a89Var.h;
                        if (y79Var2 != null) {
                            ArrayList a = y79Var2.a();
                            a.remove(Long.valueOf(j2));
                            a.add(0, Long.valueOf(j2));
                            while (a.size() > 21) {
                                bh4.v(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i25 = 0; i25 < a.size(); i25++) {
                                if (i25 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i25));
                            }
                            xi7.s1(y79Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            y79Var2.K = true;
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
