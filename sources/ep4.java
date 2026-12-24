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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep4 implements io9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ep4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io9
    public final void d(int i, View view) {
        vp7 vp7Var;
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
        x29 x29Var;
        byte b = this.a;
        int i7 = 3;
        boolean z3 = true;
        int i8 = 0;
        boolean z4 = false;
        boolean z5 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                xp4 xp4Var = (xp4) obj;
                if (view instanceof aya) {
                    xp4Var.e(i, view, ((aya) view).getMessage(), 0);
                    return;
                }
                if (view instanceof dya) {
                    xp4Var.e(i, view, ((dya) view).getMessage(), 0);
                    return;
                }
                if (view instanceof wxa) {
                    xp4Var.e(i, view, ((wxa) view).getMessage(), 0);
                    return;
                } else if (view instanceof t13) {
                    xp4Var.e(i, view, ((t13) view).getMessageObject(), 0);
                    return;
                } else {
                    if (view instanceof cm3) {
                        xp4Var.e(i, view, ((cm3) view).getMessage(), 0);
                        return;
                    }
                    return;
                }
            case 1:
                zp4 zp4Var = (zp4) obj;
                wq2 wq2Var = zp4Var.s1;
                ArrayList arrayList = ((zp4) zp4Var.m1.e).t1;
                vp7 vp7Var2 = i < arrayList.size() ? (vp7) arrayList.get(i) : null;
                boolean z6 = view instanceof c01 ? ((c01) view).e : false;
                gq3 gq3Var = (gq3) ((bl2) wq2Var.b).b;
                ArrayList arrayList2 = gq3Var.N2;
                ArrayList z0 = zp4.z0(gq3Var, vp7Var2, arrayList2, true, false);
                if (!z6) {
                    int size = z0.size() + (vp7Var2 != null ? vp7Var2.h.size() : 0);
                    if ((size > gq3Var.getMessagesController().r4.q1.f() && !gq3Var.getUserConfig().p()) || size > gq3Var.getMessagesController().r4.r1.f()) {
                        Context context = gq3Var.fragmentView.getContext();
                        i2 = ((e) gq3Var).currentAccount;
                        gq3Var.showDialog(new rh6(4, i2, null, context, gq3Var));
                        zp4Var.dismiss();
                        return;
                    }
                }
                if (vp7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = vp7Var2.j;
                    if (z6) {
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            vp7Var2.i.add((Long) arrayList2.get(i9));
                            vp7Var2.h.remove(arrayList2.get(i9));
                        }
                        vp7 vp7Var3 = vp7Var2;
                        go4.H0(vp7Var3, vp7Var2.g, vp7Var2.b, vp7Var2.c, vp7Var2.n, vp7Var2.m, vp7Var2.h, vp7Var2.i, longSparseIntArray, false, false, true, true, false, gq3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView D3 = gq3Var.D3();
                        if (D3 != null) {
                            D3.k(longValue, 21, Integer.valueOf(arrayList2.size()), vp7Var3, null, null);
                        }
                        gq3Var = gq3Var;
                    } else {
                        vp7 vp7Var4 = vp7Var2;
                        if (z0.isEmpty()) {
                            vp7Var = vp7Var4;
                        } else {
                            for (int i10 = 0; i10 < z0.size(); i10++) {
                                vp7Var4.i.remove(z0.get(i10));
                            }
                            vp7Var4.h.addAll(z0);
                            vp7Var = vp7Var4;
                            go4.H0(vp7Var, vp7Var4.g, vp7Var4.b, vp7Var4.c, vp7Var4.n, vp7Var4.m, vp7Var4.h, vp7Var4.i, longSparseIntArray, false, false, true, true, false, gq3Var, null);
                        }
                        gq3Var = gq3Var;
                        long longValue2 = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                        vp7 vp7Var5 = vp7Var;
                        UndoView D32 = gq3Var.D3();
                        if (D32 != null) {
                            D32.k(longValue2, 20, Integer.valueOf(z0.size()), vp7Var5, null, null);
                        }
                    }
                } else {
                    gq3Var.presentFragment(new go4(null, z0));
                }
                gq3Var.H3(true);
                zp4Var.dismiss();
                return;
            case 2:
                hu4 hu4Var = (hu4) obj;
                Runnable runnable = ((zt4) hu4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    hu4Var.c(false);
                    return;
                }
                return;
            case 3:
                nw4 nw4Var = (nw4) obj;
                ArrayList arrayList3 = nw4Var.a2;
                ArrayList arrayList4 = nw4Var.c2;
                if (!(view instanceof mp5) || (i3 = (i - 1) - nw4Var.l2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = km3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((mp5) view).c(true, true);
                } else {
                    if (nw4Var.b2.contains(Long.valueOf(n))) {
                        int i11 = -nw4Var.w2;
                        nw4Var.w2 = i11;
                        cn.E3(i11, view, null);
                        tz0.H.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = nw4Var.q1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().a2(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat N0 = eVar.getMessagesController().N0(Long.valueOf(-n));
                            String M0 = hh2.V(N0) ? xo6.M0(2131750594, null) : xo6.M0(2131750595, null);
                            arrayList5.add(N0);
                            str = M0;
                        }
                        if (nw4Var.x2 != n || System.currentTimeMillis() - nw4Var.y2 > 1500) {
                            nw4Var.x2 = n;
                            nw4Var.y2 = System.currentTimeMillis();
                            w51 g = new d61(nw4Var.e2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((mp5) view).c(false, true);
                }
                nw4Var.Y0(true);
                nw4Var.Z0();
                nw4Var.U0(false);
                return;
            case 4:
                j65 j65Var = (j65) obj;
                ArrayList arrayList6 = j65Var.m1;
                HashSet hashSet = j65Var.n1;
                if (j65Var.N1 || (view instanceof e65)) {
                    return;
                }
                if (i != 0) {
                    f65 f65Var = (f65) arrayList6.get(i - 1);
                    if (!hashSet.remove(Long.valueOf(f65Var.a))) {
                        if (hashSet.size() >= j65Var.q1) {
                            cn.E3(-3.0f, view, null);
                            try {
                                view.performHapticFeedback(3);
                            } catch (Throwable unused) {
                            }
                            String str2 = j65Var.r1;
                            if (str2 == null || (meVar = j65Var.H1) == null) {
                                return;
                            }
                            new d61(meVar, j65Var.K0).Q(R.raw.chats_infotip, 36, str2).j();
                            return;
                        }
                        hashSet.add(Long.valueOf(f65Var.a));
                    }
                } else {
                    if (j65Var.q1 != Integer.MAX_VALUE) {
                        return;
                    }
                    boolean z02 = j65Var.z0();
                    int size2 = arrayList6.size();
                    while (i8 < size2) {
                        Object obj2 = arrayList6.get(i8);
                        i8++;
                        Long valueOf = Long.valueOf(((f65) obj2).a);
                        if (z02) {
                            hashSet.remove(valueOf);
                        } else {
                            hashSet.add(valueOf);
                        }
                    }
                }
                j65Var.D0();
                return;
            case 5:
                op5 op5Var = (op5) obj;
                if (op5Var.getParentActivity() != null) {
                    if (i == op5Var.n || i == 0) {
                        if (op5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", op5Var.f.link));
                                d61.j(op5Var).j();
                                return;
                            } catch (Exception e) {
                                tk4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != op5Var.s) {
                        if (i == op5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(op5Var.getParentActivity());
                            alertDialog$Builder.a.X = xo6.M0(2131745584, null);
                            alertDialog$Builder.a.V = xo6.M0(2131745581, null);
                            alertDialog$Builder.j(xo6.M0(2131745582, null), new g75((Object) op5Var, (byte) 12));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            op5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (op5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", op5Var.f.link);
                            op5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131748749, null)), 500);
                            return;
                        } catch (Exception e2) {
                            tk4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 6:
                ((yp5) obj).m0(i, view);
                return;
            case 7:
                dq5 dq5Var = (dq5) obj;
                if (i == dq5Var.b2) {
                    dq5Var.Z1.a.W0(true);
                    dq5Var.dismiss();
                    return;
                } else {
                    if (view instanceof yw6) {
                        yw6 yw6Var = (yw6) view;
                        if (dq5Var.Y1.contains(Long.valueOf(yw6Var.getUserId()))) {
                            return;
                        }
                        dq5Var.Z1.a.a1(yw6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 8:
                ((g56) obj).l0(i, view);
                return;
            case 9:
                ft8 ft8Var = (ft8) obj;
                nc8 nc8Var = (nc8) nc8.a().get(i);
                ft8Var.Y0.setTypeface(nc8Var.a);
                vn8 e3 = vn8.e(ft8Var.u1);
                String str3 = nc8Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                jb4 jb4Var = ft8Var.w0;
                if (jb4Var instanceof d6c) {
                    ((d6c) jb4Var).setTypeface(nc8Var);
                }
                ft8Var.v0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).p0(i, view);
                return;
            case 11:
                rh6 rh6Var = (rh6) obj;
                HashSet hashSet2 = rh6Var.s2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    rh6Var.r1();
                    return;
                }
                if (view instanceof mp5) {
                    if (rh6Var.S1 || !((i4 = rh6Var.b2) == 11 || i4 == 34)) {
                        mp5 mp5Var = (mp5) view;
                        Object object = mp5Var.getObject();
                        if (!mp5Var.S) {
                            if (hashSet2.contains(object)) {
                                hashSet2.remove(object);
                            } else {
                                hashSet2.add(object);
                            }
                            mp5Var.c(hashSet2.contains(object), true);
                            rh6Var.r1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i12 = -rh6Var.O2;
                            rh6Var.O2 = i12;
                            cn.E3(i12, mp5Var, null);
                            tz0.H.a();
                            String l = j >= 0 ? uwc.l(pq7.v1(rh6Var.a).a2(Long.valueOf(j))) : "";
                            boolean R3 = pq7.v1(rh6Var.a).R3();
                            ViewGroup viewGroup = rh6Var.b;
                            (R3 ? new d61((FrameLayout) viewGroup, rh6Var.K0).Q(R.raw.star_premium_2, 36, cn.W2(xo6.a0(null, null, 2131743206, l))) : new d61((FrameLayout) viewGroup, rh6Var.K0).K(R.raw.star_premium_2, cn.W2(xo6.a0(null, null, 2131743206, l)), xo6.M0(2131743205, null), new bh6(rh6Var, z4 ? 1 : 0))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 12:
            case 13:
                ((ee7) obj).h(view);
                return;
            case 14:
                ((fk7) obj).onBackPressed();
                return;
            case 15:
                qk7 qk7Var = (qk7) obj;
                int i13 = qk7Var.M;
                if (i < i13 || i >= qk7Var.N) {
                    return;
                }
                fi7 fi7Var = (fi7) qk7Var.y.get(i - i13);
                if (fi7Var.I4()) {
                    if (qk7Var.k0(fi7Var)) {
                        return;
                    }
                    qk7Var.getOrCreateStoryViewer().J(qk7Var.getParentActivity(), fi7Var.l, cqb.a(qk7Var.f));
                    return;
                }
                long E0 = fi7.E0(fi7Var.k);
                Bundle bundle = new Bundle();
                if (km3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", fi7Var.i1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (qk7Var.getMessagesController().C(bundle, qk7Var, null, null)) {
                    qk7Var.presentFragment(new yx1(bundle));
                    return;
                }
                return;
            case 16:
                xb8 xb8Var = (xb8) obj;
                xb8Var.m3.accept(Integer.valueOf(xb8Var.l3.b(i)));
                vn8 vn8Var = xb8Var.l3;
                vn8Var.c.put(Integer.valueOf(vn8Var.f), Integer.valueOf(vn8Var.b(i)));
                vn8Var.e = true;
                return;
            case 17:
                xub xubVar = (xub) obj;
                nc8 nc8Var2 = (nc8) nc8.a().get(i);
                xubVar.P0.setTypeface(nc8Var2.a);
                vn8 e4 = vn8.e(xubVar.l1);
                String str4 = nc8Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                jb4 jb4Var2 = xubVar.n0;
                if (jb4Var2 instanceof d6c) {
                    ((d6c) jb4Var2).setTypeface(nc8Var2);
                }
                xubVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).A0(i, view);
                return;
            case 19:
                cl8 cl8Var = (cl8) obj;
                cl8Var.a(i, true);
                ok8 ok8Var = cl8Var.h;
                if (ok8Var != null) {
                    ok8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                gq8 gq8Var = (gq8) obj;
                ArrayList arrayList7 = gq8Var.n;
                ArrayList arrayList8 = gq8Var.f;
                q17 q17Var = gq8Var.N;
                if (q17Var == null) {
                    boolean isEmpty = arrayList8.isEmpty();
                    list = arrayList8;
                    if (isEmpty) {
                        if (i < arrayList7.size()) {
                            String str5 = (String) arrayList7.get(i);
                            fq8 fq8Var = gq8Var.x0;
                            if (fq8Var != null) {
                                fq8Var.k(str5);
                                return;
                            }
                            gq8Var.T.getSearchField().setText(str5);
                            gq8Var.T.getSearchField().setSelection(str5.length());
                            gq8Var.n0(gq8Var.T.getSearchField());
                            return;
                        }
                        if (i == arrayList7.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gq8Var.getParentActivity());
                            alertDialog$Builder2.a.V = xo6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = xo6.M0(2131751984, null);
                            alertDialog$Builder2.j(xo6.M0(2131752022, null), new xp8(gq8Var, z5 ? 1 : 0));
                            alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                            ef efVar = alertDialog$Builder2.a;
                            gq8Var.showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    r25 r25Var = q17Var.f;
                    list = r25Var != null ? new j35(Collections.EMPTY_LIST, r25Var.e, q17Var.g) : new ArrayList(q17Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                t7 t7Var = gq8Var.T;
                if (t7Var != null) {
                    cn.x1(t7Var.getSearchField());
                }
                if (gq8Var.c0) {
                    gq8Var.m0(view, list.get(i));
                    return;
                }
                byte b2 = gq8Var.X;
                if (b2 == 1 || b2 == 3) {
                    i5 = 1;
                } else {
                    if (b2 != 2) {
                        i7 = 10;
                        if (b2 != 10) {
                            if (gq8Var.Y == null) {
                                i7 = 4;
                            } else {
                                i5 = 0;
                            }
                        }
                    }
                    i5 = i7;
                }
                PhotoViewer.r0().U1(null, gq8Var, null);
                PhotoViewer r0 = PhotoViewer.r0();
                int i14 = gq8Var.L;
                boolean z7 = gq8Var.M;
                r0.h = i14;
                r0.n = z7;
                PhotoViewer.r0().p1(list, i, i5, gq8Var.p0, gq8Var.B0, gq8Var.Y);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!photoViewer.j7.isEmpty() && (i6 = photoViewer.R4) >= 0 && i6 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof t17) {
                        ((t17) obj3).s = photoViewer.l0();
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
                xy8 xy8Var = (xy8) obj;
                boolean[] zArr = xy8Var.x;
                if (i == xy8Var.s0) {
                    xy8Var.o0();
                    return;
                }
                if (view instanceof g5c) {
                    g5c g5cVar = (g5c) view;
                    boolean z8 = xy8Var.P;
                    izb izbVar = xy8Var.U;
                    if (izbVar != null) {
                        izbVar.f();
                    }
                    if (xy8Var.M) {
                        int i15 = -xy8Var.S;
                        xy8Var.S = i15;
                        cn.E3(i15, g5cVar, null);
                        tz0.H.a();
                        return;
                    }
                    if (i == xy8Var.v0) {
                        z = !xy8Var.K;
                        xy8Var.K = z;
                    } else {
                        int i16 = xy8Var.y0;
                        if (i == i16) {
                            z = !xy8Var.L;
                            xy8Var.L = z;
                        } else {
                            if (i == xy8Var.z0) {
                                z2 = !xy8Var.N;
                                xy8Var.N = z2;
                                xy8Var.D0();
                                int i17 = xy8Var.y0;
                                if (i17 >= 0 && i16 < 0) {
                                    xy8Var.b.i(i17);
                                } else if (i16 >= 0 && i17 < 0) {
                                    xy8Var.b.s(i16);
                                }
                            } else if (i == xy8Var.w0) {
                                boolean z9 = xy8Var.O;
                                z2 = !z9;
                                xy8Var.O = z2;
                                if (!z9 && xy8Var.P) {
                                    int i18 = xy8Var.n0;
                                    xy8Var.P = false;
                                    xy8Var.D0();
                                    vp9 N = xy8Var.c.N(xy8Var.x0);
                                    if (N != null) {
                                        ((g5c) N.a).setChecked(false);
                                    } else {
                                        xy8Var.b.g(xy8Var.x0);
                                    }
                                    xy8Var.b.q(i18, 2);
                                }
                            } else {
                                if (xy8Var.R != 0) {
                                    return;
                                }
                                z = !xy8Var.P;
                                xy8Var.P = z;
                                int i19 = xy8Var.n0;
                                xy8Var.D0();
                                boolean z10 = xy8Var.P;
                                vy8 vy8Var = xy8Var.b;
                                if (z10) {
                                    vy8Var.p(xy8Var.n0, 2);
                                } else {
                                    vy8Var.q(i19, 2);
                                }
                                if (xy8Var.P && xy8Var.O) {
                                    xy8Var.O = false;
                                    vp9 N2 = xy8Var.c.N(xy8Var.w0);
                                    if (N2 != null) {
                                        ((g5c) N2.a).setChecked(false);
                                    } else {
                                        xy8Var.b.g(xy8Var.w0);
                                    }
                                }
                                if (xy8Var.P) {
                                    int i20 = 0;
                                    boolean z11 = false;
                                    while (i20 < zArr.length) {
                                        if (z11) {
                                            zArr[i20] = false;
                                        } else if (zArr[i20]) {
                                            z11 = true;
                                        }
                                        i20++;
                                        z11 = z11;
                                    }
                                }
                            }
                            z = z2;
                        }
                    }
                    if (xy8Var.Q && !xy8Var.P) {
                        xy8Var.c.getChildCount();
                        xy8Var.h.a();
                    }
                    for (int i21 = xy8Var.r0; i21 < xy8Var.r0 + xy8Var.H; i21++) {
                        vp9 N3 = xy8Var.c.N(i21);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof az8) {
                                az8 az8Var = (az8) view2;
                                az8Var.n(xy8Var.P, true);
                                az8Var.r.a(zArr[i21 - xy8Var.r0], z8);
                                if (az8Var.getTop() > cn.M(40.0f) && i == xy8Var.x0 && !xy8Var.Q) {
                                    xy8Var.h.c(az8Var.getCheckBox());
                                    xy8Var.Q = true;
                                }
                            }
                        }
                    }
                    g5cVar.setChecked(z);
                    xy8Var.r0();
                    return;
                }
                return;
            case 23:
                ((PremiumPreviewFragment) obj).B0(i, view);
                return;
            case 24:
                v29 v29Var = (v29) obj;
                PremiumPreviewFragment premiumPreviewFragment = v29Var.n;
                ArrayList arrayList9 = premiumPreviewFragment.d;
                s29 s29Var = v29Var.e;
                if (view.isEnabled() && (view instanceof i39)) {
                    i39 i39Var = (i39) view;
                    premiumPreviewFragment.e = arrayList9.indexOf(i39Var.getTier());
                    premiumPreviewFragment.G0(true);
                    i39Var.c(true, true);
                    for (int i22 = 0; i22 < s29Var.getChildCount(); i22++) {
                        View childAt = s29Var.getChildAt(i22);
                        if (childAt instanceof i39) {
                            i39 i39Var2 = (i39) childAt;
                            if (i39Var2.getTier() != i39Var.getTier()) {
                                i39Var2.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < s29Var.getHiddenChildCount(); i23++) {
                        View Z = s29Var.Z(i23);
                        if (Z instanceof i39) {
                            i39 i39Var3 = (i39) Z;
                            if (i39Var3.getTier() != i39Var.getTier()) {
                                i39Var3.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < s29Var.getCachedChildCount(); i24++) {
                        View S = s29Var.S(i24);
                        if (S instanceof i39) {
                            i39 i39Var4 = (i39) S;
                            if (i39Var4.getTier() != i39Var.getTier()) {
                                i39Var4.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < s29Var.getAttachedScrapChildCount(); i25++) {
                        View R = s29Var.R(i25);
                        if (R instanceof i39) {
                            i39 i39Var5 = (i39) R;
                            if (i39Var5.getTier() != i39Var.getTier()) {
                                i39Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((x29Var = premiumPreviewFragment.f) == null || x29Var.a.months >= ((x29) arrayList9.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        z3 = false;
                    }
                    cn.V3(frameLayout, z3);
                    return;
                }
                return;
            case 25:
                t19 t19Var = (t19) obj;
                if (view != null) {
                    t19Var.H1(view, true);
                    t19Var.o3 = false;
                    t19Var.C0(0, view.getTop() - ((t19Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), cn.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                z49 z49Var = (z49) obj;
                boolean z12 = z49Var.H;
                if (i == z49Var.x) {
                    ef efVar2 = el.L(z49Var.getParentActivity(), xo6.M0(2131747475, null), xo6.M0(2131747476, null), xo6.M0(2131751521, null), new hz6((Object) z49Var, (byte) 15), null).a;
                    efVar2.show();
                    efVar2.i();
                    return;
                }
                if (i != z49Var.f) {
                    if (i < z49Var.r || i >= z49Var.s) {
                        return;
                    }
                    if (z12 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", z49Var.getMessagesController().C0.keyAt(i - z49Var.r));
                    z49Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z12 != 1) {
                    Bundle m = ax2.m("isNeverShare", true);
                    if (z12 == 2) {
                        m.putInt("chatAddType", 2);
                    }
                    ep5 ep5Var = new ep5(m);
                    ep5Var.x = new x49(z49Var);
                    z49Var.presentFragment(ep5Var);
                    return;
                }
                pm3 pm3Var = new pm3(null);
                pm3Var.d = new Paint();
                pm3Var.f = new om3[2];
                pm3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                gq3 gq3Var2 = new gq3(bundle3);
                pm3Var.a = gq3Var2;
                gq3Var2.H2 = new lm3(pm3Var);
                gq3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                pm3Var.b = contactsActivity;
                contactsActivity.Y = new lm3(pm3Var);
                contactsActivity.onFragmentCreate();
                z49Var.presentFragment(pm3Var);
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
