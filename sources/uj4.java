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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj4 implements zb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zb9
    public final void c(int i, View view) {
        eg7 eg7Var;
        int i2;
        int i3;
        String str;
        int i4;
        List list;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        zq8 zq8Var;
        TLRPC.Document document;
        z49 z49Var;
        u89 u89Var;
        byte b = this.a;
        byte b2 = 9;
        r14 = false;
        r14 = false;
        boolean z3 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                vj4 vj4Var = (vj4) obj;
                dv2 dv2Var = vj4Var.p1;
                ArrayList arrayList = ((vj4) vj4Var.j1.e).q1;
                eg7 eg7Var2 = i < arrayList.size() ? (eg7) arrayList.get(i) : null;
                boolean z4 = view instanceof ey0 ? ((ey0) view).e : false;
                rl3 rl3Var = (rl3) ((ep2) dv2Var.b).b;
                ArrayList arrayList2 = rl3Var.K2;
                ArrayList y0 = vj4.y0(rl3Var, eg7Var2, arrayList2, true, false);
                if (!z4) {
                    int size = y0.size() + (eg7Var2 != null ? eg7Var2.h.size() : 0);
                    if ((size > rl3Var.getMessagesController().l4.l1.f() && !rl3Var.getUserConfig().p()) || size > rl3Var.getMessagesController().l4.m1.f()) {
                        Context context = rl3Var.fragmentView.getContext();
                        i2 = ((e) rl3Var).currentAccount;
                        rl3Var.showDialog(new i86(4, i2, null, context, rl3Var));
                        vj4Var.dismiss();
                        return;
                    }
                }
                if (eg7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = eg7Var2.j;
                    if (z4) {
                        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                            eg7Var2.i.add((Long) arrayList2.get(i7));
                            eg7Var2.h.remove(arrayList2.get(i7));
                        }
                        eg7 eg7Var3 = eg7Var2;
                        gi4.z0(eg7Var3, eg7Var2.g, eg7Var2.b, eg7Var2.c, eg7Var2.n, eg7Var2.m, eg7Var2.h, eg7Var2.i, longSparseIntArray, false, false, true, true, false, rl3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView w3 = rl3Var.w3();
                        if (w3 != null) {
                            w3.k(longValue, 21, Integer.valueOf(arrayList2.size()), eg7Var3, null, null);
                        }
                        rl3Var = rl3Var;
                    } else {
                        eg7 eg7Var4 = eg7Var2;
                        if (y0.isEmpty()) {
                            eg7Var = eg7Var4;
                        } else {
                            for (int i8 = 0; i8 < y0.size(); i8++) {
                                eg7Var4.i.remove(y0.get(i8));
                            }
                            eg7Var4.h.addAll(y0);
                            eg7Var = eg7Var4;
                            gi4.z0(eg7Var, eg7Var4.g, eg7Var4.b, eg7Var4.c, eg7Var4.n, eg7Var4.m, eg7Var4.h, eg7Var4.i, longSparseIntArray, false, false, true, true, false, rl3Var, null);
                        }
                        rl3Var = rl3Var;
                        long longValue2 = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        eg7 eg7Var5 = eg7Var;
                        UndoView w32 = rl3Var.w3();
                        if (w32 != null) {
                            w32.k(longValue2, 20, Integer.valueOf(y0.size()), eg7Var5, null, null);
                        }
                    }
                } else {
                    rl3Var.presentFragment(new gi4(null, y0));
                }
                rl3Var.A3(true);
                vj4Var.dismiss();
                return;
            case 1:
                do4 do4Var = (do4) obj;
                Runnable runnable = ((un4) do4Var.F.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    do4Var.c(false);
                    return;
                }
                return;
            case 2:
                hq4 hq4Var = (hq4) obj;
                ArrayList arrayList3 = hq4Var.X1;
                ArrayList arrayList4 = hq4Var.Z1;
                if (!(view instanceof ug5) || (i3 = (i - 1) - hq4Var.i2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = uh3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((ug5) view).c(true, true);
                } else {
                    if (hq4Var.Y1.contains(Long.valueOf(n))) {
                        int i9 = -hq4Var.t2;
                        hq4Var.t2 = i9;
                        ol.B3(i9, view, null);
                        vx0.E.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = hq4Var.n1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().X1(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat M0 = eVar.getMessagesController().M0(Long.valueOf(-n));
                            String M02 = ne2.V(M0) ? of6.M0(2131750628, null) : of6.M0(2131750629, null);
                            arrayList5.add(M0);
                            str = M02;
                        }
                        if (hq4Var.u2 != n || System.currentTimeMillis() - hq4Var.v2 > 1500) {
                            hq4Var.u2 = n;
                            hq4Var.v2 = System.currentTimeMillis();
                            t31 g = new b41(hq4Var.b2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((ug5) view).c(false, true);
                }
                hq4Var.X0(true);
                hq4Var.Y0();
                hq4Var.T0(false);
                return;
            case 3:
                wg5 wg5Var = (wg5) obj;
                if (wg5Var.getParentActivity() != null) {
                    if (i == wg5Var.n || i == 0) {
                        if (wg5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wg5Var.f.link));
                                b41.j(wg5Var).j();
                                return;
                            } catch (Exception e) {
                                ue4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != wg5Var.s) {
                        if (i == wg5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg5Var.getParentActivity());
                            alertDialog$Builder.a.U = of6.M0(2131745740, null);
                            alertDialog$Builder.a.S = of6.M0(2131745737, null);
                            alertDialog$Builder.j(of6.M0(2131745738, null), new n35(wg5Var, b2));
                            alertDialog$Builder.g(of6.M0(2131752562, null), null);
                            wg5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (wg5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", wg5Var.f.link);
                            wg5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, of6.M0(2131748856, null)), 500);
                            return;
                        } catch (Exception e2) {
                            ue4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                ((gh5) obj).f0(i, view);
                return;
            case 5:
                lh5 lh5Var = (lh5) obj;
                if (i == lh5Var.Y1) {
                    lh5Var.W1.a.V0(true);
                    lh5Var.dismiss();
                    return;
                } else {
                    if (view instanceof kn6) {
                        kn6 kn6Var = (kn6) view;
                        if (lh5Var.V1.contains(Long.valueOf(kn6Var.getUserId()))) {
                            return;
                        }
                        lh5Var.W1.a.Z0(kn6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 6:
                ((cw5) obj).e0(i, view);
                return;
            case 7:
                jh8 jh8Var = (jh8) obj;
                t08 t08Var = (t08) t08.a().get(i);
                jh8Var.o1.setTypeface(t08Var.a);
                zb8 e3 = zb8.e(jh8Var.J1);
                String str2 = t08Var.a;
                e3.j = str2;
                e3.a.edit().putString("typeface", str2).apply();
                j64 j64Var = jh8Var.M0;
                if (j64Var instanceof prb) {
                    ((prb) j64Var).setTypeface(t08Var);
                }
                jh8Var.D0(false);
                return;
            case 8:
                ((LanguageSelectActivity) obj).i0(i, view);
                return;
            case 9:
                i86 i86Var = (i86) obj;
                HashSet hashSet = i86Var.p2;
                if (view instanceof kb) {
                    kb kbVar = (kb) view;
                    TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
                    if (hashSet.contains(currentChannel)) {
                        hashSet.remove(currentChannel);
                    } else {
                        hashSet.add(currentChannel);
                    }
                    kbVar.r.a(hashSet.contains(currentChannel), true);
                    i86Var.q1();
                    return;
                }
                if (view instanceof ug5) {
                    if (i86Var.P1 || !((i4 = i86Var.Y1) == 11 || i4 == 34)) {
                        ug5 ug5Var = (ug5) view;
                        Object object = ug5Var.getObject();
                        if (!ug5Var.P) {
                            if (hashSet.contains(object)) {
                                hashSet.remove(object);
                            } else {
                                hashSet.add(object);
                            }
                            ug5Var.c(hashSet.contains(object), true);
                            i86Var.q1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i10 = -i86Var.L2;
                            i86Var.L2 = i10;
                            ol.B3(i10, ug5Var, null);
                            vx0.E.a();
                            String l = j >= 0 ? lhc.l(yg7.s1(i86Var.a).X1(Long.valueOf(j))) : "";
                            boolean L3 = yg7.s1(i86Var.a).L3();
                            ViewGroup viewGroup = i86Var.b;
                            (L3 ? new b41((FrameLayout) viewGroup, i86Var.H0).Q(R.raw.star_premium_2, 36, ol.T2(of6.a0(null, null, 2131743401, l))) : new b41((FrameLayout) viewGroup, i86Var.H0).K(R.raw.star_premium_2, ol.T2(of6.a0(null, null, 2131743401, l)), of6.M0(2131743400, null), new s76(i86Var, r14))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
            case 11:
                ((q47) obj).h(view);
                return;
            case 12:
                ((sa7) obj).onBackPressed();
                return;
            case 13:
                bb7 bb7Var = (bb7) obj;
                int i11 = bb7Var.J;
                if (i < i11 || i >= bb7Var.K) {
                    return;
                }
                s87 s87Var = (s87) bb7Var.y.get(i - i11);
                if (s87Var.w4()) {
                    if (bb7Var.d0(s87Var)) {
                        return;
                    }
                    bb7Var.getOrCreateStoryViewer().J(bb7Var.getParentActivity(), s87Var.l, ecb.a(bb7Var.f));
                    return;
                }
                long B0 = s87.B0(s87Var.k);
                Bundle bundle = new Bundle();
                if (uh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", s87Var.e1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (bb7Var.getMessagesController().C(bundle, bb7Var, null, null)) {
                    bb7Var.presentFragment(new bw1(bundle));
                    return;
                }
                return;
            case 14:
                d08 d08Var = (d08) obj;
                d08Var.j3.accept(Integer.valueOf(d08Var.i3.b(i)));
                zb8 zb8Var = d08Var.i3;
                zb8Var.c.put(Integer.valueOf(zb8Var.f), Integer.valueOf(zb8Var.b(i)));
                zb8Var.e = true;
                return;
            case 15:
                rgb rgbVar = (rgb) obj;
                t08 t08Var2 = (t08) t08.a().get(i);
                rgbVar.f1.setTypeface(t08Var2.a);
                zb8 e4 = zb8.e(rgbVar.z1);
                String str3 = t08Var2.a;
                e4.j = str3;
                e4.a.edit().putString("typeface", str3).apply();
                j64 j64Var2 = rgbVar.D0;
                if (j64Var2 instanceof prb) {
                    ((prb) j64Var2).setTypeface(t08Var2);
                }
                rgbVar.Q0(false);
                return;
            case 16:
                ((PasscodeActivity) obj).s0(i, view);
                return;
            case 17:
                f98 f98Var = (f98) obj;
                f98Var.a(i, true);
                r88 r88Var = f98Var.h;
                if (r88Var != null) {
                    r88Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 18:
                je8 je8Var = (je8) obj;
                ArrayList arrayList6 = je8Var.n;
                ArrayList arrayList7 = je8Var.f;
                as6 as6Var = je8Var.K;
                if (as6Var == null) {
                    boolean isEmpty = arrayList7.isEmpty();
                    list = arrayList7;
                    if (isEmpty) {
                        if (i < arrayList6.size()) {
                            String str4 = (String) arrayList6.get(i);
                            ie8 ie8Var = je8Var.u0;
                            if (ie8Var != null) {
                                ie8Var.v(str4);
                                return;
                            }
                            je8Var.Q.getSearchField().setText(str4);
                            je8Var.Q.getSearchField().setSelection(str4.length());
                            je8Var.g0(je8Var.Q.getSearchField());
                            return;
                        }
                        if (i == arrayList6.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(je8Var.getParentActivity());
                            alertDialog$Builder2.a.S = of6.M0(2131752013, null);
                            alertDialog$Builder2.a.U = of6.M0(2131752018, null);
                            alertDialog$Builder2.j(of6.M0(2131752056, null), new ce8(je8Var, r14));
                            alertDialog$Builder2.g(of6.M0(2131752562, null), null);
                            pd pdVar = alertDialog$Builder2.a;
                            je8Var.showDialog(pdVar);
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    aw4 aw4Var = as6Var.f;
                    list = aw4Var != null ? new sw4(Collections.EMPTY_LIST, aw4Var.e, as6Var.g) : new ArrayList(as6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                r7 r7Var = je8Var.Q;
                if (r7Var != null) {
                    ol.u1(r7Var.getSearchField());
                }
                if (je8Var.Z) {
                    je8Var.f0(view, list.get(i));
                    return;
                }
                byte b3 = je8Var.U;
                if (b3 != 1) {
                    i5 = 3;
                    if (b3 != 3) {
                        if (b3 != 2) {
                            i5 = 10;
                            if (b3 != 10) {
                                i5 = je8Var.V == null ? (byte) 4 : (byte) 0;
                            }
                        }
                        PhotoViewer.r0().T1(null, je8Var, null);
                        PhotoViewer r0 = PhotoViewer.r0();
                        int i12 = je8Var.I;
                        boolean z5 = je8Var.J;
                        r0.h = i12;
                        r0.n = z5;
                        PhotoViewer.r0().o1(list, i, i5, je8Var.m0, je8Var.y0, je8Var.V);
                        return;
                    }
                }
                i5 = 1;
                PhotoViewer.r0().T1(null, je8Var, null);
                PhotoViewer r02 = PhotoViewer.r0();
                int i122 = je8Var.I;
                boolean z52 = je8Var.J;
                r02.h = i122;
                r02.n = z52;
                PhotoViewer.r0().o1(list, i, i5, je8Var.m0, je8Var.y0, je8Var.V);
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!photoViewer.g7.isEmpty() && (i6 = photoViewer.O4) >= 0 && i6 < photoViewer.g7.size()) {
                    Object obj2 = photoViewer.g7.get(photoViewer.O4);
                    if (obj2 instanceof ds6) {
                        ((ds6) obj2).s = photoViewer.l0();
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
                bn8 bn8Var = (bn8) obj;
                boolean[] zArr = bn8Var.x;
                if (i == bn8Var.p0) {
                    bn8Var.h0();
                    return;
                }
                if (view instanceof tqb) {
                    tqb tqbVar = (tqb) view;
                    boolean z6 = bn8Var.M;
                    vkb vkbVar = bn8Var.R;
                    if (vkbVar != null) {
                        vkbVar.f();
                    }
                    if (bn8Var.J) {
                        int i13 = -bn8Var.P;
                        bn8Var.P = i13;
                        ol.B3(i13, tqbVar, null);
                        vx0.E.a();
                        return;
                    }
                    if (i == bn8Var.s0) {
                        z = !bn8Var.H;
                        bn8Var.H = z;
                    } else {
                        int i14 = bn8Var.v0;
                        if (i == i14) {
                            z = !bn8Var.I;
                            bn8Var.I = z;
                        } else {
                            if (i == bn8Var.w0) {
                                z2 = !bn8Var.K;
                                bn8Var.K = z2;
                                bn8Var.v0();
                                int i15 = bn8Var.v0;
                                if (i15 >= 0 && i14 < 0) {
                                    bn8Var.b.i(i15);
                                } else if (i14 >= 0 && i15 < 0) {
                                    bn8Var.b.s(i14);
                                }
                            } else if (i == bn8Var.t0) {
                                boolean z7 = bn8Var.L;
                                z2 = !z7;
                                bn8Var.L = z2;
                                if (!z7 && bn8Var.M) {
                                    int i16 = bn8Var.k0;
                                    bn8Var.M = false;
                                    bn8Var.v0();
                                    od9 L = bn8Var.c.L(bn8Var.u0);
                                    if (L != null) {
                                        ((tqb) L.a).setChecked(false);
                                    } else {
                                        bn8Var.b.g(bn8Var.u0);
                                    }
                                    bn8Var.b.q(i16, 2);
                                }
                            } else {
                                if (bn8Var.O != 0) {
                                    return;
                                }
                                z = !bn8Var.M;
                                bn8Var.M = z;
                                int i17 = bn8Var.k0;
                                bn8Var.v0();
                                boolean z8 = bn8Var.M;
                                zm8 zm8Var = bn8Var.b;
                                if (z8) {
                                    zm8Var.p(bn8Var.k0, 2);
                                } else {
                                    zm8Var.q(i17, 2);
                                }
                                if (bn8Var.M && bn8Var.L) {
                                    bn8Var.L = false;
                                    od9 L2 = bn8Var.c.L(bn8Var.t0);
                                    if (L2 != null) {
                                        ((tqb) L2.a).setChecked(false);
                                    } else {
                                        bn8Var.b.g(bn8Var.t0);
                                    }
                                }
                                if (bn8Var.M) {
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
                    if (bn8Var.N && !bn8Var.M) {
                        bn8Var.c.getChildCount();
                        bn8Var.h.a();
                    }
                    for (int i19 = bn8Var.o0; i19 < bn8Var.o0 + bn8Var.E; i19++) {
                        od9 L4 = bn8Var.c.L(i19);
                        if (L4 != null) {
                            View view2 = L4.a;
                            if (view2 instanceof en8) {
                                en8 en8Var = (en8) view2;
                                en8Var.n(bn8Var.M, true);
                                en8Var.r.a(zArr[i19 - bn8Var.o0], z6);
                                if (en8Var.getTop() > ol.M(40.0f) && i == bn8Var.u0 && !bn8Var.N) {
                                    bn8Var.h.c(en8Var.getCheckBox());
                                    bn8Var.N = true;
                                }
                            }
                        }
                    }
                    tqbVar.setChecked(z);
                    bn8Var.k0();
                    return;
                }
                return;
            case 21:
                ((PremiumPreviewFragment) obj).t0(i, view);
                return;
            case 22:
                xq8 xq8Var = (xq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = xq8Var.n;
                ArrayList arrayList8 = premiumPreviewFragment.d;
                uq8 uq8Var = xq8Var.e;
                if (view.isEnabled() && (view instanceof kr8)) {
                    kr8 kr8Var = (kr8) view;
                    premiumPreviewFragment.e = arrayList8.indexOf(kr8Var.getTier());
                    premiumPreviewFragment.y0(true);
                    kr8Var.c(true, true);
                    for (int i20 = 0; i20 < uq8Var.getChildCount(); i20++) {
                        View childAt = uq8Var.getChildAt(i20);
                        if (childAt instanceof kr8) {
                            kr8 kr8Var2 = (kr8) childAt;
                            if (kr8Var2.getTier() != kr8Var.getTier()) {
                                kr8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i21 = 0; i21 < uq8Var.getHiddenChildCount(); i21++) {
                        View X = uq8Var.X(i21);
                        if (X instanceof kr8) {
                            kr8 kr8Var3 = (kr8) X;
                            if (kr8Var3.getTier() != kr8Var.getTier()) {
                                kr8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i22 = 0; i22 < uq8Var.getCachedChildCount(); i22++) {
                        View Q = uq8Var.Q(i22);
                        if (Q instanceof kr8) {
                            kr8 kr8Var4 = (kr8) Q;
                            if (kr8Var4.getTier() != kr8Var.getTier()) {
                                kr8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < uq8Var.getAttachedScrapChildCount(); i23++) {
                        View P = uq8Var.P(i23);
                        if (P instanceof kr8) {
                            kr8 kr8Var5 = (kr8) P;
                            if (kr8Var5.getTier() != kr8Var.getTier()) {
                                kr8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.K;
                    if (!premiumPreviewFragment.getUserConfig().p() || ((zq8Var = premiumPreviewFragment.f) != null && zq8Var.a.months < ((zq8) arrayList8.get(premiumPreviewFragment.e)).a.months && !premiumPreviewFragment.q0)) {
                        z3 = true;
                    }
                    ol.S3(frameLayout, z3);
                    return;
                }
                return;
            case 23:
                wp8 wp8Var = (wp8) obj;
                if (view != null) {
                    wp8Var.G1(view, true);
                    wp8Var.l3 = false;
                    wp8Var.A0(0, view.getTop() - ((wp8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), ol.H);
                    return;
                }
                return;
            case 24:
                ((PrivacyControlActivity) obj).H0(i, view);
                return;
            case 25:
                ct8 ct8Var = (ct8) obj;
                boolean z10 = ct8Var.E;
                if (i == ct8Var.x) {
                    pd pdVar2 = qj.L(ct8Var.getParentActivity(), of6.M0(2131747627, null), of6.M0(2131747628, null), of6.M0(2131751555, null), new qk6((Object) ct8Var, (byte) 16), null).a;
                    pdVar2.show();
                    pdVar2.h();
                    return;
                }
                if (i != ct8Var.f) {
                    if (i < ct8Var.r || i >= ct8Var.s) {
                        return;
                    }
                    if (z10 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", ct8Var.getMessagesController().x0.keyAt(i - ct8Var.r));
                    ct8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z10 != 1) {
                    Bundle l2 = wt2.l("isNeverShare", true);
                    if (z10 == 2) {
                        l2.putInt("chatAddType", 2);
                    }
                    lg5 lg5Var = new lg5(l2);
                    lg5Var.x = new zs8(ct8Var);
                    ct8Var.presentFragment(lg5Var);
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
                ct8Var.presentFragment(zh3Var);
                return;
            case 26:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).z2(i);
                return;
            case 27:
                ((ProxyListActivity) obj).g0(i, view);
                return;
            case 28:
                y49 y49Var = (y49) obj;
                if (!(view instanceof f49) || (document = ((f49) view).e) == null) {
                    return;
                }
                long j2 = document.id;
                if (j2 != 0) {
                    b59 b59Var = y49Var.a;
                    if (b59Var.d != null) {
                        if (!b59Var.getUserConfig().p() && ((z49Var = b59Var.h) == null || !z49Var.I.contains(Long.valueOf(j2)))) {
                            p59 p59Var = b59Var.d;
                            p59Var.getClass();
                            p59Var.d1(0, of6.M0(2131746189, null), of6.M0(2131746187, null));
                            p59Var.i0();
                            return;
                        }
                        p59 p59Var2 = b59Var.d;
                        p59Var2.getClass();
                        String str5 = "c:" + j2;
                        HashMap hashMap = p59Var2.K;
                        if (!hashMap.containsKey(str5)) {
                            dm l3 = dm.l(p59Var2.b, 2, document);
                            l3.b(p59Var2);
                            hashMap.put(str5, l3);
                        }
                        if (!str5.startsWith("c:")) {
                            str5 = str5.replace("️", "");
                        }
                        ArrayList arrayList9 = p59Var2.J;
                        int indexOf2 = arrayList9.indexOf(str5);
                        if (indexOf2 >= 0) {
                            arrayList9.remove(indexOf2);
                        } else {
                            if (arrayList9.size() >= 6) {
                                arrayList9.remove(0);
                            }
                            arrayList9.add(str5);
                        }
                        p59Var2.c();
                        p59Var2.i0();
                        z49 z49Var2 = b59Var.h;
                        if (z49Var2 != null) {
                            ArrayList a = z49Var2.a();
                            a.remove(Long.valueOf(j2));
                            a.add(0, Long.valueOf(j2));
                            while (a.size() > 21) {
                                ig4.v(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i24 = 0; i24 < a.size(); i24++) {
                                if (i24 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i24));
                            }
                            yg7.s1(z49Var2.a).Y3.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            z49Var2.K = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                x89 x89Var = (x89) obj;
                ArrayList arrayList10 = x89Var.n;
                int d = x89Var.f.d(i);
                if (d == 0) {
                    w89 w89Var = x89Var.F;
                    if (w89Var != null) {
                        w89Var.k(s87.B1(((TLRPC.MessagePeerReaction) arrayList10.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList10.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (u89Var = x89Var.H) == null) {
                    return;
                }
                u89Var.d(x89Var.J);
                return;
        }
    }
}
