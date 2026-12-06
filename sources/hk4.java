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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk4 implements qd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qd9
    public final void d(int i, View view) {
        wg7 wg7Var;
        int i2;
        int i3;
        String str;
        int i4;
        List list;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        qs8 qs8Var;
        TLRPC.Document document;
        s69 s69Var;
        ma9 ma9Var;
        byte b = this.a;
        byte b2 = 9;
        r14 = false;
        r14 = false;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ik4 ik4Var = (ik4) obj;
                yv2 yv2Var = ik4Var.p1;
                ArrayList arrayList = ((ik4) ik4Var.j1.e).q1;
                wg7 wg7Var2 = i < arrayList.size() ? (wg7) arrayList.get(i) : null;
                boolean z4 = view instanceof ky0 ? ((ky0) view).e : false;
                xl3 xl3Var = (xl3) ((jp2) yv2Var.b).b;
                ArrayList arrayList2 = xl3Var.K2;
                ArrayList y0 = ik4.y0(xl3Var, wg7Var2, arrayList2, true, false);
                if (!z4) {
                    int size = y0.size() + (wg7Var2 != null ? wg7Var2.h.size() : 0);
                    if ((size > xl3Var.getMessagesController().n4.m1.f() && !xl3Var.getUserConfig().p()) || size > xl3Var.getMessagesController().n4.n1.f()) {
                        Context context = xl3Var.fragmentView.getContext();
                        i2 = ((e) xl3Var).currentAccount;
                        xl3Var.showDialog(new z86(4, i2, null, context, xl3Var));
                        ik4Var.dismiss();
                        return;
                    }
                }
                if (wg7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = wg7Var2.j;
                    if (z4) {
                        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                            wg7Var2.i.add((Long) arrayList2.get(i7));
                            wg7Var2.h.remove(arrayList2.get(i7));
                        }
                        wg7 wg7Var3 = wg7Var2;
                        vi4.z0(wg7Var3, wg7Var2.g, wg7Var2.b, wg7Var2.c, wg7Var2.n, wg7Var2.m, wg7Var2.h, wg7Var2.i, longSparseIntArray, false, false, true, true, false, xl3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView v3 = xl3Var.v3();
                        if (v3 != null) {
                            v3.k(longValue, 21, Integer.valueOf(arrayList2.size()), wg7Var3, null, null);
                        }
                        xl3Var = xl3Var;
                    } else {
                        wg7 wg7Var4 = wg7Var2;
                        if (y0.isEmpty()) {
                            wg7Var = wg7Var4;
                        } else {
                            for (int i8 = 0; i8 < y0.size(); i8++) {
                                wg7Var4.i.remove(y0.get(i8));
                            }
                            wg7Var4.h.addAll(y0);
                            wg7Var = wg7Var4;
                            vi4.z0(wg7Var, wg7Var4.g, wg7Var4.b, wg7Var4.c, wg7Var4.n, wg7Var4.m, wg7Var4.h, wg7Var4.i, longSparseIntArray, false, false, true, true, false, xl3Var, null);
                        }
                        xl3Var = xl3Var;
                        long longValue2 = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        wg7 wg7Var5 = wg7Var;
                        UndoView v32 = xl3Var.v3();
                        if (v32 != null) {
                            v32.k(longValue2, 20, Integer.valueOf(y0.size()), wg7Var5, null, null);
                        }
                    }
                } else {
                    xl3Var.presentFragment(new vi4(null, y0));
                }
                xl3Var.z3(true);
                ik4Var.dismiss();
                return;
            case 1:
                oo4 oo4Var = (oo4) obj;
                Runnable runnable = ((go4) oo4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    oo4Var.c(false);
                    return;
                }
                return;
            case 2:
                tq4 tq4Var = (tq4) obj;
                ArrayList arrayList3 = tq4Var.X1;
                ArrayList arrayList4 = tq4Var.Z1;
                if (!(view instanceof jh5) || (i3 = (i - 1) - tq4Var.i2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = ai3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((jh5) view).c(true, true);
                } else {
                    if (tq4Var.Y1.contains(Long.valueOf(n))) {
                        int i9 = -tq4Var.t2;
                        tq4Var.t2 = i9;
                        ul.C3(i9, view, null);
                        by0.E.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = tq4Var.n1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(-n));
                            String M02 = se2.V(M0) ? fg6.M0(2131750629, null) : fg6.M0(2131750630, null);
                            arrayList5.add(M0);
                            str = M02;
                        }
                        if (tq4Var.u2 != n || System.currentTimeMillis() - tq4Var.v2 > 1500) {
                            tq4Var.u2 = n;
                            tq4Var.v2 = System.currentTimeMillis();
                            z31 g = new h41(tq4Var.b2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((jh5) view).c(false, true);
                }
                tq4Var.X0(true);
                tq4Var.Y0();
                tq4Var.T0(false);
                return;
            case 3:
                lh5 lh5Var = (lh5) obj;
                if (lh5Var.getParentActivity() != null) {
                    if (i == lh5Var.n || i == 0) {
                        if (lh5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lh5Var.f.link));
                                h41.j(lh5Var).j();
                                return;
                            } catch (Exception e) {
                                if4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != lh5Var.s) {
                        if (i == lh5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lh5Var.getParentActivity());
                            alertDialog$Builder.a.U = fg6.M0(2131745698, null);
                            alertDialog$Builder.a.S = fg6.M0(2131745695, null);
                            alertDialog$Builder.j(fg6.M0(2131745696, null), new d45(lh5Var, b2));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            lh5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (lh5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", lh5Var.f.link);
                            lh5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, fg6.M0(2131748857, null)), 500);
                            return;
                        } catch (Exception e2) {
                            if4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                ((wh5) obj).f0(i, view);
                return;
            case 5:
                bi5 bi5Var = (bi5) obj;
                if (i == bi5Var.Y1) {
                    bi5Var.W1.a.V0(true);
                    bi5Var.dismiss();
                    return;
                } else {
                    if (view instanceof co6) {
                        co6 co6Var = (co6) view;
                        if (bi5Var.V1.contains(Long.valueOf(co6Var.getUserId()))) {
                            return;
                        }
                        bi5Var.W1.a.Z0(co6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 6:
                ((rw5) obj).e0(i, view);
                return;
            case 7:
                zi8 zi8Var = (zi8) obj;
                i28 i28Var = (i28) i28.a().get(i);
                zi8Var.U0.setTypeface(i28Var.a);
                pd8 e3 = pd8.e(zi8Var.p1);
                String str2 = i28Var.a;
                e3.j = str2;
                e3.a.edit().putString("typeface", str2).apply();
                n64 n64Var = zi8Var.s0;
                if (n64Var instanceof ktb) {
                    ((ktb) n64Var).setTypeface(i28Var);
                }
                zi8Var.v0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).i0(i, view);
                return;
            case 9:
                z86 z86Var = (z86) obj;
                HashSet hashSet = z86Var.p2;
                if (view instanceof mb) {
                    mb mbVar = (mb) view;
                    TLRPC.Chat currentChannel = mbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    mbVar.r.a(hashSet.contains(currentChannel), true);
                    z86Var.q1();
                    return;
                }
                if (view instanceof jh5) {
                    if (z86Var.P1 || !((i4 = z86Var.Y1) == 11 || i4 == 34)) {
                        jh5 jh5Var = (jh5) view;
                        Object object = jh5Var.getObject();
                        if (!jh5Var.P) {
                            if (hashSet.contains(object)) {
                                hashSet.remove(object);
                            } else {
                                hashSet.add(object);
                            }
                            jh5Var.c(hashSet.contains(object), true);
                            z86Var.q1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i10 = -z86Var.L2;
                            z86Var.L2 = i10;
                            ul.C3(i10, jh5Var, null);
                            by0.E.a();
                            String l = j >= 0 ? ijc.l(qh7.s1(z86Var.a).X1(Long.valueOf(j))) : "";
                            boolean N3 = qh7.s1(z86Var.a).N3();
                            ViewGroup viewGroup = z86Var.b;
                            (N3 ? new h41((FrameLayout) viewGroup, z86Var.H0).Q(R.raw.star_premium_2, 36, ul.U2(fg6.a0(null, null, 2131743357, l))) : new h41((FrameLayout) viewGroup, z86Var.H0).K(R.raw.star_premium_2, ul.U2(fg6.a0(null, null, 2131743357, l)), fg6.M0(2131743356, null), new i86(z86Var, r14))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
            case 11:
                ((i57) obj).h(view);
                return;
            case 12:
                ((kb7) obj).onBackPressed();
                return;
            case 13:
                tb7 tb7Var = (tb7) obj;
                int i11 = tb7Var.J;
                if (i < i11 || i >= tb7Var.K) {
                    return;
                }
                k97 k97Var = (k97) tb7Var.y.get(i - i11);
                if (k97Var.x4()) {
                    if (tb7Var.d0(k97Var)) {
                        return;
                    }
                    tb7Var.getOrCreateStoryViewer().J(tb7Var.getParentActivity(), k97Var.l, deb.a(tb7Var.f));
                    return;
                }
                long B0 = k97.B0(k97Var.k);
                Bundle bundle = new Bundle();
                if (ai3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", k97Var.f1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (tb7Var.getMessagesController().C(bundle, tb7Var, null, null)) {
                    tb7Var.presentFragment(new gw1(bundle));
                    return;
                }
                return;
            case 14:
                s18 s18Var = (s18) obj;
                s18Var.k3.accept(Integer.valueOf(s18Var.j3.b(i)));
                pd8 pd8Var = s18Var.j3;
                pd8Var.c.put(Integer.valueOf(pd8Var.f), Integer.valueOf(pd8Var.b(i)));
                pd8Var.e = true;
                return;
            case 15:
                oib oibVar = (oib) obj;
                i28 i28Var2 = (i28) i28.a().get(i);
                oibVar.L0.setTypeface(i28Var2.a);
                pd8 e4 = pd8.e(oibVar.f1);
                String str3 = i28Var2.a;
                e4.j = str3;
                e4.a.edit().putString("typeface", str3).apply();
                n64 n64Var2 = oibVar.j0;
                if (n64Var2 instanceof ktb) {
                    ((ktb) n64Var2).setTypeface(i28Var2);
                }
                oibVar.J0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).s0(i, view);
                return;
            case 17:
                va8 va8Var = (va8) obj;
                va8Var.a(i, true);
                ha8 ha8Var = va8Var.h;
                if (ha8Var != null) {
                    ha8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                zf8 zf8Var = (zf8) obj;
                ArrayList arrayList6 = zf8Var.n;
                ArrayList arrayList7 = zf8Var.f;
                ss6 ss6Var = zf8Var.K;
                if (ss6Var == null) {
                    boolean isEmpty = arrayList7.isEmpty();
                    list = arrayList7;
                    if (isEmpty) {
                        if (i < arrayList6.size()) {
                            String str4 = (String) arrayList6.get(i);
                            yf8 yf8Var = zf8Var.u0;
                            if (yf8Var != null) {
                                yf8Var.r(str4);
                                return;
                            }
                            zf8Var.Q.getSearchField().setText(str4);
                            zf8Var.Q.getSearchField().setSelection(str4.length());
                            zf8Var.g0(zf8Var.Q.getSearchField());
                            return;
                        }
                        if (i == arrayList6.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zf8Var.getParentActivity());
                            alertDialog$Builder2.a.S = fg6.M0(2131752014, null);
                            alertDialog$Builder2.a.U = fg6.M0(2131752019, null);
                            alertDialog$Builder2.j(fg6.M0(2131752057, null), new sf8(zf8Var, r14));
                            alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                            wd wdVar = alertDialog$Builder2.a;
                            zf8Var.showDialog(wdVar);
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    pw4 pw4Var = ss6Var.f;
                    list = pw4Var != null ? new ix4(Collections.EMPTY_LIST, pw4Var.e, ss6Var.g) : new ArrayList(ss6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                t7 t7Var = zf8Var.Q;
                if (t7Var != null) {
                    ul.v1(t7Var.getSearchField());
                }
                if (zf8Var.Z) {
                    zf8Var.f0(view, list.get(i));
                    return;
                }
                byte b3 = zf8Var.U;
                if (b3 != 1) {
                    i5 = 3;
                    if (b3 != 3) {
                        if (b3 != 2) {
                            i5 = 10;
                            if (b3 != 10) {
                                i5 = zf8Var.V == null ? (byte) 4 : (byte) 0;
                            }
                        }
                        PhotoViewer.r0().T1(null, zf8Var, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        int i12 = zf8Var.I;
                        boolean z5 = zf8Var.J;
                        r0.h = i12;
                        r0.n = z5;
                        PhotoViewer.r0().o1(list, i, i5, zf8Var.m0, zf8Var.y0, zf8Var.V);
                        return;
                    }
                }
                i5 = 1;
                PhotoViewer.r0().T1(null, zf8Var, null);
                PhotoViewer r02 = PhotoViewer.r0();
                int i122 = zf8Var.I;
                boolean z52 = zf8Var.J;
                r02.h = i122;
                r02.n = z52;
                PhotoViewer.r0().o1(list, i, i5, zf8Var.m0, zf8Var.y0, zf8Var.V);
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i6 = photoViewer.O4) >= 0 && i6 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof vs6) {
                        ((vs6) obj2).s = photoViewer.l0();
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
            case 20:
                qo8 qo8Var = (qo8) obj;
                boolean[] zArr = qo8Var.x;
                if (i == qo8Var.p0) {
                    qo8Var.h0();
                    return;
                }
                if (view instanceof osb) {
                    osb osbVar = (osb) view;
                    boolean z6 = qo8Var.M;
                    rmb rmbVar = qo8Var.R;
                    if (rmbVar != null) {
                        rmbVar.f();
                    }
                    if (qo8Var.J) {
                        int i13 = -qo8Var.P;
                        qo8Var.P = i13;
                        ul.C3(i13, osbVar, null);
                        by0.E.a();
                        return;
                    }
                    if (i == qo8Var.s0) {
                        z = !qo8Var.H;
                        qo8Var.H = z;
                    } else {
                        int i14 = qo8Var.v0;
                        if (i == i14) {
                            z = !qo8Var.I;
                            qo8Var.I = z;
                        } else {
                            if (i == qo8Var.w0) {
                                z2 = !qo8Var.K;
                                qo8Var.K = z2;
                                qo8Var.v0();
                                int i15 = qo8Var.v0;
                                if (i15 >= 0 && i14 < 0) {
                                    qo8Var.b.i(i15);
                                } else if (i14 >= 0 && i15 < 0) {
                                    qo8Var.b.r(i14);
                                }
                            } else if (i == qo8Var.t0) {
                                boolean z7 = qo8Var.L;
                                z2 = !z7;
                                qo8Var.L = z2;
                                if (!z7 && qo8Var.M) {
                                    int i16 = qo8Var.k0;
                                    qo8Var.M = false;
                                    qo8Var.v0();
                                    ef9 L = qo8Var.c.L(qo8Var.u0);
                                    if (L != null) {
                                        ((osb) L.a).setChecked(false);
                                    } else {
                                        qo8Var.b.g(qo8Var.u0);
                                    }
                                    qo8Var.b.q(i16, 2);
                                }
                            } else {
                                if (qo8Var.O != 0) {
                                    return;
                                }
                                z = !qo8Var.M;
                                qo8Var.M = z;
                                int i17 = qo8Var.k0;
                                qo8Var.v0();
                                boolean z8 = qo8Var.M;
                                oo8 oo8Var = qo8Var.b;
                                if (z8) {
                                    oo8Var.p(qo8Var.k0, 2);
                                } else {
                                    oo8Var.q(i17, 2);
                                }
                                if (qo8Var.M && qo8Var.L) {
                                    qo8Var.L = false;
                                    ef9 L2 = qo8Var.c.L(qo8Var.t0);
                                    if (L2 != null) {
                                        ((osb) L2.a).setChecked(false);
                                    } else {
                                        qo8Var.b.g(qo8Var.t0);
                                    }
                                }
                                if (qo8Var.M) {
                                    int i18 = 0;
                                    boolean z9 = false;
                                    while (i18 < zArr.length) {
                                        if (z9) {
                                            zArr[i18] = false;
                                        } else if (zArr[i18]) {
                                            z9 = true;
                                        }
                                        i18++;
                                        z9 = z9;
                                    }
                                }
                            }
                            z = z2;
                        }
                    }
                    if (qo8Var.N && !qo8Var.M) {
                        qo8Var.c.getChildCount();
                        qo8Var.h.a();
                    }
                    for (int i19 = qo8Var.o0; i19 < qo8Var.o0 + qo8Var.E; i19++) {
                        ef9 L3 = qo8Var.c.L(i19);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof to8) {
                                to8 to8Var = (to8) view2;
                                to8Var.n(qo8Var.M, true);
                                to8Var.r.a(zArr[i19 - qo8Var.o0], z6);
                                if (to8Var.getTop() > ul.M(40.0f) && i == qo8Var.u0 && !qo8Var.N) {
                                    qo8Var.h.c(to8Var.getCheckBox());
                                    qo8Var.N = true;
                                }
                            }
                        }
                    }
                    osbVar.setChecked(z);
                    qo8Var.k0();
                    return;
                }
                return;
            case 21:
                ((PremiumPreviewFragment) obj).t0(i, view);
                return;
            case 22:
                os8 os8Var = (os8) obj;
                PremiumPreviewFragment premiumPreviewFragment = os8Var.n;
                ArrayList arrayList8 = premiumPreviewFragment.d;
                ls8 ls8Var = os8Var.e;
                if (view.isEnabled() && (view instanceof bt8)) {
                    bt8 bt8Var = (bt8) view;
                    premiumPreviewFragment.e = arrayList8.indexOf(bt8Var.getTier());
                    premiumPreviewFragment.y0(true);
                    bt8Var.c(true, true);
                    for (int i20 = 0; i20 < ls8Var.getChildCount(); i20++) {
                        View childAt = ls8Var.getChildAt(i20);
                        if (childAt instanceof bt8) {
                            bt8 bt8Var2 = (bt8) childAt;
                            if (bt8Var2.getTier() != bt8Var.getTier()) {
                                bt8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i21 = 0; i21 < ls8Var.getHiddenChildCount(); i21++) {
                        View X = ls8Var.X(i21);
                        if (X instanceof bt8) {
                            bt8 bt8Var3 = (bt8) X;
                            if (bt8Var3.getTier() != bt8Var.getTier()) {
                                bt8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i22 = 0; i22 < ls8Var.getCachedChildCount(); i22++) {
                        View Q = ls8Var.Q(i22);
                        if (Q instanceof bt8) {
                            bt8 bt8Var4 = (bt8) Q;
                            if (bt8Var4.getTier() != bt8Var.getTier()) {
                                bt8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < ls8Var.getAttachedScrapChildCount(); i23++) {
                        View P = ls8Var.P(i23);
                        if (P instanceof bt8) {
                            bt8 bt8Var5 = (bt8) P;
                            if (bt8Var5.getTier() != bt8Var.getTier()) {
                                bt8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((qs8Var = premiumPreviewFragment.f) != null && qs8Var.a.months < ((qs8) arrayList8.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z3 = true;
                    }
                    ul.T3(frameLayout, z3);
                    return;
                }
                return;
            case 23:
                nr8 nr8Var = (nr8) obj;
                if (view != null) {
                    nr8Var.G1(view, true);
                    nr8Var.m3 = false;
                    nr8Var.A0(0, view.getTop() - ((nr8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), ul.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).H0(i, view);
                return;
            case 25:
                su8 su8Var = (su8) obj;
                boolean z10 = su8Var.E;
                if (i == su8Var.x) {
                    wd wdVar2 = xj.L(su8Var.getParentActivity(), fg6.M0(2131747588, null), fg6.M0(2131747589, null), fg6.M0(2131751556, null), new hl6((Object) su8Var, (byte) 16), null).a;
                    wdVar2.show();
                    wdVar2.k();
                    return;
                }
                if (i != su8Var.f) {
                    if (i < su8Var.r || i >= su8Var.s) {
                        return;
                    }
                    if (z10 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", su8Var.getMessagesController().z0.keyAt(i - su8Var.r));
                    su8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z10 != 1) {
                    Bundle k = gu2.k("isNeverShare", true);
                    if (z10 == 2) {
                        k.putInt("chatAddType", 2);
                    }
                    ah5 ah5Var = new ah5(k);
                    ah5Var.x = new pu8(su8Var);
                    su8Var.presentFragment(ah5Var);
                    return;
                }
                fi3 fi3Var = new fi3(null);
                fi3Var.d = new Paint();
                fi3Var.f = new ei3[2];
                fi3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                xl3 xl3Var2 = new xl3(bundle3);
                fi3Var.a = xl3Var2;
                xl3Var2.E2 = new bi3(fi3Var);
                xl3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                fi3Var.b = contactsActivity;
                contactsActivity.V = new bi3(fi3Var);
                contactsActivity.onFragmentCreate();
                su8Var.presentFragment(fi3Var);
                return;
            case 26:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj).J2(i);
                return;
            case 27:
                ((ProxyListActivity) obj).g0(i, view);
                return;
            case 28:
                r69 r69Var = (r69) obj;
                if (!(view instanceof z59) || (document = ((z59) view).e) == null) {
                    return;
                }
                long j2 = document.id;
                if (j2 != 0) {
                    u69 u69Var = r69Var.a;
                    if (u69Var.d != null) {
                        if (!u69Var.getUserConfig().p() && ((s69Var = u69Var.h) == null || !s69Var.I.contains(Long.valueOf(j2)))) {
                            i79 i79Var = u69Var.d;
                            i79Var.getClass();
                            i79Var.d1(0, fg6.M0(2131746150, null), fg6.M0(2131746148, null));
                            i79Var.i0();
                            return;
                        }
                        i79 i79Var2 = u69Var.d;
                        i79Var2.getClass();
                        String str5 = "c:" + j2;
                        HashMap hashMap = i79Var2.K;
                        if (!hashMap.containsKey(str5)) {
                            jm l2 = jm.l(i79Var2.b, 2, document);
                            l2.b(i79Var2);
                            hashMap.put(str5, l2);
                        }
                        if (!str5.startsWith("c:")) {
                            str5 = str5.replace("️", "");
                        }
                        ArrayList arrayList9 = i79Var2.J;
                        int indexOf2 = arrayList9.indexOf(str5);
                        if (indexOf2 >= 0) {
                            arrayList9.remove(indexOf2);
                        } else {
                            if (arrayList9.size() >= 6) {
                                arrayList9.remove(0);
                            }
                            arrayList9.add(str5);
                        }
                        i79Var2.c();
                        i79Var2.i0();
                        s69 s69Var2 = u69Var.h;
                        if (s69Var2 != null) {
                            ArrayList a = s69Var2.a();
                            a.remove(Long.valueOf(j2));
                            a.add(0, Long.valueOf(j2));
                            while (a.size() > 21) {
                                xg4.v(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i24 = 0; i24 < a.size(); i24++) {
                                if (i24 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i24));
                            }
                            qh7.s1(s69Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            s69Var2.K = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                pa9 pa9Var = (pa9) obj;
                ArrayList arrayList10 = pa9Var.n;
                int d = pa9Var.f.d(i);
                if (d == 0) {
                    oa9 oa9Var = pa9Var.F;
                    if (oa9Var != null) {
                        oa9Var.h(k97.C1(((TLRPC.MessagePeerReaction) arrayList10.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList10.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (ma9Var = pa9Var.H) == null) {
                    return;
                }
                ma9Var.b(pa9Var.J);
                return;
        }
    }
}
