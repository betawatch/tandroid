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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp4 implements in9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cp4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in9
    public final void d(int i, View view) {
        ip7 ip7Var;
        int i2;
        int i3;
        String str;
        me meVar;
        int i4;
        List list;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        x19 x19Var;
        byte b = this.a;
        int i7 = 3;
        int i8 = 0;
        boolean z3 = false;
        boolean z4 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                vp4 vp4Var = (vp4) obj;
                if (view instanceof zwa) {
                    vp4Var.e(i, view, ((zwa) view).getMessage(), 0);
                    return;
                }
                if (view instanceof cxa) {
                    vp4Var.e(i, view, ((cxa) view).getMessage(), 0);
                    return;
                }
                if (view instanceof vwa) {
                    vp4Var.e(i, view, ((vwa) view).getMessage(), 0);
                    return;
                } else if (view instanceof r13) {
                    vp4Var.e(i, view, ((r13) view).getMessageObject(), 0);
                    return;
                } else {
                    if (view instanceof am3) {
                        vp4Var.e(i, view, ((am3) view).getMessage(), 0);
                        return;
                    }
                    return;
                }
            case 1:
                xp4 xp4Var = (xp4) obj;
                uq2 uq2Var = xp4Var.s1;
                ArrayList arrayList = ((xp4) xp4Var.m1.e).t1;
                ip7 ip7Var2 = i < arrayList.size() ? (ip7) arrayList.get(i) : null;
                boolean z5 = view instanceof b01 ? ((b01) view).e : false;
                eq3 eq3Var = (eq3) ((zk2) uq2Var.b).b;
                ArrayList arrayList2 = eq3Var.N2;
                ArrayList z0 = xp4.z0(eq3Var, ip7Var2, arrayList2, true, false);
                if (!z5) {
                    int size = z0.size() + (ip7Var2 != null ? ip7Var2.h.size() : 0);
                    if ((size > eq3Var.getMessagesController().r4.q1.f() && !eq3Var.getUserConfig().p()) || size > eq3Var.getMessagesController().r4.r1.f()) {
                        Context context = eq3Var.fragmentView.getContext();
                        i2 = ((e) eq3Var).currentAccount;
                        eq3Var.showDialog(new ph6(4, i2, null, context, eq3Var));
                        xp4Var.dismiss();
                        return;
                    }
                }
                if (ip7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = ip7Var2.j;
                    if (z5) {
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            ip7Var2.i.add((Long) arrayList2.get(i9));
                            ip7Var2.h.remove(arrayList2.get(i9));
                        }
                        ip7 ip7Var3 = ip7Var2;
                        eo4.H0(ip7Var3, ip7Var2.g, ip7Var2.b, ip7Var2.c, ip7Var2.n, ip7Var2.m, ip7Var2.h, ip7Var2.i, longSparseIntArray, false, false, true, true, false, eq3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView D3 = eq3Var.D3();
                        if (D3 != null) {
                            D3.k(longValue, 21, Integer.valueOf(arrayList2.size()), ip7Var3, null, null);
                        }
                        eq3Var = eq3Var;
                    } else {
                        ip7 ip7Var4 = ip7Var2;
                        if (z0.isEmpty()) {
                            ip7Var = ip7Var4;
                        } else {
                            for (int i10 = 0; i10 < z0.size(); i10++) {
                                ip7Var4.i.remove(z0.get(i10));
                            }
                            ip7Var4.h.addAll(z0);
                            ip7Var = ip7Var4;
                            eo4.H0(ip7Var, ip7Var4.g, ip7Var4.b, ip7Var4.c, ip7Var4.n, ip7Var4.m, ip7Var4.h, ip7Var4.i, longSparseIntArray, false, false, true, true, false, eq3Var, null);
                        }
                        eq3Var = eq3Var;
                        long longValue2 = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                        ip7 ip7Var5 = ip7Var;
                        UndoView D32 = eq3Var.D3();
                        if (D32 != null) {
                            D32.k(longValue2, 20, Integer.valueOf(z0.size()), ip7Var5, null, null);
                        }
                    }
                } else {
                    eq3Var.presentFragment(new eo4(null, z0));
                }
                eq3Var.H3(true);
                xp4Var.dismiss();
                return;
            case 2:
                fu4 fu4Var = (fu4) obj;
                Runnable runnable = ((xt4) fu4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    fu4Var.c(false);
                    return;
                }
                return;
            case 3:
                lw4 lw4Var = (lw4) obj;
                ArrayList arrayList3 = lw4Var.a2;
                ArrayList arrayList4 = lw4Var.c2;
                if (!(view instanceof ip5) || (i3 = (i - 1) - lw4Var.l2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = im3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((ip5) view).c(true, true);
                } else {
                    if (lw4Var.b2.contains(Long.valueOf(n))) {
                        int i11 = -lw4Var.w2;
                        lw4Var.w2 = i11;
                        cn.E3(i11, view, null);
                        sz0.H.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = lw4Var.q1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().b2(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat O0 = eVar.getMessagesController().O0(Long.valueOf(-n));
                            String M0 = fh2.V(O0) ? uo6.M0(2131750594, null) : uo6.M0(2131750595, null);
                            arrayList5.add(O0);
                            str = M0;
                        }
                        if (lw4Var.x2 != n || System.currentTimeMillis() - lw4Var.y2 > 1500) {
                            lw4Var.x2 = n;
                            lw4Var.y2 = System.currentTimeMillis();
                            u51 g = new b61(lw4Var.e2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((ip5) view).c(false, true);
                }
                lw4Var.Y0(true);
                lw4Var.Z0();
                lw4Var.U0(false);
                return;
            case 4:
                g65 g65Var = (g65) obj;
                byte b2 = g65Var.k1;
                ArrayList arrayList6 = g65Var.l1;
                ArrayList arrayList7 = g65Var.m1;
                HashSet hashSet = g65Var.n1;
                if (g65Var.S1 || (view instanceof b65)) {
                    return;
                }
                if (i != 0) {
                    g65Var.V1 = false;
                    c65 c65Var = (c65) arrayList7.get(i - 1);
                    if (!hashSet.remove(Long.valueOf(c65Var.a))) {
                        if (hashSet.size() >= g65Var.p1) {
                            cn.E3(-3.0f, view, null);
                            try {
                                view.performHapticFeedback(3);
                            } catch (Throwable unused) {
                            }
                            String str2 = g65Var.q1;
                            if (str2 == null || (meVar = g65Var.M1) == null) {
                                return;
                            }
                            new b61(meVar, g65Var.K0).Q(R.raw.chats_infotip, 36, str2).j();
                            return;
                        }
                        hashSet.add(Long.valueOf(c65Var.a));
                        if (b2 == 0 && arrayList6.size() > 1 && hashSet.size() == arrayList6.size()) {
                            hashSet.clear();
                        }
                    }
                } else {
                    if (b2 != 0 && g65Var.p1 != Integer.MAX_VALUE) {
                        return;
                    }
                    if (b2 == 0) {
                        g65Var.V1 = hashSet.isEmpty() && !g65Var.V1;
                        hashSet.clear();
                    } else {
                        boolean z02 = g65Var.z0();
                        int size2 = arrayList7.size();
                        while (i8 < size2) {
                            Object obj2 = arrayList7.get(i8);
                            i8++;
                            Long valueOf = Long.valueOf(((c65) obj2).a);
                            if (z02) {
                                hashSet.remove(valueOf);
                            } else {
                                hashSet.add(valueOf);
                            }
                        }
                    }
                }
                g65Var.E0();
                return;
            case 5:
                kp5 kp5Var = (kp5) obj;
                if (kp5Var.getParentActivity() != null) {
                    if (i == kp5Var.n || i == 0) {
                        if (kp5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", kp5Var.f.link));
                                b61.j(kp5Var).j();
                                return;
                            } catch (Exception e) {
                                rk4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != kp5Var.s) {
                        if (i == kp5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp5Var.getParentActivity());
                            alertDialog$Builder.a.X = uo6.M0(2131745587, null);
                            alertDialog$Builder.a.V = uo6.M0(2131745584, null);
                            alertDialog$Builder.j(uo6.M0(2131745585, null), new w55((Object) kp5Var, (byte) 13));
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            kp5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (kp5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", kp5Var.f.link);
                            kp5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, uo6.M0(2131748752, null)), 500);
                            return;
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 6:
                ((up5) obj).m0(i, view);
                return;
            case 7:
                zp5 zp5Var = (zp5) obj;
                if (i == zp5Var.b2) {
                    zp5Var.Z1.a.W0(true);
                    zp5Var.dismiss();
                    return;
                } else {
                    if (view instanceof ww6) {
                        ww6 ww6Var = (ww6) view;
                        if (zp5Var.Y1.contains(Long.valueOf(ww6Var.getUserId()))) {
                            return;
                        }
                        zp5Var.Z1.a.a1(ww6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 8:
                ((d56) obj).l0(i, view);
                return;
            case 9:
                fs8 fs8Var = (fs8) obj;
                ob8 ob8Var = (ob8) ob8.a().get(i);
                fs8Var.Y0.setTypeface(ob8Var.a);
                vm8 e3 = vm8.e(fs8Var.u1);
                String str3 = ob8Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                hb4 hb4Var = fs8Var.w0;
                if (hb4Var instanceof w4c) {
                    ((w4c) hb4Var).setTypeface(ob8Var);
                }
                fs8Var.w0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).p0(i, view);
                return;
            case 11:
                ph6 ph6Var = (ph6) obj;
                HashSet hashSet2 = ph6Var.s2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    ph6Var.r1();
                    return;
                }
                if (view instanceof ip5) {
                    if (ph6Var.S1 || !((i4 = ph6Var.b2) == 11 || i4 == 34)) {
                        ip5 ip5Var = (ip5) view;
                        Object object = ip5Var.getObject();
                        if (!ip5Var.S) {
                            if (hashSet2.contains(object)) {
                                hashSet2.remove(object);
                            } else {
                                hashSet2.add(object);
                            }
                            ip5Var.c(hashSet2.contains(object), true);
                            ph6Var.r1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i12 = -ph6Var.O2;
                            ph6Var.O2 = i12;
                            cn.E3(i12, ip5Var, null);
                            sz0.H.a();
                            String l = j >= 0 ? lvc.l(cq7.w1(ph6Var.a).b2(Long.valueOf(j))) : "";
                            boolean S3 = cq7.w1(ph6Var.a).S3();
                            ViewGroup viewGroup = ph6Var.b;
                            (S3 ? new b61((FrameLayout) viewGroup, ph6Var.K0).Q(R.raw.star_premium_2, 36, cn.W2(uo6.a0(null, null, 2131743209, l))) : new b61((FrameLayout) viewGroup, ph6Var.K0).K(R.raw.star_premium_2, cn.W2(uo6.a0(null, null, 2131743209, l)), uo6.M0(2131743208, null), new zg6(ph6Var, z3 ? 1 : 0))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 12:
            case 13:
                ((pd7) obj).h(view);
                return;
            case 14:
                ((qj7) obj).onBackPressed();
                return;
            case 15:
                bk7 bk7Var = (bk7) obj;
                int i13 = bk7Var.M;
                if (i < i13 || i >= bk7Var.N) {
                    return;
                }
                qh7 qh7Var = (qh7) bk7Var.y.get(i - i13);
                if (qh7Var.I4()) {
                    if (bk7Var.k0(qh7Var)) {
                        return;
                    }
                    bk7Var.getOrCreateStoryViewer().J(bk7Var.getParentActivity(), qh7Var.l, cpb.a(bk7Var.f));
                    return;
                }
                long E0 = qh7.E0(qh7Var.k);
                Bundle bundle = new Bundle();
                if (im3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", qh7Var.i1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (bk7Var.getMessagesController().C(bundle, bk7Var, null, null)) {
                    bk7Var.presentFragment(new wx1(bundle));
                    return;
                }
                return;
            case 16:
                ya8 ya8Var = (ya8) obj;
                ya8Var.m3.accept(Integer.valueOf(ya8Var.l3.b(i)));
                vm8 vm8Var = ya8Var.l3;
                vm8Var.c.put(Integer.valueOf(vm8Var.f), Integer.valueOf(vm8Var.b(i)));
                vm8Var.e = true;
                return;
            case 17:
                ytb ytbVar = (ytb) obj;
                ob8 ob8Var2 = (ob8) ob8.a().get(i);
                ytbVar.P0.setTypeface(ob8Var2.a);
                vm8 e4 = vm8.e(ytbVar.l1);
                String str4 = ob8Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                hb4 hb4Var2 = ytbVar.n0;
                if (hb4Var2 instanceof w4c) {
                    ((w4c) hb4Var2).setTypeface(ob8Var2);
                }
                ytbVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).A0(i, view);
                return;
            case 19:
                bk8 bk8Var = (bk8) obj;
                bk8Var.a(i, true);
                nj8 nj8Var = bk8Var.h;
                if (nj8Var != null) {
                    nj8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                gp8 gp8Var = (gp8) obj;
                ArrayList arrayList8 = gp8Var.n;
                ArrayList arrayList9 = gp8Var.f;
                b17 b17Var = gp8Var.N;
                if (b17Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    list = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str5 = (String) arrayList8.get(i);
                            fp8 fp8Var = gp8Var.x0;
                            if (fp8Var != null) {
                                fp8Var.k(str5);
                                return;
                            }
                            gp8Var.T.getSearchField().setText(str5);
                            gp8Var.T.getSearchField().setSelection(str5.length());
                            gp8Var.n0(gp8Var.T.getSearchField());
                            return;
                        }
                        if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gp8Var.getParentActivity());
                            alertDialog$Builder2.a.V = uo6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = uo6.M0(2131751984, null);
                            alertDialog$Builder2.j(uo6.M0(2131752022, null), new yo8(gp8Var, z4 ? 1 : 0));
                            alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                            ef efVar = alertDialog$Builder2.a;
                            gp8Var.showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                f8c.X(textView, d7c.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    p25 p25Var = b17Var.f;
                    list = p25Var != null ? new h35(Collections.EMPTY_LIST, p25Var.e, b17Var.g) : new ArrayList(b17Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                t7 t7Var = gp8Var.T;
                if (t7Var != null) {
                    cn.x1(t7Var.getSearchField());
                }
                if (gp8Var.c0) {
                    gp8Var.m0(view, list.get(i));
                    return;
                }
                byte b3 = gp8Var.X;
                if (b3 == 1 || b3 == 3) {
                    i5 = 1;
                } else {
                    if (b3 != 2) {
                        i7 = 10;
                        if (b3 != 10) {
                            if (gp8Var.Y == null) {
                                i7 = 4;
                            } else {
                                i5 = 0;
                            }
                        }
                    }
                    i5 = i7;
                }
                PhotoViewer.r0().U1(null, gp8Var, null);
                PhotoViewer r0 = PhotoViewer.r0();
                int i14 = gp8Var.L;
                boolean z6 = gp8Var.M;
                r0.h = i14;
                r0.n = z6;
                PhotoViewer.r0().p1(list, i, i5, gp8Var.p0, gp8Var.B0, gp8Var.Y);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!photoViewer.j7.isEmpty() && (i6 = photoViewer.R4) >= 0 && i6 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof e17) {
                        ((e17) obj3).s = photoViewer.l0();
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
                xx8 xx8Var = (xx8) obj;
                boolean[] zArr = xx8Var.x;
                if (i == xx8Var.s0) {
                    xx8Var.o0();
                    return;
                }
                if (view instanceof a4c) {
                    a4c a4cVar = (a4c) view;
                    boolean z7 = xx8Var.P;
                    cyb cybVar = xx8Var.U;
                    if (cybVar != null) {
                        cybVar.f();
                    }
                    if (xx8Var.M) {
                        int i15 = -xx8Var.S;
                        xx8Var.S = i15;
                        cn.E3(i15, a4cVar, null);
                        sz0.H.a();
                        return;
                    }
                    if (i == xx8Var.v0) {
                        z = !xx8Var.K;
                        xx8Var.K = z;
                    } else {
                        int i16 = xx8Var.y0;
                        if (i == i16) {
                            z = !xx8Var.L;
                            xx8Var.L = z;
                        } else {
                            if (i == xx8Var.z0) {
                                z2 = !xx8Var.N;
                                xx8Var.N = z2;
                                xx8Var.D0();
                                int i17 = xx8Var.y0;
                                if (i17 >= 0 && i16 < 0) {
                                    xx8Var.b.i(i17);
                                } else if (i16 >= 0 && i17 < 0) {
                                    xx8Var.b.s(i16);
                                }
                            } else if (i == xx8Var.w0) {
                                boolean z8 = xx8Var.O;
                                z2 = !z8;
                                xx8Var.O = z2;
                                if (!z8 && xx8Var.P) {
                                    int i18 = xx8Var.n0;
                                    xx8Var.P = false;
                                    xx8Var.D0();
                                    vo9 N = xx8Var.c.N(xx8Var.x0);
                                    if (N != null) {
                                        ((a4c) N.a).setChecked(false);
                                    } else {
                                        xx8Var.b.g(xx8Var.x0);
                                    }
                                    xx8Var.b.q(i18, 2);
                                }
                            } else {
                                if (xx8Var.R != 0) {
                                    return;
                                }
                                z = !xx8Var.P;
                                xx8Var.P = z;
                                int i19 = xx8Var.n0;
                                xx8Var.D0();
                                boolean z9 = xx8Var.P;
                                vx8 vx8Var = xx8Var.b;
                                if (z9) {
                                    vx8Var.p(xx8Var.n0, 2);
                                } else {
                                    vx8Var.q(i19, 2);
                                }
                                if (xx8Var.P && xx8Var.O) {
                                    xx8Var.O = false;
                                    vo9 N2 = xx8Var.c.N(xx8Var.w0);
                                    if (N2 != null) {
                                        ((a4c) N2.a).setChecked(false);
                                    } else {
                                        xx8Var.b.g(xx8Var.w0);
                                    }
                                }
                                if (xx8Var.P) {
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
                    if (xx8Var.Q && !xx8Var.P) {
                        xx8Var.c.getChildCount();
                        xx8Var.h.a();
                    }
                    for (int i21 = xx8Var.r0; i21 < xx8Var.r0 + xx8Var.H; i21++) {
                        vo9 N3 = xx8Var.c.N(i21);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof ay8) {
                                ay8 ay8Var = (ay8) view2;
                                ay8Var.n(xx8Var.P, true);
                                ay8Var.r.a(zArr[i21 - xx8Var.r0], z7);
                                if (ay8Var.getTop() > cn.M(40.0f) && i == xx8Var.x0 && !xx8Var.Q) {
                                    xx8Var.h.c(ay8Var.getCheckBox());
                                    xx8Var.Q = true;
                                }
                            }
                        }
                    }
                    a4cVar.setChecked(z);
                    xx8Var.r0();
                    return;
                }
                return;
            case 23:
                ((PremiumPreviewFragment) obj).B0(i, view);
                return;
            case 24:
                v19 v19Var = (v19) obj;
                PremiumPreviewFragment premiumPreviewFragment = v19Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                s19 s19Var = v19Var.e;
                if (view.isEnabled() && (view instanceof i29)) {
                    i29 i29Var = (i29) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(i29Var.getTier());
                    premiumPreviewFragment.G0(true);
                    i29Var.c(true, true);
                    for (int i22 = 0; i22 < s19Var.getChildCount(); i22++) {
                        View childAt = s19Var.getChildAt(i22);
                        if (childAt instanceof i29) {
                            i29 i29Var2 = (i29) childAt;
                            if (i29Var2.getTier() != i29Var.getTier()) {
                                i29Var2.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < s19Var.getHiddenChildCount(); i23++) {
                        View Z = s19Var.Z(i23);
                        if (Z instanceof i29) {
                            i29 i29Var3 = (i29) Z;
                            if (i29Var3.getTier() != i29Var.getTier()) {
                                i29Var3.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < s19Var.getCachedChildCount(); i24++) {
                        View S = s19Var.S(i24);
                        if (S instanceof i29) {
                            i29 i29Var4 = (i29) S;
                            if (i29Var4.getTier() != i29Var.getTier()) {
                                i29Var4.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < s19Var.getAttachedScrapChildCount(); i25++) {
                        View R = s19Var.R(i25);
                        if (R instanceof i29) {
                            i29 i29Var5 = (i29) R;
                            if (i29Var5.getTier() != i29Var.getTier()) {
                                i29Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((x19Var = premiumPreviewFragment.f) == null || x19Var.a.months >= ((x19) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        r14 = false;
                    }
                    cn.V3(frameLayout, r14);
                    return;
                }
                return;
            case 25:
                u09 u09Var = (u09) obj;
                if (view != null) {
                    u09Var.I1(view, true);
                    u09Var.o3 = false;
                    u09Var.C0(0, view.getTop() - ((u09Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), cn.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                a49 a49Var = (a49) obj;
                boolean z11 = a49Var.H;
                if (i == a49Var.x) {
                    ef efVar2 = el.L(a49Var.getParentActivity(), uo6.M0(2131747478, null), uo6.M0(2131747479, null), uo6.M0(2131751521, null), new sy6((Object) a49Var, (byte) 15), null).a;
                    efVar2.show();
                    efVar2.i();
                    return;
                }
                if (i != a49Var.f) {
                    if (i < a49Var.r || i >= a49Var.s) {
                        return;
                    }
                    if (z11 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", a49Var.getMessagesController().C0.keyAt(i - a49Var.r));
                    a49Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z11 != 1) {
                    Bundle m = yw2.m("isNeverShare", true);
                    if (z11 == 2) {
                        m.putInt("chatAddType", 2);
                    }
                    ap5 ap5Var = new ap5(m);
                    ap5Var.x = new w39(a49Var);
                    a49Var.presentFragment(ap5Var);
                    return;
                }
                nm3 nm3Var = new nm3(null);
                nm3Var.d = new Paint();
                nm3Var.f = new mm3[2];
                nm3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                eq3 eq3Var2 = new eq3(bundle3);
                nm3Var.a = eq3Var2;
                eq3Var2.H2 = new jm3(nm3Var);
                eq3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                nm3Var.b = contactsActivity;
                contactsActivity.Y = new jm3(nm3Var);
                contactsActivity.onFragmentCreate();
                a49Var.presentFragment(nm3Var);
                return;
            case 28:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj).V2(i);
                return;
            default:
                ((ProxyListActivity) obj).n0(i, view);
                return;
        }
    }
}
