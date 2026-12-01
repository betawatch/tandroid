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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj4 implements hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hb9
    public final void c(int i, View view) {
        lf7 lf7Var;
        int i2;
        int i3;
        String str;
        int i4;
        List list;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        kq8 kq8Var;
        TLRPC.Document document;
        h49 h49Var;
        c89 c89Var;
        byte b = this.a;
        byte b2 = 9;
        r14 = false;
        r14 = false;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                cj4 cj4Var = (cj4) obj;
                ku2 ku2Var = cj4Var.p1;
                ArrayList arrayList = ((cj4) cj4Var.j1.e).q1;
                lf7 lf7Var2 = i < arrayList.size() ? (lf7) arrayList.get(i) : null;
                boolean z4 = view instanceof sx0 ? ((sx0) view).e : false;
                yk3 yk3Var = (yk3) ((ro2) ku2Var.b).b;
                ArrayList arrayList2 = yk3Var.K2;
                ArrayList y0 = cj4.y0(yk3Var, lf7Var2, arrayList2, true, false);
                if (!z4) {
                    int size = y0.size() + (lf7Var2 != null ? lf7Var2.h.size() : 0);
                    if ((size > yk3Var.getMessagesController().l4.k1.f() && !yk3Var.getUserConfig().p()) || size > yk3Var.getMessagesController().l4.l1.f()) {
                        Context context = yk3Var.fragmentView.getContext();
                        i2 = ((e) yk3Var).currentAccount;
                        yk3Var.showDialog(new p76(4, i2, null, context, yk3Var));
                        cj4Var.dismiss();
                        return;
                    }
                }
                if (lf7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = lf7Var2.j;
                    if (z4) {
                        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                            lf7Var2.i.add((Long) arrayList2.get(i7));
                            lf7Var2.h.remove(arrayList2.get(i7));
                        }
                        lf7 lf7Var3 = lf7Var2;
                        mh4.y0(lf7Var3, lf7Var2.g, lf7Var2.b, lf7Var2.c, lf7Var2.n, lf7Var2.m, lf7Var2.h, lf7Var2.i, longSparseIntArray, false, false, true, true, false, yk3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView v3 = yk3Var.v3();
                        if (v3 != null) {
                            v3.k(longValue, 21, Integer.valueOf(arrayList2.size()), lf7Var3, null, null);
                        }
                        yk3Var = yk3Var;
                    } else {
                        lf7 lf7Var4 = lf7Var2;
                        if (y0.isEmpty()) {
                            lf7Var = lf7Var4;
                        } else {
                            for (int i8 = 0; i8 < y0.size(); i8++) {
                                lf7Var4.i.remove(y0.get(i8));
                            }
                            lf7Var4.h.addAll(y0);
                            lf7Var = lf7Var4;
                            mh4.y0(lf7Var, lf7Var4.g, lf7Var4.b, lf7Var4.c, lf7Var4.n, lf7Var4.m, lf7Var4.h, lf7Var4.i, longSparseIntArray, false, false, true, true, false, yk3Var, null);
                        }
                        yk3Var = yk3Var;
                        long longValue2 = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        lf7 lf7Var5 = lf7Var;
                        UndoView v32 = yk3Var.v3();
                        if (v32 != null) {
                            v32.k(longValue2, 20, Integer.valueOf(y0.size()), lf7Var5, null, null);
                        }
                    }
                } else {
                    yk3Var.presentFragment(new mh4(null, y0));
                }
                yk3Var.z3(true);
                cj4Var.dismiss();
                return;
            case 1:
                kn4 kn4Var = (kn4) obj;
                Runnable runnable = ((cn4) kn4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    kn4Var.c(false);
                    return;
                }
                return;
            case 2:
                pp4 pp4Var = (pp4) obj;
                ArrayList arrayList3 = pp4Var.X1;
                ArrayList arrayList4 = pp4Var.Z1;
                if (!(view instanceof bg5) || (i3 = (i - 1) - pp4Var.i2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = bh3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((bg5) view).c(true, true);
                } else {
                    if (pp4Var.Y1.contains(Long.valueOf(n))) {
                        int i9 = -pp4Var.t2;
                        pp4Var.t2 = i9;
                        gl.B3(i9, view, null);
                        jx0.E.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = pp4Var.n1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(-n));
                            String M02 = ae2.V(M0) ? ve6.M0(2131750628, null) : ve6.M0(2131750629, null);
                            arrayList5.add(M0);
                            str = M02;
                        }
                        if (pp4Var.u2 != n || System.currentTimeMillis() - pp4Var.v2 > 1500) {
                            pp4Var.u2 = n;
                            pp4Var.v2 = System.currentTimeMillis();
                            h31 g = new p31(pp4Var.b2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((bg5) view).c(false, true);
                }
                pp4Var.X0(true);
                pp4Var.Y0();
                pp4Var.T0(false);
                return;
            case 3:
                dg5 dg5Var = (dg5) obj;
                if (dg5Var.getParentActivity() != null) {
                    if (i == dg5Var.n || i == 0) {
                        if (dg5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", dg5Var.f.link));
                                p31.j(dg5Var).j();
                                return;
                            } catch (Exception e) {
                                ae4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != dg5Var.s) {
                        if (i == dg5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dg5Var.getParentActivity());
                            alertDialog$Builder.a.U = ve6.M0(2131745745, null);
                            alertDialog$Builder.a.S = ve6.M0(2131745742, null);
                            alertDialog$Builder.j(ve6.M0(2131745743, null), new u25(dg5Var, b2));
                            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                            dg5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (dg5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", dg5Var.f.link);
                            dg5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, ve6.M0(2131748856, null)), 500);
                            return;
                        } catch (Exception e2) {
                            ae4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                ((ng5) obj).e0(i, view);
                return;
            case 5:
                sg5 sg5Var = (sg5) obj;
                if (i == sg5Var.Y1) {
                    sg5Var.W1.a.V0(true);
                    sg5Var.dismiss();
                    return;
                } else {
                    if (view instanceof sm6) {
                        sm6 sm6Var = (sm6) view;
                        if (sg5Var.V1.contains(Long.valueOf(sm6Var.getUserId()))) {
                            return;
                        }
                        sg5Var.W1.a.Z0(sm6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 6:
                ((jv5) obj).d0(i, view);
                return;
            case 7:
                tg8 tg8Var = (tg8) obj;
                d08 d08Var = (d08) d08.a().get(i);
                tg8Var.k1.setTypeface(d08Var.a);
                jb8 e3 = jb8.e(tg8Var.F1);
                String str2 = d08Var.a;
                e3.j = str2;
                e3.a.edit().putString("typeface", str2).apply();
                p54 p54Var = tg8Var.I0;
                if (p54Var instanceof vqb) {
                    ((vqb) p54Var).setTypeface(d08Var);
                }
                tg8Var.C0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).h0(i, view);
                return;
            case 9:
                p76 p76Var = (p76) obj;
                HashSet hashSet = p76Var.p2;
                if (view instanceof jb) {
                    jb jbVar = (jb) view;
                    TLRPC.Chat currentChannel = jbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    jbVar.r.a(hashSet.contains(currentChannel), true);
                    p76Var.q1();
                    return;
                }
                if (view instanceof bg5) {
                    if (p76Var.P1 || !((i4 = p76Var.Y1) == 11 || i4 == 34)) {
                        bg5 bg5Var = (bg5) view;
                        Object object = bg5Var.getObject();
                        if (!bg5Var.P) {
                            if (hashSet.contains(object)) {
                                hashSet.remove(object);
                            } else {
                                hashSet.add(object);
                            }
                            bg5Var.c(hashSet.contains(object), true);
                            p76Var.q1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i10 = -p76Var.L2;
                            p76Var.L2 = i10;
                            gl.B3(i10, bg5Var, null);
                            jx0.E.a();
                            String l = j >= 0 ? ogc.l(fg7.s1(p76Var.a).X1(Long.valueOf(j))) : "";
                            boolean M3 = fg7.s1(p76Var.a).M3();
                            ViewGroup viewGroup = p76Var.b;
                            (M3 ? new p31((FrameLayout) viewGroup, p76Var.H0).Q(R.raw.star_premium_2, 36, gl.T2(ve6.a0(null, null, 2131743407, l))) : new p31((FrameLayout) viewGroup, p76Var.H0).K(R.raw.star_premium_2, gl.T2(ve6.a0(null, null, 2131743407, l)), ve6.M0(2131743406, null), new z66(p76Var, r14))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
            case 11:
                ((y37) obj).h(view);
                return;
            case 12:
                ((aa7) obj).onBackPressed();
                return;
            case 13:
                ja7 ja7Var = (ja7) obj;
                int i11 = ja7Var.J;
                if (i < i11 || i >= ja7Var.K) {
                    return;
                }
                a87 a87Var = (a87) ja7Var.y.get(i - i11);
                if (a87Var.w4()) {
                    if (ja7Var.c0(a87Var)) {
                        return;
                    }
                    ja7Var.getOrCreateStoryViewer().J(ja7Var.getParentActivity(), a87Var.l, lbb.a(ja7Var.f));
                    return;
                }
                long B0 = a87.B0(a87Var.k);
                Bundle bundle = new Bundle();
                if (bh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", a87Var.e1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (ja7Var.getMessagesController().C(bundle, ja7Var, null, null)) {
                    ja7Var.presentFragment(new ov1(bundle));
                    return;
                }
                return;
            case 14:
                nz7 nz7Var = (nz7) obj;
                nz7Var.j3.accept(Integer.valueOf(nz7Var.i3.b(i)));
                jb8 jb8Var = nz7Var.i3;
                jb8Var.c.put(Integer.valueOf(jb8Var.f), Integer.valueOf(jb8Var.b(i)));
                jb8Var.e = true;
                return;
            case 15:
                yfb yfbVar = (yfb) obj;
                d08 d08Var2 = (d08) d08.a().get(i);
                yfbVar.b1.setTypeface(d08Var2.a);
                jb8 e4 = jb8.e(yfbVar.v1);
                String str3 = d08Var2.a;
                e4.j = str3;
                e4.a.edit().putString("typeface", str3).apply();
                p54 p54Var2 = yfbVar.z0;
                if (p54Var2 instanceof vqb) {
                    ((vqb) p54Var2).setTypeface(d08Var2);
                }
                yfbVar.O0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).r0(i, view);
                return;
            case 17:
                p88 p88Var = (p88) obj;
                p88Var.a(i, true);
                b88 b88Var = p88Var.h;
                if (b88Var != null) {
                    b88Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                td8 td8Var = (td8) obj;
                ArrayList arrayList6 = td8Var.n;
                ArrayList arrayList7 = td8Var.f;
                ir6 ir6Var = td8Var.K;
                if (ir6Var == null) {
                    boolean isEmpty = arrayList7.isEmpty();
                    list = arrayList7;
                    if (isEmpty) {
                        if (i < arrayList6.size()) {
                            String str4 = (String) arrayList6.get(i);
                            sd8 sd8Var = td8Var.u0;
                            if (sd8Var != null) {
                                sd8Var.u(str4);
                                return;
                            }
                            td8Var.Q.getSearchField().setText(str4);
                            td8Var.Q.getSearchField().setSelection(str4.length());
                            td8Var.f0(td8Var.Q.getSearchField());
                            return;
                        }
                        if (i == arrayList6.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(td8Var.getParentActivity());
                            alertDialog$Builder2.a.S = ve6.M0(2131752013, null);
                            alertDialog$Builder2.a.U = ve6.M0(2131752018, null);
                            alertDialog$Builder2.j(ve6.M0(2131752056, null), new md8(td8Var, r14));
                            alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                            hd hdVar = alertDialog$Builder2.a;
                            td8Var.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                aub.X(textView, ctb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    iv4 iv4Var = ir6Var.f;
                    list = iv4Var != null ? new aw4(Collections.EMPTY_LIST, iv4Var.e, ir6Var.g) : new ArrayList(ir6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                r7 r7Var = td8Var.Q;
                if (r7Var != null) {
                    gl.u1(r7Var.getSearchField());
                }
                if (td8Var.Z) {
                    td8Var.e0(view, list.get(i));
                    return;
                }
                byte b3 = td8Var.U;
                if (b3 != 1) {
                    i5 = 3;
                    if (b3 != 3) {
                        if (b3 != 2) {
                            i5 = 10;
                            if (b3 != 10) {
                                i5 = td8Var.V == null ? (byte) 4 : (byte) 0;
                            }
                        }
                        PhotoViewer.r0().T1(null, td8Var, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        int i12 = td8Var.I;
                        boolean z5 = td8Var.J;
                        r0.h = i12;
                        r0.n = z5;
                        PhotoViewer.r0().o1(list, i, i5, td8Var.m0, td8Var.y0, td8Var.V);
                        return;
                    }
                }
                i5 = 1;
                PhotoViewer.r0().T1(null, td8Var, null);
                PhotoViewer r02 = PhotoViewer.r0();
                int i122 = td8Var.I;
                boolean z52 = td8Var.J;
                r02.h = i122;
                r02.n = z52;
                PhotoViewer.r0().o1(list, i, i5, td8Var.m0, td8Var.y0, td8Var.V);
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i6 = photoViewer.O4) >= 0 && i6 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof lr6) {
                        ((lr6) obj2).s = photoViewer.l0();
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
                lm8 lm8Var = (lm8) obj;
                boolean[] zArr = lm8Var.x;
                if (i == lm8Var.p0) {
                    lm8Var.g0();
                    return;
                }
                if (view instanceof zpb) {
                    zpb zpbVar = (zpb) view;
                    boolean z6 = lm8Var.M;
                    ckb ckbVar = lm8Var.R;
                    if (ckbVar != null) {
                        ckbVar.f();
                    }
                    if (lm8Var.J) {
                        int i13 = -lm8Var.P;
                        lm8Var.P = i13;
                        gl.B3(i13, zpbVar, null);
                        jx0.E.a();
                        return;
                    }
                    if (i == lm8Var.s0) {
                        z = !lm8Var.H;
                        lm8Var.H = z;
                    } else {
                        int i14 = lm8Var.v0;
                        if (i == i14) {
                            z = !lm8Var.I;
                            lm8Var.I = z;
                        } else {
                            if (i == lm8Var.w0) {
                                z2 = !lm8Var.K;
                                lm8Var.K = z2;
                                lm8Var.u0();
                                int i15 = lm8Var.v0;
                                if (i15 >= 0 && i14 < 0) {
                                    lm8Var.b.i(i15);
                                } else if (i14 >= 0 && i15 < 0) {
                                    lm8Var.b.s(i14);
                                }
                            } else if (i == lm8Var.t0) {
                                boolean z7 = lm8Var.L;
                                z2 = !z7;
                                lm8Var.L = z2;
                                if (!z7 && lm8Var.M) {
                                    int i16 = lm8Var.k0;
                                    lm8Var.M = false;
                                    lm8Var.u0();
                                    yc9 L = lm8Var.c.L(lm8Var.u0);
                                    if (L != null) {
                                        ((zpb) L.a).setChecked(false);
                                    } else {
                                        lm8Var.b.g(lm8Var.u0);
                                    }
                                    lm8Var.b.q(i16, 2);
                                }
                            } else {
                                if (lm8Var.O != 0) {
                                    return;
                                }
                                z = !lm8Var.M;
                                lm8Var.M = z;
                                int i17 = lm8Var.k0;
                                lm8Var.u0();
                                boolean z8 = lm8Var.M;
                                jm8 jm8Var = lm8Var.b;
                                if (z8) {
                                    jm8Var.p(lm8Var.k0, 2);
                                } else {
                                    jm8Var.q(i17, 2);
                                }
                                if (lm8Var.M && lm8Var.L) {
                                    lm8Var.L = false;
                                    yc9 L2 = lm8Var.c.L(lm8Var.t0);
                                    if (L2 != null) {
                                        ((zpb) L2.a).setChecked(false);
                                    } else {
                                        lm8Var.b.g(lm8Var.t0);
                                    }
                                }
                                if (lm8Var.M) {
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
                    if (lm8Var.N && !lm8Var.M) {
                        lm8Var.c.getChildCount();
                        lm8Var.h.a();
                    }
                    for (int i19 = lm8Var.o0; i19 < lm8Var.o0 + lm8Var.E; i19++) {
                        yc9 L3 = lm8Var.c.L(i19);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof om8) {
                                om8 om8Var = (om8) view2;
                                om8Var.n(lm8Var.M, true);
                                om8Var.r.a(zArr[i19 - lm8Var.o0], z6);
                                if (om8Var.getTop() > gl.M(40.0f) && i == lm8Var.u0 && !lm8Var.N) {
                                    lm8Var.h.c(om8Var.getCheckBox());
                                    lm8Var.N = true;
                                }
                            }
                        }
                    }
                    zpbVar.setChecked(z);
                    lm8Var.j0();
                    return;
                }
                return;
            case 21:
                ((PremiumPreviewFragment) obj).s0(i, view);
                return;
            case 22:
                iq8 iq8Var = (iq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = iq8Var.n;
                ArrayList arrayList8 = premiumPreviewFragment.d;
                fq8 fq8Var = iq8Var.e;
                if (view.isEnabled() && (view instanceof vq8)) {
                    vq8 vq8Var = (vq8) view;
                    premiumPreviewFragment.e = arrayList8.indexOf(vq8Var.getTier());
                    premiumPreviewFragment.x0(true);
                    vq8Var.c(true, true);
                    for (int i20 = 0; i20 < fq8Var.getChildCount(); i20++) {
                        View childAt = fq8Var.getChildAt(i20);
                        if (childAt instanceof vq8) {
                            vq8 vq8Var2 = (vq8) childAt;
                            if (vq8Var2.getTier() != vq8Var.getTier()) {
                                vq8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i21 = 0; i21 < fq8Var.getHiddenChildCount(); i21++) {
                        View X = fq8Var.X(i21);
                        if (X instanceof vq8) {
                            vq8 vq8Var3 = (vq8) X;
                            if (vq8Var3.getTier() != vq8Var.getTier()) {
                                vq8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i22 = 0; i22 < fq8Var.getCachedChildCount(); i22++) {
                        View Q = fq8Var.Q(i22);
                        if (Q instanceof vq8) {
                            vq8 vq8Var4 = (vq8) Q;
                            if (vq8Var4.getTier() != vq8Var.getTier()) {
                                vq8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < fq8Var.getAttachedScrapChildCount(); i23++) {
                        View P = fq8Var.P(i23);
                        if (P instanceof vq8) {
                            vq8 vq8Var5 = (vq8) P;
                            if (vq8Var5.getTier() != vq8Var.getTier()) {
                                vq8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((kq8Var = premiumPreviewFragment.f) != null && kq8Var.a.months < ((kq8) arrayList8.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z3 = true;
                    }
                    gl.S3(frameLayout, z3);
                    return;
                }
                return;
            case 23:
                hp8 hp8Var = (hp8) obj;
                if (view != null) {
                    hp8Var.F1(view, true);
                    hp8Var.l3 = false;
                    hp8Var.A0(0, view.getTop() - ((hp8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), gl.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).G0(i, view);
                return;
            case 25:
                ns8 ns8Var = (ns8) obj;
                boolean z10 = ns8Var.E;
                if (i == ns8Var.x) {
                    hd hdVar2 = ij.L(ns8Var.getParentActivity(), ve6.M0(2131747632, null), ve6.M0(2131747633, null), ve6.M0(2131751555, null), new xj6((Object) ns8Var, (byte) 16), null).a;
                    hdVar2.show();
                    hdVar2.h();
                    return;
                }
                if (i != ns8Var.f) {
                    if (i < ns8Var.r || i >= ns8Var.s) {
                        return;
                    }
                    if (z10 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", ns8Var.getMessagesController().x0.keyAt(i - ns8Var.r));
                    ns8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z10 != 1) {
                    Bundle l2 = et2.l("isNeverShare", true);
                    if (z10 == 2) {
                        l2.putInt("chatAddType", 2);
                    }
                    sf5 sf5Var = new sf5(l2);
                    sf5Var.x = new ks8(ns8Var);
                    ns8Var.presentFragment(sf5Var);
                    return;
                }
                gh3 gh3Var = new gh3(null);
                gh3Var.d = new Paint();
                gh3Var.f = new fh3[2];
                gh3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                yk3 yk3Var2 = new yk3(bundle3);
                gh3Var.a = yk3Var2;
                yk3Var2.E2 = new ch3(gh3Var);
                yk3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                gh3Var.b = contactsActivity;
                contactsActivity.V = new ch3(gh3Var);
                contactsActivity.onFragmentCreate();
                ns8Var.presentFragment(gh3Var);
                return;
            case 26:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).y2(i);
                return;
            case 27:
                ((ProxyListActivity) obj).f0(i, view);
                return;
            case 28:
                g49 g49Var = (g49) obj;
                if (!(view instanceof o39) || (document = ((o39) view).e) == null) {
                    return;
                }
                long j2 = document.id;
                if (j2 != 0) {
                    j49 j49Var = g49Var.a;
                    if (j49Var.d != null) {
                        if (!j49Var.getUserConfig().p() && ((h49Var = j49Var.h) == null || !h49Var.I.contains(Long.valueOf(j2)))) {
                            x49 x49Var = j49Var.d;
                            x49Var.getClass();
                            x49Var.d1(0, ve6.M0(2131746194, null), ve6.M0(2131746192, null));
                            x49Var.i0();
                            return;
                        }
                        x49 x49Var2 = j49Var.d;
                        x49Var2.getClass();
                        String str5 = "c:" + j2;
                        HashMap hashMap = x49Var2.K;
                        if (!hashMap.containsKey(str5)) {
                            vl l3 = vl.l(x49Var2.b, 2, document);
                            l3.b(x49Var2);
                            hashMap.put(str5, l3);
                        }
                        if (!str5.startsWith("c:")) {
                            str5 = str5.replace("️", "");
                        }
                        ArrayList arrayList9 = x49Var2.J;
                        int indexOf2 = arrayList9.indexOf(str5);
                        if (indexOf2 >= 0) {
                            arrayList9.remove(indexOf2);
                        } else {
                            if (arrayList9.size() >= 6) {
                                arrayList9.remove(0);
                            }
                            arrayList9.add(str5);
                        }
                        x49Var2.c();
                        x49Var2.i0();
                        h49 h49Var2 = j49Var.h;
                        if (h49Var2 != null) {
                            ArrayList a = h49Var2.a();
                            a.remove(Long.valueOf(j2));
                            a.add(0, Long.valueOf(j2));
                            while (a.size() > 21) {
                                of4.w(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i24 = 0; i24 < a.size(); i24++) {
                                if (i24 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i24));
                            }
                            fg7.s1(h49Var2.a).Y3.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            h49Var2.K = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                f89 f89Var = (f89) obj;
                ArrayList arrayList10 = f89Var.n;
                int d = f89Var.f.d(i);
                if (d == 0) {
                    e89 e89Var = f89Var.F;
                    if (e89Var != null) {
                        e89Var.h(a87.B1(((TLRPC.MessagePeerReaction) arrayList10.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList10.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (c89Var = f89Var.H) == null) {
                    return;
                }
                c89Var.d(f89Var.J);
                return;
        }
    }
}
