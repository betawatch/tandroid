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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah4 implements o79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ah4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o79
    public final void f(int i, View view) {
        xc7 xc7Var;
        int i2;
        int i3;
        String str;
        ke keVar;
        int i4;
        List list;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        ao8 ao8Var;
        byte b = this.a;
        int i7 = 3;
        int i8 = 0;
        boolean z3 = false;
        boolean z4 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                oh4 oh4Var = (oh4) obj;
                if (view instanceof aea) {
                    oh4Var.e(i, view, ((aea) view).getMessage(), 0);
                    return;
                }
                if (view instanceof dea) {
                    oh4Var.e(i, view, ((dea) view).getMessage(), 0);
                    return;
                }
                if (view instanceof wda) {
                    oh4Var.e(i, view, ((wda) view).getMessage(), 0);
                    return;
                } else if (view instanceof ew2) {
                    oh4Var.e(i, view, ((ew2) view).getMessageObject(), 0);
                    return;
                } else {
                    if (view instanceof fg3) {
                        oh4Var.e(i, view, ((fg3) view).getMessage(), 0);
                        return;
                    }
                    return;
                }
            case 1:
                qh4 qh4Var = (qh4) obj;
                ql2 ql2Var = qh4Var.s1;
                ArrayList arrayList = ((qh4) qh4Var.m1.e).t1;
                xc7 xc7Var2 = i < arrayList.size() ? (xc7) arrayList.get(i) : null;
                boolean z5 = view instanceof hy0 ? ((hy0) view).e : false;
                dk3 dk3Var = (dk3) ((yf2) ql2Var.b).b;
                ArrayList arrayList2 = dk3Var.N2;
                ArrayList z0 = qh4.z0(dk3Var, xc7Var2, arrayList2, true, false);
                if (!z5) {
                    int size = z0.size() + (xc7Var2 != null ? xc7Var2.h.size() : 0);
                    if ((size > dk3Var.getMessagesController().r4.t1.f() && !dk3Var.getUserConfig().p()) || size > dk3Var.getMessagesController().r4.u1.f()) {
                        Context context = dk3Var.fragmentView.getContext();
                        i2 = ((e) dk3Var).currentAccount;
                        dk3Var.showDialog(new u56(4, i2, null, context, dk3Var));
                        qh4Var.dismiss();
                        return;
                    }
                }
                if (xc7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = xc7Var2.j;
                    if (z5) {
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            xc7Var2.i.add((Long) arrayList2.get(i9));
                            xc7Var2.h.remove(arrayList2.get(i9));
                        }
                        xc7 xc7Var3 = xc7Var2;
                        fg4.H0(xc7Var3, xc7Var2.g, xc7Var2.b, xc7Var2.c, xc7Var2.n, xc7Var2.m, xc7Var2.h, xc7Var2.i, longSparseIntArray, false, false, true, true, false, dk3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView D3 = dk3Var.D3();
                        if (D3 != null) {
                            D3.k(longValue, 21, Integer.valueOf(arrayList2.size()), xc7Var3, null, null);
                        }
                        dk3Var = dk3Var;
                    } else {
                        xc7 xc7Var4 = xc7Var2;
                        if (z0.isEmpty()) {
                            xc7Var = xc7Var4;
                        } else {
                            for (int i10 = 0; i10 < z0.size(); i10++) {
                                xc7Var4.i.remove(z0.get(i10));
                            }
                            xc7Var4.h.addAll(z0);
                            xc7Var = xc7Var4;
                            fg4.H0(xc7Var, xc7Var4.g, xc7Var4.b, xc7Var4.c, xc7Var4.n, xc7Var4.m, xc7Var4.h, xc7Var4.i, longSparseIntArray, false, false, true, true, false, dk3Var, null);
                        }
                        dk3Var = dk3Var;
                        long longValue2 = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                        xc7 xc7Var5 = xc7Var;
                        UndoView D32 = dk3Var.D3();
                        if (D32 != null) {
                            D32.k(longValue2, 20, Integer.valueOf(z0.size()), xc7Var5, null, null);
                        }
                    }
                } else {
                    dk3Var.presentFragment(new fg4(null, z0));
                }
                dk3Var.H3(true);
                qh4Var.dismiss();
                return;
            case 2:
                xl4 xl4Var = (xl4) obj;
                Runnable runnable = ((pl4) xl4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    xl4Var.c(false);
                    return;
                }
                return;
            case 3:
                bo4 bo4Var = (bo4) obj;
                ArrayList arrayList3 = bo4Var.a2;
                ArrayList arrayList4 = bo4Var.c2;
                if (!(view instanceof xe5) || (i3 = (i - 1) - bo4Var.l2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = pth.n((ylc) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((xe5) view).c(true, true);
                } else {
                    if (bo4Var.b2.contains(Long.valueOf(n))) {
                        int i11 = -bo4Var.w2;
                        bo4Var.w2 = i11;
                        pm.F3(i11, view, null);
                        yx0.H.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = bo4Var.q1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().b2(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            jlb O0 = eVar.getMessagesController().O0(Long.valueOf(-n));
                            String M0 = lc2.V(O0) ? md6.M0(2131750594, null) : md6.M0(2131750595, null);
                            arrayList5.add(O0);
                            str = M0;
                        }
                        if (bo4Var.x2 != n || System.currentTimeMillis() - bo4Var.y2 > 1500) {
                            bo4Var.x2 = n;
                            bo4Var.y2 = System.currentTimeMillis();
                            w31 g = new d41(bo4Var.e2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((xe5) view).c(false, true);
                }
                bo4Var.Y0(true);
                bo4Var.Z0();
                bo4Var.U0(false);
                return;
            case 4:
                sx4 sx4Var = (sx4) obj;
                byte b2 = sx4Var.k1;
                ArrayList arrayList6 = sx4Var.l1;
                ArrayList arrayList7 = sx4Var.m1;
                HashSet hashSet = sx4Var.n1;
                if (sx4Var.Q1 || (view instanceof ox4)) {
                    return;
                }
                if (i != 0) {
                    sx4Var.T1 = false;
                    px4 px4Var = (px4) arrayList7.get(i - 1);
                    if (!hashSet.remove(Long.valueOf(px4Var.a))) {
                        if (hashSet.size() >= sx4Var.o1) {
                            pm.F3(-3.0f, view, null);
                            try {
                                view.performHapticFeedback(3);
                            } catch (Throwable unused) {
                            }
                            String str2 = sx4Var.p1;
                            if (str2 == null || (keVar = sx4Var.K1) == null) {
                                return;
                            }
                            new d41(keVar, sx4Var.K0).Q(R.raw.chats_infotip, 36, str2).j();
                            return;
                        }
                        hashSet.add(Long.valueOf(px4Var.a));
                        if (b2 == 0 && arrayList6.size() > 1 && hashSet.size() == arrayList6.size()) {
                            hashSet.clear();
                        }
                    }
                } else {
                    if (b2 != 0 && sx4Var.o1 != Integer.MAX_VALUE) {
                        return;
                    }
                    if (b2 == 0) {
                        sx4Var.T1 = hashSet.isEmpty() && !sx4Var.T1;
                        hashSet.clear();
                    } else {
                        boolean z02 = sx4Var.z0();
                        int size2 = arrayList7.size();
                        while (i8 < size2) {
                            Object obj2 = arrayList7.get(i8);
                            i8++;
                            Long valueOf = Long.valueOf(((px4) obj2).a);
                            if (z02) {
                                hashSet.remove(valueOf);
                            } else {
                                hashSet.add(valueOf);
                            }
                        }
                    }
                }
                sx4Var.C0();
                return;
            case 5:
                ye5 ye5Var = (ye5) obj;
                if (ye5Var.getParentActivity() != null) {
                    if (i == ye5Var.n || i == 0) {
                        if (ye5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ye5Var.f.link));
                                d41.j(ye5Var).j();
                                return;
                            } catch (Exception e) {
                                xc4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != ye5Var.s) {
                        if (i == ye5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ye5Var.getParentActivity());
                            alertDialog$Builder.a.X = md6.M0(2131745554, null);
                            alertDialog$Builder.a.V = md6.M0(2131745551, null);
                            alertDialog$Builder.j(md6.M0(2131745552, null), new ix4((Object) ye5Var, (byte) 13));
                            alertDialog$Builder.g(md6.M0(2131752532, null), null);
                            ye5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (ye5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", ye5Var.f.link);
                            ye5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, md6.M0(2131748752, null)), 500);
                            return;
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 6:
                ((gf5) obj).l0(i, view);
                return;
            case 7:
                kf5 kf5Var = (kf5) obj;
                if (i == kf5Var.b2) {
                    kf5Var.Z1.a.W0(true);
                    kf5Var.dismiss();
                    return;
                } else {
                    if (view instanceof il6) {
                        il6 il6Var = (il6) view;
                        if (kf5Var.Y1.contains(Long.valueOf(il6Var.getUserId()))) {
                            return;
                        }
                        kf5Var.Z1.a.a1(il6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 8:
                ((zt5) obj).k0(i, view);
                return;
            case 9:
                ue8 ue8Var = (ue8) obj;
                iz7 iz7Var = (iz7) iz7.a().get(i);
                ue8Var.Y0.setTypeface(iz7Var.a);
                r98 e3 = r98.e(ue8Var.u1);
                String str3 = iz7Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                y34 y34Var = ue8Var.w0;
                if (y34Var instanceof wse) {
                    ((wse) y34Var).setTypeface(iz7Var);
                }
                ue8Var.v0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).j0(i, view);
                return;
            case 11:
                u56 u56Var = (u56) obj;
                HashSet hashSet2 = u56Var.s2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    jlb currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    u56Var.r1();
                    return;
                }
                if (view instanceof xe5) {
                    if (u56Var.S1 || !((i4 = u56Var.b2) == 11 || i4 == 34)) {
                        xe5 xe5Var = (xe5) view;
                        Object object = xe5Var.getObject();
                        if (!xe5Var.S) {
                            if (hashSet2.contains(object)) {
                                hashSet2.remove(object);
                            } else {
                                hashSet2.add(object);
                            }
                            xe5Var.c(hashSet2.contains(object), true);
                            u56Var.r1();
                            return;
                        }
                        if (object instanceof w8d) {
                            long j = ((w8d) object).id;
                            int i12 = -u56Var.O2;
                            u56Var.O2 = i12;
                            pm.F3(i12, xe5Var, null);
                            yx0.H.a();
                            String l = j >= 0 ? hif.l(rd7.w1(u56Var.a).b2(Long.valueOf(j))) : "";
                            boolean R3 = rd7.w1(u56Var.a).R3();
                            ViewGroup viewGroup = u56Var.b;
                            (R3 ? new d41((FrameLayout) viewGroup, u56Var.K0).Q(R.raw.star_premium_2, 36, pm.X2(md6.a0(null, null, 2131743111, l))) : new d41((FrameLayout) viewGroup, u56Var.K0).K(R.raw.star_premium_2, pm.X2(md6.a0(null, null, 2131743111, l)), md6.M0(2131743110, null), new h56(u56Var, z3 ? 1 : 0))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 12:
            case 13:
                ((a27) obj).i(view);
                return;
            case 14:
                ((h77) obj).onBackPressed();
                return;
            case 15:
                o77 o77Var = (o77) obj;
                int i13 = o77Var.M;
                if (i < i13 || i >= o77Var.N) {
                    return;
                }
                n57 n57Var = (n57) o77Var.y.get(i - i13);
                if (n57Var.K4()) {
                    if (o77Var.j0(n57Var)) {
                        return;
                    }
                    o77Var.getOrCreateStoryViewer().J(o77Var.getParentActivity(), n57Var.l, w3b.a(o77Var.f));
                    return;
                }
                long E0 = n57.E0(n57Var.k);
                Bundle bundle = new Bundle();
                if (pth.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", n57Var.j1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (o77Var.getMessagesController().C(bundle, o77Var, null, null)) {
                    o77Var.presentFragment(new ku1(bundle));
                    return;
                }
                return;
            case 16:
                sy7 sy7Var = (sy7) obj;
                sy7Var.m3.accept(Integer.valueOf(sy7Var.l3.b(i)));
                r98 r98Var = sy7Var.l3;
                r98Var.c.put(Integer.valueOf(r98Var.f), Integer.valueOf(r98Var.b(i)));
                r98Var.e = true;
                return;
            case 17:
                j8b j8bVar = (j8b) obj;
                iz7 iz7Var2 = (iz7) iz7.a().get(i);
                j8bVar.P0.setTypeface(iz7Var2.a);
                r98 e4 = r98.e(j8bVar.l1);
                String str4 = iz7Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                y34 y34Var2 = j8bVar.n0;
                if (y34Var2 instanceof wse) {
                    ((wse) y34Var2).setTypeface(iz7Var2);
                }
                j8bVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).A0(i, view);
                return;
            case 19:
                c78 c78Var = (c78) obj;
                c78Var.a(i, true);
                q68 q68Var = c78Var.h;
                if (q68Var != null) {
                    q68Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                wb8 wb8Var = (wb8) obj;
                ArrayList arrayList8 = wb8Var.n;
                ArrayList arrayList9 = wb8Var.f;
                mp6 mp6Var = wb8Var.N;
                if (mp6Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    list = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str5 = (String) arrayList8.get(i);
                            vb8 vb8Var = wb8Var.x0;
                            if (vb8Var != null) {
                                vb8Var.Q(str5);
                                return;
                            }
                            wb8Var.T.getSearchField().setText(str5);
                            wb8Var.T.getSearchField().setSelection(str5.length());
                            wb8Var.m0(wb8Var.T.getSearchField());
                            return;
                        }
                        if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wb8Var.getParentActivity());
                            alertDialog$Builder2.a.V = md6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = md6.M0(2131751984, null);
                            alertDialog$Builder2.j(md6.M0(2131752022, null), new pb8(wb8Var, z4 ? 1 : 0));
                            alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                            bf bfVar = alertDialog$Builder2.a;
                            wb8Var.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                fwe.X(textView, eve.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    cu4 cu4Var = mp6Var.f;
                    list = cu4Var != null ? new uu4(Collections.EMPTY_LIST, cu4Var.e, mp6Var.g) : new ArrayList(mp6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                t7 t7Var = wb8Var.T;
                if (t7Var != null) {
                    pm.x1(t7Var.getSearchField());
                }
                if (wb8Var.c0) {
                    wb8Var.l0(view, list.get(i));
                    return;
                }
                byte b3 = wb8Var.X;
                if (b3 == 1 || b3 == 3) {
                    i5 = 1;
                } else {
                    if (b3 != 2) {
                        i7 = 10;
                        if (b3 != 10) {
                            if (wb8Var.Y == null) {
                                i7 = 4;
                            } else {
                                i5 = 0;
                            }
                        }
                    }
                    i5 = i7;
                }
                PhotoViewer.s0().U1(null, wb8Var, null);
                PhotoViewer s0 = PhotoViewer.s0();
                int i14 = wb8Var.L;
                boolean z6 = wb8Var.M;
                s0.h = i14;
                s0.n = z6;
                PhotoViewer.s0().p1(list, i, i5, wb8Var.p0, wb8Var.B0, wb8Var.Y);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (!photoViewer.j7.isEmpty() && (i6 = photoViewer.R4) >= 0 && i6 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof pp6) {
                        ((pp6) obj3).s = photoViewer.m0();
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
                gk8 gk8Var = (gk8) obj;
                boolean[] zArr = gk8Var.x;
                if (i == gk8Var.s0) {
                    gk8Var.n0();
                    return;
                }
                if (view instanceof ase) {
                    ase aseVar = (ase) view;
                    boolean z7 = gk8Var.P;
                    tcb tcbVar = gk8Var.U;
                    if (tcbVar != null) {
                        tcbVar.f();
                    }
                    if (gk8Var.M) {
                        int i15 = -gk8Var.S;
                        gk8Var.S = i15;
                        pm.F3(i15, aseVar, null);
                        yx0.H.a();
                        return;
                    }
                    if (i == gk8Var.v0) {
                        z = !gk8Var.K;
                        gk8Var.K = z;
                    } else {
                        int i16 = gk8Var.y0;
                        if (i == i16) {
                            z = !gk8Var.L;
                            gk8Var.L = z;
                        } else {
                            if (i == gk8Var.z0) {
                                z2 = !gk8Var.N;
                                gk8Var.N = z2;
                                gk8Var.D0();
                                int i17 = gk8Var.y0;
                                if (i17 >= 0 && i16 < 0) {
                                    gk8Var.b.i(i17);
                                } else if (i16 >= 0 && i17 < 0) {
                                    gk8Var.b.s(i16);
                                }
                            } else if (i == gk8Var.w0) {
                                boolean z8 = gk8Var.O;
                                z2 = !z8;
                                gk8Var.O = z2;
                                if (!z8 && gk8Var.P) {
                                    int i18 = gk8Var.n0;
                                    gk8Var.P = false;
                                    gk8Var.D0();
                                    z89 N = gk8Var.c.N(gk8Var.x0);
                                    if (N != null) {
                                        ((ase) N.a).setChecked(false);
                                    } else {
                                        gk8Var.b.g(gk8Var.x0);
                                    }
                                    gk8Var.b.q(i18, 2);
                                }
                            } else {
                                if (gk8Var.R != 0) {
                                    return;
                                }
                                z = !gk8Var.P;
                                gk8Var.P = z;
                                int i19 = gk8Var.n0;
                                gk8Var.D0();
                                boolean z9 = gk8Var.P;
                                st stVar = gk8Var.b;
                                if (z9) {
                                    stVar.p(gk8Var.n0, 2);
                                } else {
                                    stVar.q(i19, 2);
                                }
                                if (gk8Var.P && gk8Var.O) {
                                    gk8Var.O = false;
                                    z89 N2 = gk8Var.c.N(gk8Var.w0);
                                    if (N2 != null) {
                                        ((ase) N2.a).setChecked(false);
                                    } else {
                                        gk8Var.b.g(gk8Var.w0);
                                    }
                                }
                                if (gk8Var.P) {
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
                    if (gk8Var.Q && !gk8Var.P) {
                        gk8Var.c.getChildCount();
                        gk8Var.h.a();
                    }
                    for (int i21 = gk8Var.r0; i21 < gk8Var.r0 + gk8Var.H; i21++) {
                        z89 N3 = gk8Var.c.N(i21);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof jk8) {
                                jk8 jk8Var = (jk8) view2;
                                jk8Var.n(gk8Var.P, true);
                                jk8Var.r.a(zArr[i21 - gk8Var.r0], z7);
                                if (jk8Var.getTop() > pm.M(40.0f) && i == gk8Var.x0 && !gk8Var.Q) {
                                    gk8Var.h.c(jk8Var.getCheckBox());
                                    gk8Var.Q = true;
                                }
                            }
                        }
                    }
                    aseVar.setChecked(z);
                    gk8Var.s0();
                    return;
                }
                return;
            case 23:
                ((PremiumPreviewFragment) obj).B0(i, view);
                return;
            case 24:
                yn8 yn8Var = (yn8) obj;
                PremiumPreviewFragment premiumPreviewFragment = yn8Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                wn8 wn8Var = yn8Var.e;
                if (view.isEnabled() && (view instanceof io8)) {
                    io8 io8Var = (io8) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(io8Var.getTier());
                    premiumPreviewFragment.G0(true);
                    io8Var.c(true, true);
                    for (int i22 = 0; i22 < wn8Var.getChildCount(); i22++) {
                        View childAt = wn8Var.getChildAt(i22);
                        if (childAt instanceof io8) {
                            io8 io8Var2 = (io8) childAt;
                            if (io8Var2.getTier() != io8Var.getTier()) {
                                io8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < wn8Var.getHiddenChildCount(); i23++) {
                        View Z = wn8Var.Z(i23);
                        if (Z instanceof io8) {
                            io8 io8Var3 = (io8) Z;
                            if (io8Var3.getTier() != io8Var.getTier()) {
                                io8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < wn8Var.getCachedChildCount(); i24++) {
                        View S = wn8Var.S(i24);
                        if (S instanceof io8) {
                            io8 io8Var4 = (io8) S;
                            if (io8Var4.getTier() != io8Var.getTier()) {
                                io8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < wn8Var.getAttachedScrapChildCount(); i25++) {
                        View R = wn8Var.R(i25);
                        if (R instanceof io8) {
                            io8 io8Var5 = (io8) R;
                            if (io8Var5.getTier() != io8Var.getTier()) {
                                io8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((ao8Var = premiumPreviewFragment.f) == null || ao8Var.a.months >= ((ao8) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        r14 = false;
                    }
                    pm.W3(frameLayout, r14);
                    return;
                }
                return;
            case 25:
                an8 an8Var = (an8) obj;
                if (view != null) {
                    an8Var.I1(view, true);
                    an8Var.o3 = false;
                    an8Var.C0(0, view.getTop() - ((an8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), pm.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                up8 up8Var = (up8) obj;
                boolean z11 = up8Var.H;
                if (i == up8Var.x) {
                    bf bfVar2 = sk.L(up8Var.getParentActivity(), md6.M0(2131747445, null), md6.M0(2131747446, null), md6.M0(2131751521, null), new ph6((Object) up8Var, (byte) 18), null).a;
                    bfVar2.show();
                    bfVar2.i();
                    return;
                }
                if (i != up8Var.f) {
                    if (i < up8Var.r || i >= up8Var.s) {
                        return;
                    }
                    if (z11 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", up8Var.getMessagesController().C0.keyAt(i - up8Var.r));
                    up8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z11 != 1) {
                    Bundle m = sr2.m("isNeverShare", true);
                    if (z11 == 2) {
                        m.putInt("chatAddType", 2);
                    }
                    qe5 qe5Var = new qe5(m);
                    qe5Var.x = new tp8(up8Var);
                    up8Var.presentFragment(qe5Var);
                    return;
                }
                rg3 rg3Var = new rg3(null);
                rg3Var.d = new Paint();
                rg3Var.f = new qg3[2];
                rg3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                dk3 dk3Var2 = new dk3(bundle3);
                rg3Var.a = dk3Var2;
                dk3Var2.H2 = new ng3(rg3Var);
                dk3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                rg3Var.b = contactsActivity;
                contactsActivity.Y = new ng3(rg3Var);
                contactsActivity.onFragmentCreate();
                up8Var.presentFragment(rg3Var);
                return;
            case 28:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).V2(i);
                return;
            default:
                ((ProxyListActivity) obj).m0(i, view);
                return;
        }
    }
}
