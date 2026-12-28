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
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dl4 implements ye9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dl4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ye9
    public final void f(int i, View view) {
        ni7 ni7Var;
        int i2;
        int i3;
        String str;
        ie ieVar;
        int i4;
        List list;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        hu8 hu8Var;
        byte b = this.a;
        int i7 = 3;
        int i8 = 0;
        boolean z3 = false;
        boolean z4 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ul4 ul4Var = (ul4) obj;
                if (view instanceof hna) {
                    ul4Var.e(i, view, ((hna) view).getMessage(), 0);
                    return;
                }
                if (view instanceof kna) {
                    ul4Var.e(i, view, ((kna) view).getMessage(), 0);
                    return;
                }
                if (view instanceof dna) {
                    ul4Var.e(i, view, ((dna) view).getMessage(), 0);
                    return;
                } else if (view instanceof qy2) {
                    ul4Var.e(i, view, ((qy2) view).getMessageObject(), 0);
                    return;
                } else {
                    if (view instanceof xi3) {
                        ul4Var.e(i, view, ((xi3) view).getMessage(), 0);
                        return;
                    }
                    return;
                }
            case 1:
                wl4 wl4Var = (wl4) obj;
                zn2 zn2Var = wl4Var.s1;
                ArrayList arrayList = ((wl4) wl4Var.m1.e).t1;
                ni7 ni7Var2 = i < arrayList.size() ? (ni7) arrayList.get(i) : null;
                boolean z5 = view instanceof xy0 ? ((xy0) view).e : false;
                zm3 zm3Var = (zm3) ((fi2) zn2Var.b).b;
                ArrayList arrayList2 = zm3Var.N2;
                ArrayList z0 = wl4.z0(zm3Var, ni7Var2, arrayList2, true, false);
                if (!z5) {
                    int size = z0.size() + (ni7Var2 != null ? ni7Var2.h.size() : 0);
                    if ((size > zm3Var.getMessagesController().r4.r1.f() && !zm3Var.getUserConfig().p()) || size > zm3Var.getMessagesController().r4.s1.f()) {
                        Context context = zm3Var.fragmentView.getContext();
                        i2 = ((e) zm3Var).currentAccount;
                        zm3Var.showDialog(new gb6(4, i2, null, context, zm3Var));
                        wl4Var.dismiss();
                        return;
                    }
                }
                if (ni7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = ni7Var2.j;
                    if (z5) {
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            ni7Var2.i.add((Long) arrayList2.get(i9));
                            ni7Var2.h.remove(arrayList2.get(i9));
                        }
                        ni7 ni7Var3 = ni7Var2;
                        hk4.H0(ni7Var3, ni7Var2.g, ni7Var2.b, ni7Var2.c, ni7Var2.n, ni7Var2.m, ni7Var2.h, ni7Var2.i, longSparseIntArray, false, false, true, true, false, zm3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView D3 = zm3Var.D3();
                        if (D3 != null) {
                            D3.k(longValue, 21, Integer.valueOf(arrayList2.size()), ni7Var3, null, null);
                        }
                        zm3Var = zm3Var;
                    } else {
                        ni7 ni7Var4 = ni7Var2;
                        if (z0.isEmpty()) {
                            ni7Var = ni7Var4;
                        } else {
                            for (int i10 = 0; i10 < z0.size(); i10++) {
                                ni7Var4.i.remove(z0.get(i10));
                            }
                            ni7Var4.h.addAll(z0);
                            ni7Var = ni7Var4;
                            hk4.H0(ni7Var, ni7Var4.g, ni7Var4.b, ni7Var4.c, ni7Var4.n, ni7Var4.m, ni7Var4.h, ni7Var4.i, longSparseIntArray, false, false, true, true, false, zm3Var, null);
                        }
                        zm3Var = zm3Var;
                        long longValue2 = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                        ni7 ni7Var5 = ni7Var;
                        UndoView D32 = zm3Var.D3();
                        if (D32 != null) {
                            D32.k(longValue2, 20, Integer.valueOf(z0.size()), ni7Var5, null, null);
                        }
                    }
                } else {
                    zm3Var.presentFragment(new hk4(null, z0));
                }
                zm3Var.H3(true);
                wl4Var.dismiss();
                return;
            case 2:
                cq4 cq4Var = (cq4) obj;
                Runnable runnable = ((up4) cq4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    cq4Var.c(false);
                    return;
                }
                return;
            case 3:
                is4 is4Var = (is4) obj;
                ArrayList arrayList3 = is4Var.a2;
                ArrayList arrayList4 = is4Var.c2;
                if (!(view instanceof qj5) || (i3 = (i - 1) - is4Var.l2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = fj3.n((cic) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((qj5) view).c(true, true);
                } else {
                    if (is4Var.b2.contains(Long.valueOf(n))) {
                        int i11 = -is4Var.w2;
                        is4Var.w2 = i11;
                        nm.F3(i11, view, null);
                        oy0.H.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = is4Var.q1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().b2(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            tub O0 = eVar.getMessagesController().O0(Long.valueOf(-n));
                            String M0 = pe2.V(O0) ? ki6.M0(2131750594, null) : ki6.M0(2131750595, null);
                            arrayList5.add(O0);
                            str = M0;
                        }
                        if (is4Var.x2 != n || System.currentTimeMillis() - is4Var.y2 > 1500) {
                            is4Var.x2 = n;
                            is4Var.y2 = System.currentTimeMillis();
                            n41 g = new u41(is4Var.e2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((qj5) view).c(false, true);
                }
                is4Var.Y0(true);
                is4Var.Z0();
                is4Var.U0(false);
                return;
            case 4:
                b25 b25Var = (b25) obj;
                byte b2 = b25Var.k1;
                ArrayList arrayList6 = b25Var.l1;
                ArrayList arrayList7 = b25Var.m1;
                HashSet hashSet = b25Var.n1;
                if (b25Var.Q1 || (view instanceof x15)) {
                    return;
                }
                if (i != 0) {
                    b25Var.T1 = false;
                    y15 y15Var = (y15) arrayList7.get(i - 1);
                    if (!hashSet.remove(Long.valueOf(y15Var.a))) {
                        if (hashSet.size() >= b25Var.o1) {
                            nm.F3(-3.0f, view, null);
                            try {
                                view.performHapticFeedback(3);
                            } catch (Throwable unused) {
                            }
                            String str2 = b25Var.p1;
                            if (str2 == null || (ieVar = b25Var.K1) == null) {
                                return;
                            }
                            new u41(ieVar, b25Var.K0).Q(R.raw.chats_infotip, 36, str2).j();
                            return;
                        }
                        hashSet.add(Long.valueOf(y15Var.a));
                        if (b2 == 0 && arrayList6.size() > 1 && hashSet.size() == arrayList6.size()) {
                            hashSet.clear();
                        }
                    }
                } else {
                    if (b2 != 0 && b25Var.o1 != Integer.MAX_VALUE) {
                        return;
                    }
                    if (b2 == 0) {
                        b25Var.T1 = hashSet.isEmpty() && !b25Var.T1;
                        hashSet.clear();
                    } else {
                        boolean z02 = b25Var.z0();
                        int size2 = arrayList7.size();
                        while (i8 < size2) {
                            Object obj2 = arrayList7.get(i8);
                            i8++;
                            Long valueOf = Long.valueOf(((y15) obj2).a);
                            if (z02) {
                                hashSet.remove(valueOf);
                            } else {
                                hashSet.add(valueOf);
                            }
                        }
                    }
                }
                b25Var.C0();
                return;
            case 5:
                rj5 rj5Var = (rj5) obj;
                if (rj5Var.getParentActivity() != null) {
                    if (i == rj5Var.n || i == 0) {
                        if (rj5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rj5Var.f.link));
                                u41.j(rj5Var).j();
                                return;
                            } catch (Exception e) {
                                tg4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != rj5Var.s) {
                        if (i == rj5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rj5Var.getParentActivity());
                            alertDialog$Builder.a.X = ki6.M0(2131745587, null);
                            alertDialog$Builder.a.V = ki6.M0(2131745584, null);
                            alertDialog$Builder.j(ki6.M0(2131745585, null), new s15((Object) rj5Var, (byte) 13));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            rj5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (rj5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", rj5Var.f.link);
                            rj5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131748752, null)), 500);
                            return;
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 6:
                ((ck5) obj).n0(i, view);
                return;
            case 7:
                gk5 gk5Var = (gk5) obj;
                if (i == gk5Var.b2) {
                    gk5Var.Z1.a.W0(true);
                    gk5Var.dismiss();
                    return;
                } else {
                    if (view instanceof kq6) {
                        kq6 kq6Var = (kq6) view;
                        if (gk5Var.Y1.contains(Long.valueOf(kq6Var.getUserId()))) {
                            return;
                        }
                        gk5Var.Z1.a.a1(kq6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 8:
                ((kz5) obj).m0(i, view);
                return;
            case 9:
                rk8 rk8Var = (rk8) obj;
                p48 p48Var = (p48) p48.a().get(i);
                rk8Var.Y0.setTypeface(p48Var.a);
                nf8 e3 = nf8.e(rk8Var.u1);
                String str3 = p48Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                n74 n74Var = rk8Var.w0;
                if (n74Var instanceof tge) {
                    ((tge) n74Var).setTypeface(p48Var);
                }
                rk8Var.v0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).q0(i, view);
                return;
            case 11:
                gb6 gb6Var = (gb6) obj;
                HashSet hashSet2 = gb6Var.s2;
                if (view instanceof lb) {
                    lb lbVar = (lb) view;
                    tub currentChannel = lbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    lbVar.r.a(hashSet2.contains(currentChannel), true);
                    gb6Var.r1();
                    return;
                }
                if (view instanceof qj5) {
                    if (gb6Var.S1 || !((i4 = gb6Var.b2) == 11 || i4 == 34)) {
                        qj5 qj5Var = (qj5) view;
                        Object object = qj5Var.getObject();
                        if (!qj5Var.S) {
                            if (hashSet2.contains(object)) {
                                hashSet2.remove(object);
                            } else {
                                hashSet2.add(object);
                            }
                            qj5Var.c(hashSet2.contains(object), true);
                            gb6Var.r1();
                            return;
                        }
                        if (object instanceof qzc) {
                            long j = ((qzc) object).id;
                            int i12 = -gb6Var.O2;
                            gb6Var.O2 = i12;
                            nm.F3(i12, qj5Var, null);
                            oy0.H.a();
                            String l = j >= 0 ? n6f.l(gj7.w1(gb6Var.a).b2(Long.valueOf(j))) : "";
                            boolean T3 = gj7.w1(gb6Var.a).T3();
                            ViewGroup viewGroup = gb6Var.b;
                            (T3 ? new u41((FrameLayout) viewGroup, gb6Var.K0).Q(R.raw.star_premium_2, 36, nm.X2(ki6.a0(null, null, 2131743209, l))) : new u41((FrameLayout) viewGroup, gb6Var.K0).K(R.raw.star_premium_2, nm.X2(ki6.a0(null, null, 2131743209, l)), ki6.M0(2131743208, null), new sa6(gb6Var, z3 ? 1 : 0))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 12:
            case 13:
                ((z67) obj).h(view);
                return;
            case 14:
                ((vc7) obj).onBackPressed();
                return;
            case 15:
                dd7 dd7Var = (dd7) obj;
                int i13 = dd7Var.M;
                if (i < i13 || i >= dd7Var.N) {
                    return;
                }
                xa7 xa7Var = (xa7) dd7Var.y.get(i - i13);
                if (xa7Var.J4()) {
                    if (dd7Var.l0(xa7Var)) {
                        return;
                    }
                    dd7Var.getOrCreateStoryViewer().J(dd7Var.getParentActivity(), xa7Var.l, leb.a(dd7Var.f));
                    return;
                }
                long E0 = xa7.E0(xa7Var.k);
                Bundle bundle = new Bundle();
                if (fj3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", xa7Var.j1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (dd7Var.getMessagesController().C(bundle, dd7Var, null, null)) {
                    dd7Var.presentFragment(new yv1(bundle));
                    return;
                }
                return;
            case 16:
                z38 z38Var = (z38) obj;
                z38Var.m3.accept(Integer.valueOf(z38Var.l3.b(i)));
                nf8 nf8Var = z38Var.l3;
                nf8Var.c.put(Integer.valueOf(nf8Var.f), Integer.valueOf(nf8Var.b(i)));
                nf8Var.e = true;
                return;
            case 17:
                bjb bjbVar = (bjb) obj;
                p48 p48Var2 = (p48) p48.a().get(i);
                bjbVar.P0.setTypeface(p48Var2.a);
                nf8 e4 = nf8.e(bjbVar.l1);
                String str4 = p48Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                n74 n74Var2 = bjbVar.n0;
                if (n74Var2 instanceof tge) {
                    ((tge) n74Var2).setTypeface(p48Var2);
                }
                bjbVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).A0(i, view);
                return;
            case 19:
                tc8 tc8Var = (tc8) obj;
                tc8Var.a(i, true);
                ec8 ec8Var = tc8Var.h;
                if (ec8Var != null) {
                    ec8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                sh8 sh8Var = (sh8) obj;
                ArrayList arrayList8 = sh8Var.n;
                ArrayList arrayList9 = sh8Var.f;
                lu6 lu6Var = sh8Var.N;
                if (lu6Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    list = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str5 = (String) arrayList8.get(i);
                            rh8 rh8Var = sh8Var.x0;
                            if (rh8Var != null) {
                                rh8Var.j0(str5);
                                return;
                            }
                            sh8Var.T.getSearchField().setText(str5);
                            sh8Var.T.getSearchField().setSelection(str5.length());
                            sh8Var.o0(sh8Var.T.getSearchField());
                            return;
                        }
                        if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sh8Var.getParentActivity());
                            alertDialog$Builder2.a.V = ki6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = ki6.M0(2131751984, null);
                            alertDialog$Builder2.j(ki6.M0(2131752022, null), new lh8(sh8Var, z4 ? 1 : 0));
                            alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                            ze zeVar = alertDialog$Builder2.a;
                            sh8Var.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    ly4 ly4Var = lu6Var.f;
                    list = ly4Var != null ? new dz4(Collections.EMPTY_LIST, ly4Var.e, lu6Var.g) : new ArrayList(lu6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                r7 r7Var = sh8Var.T;
                if (r7Var != null) {
                    nm.x1(r7Var.getSearchField());
                }
                if (sh8Var.c0) {
                    sh8Var.n0(view, list.get(i));
                    return;
                }
                byte b3 = sh8Var.X;
                if (b3 == 1 || b3 == 3) {
                    i5 = 1;
                } else {
                    if (b3 != 2) {
                        i7 = 10;
                        if (b3 != 10) {
                            if (sh8Var.Y == null) {
                                i7 = 4;
                            } else {
                                i5 = 0;
                            }
                        }
                    }
                    i5 = i7;
                }
                PhotoViewer.s0().U1(null, sh8Var, null);
                PhotoViewer s0 = PhotoViewer.s0();
                int i14 = sh8Var.L;
                boolean z6 = sh8Var.M;
                s0.h = i14;
                s0.n = z6;
                PhotoViewer.s0().p1(list, i, i5, sh8Var.p0, sh8Var.B0, sh8Var.Y);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!photoViewer.j7.isEmpty() && (i6 = photoViewer.R4) >= 0 && i6 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof ou6) {
                        ((ou6) obj3).s = photoViewer.m0();
                    }
                }
                photoViewer.m5 = true;
                int indexOf = photoViewer.j7.indexOf(view.getTag());
                if (indexOf >= 0) {
                    photoViewer.R4 = -1;
                    photoViewer.L1(indexOf);
                }
                photoViewer.m5 = false;
                return;
            case 22:
                iq8 iq8Var = (iq8) obj;
                boolean[] zArr = iq8Var.x;
                if (i == iq8Var.s0) {
                    iq8Var.p0();
                    return;
                }
                if (view instanceof xfe) {
                    xfe xfeVar = (xfe) view;
                    boolean z7 = iq8Var.P;
                    enb enbVar = iq8Var.U;
                    if (enbVar != null) {
                        enbVar.f();
                    }
                    if (iq8Var.M) {
                        int i15 = -iq8Var.S;
                        iq8Var.S = i15;
                        nm.F3(i15, xfeVar, null);
                        oy0.H.a();
                        return;
                    }
                    if (i == iq8Var.v0) {
                        z = !iq8Var.K;
                        iq8Var.K = z;
                    } else {
                        int i16 = iq8Var.y0;
                        if (i == i16) {
                            z = !iq8Var.L;
                            iq8Var.L = z;
                        } else {
                            if (i == iq8Var.z0) {
                                z2 = !iq8Var.N;
                                iq8Var.N = z2;
                                iq8Var.D0();
                                int i17 = iq8Var.y0;
                                if (i17 >= 0 && i16 < 0) {
                                    iq8Var.b.i(i17);
                                } else if (i16 >= 0 && i17 < 0) {
                                    iq8Var.b.s(i16);
                                }
                            } else if (i == iq8Var.w0) {
                                boolean z8 = iq8Var.O;
                                z2 = !z8;
                                iq8Var.O = z2;
                                if (!z8 && iq8Var.P) {
                                    int i18 = iq8Var.n0;
                                    iq8Var.P = false;
                                    iq8Var.D0();
                                    kg9 N = iq8Var.c.N(iq8Var.x0);
                                    if (N != null) {
                                        ((xfe) N.a).setChecked(false);
                                    } else {
                                        iq8Var.b.g(iq8Var.x0);
                                    }
                                    iq8Var.b.q(i18, 2);
                                }
                            } else {
                                if (iq8Var.R != 0) {
                                    return;
                                }
                                z = !iq8Var.P;
                                iq8Var.P = z;
                                int i19 = iq8Var.n0;
                                iq8Var.D0();
                                boolean z9 = iq8Var.P;
                                gq8 gq8Var = iq8Var.b;
                                if (z9) {
                                    gq8Var.p(iq8Var.n0, 2);
                                } else {
                                    gq8Var.q(i19, 2);
                                }
                                if (iq8Var.P && iq8Var.O) {
                                    iq8Var.O = false;
                                    kg9 N2 = iq8Var.c.N(iq8Var.w0);
                                    if (N2 != null) {
                                        ((xfe) N2.a).setChecked(false);
                                    } else {
                                        iq8Var.b.g(iq8Var.w0);
                                    }
                                }
                                if (iq8Var.P) {
                                    int i20 = 0;
                                    boolean z10 = false;
                                    while (i20 < zArr.length) {
                                        if (z10) {
                                            zArr[i20] = false;
                                        } else if (zArr[i20]) {
                                            z10 = true;
                                        }
                                        i20++;
                                        z10 = z10;
                                    }
                                }
                            }
                            z = z2;
                        }
                    }
                    if (iq8Var.Q && !iq8Var.P) {
                        iq8Var.c.getChildCount();
                        iq8Var.h.a();
                    }
                    for (int i21 = iq8Var.r0; i21 < iq8Var.r0 + iq8Var.H; i21++) {
                        kg9 N3 = iq8Var.c.N(i21);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof lq8) {
                                lq8 lq8Var = (lq8) view2;
                                lq8Var.n(iq8Var.P, true);
                                lq8Var.r.a(zArr[i21 - iq8Var.r0], z7);
                                if (lq8Var.getTop() > nm.M(40.0f) && i == iq8Var.x0 && !iq8Var.Q) {
                                    iq8Var.h.c(lq8Var.getCheckBox());
                                    iq8Var.Q = true;
                                }
                            }
                        }
                    }
                    xfeVar.setChecked(z);
                    iq8Var.s0();
                    return;
                }
                return;
            case 23:
                ((PremiumPreviewFragment) obj).B0(i, view);
                return;
            case 24:
                fu8 fu8Var = (fu8) obj;
                PremiumPreviewFragment premiumPreviewFragment = fu8Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                du8 du8Var = fu8Var.e;
                if (view.isEnabled() && (view instanceof ru8)) {
                    ru8 ru8Var = (ru8) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(ru8Var.getTier());
                    premiumPreviewFragment.G0(true);
                    ru8Var.c(true, true);
                    for (int i22 = 0; i22 < du8Var.getChildCount(); i22++) {
                        View childAt = du8Var.getChildAt(i22);
                        if (childAt instanceof ru8) {
                            ru8 ru8Var2 = (ru8) childAt;
                            if (ru8Var2.getTier() != ru8Var.getTier()) {
                                ru8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < du8Var.getHiddenChildCount(); i23++) {
                        View Z = du8Var.Z(i23);
                        if (Z instanceof ru8) {
                            ru8 ru8Var3 = (ru8) Z;
                            if (ru8Var3.getTier() != ru8Var.getTier()) {
                                ru8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < du8Var.getCachedChildCount(); i24++) {
                        View S = du8Var.S(i24);
                        if (S instanceof ru8) {
                            ru8 ru8Var4 = (ru8) S;
                            if (ru8Var4.getTier() != ru8Var.getTier()) {
                                ru8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < du8Var.getAttachedScrapChildCount(); i25++) {
                        View R = du8Var.R(i25);
                        if (R instanceof ru8) {
                            ru8 ru8Var5 = (ru8) R;
                            if (ru8Var5.getTier() != ru8Var.getTier()) {
                                ru8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((hu8Var = premiumPreviewFragment.f) == null || hu8Var.a.months >= ((hu8) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        r14 = false;
                    }
                    nm.W3(frameLayout, r14);
                    return;
                }
                return;
            case 25:
                ft8 ft8Var = (ft8) obj;
                if (view != null) {
                    ft8Var.I1(view, true);
                    ft8Var.o3 = false;
                    ft8Var.C0(0, view.getTop() - ((ft8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), nm.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                gw8 gw8Var = (gw8) obj;
                boolean z11 = gw8Var.H;
                if (i == gw8Var.x) {
                    ze zeVar2 = qk.L(gw8Var.getParentActivity(), ki6.M0(2131747478, null), ki6.M0(2131747479, null), ki6.M0(2131751521, null), new yt6((Object) gw8Var, (byte) 14), null).a;
                    zeVar2.show();
                    zeVar2.i();
                    return;
                }
                if (i != gw8Var.f) {
                    if (i < gw8Var.r || i >= gw8Var.s) {
                        return;
                    }
                    if (z11 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", gw8Var.getMessagesController().C0.keyAt(i - gw8Var.r));
                    gw8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z11 != 1) {
                    Bundle m = du2.m("isNeverShare", true);
                    if (z11 == 2) {
                        m.putInt("chatAddType", 2);
                    }
                    jj5 jj5Var = new jj5(m);
                    jj5Var.x = new ew8(gw8Var);
                    gw8Var.presentFragment(jj5Var);
                    return;
                }
                kj3 kj3Var = new kj3(null);
                kj3Var.d = new Paint();
                kj3Var.f = new jj3[2];
                kj3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                zm3 zm3Var2 = new zm3(bundle3);
                kj3Var.a = zm3Var2;
                zm3Var2.H2 = new gj3(kj3Var);
                zm3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                kj3Var.b = contactsActivity;
                contactsActivity.Y = new gj3(kj3Var);
                contactsActivity.onFragmentCreate();
                gw8Var.presentFragment(kj3Var);
                return;
            case 28:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).V2(i);
                return;
            default:
                ((ProxyListActivity) obj).o0(i, view);
                return;
        }
    }
}
