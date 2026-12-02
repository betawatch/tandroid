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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj4 implements ib9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ib9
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
        lq8 lq8Var;
        TLRPC.Document document;
        j49 j49Var;
        d89 d89Var;
        byte b = this.a;
        byte b2 = 9;
        r14 = false;
        r14 = false;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                bj4 bj4Var = (bj4) obj;
                ku2 ku2Var = bj4Var.p1;
                ArrayList arrayList = ((bj4) bj4Var.j1.e).q1;
                lf7 lf7Var2 = i < arrayList.size() ? (lf7) arrayList.get(i) : null;
                boolean z4 = view instanceof sx0 ? ((sx0) view).e : false;
                yk3 yk3Var = (yk3) ((ro2) ku2Var.b).b;
                ArrayList arrayList2 = yk3Var.K2;
                ArrayList y0 = bj4.y0(yk3Var, lf7Var2, arrayList2, true, false);
                if (!z4) {
                    int size = y0.size() + (lf7Var2 != null ? lf7Var2.h.size() : 0);
                    if ((size > yk3Var.getMessagesController().l4.k1.f() && !yk3Var.getUserConfig().p()) || size > yk3Var.getMessagesController().l4.l1.f()) {
                        Context context = yk3Var.fragmentView.getContext();
                        i2 = ((e) yk3Var).currentAccount;
                        yk3Var.showDialog(new o76(4, i2, null, context, yk3Var));
                        bj4Var.dismiss();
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
                        lh4.z0(lf7Var3, lf7Var2.g, lf7Var2.b, lf7Var2.c, lf7Var2.n, lf7Var2.m, lf7Var2.h, lf7Var2.i, longSparseIntArray, false, false, true, true, false, yk3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView w3 = yk3Var.w3();
                        if (w3 != null) {
                            w3.k(longValue, 21, Integer.valueOf(arrayList2.size()), lf7Var3, null, null);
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
                            lh4.z0(lf7Var, lf7Var4.g, lf7Var4.b, lf7Var4.c, lf7Var4.n, lf7Var4.m, lf7Var4.h, lf7Var4.i, longSparseIntArray, false, false, true, true, false, yk3Var, null);
                        }
                        yk3Var = yk3Var;
                        long longValue2 = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        lf7 lf7Var5 = lf7Var;
                        UndoView w32 = yk3Var.w3();
                        if (w32 != null) {
                            w32.k(longValue2, 20, Integer.valueOf(y0.size()), lf7Var5, null, null);
                        }
                    }
                } else {
                    yk3Var.presentFragment(new lh4(null, y0));
                }
                yk3Var.A3(true);
                bj4Var.dismiss();
                return;
            case 1:
                jn4 jn4Var = (jn4) obj;
                Runnable runnable = ((bn4) jn4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    jn4Var.c(false);
                    return;
                }
                return;
            case 2:
                op4 op4Var = (op4) obj;
                ArrayList arrayList3 = op4Var.X1;
                ArrayList arrayList4 = op4Var.Z1;
                if (!(view instanceof ag5) || (i3 = (i - 1) - op4Var.i2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = bh3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((ag5) view).c(true, true);
                } else {
                    if (op4Var.Y1.contains(Long.valueOf(n))) {
                        int i9 = -op4Var.t2;
                        op4Var.t2 = i9;
                        gl.B3(i9, view, null);
                        jx0.E.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = op4Var.n1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(-n));
                            String M02 = ae2.V(M0) ? ue6.M0(2131750628, null) : ue6.M0(2131750629, null);
                            arrayList5.add(M0);
                            str = M02;
                        }
                        if (op4Var.u2 != n || System.currentTimeMillis() - op4Var.v2 > 1500) {
                            op4Var.u2 = n;
                            op4Var.v2 = System.currentTimeMillis();
                            h31 g = new p31(op4Var.b2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((ag5) view).c(false, true);
                }
                op4Var.X0(true);
                op4Var.Y0();
                op4Var.T0(false);
                return;
            case 3:
                cg5 cg5Var = (cg5) obj;
                if (cg5Var.getParentActivity() != null) {
                    if (i == cg5Var.n || i == 0) {
                        if (cg5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cg5Var.f.link));
                                p31.j(cg5Var).j();
                                return;
                            } catch (Exception e) {
                                zd4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != cg5Var.s) {
                        if (i == cg5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cg5Var.getParentActivity());
                            alertDialog$Builder.a.U = ue6.M0(2131745740, null);
                            alertDialog$Builder.a.S = ue6.M0(2131745737, null);
                            alertDialog$Builder.j(ue6.M0(2131745738, null), new t25(cg5Var, b2));
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            cg5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (cg5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", cg5Var.f.link);
                            cg5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, ue6.M0(2131748856, null)), 500);
                            return;
                        } catch (Exception e2) {
                            zd4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                ((mg5) obj).f0(i, view);
                return;
            case 5:
                rg5 rg5Var = (rg5) obj;
                if (i == rg5Var.Y1) {
                    rg5Var.W1.a.V0(true);
                    rg5Var.dismiss();
                    return;
                } else {
                    if (view instanceof rm6) {
                        rm6 rm6Var = (rm6) view;
                        if (rg5Var.V1.contains(Long.valueOf(rm6Var.getUserId()))) {
                            return;
                        }
                        rg5Var.W1.a.Z0(rm6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 6:
                ((iv5) obj).e0(i, view);
                return;
            case 7:
                ug8 ug8Var = (ug8) obj;
                e08 e08Var = (e08) e08.a().get(i);
                ug8Var.k1.setTypeface(e08Var.a);
                kb8 e3 = kb8.e(ug8Var.F1);
                String str2 = e08Var.a;
                e3.j = str2;
                e3.a.edit().putString("typeface", str2).apply();
                o54 o54Var = ug8Var.I0;
                if (o54Var instanceof xqb) {
                    ((xqb) o54Var).setTypeface(e08Var);
                }
                ug8Var.B0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).i0(i, view);
                return;
            case 9:
                o76 o76Var = (o76) obj;
                HashSet hashSet = o76Var.p2;
                if (view instanceof jb) {
                    jb jbVar = (jb) view;
                    TLRPC.Chat currentChannel = jbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    jbVar.r.a(hashSet.contains(currentChannel), true);
                    o76Var.q1();
                    return;
                }
                if (view instanceof ag5) {
                    if (o76Var.P1 || !((i4 = o76Var.Y1) == 11 || i4 == 34)) {
                        ag5 ag5Var = (ag5) view;
                        Object object = ag5Var.getObject();
                        if (!ag5Var.P) {
                            if (hashSet.contains(object)) {
                                hashSet.remove(object);
                            } else {
                                hashSet.add(object);
                            }
                            ag5Var.c(hashSet.contains(object), true);
                            o76Var.q1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i10 = -o76Var.L2;
                            o76Var.L2 = i10;
                            gl.B3(i10, ag5Var, null);
                            jx0.E.a();
                            String l = j >= 0 ? rgc.l(fg7.s1(o76Var.a).X1(Long.valueOf(j))) : "";
                            boolean M3 = fg7.s1(o76Var.a).M3();
                            ViewGroup viewGroup = o76Var.b;
                            (M3 ? new p31((FrameLayout) viewGroup, o76Var.H0).Q(R.raw.star_premium_2, 36, gl.T2(ue6.a0(null, null, 2131743402, l))) : new p31((FrameLayout) viewGroup, o76Var.H0).K(R.raw.star_premium_2, gl.T2(ue6.a0(null, null, 2131743402, l)), ue6.M0(2131743401, null), new y66(o76Var, r14))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
            case 11:
                ((x37) obj).h(view);
                return;
            case 12:
                ((z97) obj).onBackPressed();
                return;
            case 13:
                ia7 ia7Var = (ia7) obj;
                int i11 = ia7Var.J;
                if (i < i11 || i >= ia7Var.K) {
                    return;
                }
                z77 z77Var = (z77) ia7Var.y.get(i - i11);
                if (z77Var.w4()) {
                    if (ia7Var.d0(z77Var)) {
                        return;
                    }
                    ia7Var.getOrCreateStoryViewer().J(ia7Var.getParentActivity(), z77Var.l, mbb.a(ia7Var.f));
                    return;
                }
                long B0 = z77.B0(z77Var.k);
                Bundle bundle = new Bundle();
                if (bh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", z77Var.e1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (ia7Var.getMessagesController().C(bundle, ia7Var, null, null)) {
                    ia7Var.presentFragment(new ov1(bundle));
                    return;
                }
                return;
            case 14:
                oz7 oz7Var = (oz7) obj;
                oz7Var.j3.accept(Integer.valueOf(oz7Var.i3.b(i)));
                kb8 kb8Var = oz7Var.i3;
                kb8Var.c.put(Integer.valueOf(kb8Var.f), Integer.valueOf(kb8Var.b(i)));
                kb8Var.e = true;
                return;
            case 15:
                zfb zfbVar = (zfb) obj;
                e08 e08Var2 = (e08) e08.a().get(i);
                zfbVar.b1.setTypeface(e08Var2.a);
                kb8 e4 = kb8.e(zfbVar.v1);
                String str3 = e08Var2.a;
                e4.j = str3;
                e4.a.edit().putString("typeface", str3).apply();
                o54 o54Var2 = zfbVar.z0;
                if (o54Var2 instanceof xqb) {
                    ((xqb) o54Var2).setTypeface(e08Var2);
                }
                zfbVar.O0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).s0(i, view);
                return;
            case 17:
                q88 q88Var = (q88) obj;
                q88Var.a(i, true);
                c88 c88Var = q88Var.h;
                if (c88Var != null) {
                    c88Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                ud8 ud8Var = (ud8) obj;
                ArrayList arrayList6 = ud8Var.n;
                ArrayList arrayList7 = ud8Var.f;
                hr6 hr6Var = ud8Var.K;
                if (hr6Var == null) {
                    boolean isEmpty = arrayList7.isEmpty();
                    list = arrayList7;
                    if (isEmpty) {
                        if (i < arrayList6.size()) {
                            String str4 = (String) arrayList6.get(i);
                            td8 td8Var = ud8Var.u0;
                            if (td8Var != null) {
                                td8Var.u(str4);
                                return;
                            }
                            ud8Var.Q.getSearchField().setText(str4);
                            ud8Var.Q.getSearchField().setSelection(str4.length());
                            ud8Var.g0(ud8Var.Q.getSearchField());
                            return;
                        }
                        if (i == arrayList6.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ud8Var.getParentActivity());
                            alertDialog$Builder2.a.S = ue6.M0(2131752013, null);
                            alertDialog$Builder2.a.U = ue6.M0(2131752018, null);
                            alertDialog$Builder2.j(ue6.M0(2131752056, null), new nd8(ud8Var, r14));
                            alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                            hd hdVar = alertDialog$Builder2.a;
                            ud8Var.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                cub.X(textView, etb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    hv4 hv4Var = hr6Var.f;
                    list = hv4Var != null ? new zv4(Collections.EMPTY_LIST, hv4Var.e, hr6Var.g) : new ArrayList(hr6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                r7 r7Var = ud8Var.Q;
                if (r7Var != null) {
                    gl.u1(r7Var.getSearchField());
                }
                if (ud8Var.Z) {
                    ud8Var.f0(view, list.get(i));
                    return;
                }
                byte b3 = ud8Var.U;
                if (b3 != 1) {
                    i5 = 3;
                    if (b3 != 3) {
                        if (b3 != 2) {
                            i5 = 10;
                            if (b3 != 10) {
                                i5 = ud8Var.V == null ? (byte) 4 : (byte) 0;
                            }
                        }
                        PhotoViewer.r0().T1(null, ud8Var, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        int i12 = ud8Var.I;
                        boolean z5 = ud8Var.J;
                        r0.h = i12;
                        r0.n = z5;
                        PhotoViewer.r0().o1(list, i, i5, ud8Var.m0, ud8Var.y0, ud8Var.V);
                        return;
                    }
                }
                i5 = 1;
                PhotoViewer.r0().T1(null, ud8Var, null);
                PhotoViewer r02 = PhotoViewer.r0();
                int i122 = ud8Var.I;
                boolean z52 = ud8Var.J;
                r02.h = i122;
                r02.n = z52;
                PhotoViewer.r0().o1(list, i, i5, ud8Var.m0, ud8Var.y0, ud8Var.V);
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i6 = photoViewer.O4) >= 0 && i6 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof kr6) {
                        ((kr6) obj2).s = photoViewer.l0();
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
                mm8 mm8Var = (mm8) obj;
                boolean[] zArr = mm8Var.x;
                if (i == mm8Var.p0) {
                    mm8Var.h0();
                    return;
                }
                if (view instanceof bqb) {
                    bqb bqbVar = (bqb) view;
                    boolean z6 = mm8Var.M;
                    dkb dkbVar = mm8Var.R;
                    if (dkbVar != null) {
                        dkbVar.f();
                    }
                    if (mm8Var.J) {
                        int i13 = -mm8Var.P;
                        mm8Var.P = i13;
                        gl.B3(i13, bqbVar, null);
                        jx0.E.a();
                        return;
                    }
                    if (i == mm8Var.s0) {
                        z = !mm8Var.H;
                        mm8Var.H = z;
                    } else {
                        int i14 = mm8Var.v0;
                        if (i == i14) {
                            z = !mm8Var.I;
                            mm8Var.I = z;
                        } else {
                            if (i == mm8Var.w0) {
                                z2 = !mm8Var.K;
                                mm8Var.K = z2;
                                mm8Var.v0();
                                int i15 = mm8Var.v0;
                                if (i15 >= 0 && i14 < 0) {
                                    mm8Var.b.i(i15);
                                } else if (i14 >= 0 && i15 < 0) {
                                    mm8Var.b.s(i14);
                                }
                            } else if (i == mm8Var.t0) {
                                boolean z7 = mm8Var.L;
                                z2 = !z7;
                                mm8Var.L = z2;
                                if (!z7 && mm8Var.M) {
                                    int i16 = mm8Var.k0;
                                    mm8Var.M = false;
                                    mm8Var.v0();
                                    zc9 L = mm8Var.c.L(mm8Var.u0);
                                    if (L != null) {
                                        ((bqb) L.a).setChecked(false);
                                    } else {
                                        mm8Var.b.g(mm8Var.u0);
                                    }
                                    mm8Var.b.q(i16, 2);
                                }
                            } else {
                                if (mm8Var.O != 0) {
                                    return;
                                }
                                z = !mm8Var.M;
                                mm8Var.M = z;
                                int i17 = mm8Var.k0;
                                mm8Var.v0();
                                boolean z8 = mm8Var.M;
                                km8 km8Var = mm8Var.b;
                                if (z8) {
                                    km8Var.p(mm8Var.k0, 2);
                                } else {
                                    km8Var.q(i17, 2);
                                }
                                if (mm8Var.M && mm8Var.L) {
                                    mm8Var.L = false;
                                    zc9 L2 = mm8Var.c.L(mm8Var.t0);
                                    if (L2 != null) {
                                        ((bqb) L2.a).setChecked(false);
                                    } else {
                                        mm8Var.b.g(mm8Var.t0);
                                    }
                                }
                                if (mm8Var.M) {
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
                    if (mm8Var.N && !mm8Var.M) {
                        mm8Var.c.getChildCount();
                        mm8Var.h.a();
                    }
                    for (int i19 = mm8Var.o0; i19 < mm8Var.o0 + mm8Var.E; i19++) {
                        zc9 L3 = mm8Var.c.L(i19);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof pm8) {
                                pm8 pm8Var = (pm8) view2;
                                pm8Var.n(mm8Var.M, true);
                                pm8Var.r.a(zArr[i19 - mm8Var.o0], z6);
                                if (pm8Var.getTop() > gl.M(40.0f) && i == mm8Var.u0 && !mm8Var.N) {
                                    mm8Var.h.c(pm8Var.getCheckBox());
                                    mm8Var.N = true;
                                }
                            }
                        }
                    }
                    bqbVar.setChecked(z);
                    mm8Var.k0();
                    return;
                }
                return;
            case 21:
                ((PremiumPreviewFragment) obj).t0(i, view);
                return;
            case 22:
                jq8 jq8Var = (jq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = jq8Var.n;
                ArrayList arrayList8 = premiumPreviewFragment.d;
                gq8 gq8Var = jq8Var.e;
                if (view.isEnabled() && (view instanceof wq8)) {
                    wq8 wq8Var = (wq8) view;
                    premiumPreviewFragment.e = arrayList8.indexOf(wq8Var.getTier());
                    premiumPreviewFragment.y0(true);
                    wq8Var.c(true, true);
                    for (int i20 = 0; i20 < gq8Var.getChildCount(); i20++) {
                        View childAt = gq8Var.getChildAt(i20);
                        if (childAt instanceof wq8) {
                            wq8 wq8Var2 = (wq8) childAt;
                            if (wq8Var2.getTier() != wq8Var.getTier()) {
                                wq8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i21 = 0; i21 < gq8Var.getHiddenChildCount(); i21++) {
                        View X = gq8Var.X(i21);
                        if (X instanceof wq8) {
                            wq8 wq8Var3 = (wq8) X;
                            if (wq8Var3.getTier() != wq8Var.getTier()) {
                                wq8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i22 = 0; i22 < gq8Var.getCachedChildCount(); i22++) {
                        View Q = gq8Var.Q(i22);
                        if (Q instanceof wq8) {
                            wq8 wq8Var4 = (wq8) Q;
                            if (wq8Var4.getTier() != wq8Var.getTier()) {
                                wq8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < gq8Var.getAttachedScrapChildCount(); i23++) {
                        View P = gq8Var.P(i23);
                        if (P instanceof wq8) {
                            wq8 wq8Var5 = (wq8) P;
                            if (wq8Var5.getTier() != wq8Var.getTier()) {
                                wq8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((lq8Var = premiumPreviewFragment.f) != null && lq8Var.a.months < ((lq8) arrayList8.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z3 = true;
                    }
                    gl.S3(frameLayout, z3);
                    return;
                }
                return;
            case 23:
                ip8 ip8Var = (ip8) obj;
                if (view != null) {
                    ip8Var.F1(view, true);
                    ip8Var.l3 = false;
                    ip8Var.A0(0, view.getTop() - ((ip8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), gl.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).H0(i, view);
                return;
            case 25:
                os8 os8Var = (os8) obj;
                boolean z10 = os8Var.E;
                if (i == os8Var.x) {
                    hd hdVar2 = ij.L(os8Var.getParentActivity(), ue6.M0(2131747627, null), ue6.M0(2131747628, null), ue6.M0(2131751555, null), new wj6((Object) os8Var, (byte) 16), null).a;
                    hdVar2.show();
                    hdVar2.h();
                    return;
                }
                if (i != os8Var.f) {
                    if (i < os8Var.r || i >= os8Var.s) {
                        return;
                    }
                    if (z10 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", os8Var.getMessagesController().x0.keyAt(i - os8Var.r));
                    os8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z10 != 1) {
                    Bundle l2 = et2.l("isNeverShare", true);
                    if (z10 == 2) {
                        l2.putInt("chatAddType", 2);
                    }
                    rf5 rf5Var = new rf5(l2);
                    rf5Var.x = new ls8(os8Var);
                    os8Var.presentFragment(rf5Var);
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
                os8Var.presentFragment(gh3Var);
                return;
            case 26:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).z2(i);
                return;
            case 27:
                ((ProxyListActivity) obj).g0(i, view);
                return;
            case 28:
                i49 i49Var = (i49) obj;
                if (!(view instanceof p39) || (document = ((p39) view).e) == null) {
                    return;
                }
                long j2 = document.id;
                if (j2 != 0) {
                    l49 l49Var = i49Var.a;
                    if (l49Var.d != null) {
                        if (!l49Var.getUserConfig().p() && ((j49Var = l49Var.h) == null || !j49Var.I.contains(Long.valueOf(j2)))) {
                            z49 z49Var = l49Var.d;
                            z49Var.getClass();
                            z49Var.d1(0, ue6.M0(2131746189, null), ue6.M0(2131746187, null));
                            z49Var.i0();
                            return;
                        }
                        z49 z49Var2 = l49Var.d;
                        z49Var2.getClass();
                        String str5 = "c:" + j2;
                        HashMap hashMap = z49Var2.K;
                        if (!hashMap.containsKey(str5)) {
                            vl l3 = vl.l(z49Var2.b, 2, document);
                            l3.b(z49Var2);
                            hashMap.put(str5, l3);
                        }
                        if (!str5.startsWith("c:")) {
                            str5 = str5.replace("️", "");
                        }
                        ArrayList arrayList9 = z49Var2.J;
                        int indexOf2 = arrayList9.indexOf(str5);
                        if (indexOf2 >= 0) {
                            arrayList9.remove(indexOf2);
                        } else {
                            if (arrayList9.size() >= 6) {
                                arrayList9.remove(0);
                            }
                            arrayList9.add(str5);
                        }
                        z49Var2.c();
                        z49Var2.i0();
                        j49 j49Var2 = l49Var.h;
                        if (j49Var2 != null) {
                            ArrayList a = j49Var2.a();
                            a.remove(Long.valueOf(j2));
                            a.add(0, Long.valueOf(j2));
                            while (a.size() > 21) {
                                nf4.w(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i24 = 0; i24 < a.size(); i24++) {
                                if (i24 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i24));
                            }
                            fg7.s1(j49Var2.a).Y3.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            j49Var2.K = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                g89 g89Var = (g89) obj;
                ArrayList arrayList10 = g89Var.n;
                int d = g89Var.f.d(i);
                if (d == 0) {
                    f89 f89Var = g89Var.F;
                    if (f89Var != null) {
                        f89Var.h(z77.B1(((TLRPC.MessagePeerReaction) arrayList10.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList10.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (d89Var = g89Var.H) == null) {
                    return;
                }
                d89Var.d(g89Var.J);
                return;
        }
    }
}
