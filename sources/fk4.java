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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk4 implements hd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hd9
    public final void c(int i, View view) {
        qg7 qg7Var;
        int i2;
        int i3;
        String str;
        int i4;
        List list;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        js8 js8Var;
        TLRPC.Document document;
        j69 j69Var;
        da9 da9Var;
        byte b = this.a;
        byte b2 = 9;
        r14 = false;
        r14 = false;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                gk4 gk4Var = (gk4) obj;
                dv2 dv2Var = gk4Var.p1;
                ArrayList arrayList = ((gk4) gk4Var.j1.e).q1;
                qg7 qg7Var2 = i < arrayList.size() ? (qg7) arrayList.get(i) : null;
                boolean z4 = view instanceof fy0 ? ((fy0) view).e : false;
                rl3 rl3Var = (rl3) ((fp2) dv2Var.b).b;
                ArrayList arrayList2 = rl3Var.K2;
                ArrayList y0 = gk4.y0(rl3Var, qg7Var2, arrayList2, true, false);
                if (!z4) {
                    int size = y0.size() + (qg7Var2 != null ? qg7Var2.h.size() : 0);
                    if ((size > rl3Var.getMessagesController().n4.m1.f() && !rl3Var.getUserConfig().p()) || size > rl3Var.getMessagesController().n4.n1.f()) {
                        Context context = rl3Var.fragmentView.getContext();
                        i2 = ((e) rl3Var).currentAccount;
                        rl3Var.showDialog(new u86(4, i2, null, context, rl3Var));
                        gk4Var.dismiss();
                        return;
                    }
                }
                if (qg7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = qg7Var2.j;
                    if (z4) {
                        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                            qg7Var2.i.add((Long) arrayList2.get(i7));
                            qg7Var2.h.remove(arrayList2.get(i7));
                        }
                        qg7 qg7Var3 = qg7Var2;
                        ri4.z0(qg7Var3, qg7Var2.g, qg7Var2.b, qg7Var2.c, qg7Var2.n, qg7Var2.m, qg7Var2.h, qg7Var2.i, longSparseIntArray, false, false, true, true, false, rl3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView w3 = rl3Var.w3();
                        if (w3 != null) {
                            w3.k(longValue, 21, Integer.valueOf(arrayList2.size()), qg7Var3, null, null);
                        }
                        rl3Var = rl3Var;
                    } else {
                        qg7 qg7Var4 = qg7Var2;
                        if (y0.isEmpty()) {
                            qg7Var = qg7Var4;
                        } else {
                            for (int i8 = 0; i8 < y0.size(); i8++) {
                                qg7Var4.i.remove(y0.get(i8));
                            }
                            qg7Var4.h.addAll(y0);
                            qg7Var = qg7Var4;
                            ri4.z0(qg7Var, qg7Var4.g, qg7Var4.b, qg7Var4.c, qg7Var4.n, qg7Var4.m, qg7Var4.h, qg7Var4.i, longSparseIntArray, false, false, true, true, false, rl3Var, null);
                        }
                        rl3Var = rl3Var;
                        long longValue2 = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        qg7 qg7Var5 = qg7Var;
                        UndoView w32 = rl3Var.w3();
                        if (w32 != null) {
                            w32.k(longValue2, 20, Integer.valueOf(y0.size()), qg7Var5, null, null);
                        }
                    }
                } else {
                    rl3Var.presentFragment(new ri4(null, y0));
                }
                rl3Var.A3(true);
                gk4Var.dismiss();
                return;
            case 1:
                no4 no4Var = (no4) obj;
                Runnable runnable = ((fo4) no4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    no4Var.c(false);
                    return;
                }
                return;
            case 2:
                rq4 rq4Var = (rq4) obj;
                ArrayList arrayList3 = rq4Var.X1;
                ArrayList arrayList4 = rq4Var.Z1;
                if (!(view instanceof dh5) || (i3 = (i - 1) - rq4Var.i2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = uh3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((dh5) view).c(true, true);
                } else {
                    if (rq4Var.Y1.contains(Long.valueOf(n))) {
                        int i9 = -rq4Var.t2;
                        rq4Var.t2 = i9;
                        pl.C3(i9, view, null);
                        wx0.E.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = rq4Var.n1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(-n));
                            String M02 = ne2.V(M0) ? ag6.M0(2131750628, null) : ag6.M0(2131750629, null);
                            arrayList5.add(M0);
                            str = M02;
                        }
                        if (rq4Var.u2 != n || System.currentTimeMillis() - rq4Var.v2 > 1500) {
                            rq4Var.u2 = n;
                            rq4Var.v2 = System.currentTimeMillis();
                            u31 g = new c41(rq4Var.b2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((dh5) view).c(false, true);
                }
                rq4Var.X0(true);
                rq4Var.Y0();
                rq4Var.T0(false);
                return;
            case 3:
                fh5 fh5Var = (fh5) obj;
                if (fh5Var.getParentActivity() != null) {
                    if (i == fh5Var.n || i == 0) {
                        if (fh5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fh5Var.f.link));
                                c41.j(fh5Var).j();
                                return;
                            } catch (Exception e) {
                                ef4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != fh5Var.s) {
                        if (i == fh5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh5Var.getParentActivity());
                            alertDialog$Builder.a.U = ag6.M0(2131745697, null);
                            alertDialog$Builder.a.S = ag6.M0(2131745694, null);
                            alertDialog$Builder.j(ag6.M0(2131745695, null), new x35(fh5Var, b2));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            fh5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (fh5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", fh5Var.f.link);
                            fh5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, ag6.M0(2131748856, null)), 500);
                            return;
                        } catch (Exception e2) {
                            ef4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                ((qh5) obj).f0(i, view);
                return;
            case 5:
                vh5 vh5Var = (vh5) obj;
                if (i == vh5Var.Y1) {
                    vh5Var.W1.a.V0(true);
                    vh5Var.dismiss();
                    return;
                } else {
                    if (view instanceof wn6) {
                        wn6 wn6Var = (wn6) view;
                        if (vh5Var.V1.contains(Long.valueOf(wn6Var.getUserId()))) {
                            return;
                        }
                        vh5Var.W1.a.Z0(wn6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 6:
                ((mw5) obj).e0(i, view);
                return;
            case 7:
                ri8 ri8Var = (ri8) obj;
                b28 b28Var = (b28) b28.a().get(i);
                ri8Var.o1.setTypeface(b28Var.a);
                id8 e3 = id8.e(ri8Var.J1);
                String str2 = b28Var.a;
                e3.j = str2;
                e3.a.edit().putString("typeface", str2).apply();
                j64 j64Var = ri8Var.M0;
                if (j64Var instanceof dtb) {
                    ((dtb) j64Var).setTypeface(b28Var);
                }
                ri8Var.D0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).i0(i, view);
                return;
            case 9:
                u86 u86Var = (u86) obj;
                HashSet hashSet = u86Var.p2;
                if (view instanceof kb) {
                    kb kbVar = (kb) view;
                    TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    kbVar.r.a(hashSet.contains(currentChannel), true);
                    u86Var.q1();
                    return;
                }
                if (view instanceof dh5) {
                    if (u86Var.P1 || !((i4 = u86Var.Y1) == 11 || i4 == 34)) {
                        dh5 dh5Var = (dh5) view;
                        Object object = dh5Var.getObject();
                        if (!dh5Var.P) {
                            if (hashSet.contains(object)) {
                                hashSet.remove(object);
                            } else {
                                hashSet.add(object);
                            }
                            dh5Var.c(hashSet.contains(object), true);
                            u86Var.q1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i10 = -u86Var.L2;
                            u86Var.L2 = i10;
                            pl.C3(i10, dh5Var, null);
                            wx0.E.a();
                            String l = j >= 0 ? bjc.l(kh7.s1(u86Var.a).X1(Long.valueOf(j))) : "";
                            boolean N3 = kh7.s1(u86Var.a).N3();
                            ViewGroup viewGroup = u86Var.b;
                            (N3 ? new c41((FrameLayout) viewGroup, u86Var.H0).Q(R.raw.star_premium_2, 36, pl.U2(ag6.a0(null, null, 2131743356, l))) : new c41((FrameLayout) viewGroup, u86Var.H0).K(R.raw.star_premium_2, pl.U2(ag6.a0(null, null, 2131743356, l)), ag6.M0(2131743355, null), new d86(u86Var, r14))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
            case 11:
                ((c57) obj).h(view);
                return;
            case 12:
                ((eb7) obj).onBackPressed();
                return;
            case 13:
                nb7 nb7Var = (nb7) obj;
                int i11 = nb7Var.J;
                if (i < i11 || i >= nb7Var.K) {
                    return;
                }
                e97 e97Var = (e97) nb7Var.y.get(i - i11);
                if (e97Var.x4()) {
                    if (nb7Var.d0(e97Var)) {
                        return;
                    }
                    nb7Var.getOrCreateStoryViewer().J(nb7Var.getParentActivity(), e97Var.l, udb.a(nb7Var.f));
                    return;
                }
                long B0 = e97.B0(e97Var.k);
                Bundle bundle = new Bundle();
                if (uh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", e97Var.f1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (nb7Var.getMessagesController().C(bundle, nb7Var, null, null)) {
                    nb7Var.presentFragment(new bw1(bundle));
                    return;
                }
                return;
            case 14:
                l18 l18Var = (l18) obj;
                l18Var.j3.accept(Integer.valueOf(l18Var.i3.b(i)));
                id8 id8Var = l18Var.i3;
                id8Var.c.put(Integer.valueOf(id8Var.f), Integer.valueOf(id8Var.b(i)));
                id8Var.e = true;
                return;
            case 15:
                fib fibVar = (fib) obj;
                b28 b28Var2 = (b28) b28.a().get(i);
                fibVar.f1.setTypeface(b28Var2.a);
                id8 e4 = id8.e(fibVar.z1);
                String str3 = b28Var2.a;
                e4.j = str3;
                e4.a.edit().putString("typeface", str3).apply();
                j64 j64Var2 = fibVar.D0;
                if (j64Var2 instanceof dtb) {
                    ((dtb) j64Var2).setTypeface(b28Var2);
                }
                fibVar.Q0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).s0(i, view);
                return;
            case 17:
                oa8 oa8Var = (oa8) obj;
                oa8Var.a(i, true);
                aa8 aa8Var = oa8Var.h;
                if (aa8Var != null) {
                    aa8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                sf8 sf8Var = (sf8) obj;
                ArrayList arrayList6 = sf8Var.n;
                ArrayList arrayList7 = sf8Var.f;
                ms6 ms6Var = sf8Var.K;
                if (ms6Var == null) {
                    boolean isEmpty = arrayList7.isEmpty();
                    list = arrayList7;
                    if (isEmpty) {
                        if (i < arrayList6.size()) {
                            String str4 = (String) arrayList6.get(i);
                            rf8 rf8Var = sf8Var.u0;
                            if (rf8Var != null) {
                                rf8Var.t(str4);
                                return;
                            }
                            sf8Var.Q.getSearchField().setText(str4);
                            sf8Var.Q.getSearchField().setSelection(str4.length());
                            sf8Var.g0(sf8Var.Q.getSearchField());
                            return;
                        }
                        if (i == arrayList6.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sf8Var.getParentActivity());
                            alertDialog$Builder2.a.S = ag6.M0(2131752013, null);
                            alertDialog$Builder2.a.U = ag6.M0(2131752018, null);
                            alertDialog$Builder2.j(ag6.M0(2131752056, null), new lf8(sf8Var, r14));
                            alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                            qd qdVar = alertDialog$Builder2.a;
                            sf8Var.showDialog(qdVar);
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    kw4 kw4Var = ms6Var.f;
                    list = kw4Var != null ? new dx4(Collections.EMPTY_LIST, kw4Var.e, ms6Var.g) : new ArrayList(ms6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                s7 s7Var = sf8Var.Q;
                if (s7Var != null) {
                    pl.v1(s7Var.getSearchField());
                }
                if (sf8Var.Z) {
                    sf8Var.f0(view, list.get(i));
                    return;
                }
                byte b3 = sf8Var.U;
                if (b3 != 1) {
                    i5 = 3;
                    if (b3 != 3) {
                        if (b3 != 2) {
                            i5 = 10;
                            if (b3 != 10) {
                                i5 = sf8Var.V == null ? (byte) 4 : (byte) 0;
                            }
                        }
                        PhotoViewer.r0().T1(null, sf8Var, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        int i12 = sf8Var.I;
                        boolean z5 = sf8Var.J;
                        r0.h = i12;
                        r0.n = z5;
                        PhotoViewer.r0().o1(list, i, i5, sf8Var.m0, sf8Var.y0, sf8Var.V);
                        return;
                    }
                }
                i5 = 1;
                PhotoViewer.r0().T1(null, sf8Var, null);
                PhotoViewer r02 = PhotoViewer.r0();
                int i122 = sf8Var.I;
                boolean z52 = sf8Var.J;
                r02.h = i122;
                r02.n = z52;
                PhotoViewer.r0().o1(list, i, i5, sf8Var.m0, sf8Var.y0, sf8Var.V);
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i6 = photoViewer.O4) >= 0 && i6 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof ps6) {
                        ((ps6) obj2).s = photoViewer.l0();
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
                jo8 jo8Var = (jo8) obj;
                boolean[] zArr = jo8Var.x;
                if (i == jo8Var.p0) {
                    jo8Var.h0();
                    return;
                }
                if (view instanceof hsb) {
                    hsb hsbVar = (hsb) view;
                    boolean z6 = jo8Var.M;
                    jmb jmbVar = jo8Var.R;
                    if (jmbVar != null) {
                        jmbVar.f();
                    }
                    if (jo8Var.J) {
                        int i13 = -jo8Var.P;
                        jo8Var.P = i13;
                        pl.C3(i13, hsbVar, null);
                        wx0.E.a();
                        return;
                    }
                    if (i == jo8Var.s0) {
                        z = !jo8Var.H;
                        jo8Var.H = z;
                    } else {
                        int i14 = jo8Var.v0;
                        if (i == i14) {
                            z = !jo8Var.I;
                            jo8Var.I = z;
                        } else {
                            if (i == jo8Var.w0) {
                                z2 = !jo8Var.K;
                                jo8Var.K = z2;
                                jo8Var.v0();
                                int i15 = jo8Var.v0;
                                if (i15 >= 0 && i14 < 0) {
                                    jo8Var.b.i(i15);
                                } else if (i14 >= 0 && i15 < 0) {
                                    jo8Var.b.s(i14);
                                }
                            } else if (i == jo8Var.t0) {
                                boolean z7 = jo8Var.L;
                                z2 = !z7;
                                jo8Var.L = z2;
                                if (!z7 && jo8Var.M) {
                                    int i16 = jo8Var.k0;
                                    jo8Var.M = false;
                                    jo8Var.v0();
                                    ue9 L = jo8Var.c.L(jo8Var.u0);
                                    if (L != null) {
                                        ((hsb) L.a).setChecked(false);
                                    } else {
                                        jo8Var.b.g(jo8Var.u0);
                                    }
                                    jo8Var.b.q(i16, 2);
                                }
                            } else {
                                if (jo8Var.O != 0) {
                                    return;
                                }
                                z = !jo8Var.M;
                                jo8Var.M = z;
                                int i17 = jo8Var.k0;
                                jo8Var.v0();
                                boolean z8 = jo8Var.M;
                                ho8 ho8Var = jo8Var.b;
                                if (z8) {
                                    ho8Var.p(jo8Var.k0, 2);
                                } else {
                                    ho8Var.q(i17, 2);
                                }
                                if (jo8Var.M && jo8Var.L) {
                                    jo8Var.L = false;
                                    ue9 L2 = jo8Var.c.L(jo8Var.t0);
                                    if (L2 != null) {
                                        ((hsb) L2.a).setChecked(false);
                                    } else {
                                        jo8Var.b.g(jo8Var.t0);
                                    }
                                }
                                if (jo8Var.M) {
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
                    if (jo8Var.N && !jo8Var.M) {
                        jo8Var.c.getChildCount();
                        jo8Var.h.a();
                    }
                    for (int i19 = jo8Var.o0; i19 < jo8Var.o0 + jo8Var.E; i19++) {
                        ue9 L3 = jo8Var.c.L(i19);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof mo8) {
                                mo8 mo8Var = (mo8) view2;
                                mo8Var.n(jo8Var.M, true);
                                mo8Var.r.a(zArr[i19 - jo8Var.o0], z6);
                                if (mo8Var.getTop() > pl.M(40.0f) && i == jo8Var.u0 && !jo8Var.N) {
                                    jo8Var.h.c(mo8Var.getCheckBox());
                                    jo8Var.N = true;
                                }
                            }
                        }
                    }
                    hsbVar.setChecked(z);
                    jo8Var.k0();
                    return;
                }
                return;
            case 21:
                ((PremiumPreviewFragment) obj).t0(i, view);
                return;
            case 22:
                hs8 hs8Var = (hs8) obj;
                PremiumPreviewFragment premiumPreviewFragment = hs8Var.n;
                ArrayList arrayList8 = premiumPreviewFragment.d;
                es8 es8Var = hs8Var.e;
                if (view.isEnabled() && (view instanceof us8)) {
                    us8 us8Var = (us8) view;
                    premiumPreviewFragment.e = arrayList8.indexOf(us8Var.getTier());
                    premiumPreviewFragment.y0(true);
                    us8Var.c(true, true);
                    for (int i20 = 0; i20 < es8Var.getChildCount(); i20++) {
                        View childAt = es8Var.getChildAt(i20);
                        if (childAt instanceof us8) {
                            us8 us8Var2 = (us8) childAt;
                            if (us8Var2.getTier() != us8Var.getTier()) {
                                us8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i21 = 0; i21 < es8Var.getHiddenChildCount(); i21++) {
                        View X = es8Var.X(i21);
                        if (X instanceof us8) {
                            us8 us8Var3 = (us8) X;
                            if (us8Var3.getTier() != us8Var.getTier()) {
                                us8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i22 = 0; i22 < es8Var.getCachedChildCount(); i22++) {
                        View Q = es8Var.Q(i22);
                        if (Q instanceof us8) {
                            us8 us8Var4 = (us8) Q;
                            if (us8Var4.getTier() != us8Var.getTier()) {
                                us8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < es8Var.getAttachedScrapChildCount(); i23++) {
                        View P = es8Var.P(i23);
                        if (P instanceof us8) {
                            us8 us8Var5 = (us8) P;
                            if (us8Var5.getTier() != us8Var.getTier()) {
                                us8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((js8Var = premiumPreviewFragment.f) != null && js8Var.a.months < ((js8) arrayList8.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z3 = true;
                    }
                    pl.T3(frameLayout, z3);
                    return;
                }
                return;
            case 23:
                gr8 gr8Var = (gr8) obj;
                if (view != null) {
                    gr8Var.F1(view, true);
                    gr8Var.l3 = false;
                    gr8Var.A0(0, view.getTop() - ((gr8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), pl.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).H0(i, view);
                return;
            case 25:
                mu8 mu8Var = (mu8) obj;
                boolean z10 = mu8Var.E;
                if (i == mu8Var.x) {
                    qd qdVar2 = rj.L(mu8Var.getParentActivity(), ag6.M0(2131747587, null), ag6.M0(2131747588, null), ag6.M0(2131751555, null), new cl6((Object) mu8Var, (byte) 16), null).a;
                    qdVar2.show();
                    qdVar2.h();
                    return;
                }
                if (i != mu8Var.f) {
                    if (i < mu8Var.r || i >= mu8Var.s) {
                        return;
                    }
                    if (z10 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", mu8Var.getMessagesController().z0.keyAt(i - mu8Var.r));
                    mu8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z10 != 1) {
                    Bundle l2 = zt2.l("isNeverShare", true);
                    if (z10 == 2) {
                        l2.putInt("chatAddType", 2);
                    }
                    ug5 ug5Var = new ug5(l2);
                    ug5Var.x = new ju8(mu8Var);
                    mu8Var.presentFragment(ug5Var);
                    return;
                }
                zh3 zh3Var = new zh3(null);
                zh3Var.d = new Paint();
                zh3Var.f = new yh3[2];
                zh3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                rl3 rl3Var2 = new rl3(bundle3);
                zh3Var.a = rl3Var2;
                rl3Var2.E2 = new vh3(zh3Var);
                rl3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                zh3Var.b = contactsActivity;
                contactsActivity.V = new vh3(zh3Var);
                contactsActivity.onFragmentCreate();
                mu8Var.presentFragment(zh3Var);
                return;
            case 26:
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) obj).z2(i);
                return;
            case 27:
                ((ProxyListActivity) obj).g0(i, view);
                return;
            case 28:
                i69 i69Var = (i69) obj;
                if (!(view instanceof q59) || (document = ((q59) view).e) == null) {
                    return;
                }
                long j2 = document.id;
                if (j2 != 0) {
                    l69 l69Var = i69Var.a;
                    if (l69Var.d != null) {
                        if (!l69Var.getUserConfig().p() && ((j69Var = l69Var.h) == null || !j69Var.I.contains(Long.valueOf(j2)))) {
                            z69 z69Var = l69Var.d;
                            z69Var.getClass();
                            z69Var.d1(0, ag6.M0(2131746149, null), ag6.M0(2131746147, null));
                            z69Var.i0();
                            return;
                        }
                        z69 z69Var2 = l69Var.d;
                        z69Var2.getClass();
                        String str5 = "c:" + j2;
                        HashMap hashMap = z69Var2.K;
                        if (!hashMap.containsKey(str5)) {
                            em l3 = em.l(z69Var2.b, 2, document);
                            l3.b(z69Var2);
                            hashMap.put(str5, l3);
                        }
                        if (!str5.startsWith("c:")) {
                            str5 = str5.replace("️", "");
                        }
                        ArrayList arrayList9 = z69Var2.J;
                        int indexOf2 = arrayList9.indexOf(str5);
                        if (indexOf2 >= 0) {
                            arrayList9.remove(indexOf2);
                        } else {
                            if (arrayList9.size() >= 6) {
                                arrayList9.remove(0);
                            }
                            arrayList9.add(str5);
                        }
                        z69Var2.c();
                        z69Var2.i0();
                        j69 j69Var2 = l69Var.h;
                        if (j69Var2 != null) {
                            ArrayList a = j69Var2.a();
                            a.remove(Long.valueOf(j2));
                            a.add(0, Long.valueOf(j2));
                            while (a.size() > 21) {
                                tg4.w(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i24 = 0; i24 < a.size(); i24++) {
                                if (i24 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i24));
                            }
                            kh7.s1(j69Var2.a).a4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            j69Var2.K = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ga9 ga9Var = (ga9) obj;
                ArrayList arrayList10 = ga9Var.n;
                int d = ga9Var.f.d(i);
                if (d == 0) {
                    fa9 fa9Var = ga9Var.F;
                    if (fa9Var != null) {
                        fa9Var.i(e97.C1(((TLRPC.MessagePeerReaction) arrayList10.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList10.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (da9Var = ga9Var.H) == null) {
                    return;
                }
                da9Var.b(ga9Var.J);
                return;
        }
    }
}
