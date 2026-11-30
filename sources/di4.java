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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di4 implements fa9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ di4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fa9
    public final void d(int i, View view) {
        int i2;
        int i3;
        String str;
        int i4;
        List list;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        gp8 gp8Var;
        TLRPC.Document document;
        f39 f39Var;
        z69 z69Var;
        byte b = this.a;
        r13 = false;
        r13 = false;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ei4 ei4Var = (ei4) obj;
                hu2 hu2Var = ei4Var.t1;
                ArrayList arrayList = ((ei4) ei4Var.n1.e).u1;
                ke7 ke7Var = i < arrayList.size() ? (ke7) arrayList.get(i) : null;
                boolean z4 = view instanceof hx0 ? ((hx0) view).e : false;
                gk3 gk3Var = (gk3) ((ug2) hu2Var.b).b;
                ArrayList arrayList2 = gk3Var.K2;
                ArrayList E0 = ei4.E0(gk3Var, ke7Var, arrayList2, true, false);
                if (!z4) {
                    int size = E0.size() + (ke7Var != null ? ke7Var.h.size() : 0);
                    if ((size > gk3Var.getMessagesController().l4.k1.f() && !gk3Var.getUserConfig().p()) || size > gk3Var.getMessagesController().l4.l1.f()) {
                        Context context = gk3Var.fragmentView.getContext();
                        i2 = ((e) gk3Var).currentAccount;
                        gk3Var.showDialog(new s66(4, i2, null, context, gk3Var));
                        ei4Var.dismiss();
                        return;
                    }
                }
                if (ke7Var != null) {
                    LongSparseIntArray longSparseIntArray = ke7Var.j;
                    if (z4) {
                        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                            ke7Var.i.add((Long) arrayList2.get(i7));
                            ke7Var.h.remove(arrayList2.get(i7));
                        }
                        qg4.y0(ke7Var, ke7Var.g, ke7Var.b, ke7Var.c, ke7Var.n, ke7Var.m, ke7Var.h, ke7Var.i, longSparseIntArray, false, false, true, true, false, gk3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        ke7 ke7Var2 = ke7Var;
                        UndoView v3 = gk3Var.v3();
                        if (v3 != null) {
                            v3.k(longValue, 21, Integer.valueOf(arrayList2.size()), ke7Var2, null, null);
                        }
                        gk3Var = gk3Var;
                    } else {
                        if (!E0.isEmpty()) {
                            for (int i8 = 0; i8 < E0.size(); i8++) {
                                ke7Var.i.remove(E0.get(i8));
                            }
                            ke7Var.h.addAll(E0);
                            qg4.y0(ke7Var, ke7Var.g, ke7Var.b, ke7Var.c, ke7Var.n, ke7Var.m, ke7Var.h, ke7Var.i, longSparseIntArray, false, false, true, true, false, gk3Var, null);
                        }
                        gk3Var = gk3Var;
                        long longValue2 = E0.size() == 1 ? ((Long) E0.get(0)).longValue() : 0L;
                        ke7 ke7Var3 = ke7Var;
                        UndoView v32 = gk3Var.v3();
                        if (v32 != null) {
                            v32.k(longValue2, 20, Integer.valueOf(E0.size()), ke7Var3, null, null);
                        }
                    }
                } else {
                    gk3Var.presentFragment(new qg4(null, E0));
                }
                gk3Var.z3(true);
                ei4Var.dismiss();
                return;
            case 1:
                mm4 mm4Var = (mm4) obj;
                Runnable runnable = ((em4) mm4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    mm4Var.c(false);
                    return;
                }
                return;
            case 2:
                so4 so4Var = (so4) obj;
                ArrayList arrayList3 = so4Var.b2;
                ArrayList arrayList4 = so4Var.d2;
                if (!(view instanceof df5) || (i3 = (i - 1) - so4Var.m2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = ig3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((df5) view).c(true, true);
                } else {
                    if (so4Var.c2.contains(Long.valueOf(n))) {
                        int i9 = -so4Var.x2;
                        so4Var.x2 = i9;
                        hl.B3(i9, view, null);
                        yw0.E.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = so4Var.r1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(-n));
                            String M02 = gd2.V(M0) ? xd6.M0(2131750628, null) : xd6.M0(2131750629, null);
                            arrayList5.add(M0);
                            str = M02;
                        }
                        if (so4Var.y2 != n || System.currentTimeMillis() - so4Var.z2 > 1500) {
                            so4Var.y2 = n;
                            so4Var.z2 = System.currentTimeMillis();
                            w21 g = new e31(so4Var.f2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((df5) view).c(false, true);
                }
                so4Var.d1(true);
                so4Var.e1();
                so4Var.Z0(false);
                return;
            case 3:
                ff5 ff5Var = (ff5) obj;
                if (ff5Var.getParentActivity() != null) {
                    if (i == ff5Var.n || i == 0) {
                        if (ff5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ff5Var.f.link));
                                e31.j(ff5Var).j();
                                return;
                            } catch (Exception e) {
                                ed4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != ff5Var.s) {
                        if (i == ff5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ff5Var.getParentActivity());
                            alertDialog$Builder.a.U = xd6.M0(2131745745, null);
                            alertDialog$Builder.a.S = xd6.M0(2131745742, null);
                            alertDialog$Builder.j(xd6.M0(2131745743, null), new n25((Object) ff5Var, (byte) 8));
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            ff5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (ff5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", ff5Var.f.link);
                            ff5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, xd6.M0(2131748856, null)), 500);
                            return;
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                ((pf5) obj).e0(i, view);
                return;
            case 5:
                uf5 uf5Var = (uf5) obj;
                if (i == uf5Var.c2) {
                    uf5Var.a2.a.b1(true);
                    uf5Var.dismiss();
                    return;
                } else {
                    if (view instanceof ul6) {
                        ul6 ul6Var = (ul6) view;
                        if (uf5Var.Z1.contains(Long.valueOf(ul6Var.getUserId()))) {
                            return;
                        }
                        uf5Var.a2.a.f1(ul6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 6:
                ((ku5) obj).d0(i, view);
                return;
            case 7:
                pf8 pf8Var = (pf8) obj;
                zy7 zy7Var = (zy7) zy7.a().get(i);
                pf8Var.k1.setTypeface(zy7Var.a);
                fa8 e3 = fa8.e(pf8Var.F1);
                String str2 = zy7Var.a;
                e3.j = str2;
                e3.a.edit().putString("typeface", str2).apply();
                t44 t44Var = pf8Var.I0;
                if (t44Var instanceof ppb) {
                    ((ppb) t44Var).setTypeface(zy7Var);
                }
                pf8Var.B0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).h0(i, view);
                return;
            case 9:
                s66 s66Var = (s66) obj;
                HashSet hashSet = s66Var.t2;
                if (view instanceof kb) {
                    kb kbVar = (kb) view;
                    TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    kbVar.r.a(hashSet.contains(currentChannel), true);
                    s66Var.w1();
                    return;
                }
                if (view instanceof df5) {
                    if (s66Var.T1 || !((i4 = s66Var.c2) == 11 || i4 == 34)) {
                        df5 df5Var = (df5) view;
                        Object object = df5Var.getObject();
                        if (!df5Var.P) {
                            if (hashSet.contains(object)) {
                                hashSet.remove(object);
                            } else {
                                hashSet.add(object);
                            }
                            df5Var.c(hashSet.contains(object), true);
                            s66Var.w1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i10 = -s66Var.P2;
                            s66Var.P2 = i10;
                            hl.B3(i10, df5Var, null);
                            yw0.E.a();
                            String l = j >= 0 ? jfc.l(ef7.s1(s66Var.a).X1(Long.valueOf(j))) : "";
                            boolean M3 = ef7.s1(s66Var.a).M3();
                            ViewGroup viewGroup = s66Var.b;
                            (M3 ? new e31((FrameLayout) viewGroup, s66Var.J0).Q(R.raw.star_premium_2, 36, hl.T2(xd6.a0(null, null, 2131743407, l))) : new e31((FrameLayout) viewGroup, s66Var.J0).K(R.raw.star_premium_2, hl.T2(xd6.a0(null, null, 2131743407, l)), xd6.M0(2131743406, null), new b66(s66Var, r13))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
            case 11:
                ((z27) obj).h(view);
                return;
            case 12:
                ((z87) obj).onBackPressed();
                return;
            case 13:
                i97 i97Var = (i97) obj;
                int i11 = i97Var.J;
                if (i < i11 || i >= i97Var.K) {
                    return;
                }
                a77 a77Var = (a77) i97Var.y.get(i - i11);
                if (a77Var.w4()) {
                    if (i97Var.c0(a77Var)) {
                        return;
                    }
                    i97Var.getOrCreateStoryViewer().J(i97Var.getParentActivity(), a77Var.l, hab.a(i97Var.f));
                    return;
                }
                long B0 = a77.B0(a77Var.k);
                Bundle bundle = new Bundle();
                if (ig3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", a77Var.e1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (i97Var.getMessagesController().C(bundle, i97Var, null, null)) {
                    i97Var.presentFragment(new cv1(bundle));
                    return;
                }
                return;
            case 14:
                jy7 jy7Var = (jy7) obj;
                jy7Var.j3.accept(Integer.valueOf(jy7Var.i3.b(i)));
                fa8 fa8Var = jy7Var.i3;
                fa8Var.c.put(Integer.valueOf(fa8Var.f), Integer.valueOf(fa8Var.b(i)));
                fa8Var.e = true;
                return;
            case 15:
                ueb uebVar = (ueb) obj;
                zy7 zy7Var2 = (zy7) zy7.a().get(i);
                uebVar.b1.setTypeface(zy7Var2.a);
                fa8 e4 = fa8.e(uebVar.v1);
                String str3 = zy7Var2.a;
                e4.j = str3;
                e4.a.edit().putString("typeface", str3).apply();
                t44 t44Var2 = uebVar.z0;
                if (t44Var2 instanceof ppb) {
                    ((ppb) t44Var2).setTypeface(zy7Var2);
                }
                uebVar.O0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).r0(i, view);
                return;
            case 17:
                m78 m78Var = (m78) obj;
                m78Var.a(i, true);
                y68 y68Var = m78Var.h;
                if (y68Var != null) {
                    y68Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                qc8 qc8Var = (qc8) obj;
                ArrayList arrayList6 = qc8Var.n;
                ArrayList arrayList7 = qc8Var.f;
                kq6 kq6Var = qc8Var.K;
                if (kq6Var == null) {
                    boolean isEmpty = arrayList7.isEmpty();
                    list = arrayList7;
                    if (isEmpty) {
                        if (i < arrayList6.size()) {
                            String str4 = (String) arrayList6.get(i);
                            pc8 pc8Var = qc8Var.u0;
                            if (pc8Var != null) {
                                pc8Var.A(str4);
                                return;
                            }
                            qc8Var.Q.getSearchField().setText(str4);
                            qc8Var.Q.getSearchField().setSelection(str4.length());
                            qc8Var.f0(qc8Var.Q.getSearchField());
                            return;
                        }
                        if (i == arrayList6.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(qc8Var.getParentActivity());
                            alertDialog$Builder2.a.S = xd6.M0(2131752013, null);
                            alertDialog$Builder2.a.U = xd6.M0(2131752018, null);
                            alertDialog$Builder2.j(xd6.M0(2131752056, null), new ic8(qc8Var, r13));
                            alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                            id idVar = alertDialog$Builder2.a;
                            qc8Var.showDialog(idVar);
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    lu4 lu4Var = kq6Var.f;
                    list = lu4Var != null ? new dv4(Collections.EMPTY_LIST, lu4Var.e, kq6Var.g) : new ArrayList(kq6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                r7 r7Var = qc8Var.Q;
                if (r7Var != null) {
                    hl.u1(r7Var.getSearchField());
                }
                if (qc8Var.Z) {
                    qc8Var.e0(view, list.get(i));
                    return;
                }
                byte b2 = qc8Var.U;
                if (b2 != 1) {
                    i5 = 3;
                    if (b2 != 3) {
                        if (b2 != 2) {
                            i5 = 10;
                            if (b2 != 10) {
                                i5 = qc8Var.V == null ? (byte) 4 : (byte) 0;
                            }
                        }
                        PhotoViewer.r0().T1(null, qc8Var, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        int i12 = qc8Var.I;
                        boolean z5 = qc8Var.J;
                        r0.h = i12;
                        r0.n = z5;
                        PhotoViewer.r0().o1(list, i, i5, qc8Var.m0, qc8Var.y0, qc8Var.V);
                        return;
                    }
                }
                i5 = 1;
                PhotoViewer.r0().T1(null, qc8Var, null);
                PhotoViewer r02 = PhotoViewer.r0();
                int i122 = qc8Var.I;
                boolean z52 = qc8Var.J;
                r02.h = i122;
                r02.n = z52;
                PhotoViewer.r0().o1(list, i, i5, qc8Var.m0, qc8Var.y0, qc8Var.V);
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i6 = photoViewer.O4) >= 0 && i6 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof nq6) {
                        ((nq6) obj2).s = photoViewer.l0();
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
                hl8 hl8Var = (hl8) obj;
                boolean[] zArr = hl8Var.x;
                if (i == hl8Var.p0) {
                    hl8Var.g0();
                    return;
                }
                if (view instanceof tob) {
                    tob tobVar = (tob) view;
                    boolean z6 = hl8Var.M;
                    xib xibVar = hl8Var.R;
                    if (xibVar != null) {
                        xibVar.f();
                    }
                    if (hl8Var.J) {
                        int i13 = -hl8Var.P;
                        hl8Var.P = i13;
                        hl.B3(i13, tobVar, null);
                        yw0.E.a();
                        return;
                    }
                    if (i == hl8Var.s0) {
                        z = !hl8Var.H;
                        hl8Var.H = z;
                    } else {
                        int i14 = hl8Var.v0;
                        if (i == i14) {
                            z = !hl8Var.I;
                            hl8Var.I = z;
                        } else {
                            if (i == hl8Var.w0) {
                                z2 = !hl8Var.K;
                                hl8Var.K = z2;
                                hl8Var.u0();
                                int i15 = hl8Var.v0;
                                if (i15 >= 0 && i14 < 0) {
                                    hl8Var.b.i(i15);
                                } else if (i14 >= 0 && i15 < 0) {
                                    hl8Var.b.s(i14);
                                }
                            } else if (i == hl8Var.t0) {
                                boolean z7 = hl8Var.L;
                                z2 = !z7;
                                hl8Var.L = z2;
                                if (!z7 && hl8Var.M) {
                                    int i16 = hl8Var.k0;
                                    hl8Var.M = false;
                                    hl8Var.u0();
                                    ub9 L = hl8Var.c.L(hl8Var.u0);
                                    if (L != null) {
                                        ((tob) L.a).setChecked(false);
                                    } else {
                                        hl8Var.b.g(hl8Var.u0);
                                    }
                                    hl8Var.b.q(i16, 2);
                                }
                            } else {
                                if (hl8Var.O != 0) {
                                    return;
                                }
                                z = !hl8Var.M;
                                hl8Var.M = z;
                                int i17 = hl8Var.k0;
                                hl8Var.u0();
                                boolean z8 = hl8Var.M;
                                fl8 fl8Var = hl8Var.b;
                                if (z8) {
                                    fl8Var.p(hl8Var.k0, 2);
                                } else {
                                    fl8Var.q(i17, 2);
                                }
                                if (hl8Var.M && hl8Var.L) {
                                    hl8Var.L = false;
                                    ub9 L2 = hl8Var.c.L(hl8Var.t0);
                                    if (L2 != null) {
                                        ((tob) L2.a).setChecked(false);
                                    } else {
                                        hl8Var.b.g(hl8Var.t0);
                                    }
                                }
                                if (hl8Var.M) {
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
                    if (hl8Var.N && !hl8Var.M) {
                        hl8Var.c.getChildCount();
                        hl8Var.h.a();
                    }
                    for (int i19 = hl8Var.o0; i19 < hl8Var.o0 + hl8Var.E; i19++) {
                        ub9 L3 = hl8Var.c.L(i19);
                        if (L3 != null) {
                            View view2 = L3.a;
                            if (view2 instanceof kl8) {
                                kl8 kl8Var = (kl8) view2;
                                kl8Var.n(hl8Var.M, true);
                                kl8Var.r.a(zArr[i19 - hl8Var.o0], z6);
                                if (kl8Var.getTop() > hl.M(40.0f) && i == hl8Var.u0 && !hl8Var.N) {
                                    hl8Var.h.c(kl8Var.getCheckBox());
                                    hl8Var.N = true;
                                }
                            }
                        }
                    }
                    tobVar.setChecked(z);
                    hl8Var.j0();
                    return;
                }
                return;
            case 21:
                ((PremiumPreviewFragment) obj).s0(i, view);
                return;
            case 22:
                ep8 ep8Var = (ep8) obj;
                PremiumPreviewFragment premiumPreviewFragment = ep8Var.n;
                ArrayList arrayList8 = premiumPreviewFragment.d;
                bp8 bp8Var = ep8Var.e;
                if (view.isEnabled() && (view instanceof rp8)) {
                    rp8 rp8Var = (rp8) view;
                    premiumPreviewFragment.e = arrayList8.indexOf(rp8Var.getTier());
                    premiumPreviewFragment.x0(true);
                    rp8Var.c(true, true);
                    for (int i20 = 0; i20 < bp8Var.getChildCount(); i20++) {
                        View childAt = bp8Var.getChildAt(i20);
                        if (childAt instanceof rp8) {
                            rp8 rp8Var2 = (rp8) childAt;
                            if (rp8Var2.getTier() != rp8Var.getTier()) {
                                rp8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i21 = 0; i21 < bp8Var.getHiddenChildCount(); i21++) {
                        View X = bp8Var.X(i21);
                        if (X instanceof rp8) {
                            rp8 rp8Var3 = (rp8) X;
                            if (rp8Var3.getTier() != rp8Var.getTier()) {
                                rp8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i22 = 0; i22 < bp8Var.getCachedChildCount(); i22++) {
                        View Q = bp8Var.Q(i22);
                        if (Q instanceof rp8) {
                            rp8 rp8Var4 = (rp8) Q;
                            if (rp8Var4.getTier() != rp8Var.getTier()) {
                                rp8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < bp8Var.getAttachedScrapChildCount(); i23++) {
                        View P = bp8Var.P(i23);
                        if (P instanceof rp8) {
                            rp8 rp8Var5 = (rp8) P;
                            if (rp8Var5.getTier() != rp8Var.getTier()) {
                                rp8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((gp8Var = premiumPreviewFragment.f) != null && gp8Var.a.months < ((gp8) arrayList8.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z3 = true;
                    }
                    hl.S3(frameLayout, z3);
                    return;
                }
                return;
            case 23:
                co8 co8Var = (co8) obj;
                if (view != null) {
                    co8Var.C1(view, true);
                    co8Var.l3 = false;
                    co8Var.z0(0, view.getTop() - ((co8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), hl.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).G0(i, view);
                return;
            case 25:
                jr8 jr8Var = (jr8) obj;
                boolean z10 = jr8Var.E;
                if (i == jr8Var.x) {
                    id idVar2 = jj.L(jr8Var.getParentActivity(), xd6.M0(2131747632, null), xd6.M0(2131747633, null), xd6.M0(2131751555, null), new zi6((Object) jr8Var, (byte) 16), null).a;
                    idVar2.show();
                    idVar2.h();
                    return;
                }
                if (i != jr8Var.f) {
                    if (i < jr8Var.r || i >= jr8Var.s) {
                        return;
                    }
                    if (z10 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", jr8Var.getMessagesController().x0.keyAt(i - jr8Var.r));
                    jr8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z10 != 1) {
                    Bundle l2 = ls2.l("isNeverShare", true);
                    if (z10 == 2) {
                        l2.putInt("chatAddType", 2);
                    }
                    te5 te5Var = new te5(l2);
                    te5Var.x = new hr8(jr8Var);
                    jr8Var.presentFragment(te5Var);
                    return;
                }
                ng3 ng3Var = new ng3(null);
                ng3Var.d = new Paint();
                ng3Var.f = new mg3[2];
                ng3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                gk3 gk3Var2 = new gk3(bundle3);
                ng3Var.a = gk3Var2;
                gk3Var2.E2 = new jg3(ng3Var);
                gk3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                ng3Var.b = contactsActivity;
                contactsActivity.V = new jg3(ng3Var);
                contactsActivity.onFragmentCreate();
                jr8Var.presentFragment(ng3Var);
                return;
            case 26:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).y2(i);
                return;
            case 27:
                ((ProxyListActivity) obj).f0(i, view);
                return;
            case 28:
                e39 e39Var = (e39) obj;
                if (!(view instanceof l29) || (document = ((l29) view).e) == null) {
                    return;
                }
                long j2 = document.id;
                if (j2 != 0) {
                    h39 h39Var = e39Var.a;
                    if (h39Var.d != null) {
                        if (!h39Var.getUserConfig().p() && ((f39Var = h39Var.h) == null || !f39Var.I.contains(Long.valueOf(j2)))) {
                            v39 v39Var = h39Var.d;
                            v39Var.getClass();
                            v39Var.d1(0, xd6.M0(2131746194, null), xd6.M0(2131746192, null));
                            v39Var.i0();
                            return;
                        }
                        v39 v39Var2 = h39Var.d;
                        v39Var2.getClass();
                        String str5 = "c:" + j2;
                        HashMap hashMap = v39Var2.K;
                        if (!hashMap.containsKey(str5)) {
                            wl l3 = wl.l(v39Var2.b, 2, document);
                            l3.b(v39Var2);
                            hashMap.put(str5, l3);
                        }
                        if (!str5.startsWith("c:")) {
                            str5 = str5.replace("️", "");
                        }
                        ArrayList arrayList9 = v39Var2.J;
                        int indexOf2 = arrayList9.indexOf(str5);
                        if (indexOf2 >= 0) {
                            arrayList9.remove(indexOf2);
                        } else {
                            if (arrayList9.size() >= 6) {
                                arrayList9.remove(0);
                            }
                            arrayList9.add(str5);
                        }
                        v39Var2.c();
                        v39Var2.i0();
                        f39 f39Var2 = h39Var.h;
                        if (f39Var2 != null) {
                            ArrayList a = f39Var2.a();
                            a.remove(Long.valueOf(j2));
                            a.add(0, Long.valueOf(j2));
                            while (a.size() > 21) {
                                se4.w(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i24 = 0; i24 < a.size(); i24++) {
                                if (i24 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i24));
                            }
                            ef7.s1(f39Var2.a).Y3.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            f39Var2.K = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                c79 c79Var = (c79) obj;
                ArrayList arrayList10 = c79Var.n;
                int d = c79Var.f.d(i);
                if (d == 0) {
                    b79 b79Var = c79Var.F;
                    if (b79Var != null) {
                        b79Var.h(a77.B1(((TLRPC.MessagePeerReaction) arrayList10.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList10.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (z69Var = c79Var.H) == null) {
                    return;
                }
                z69Var.c(c79Var.J);
                return;
        }
    }
}
