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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to4 implements dn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ to4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dn9
    public final void e(int i, View view) {
        cp7 cp7Var;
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
        t19 t19Var;
        byte b = this.a;
        int i7 = 3;
        int i8 = 0;
        boolean z3 = false;
        boolean z4 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                np4 np4Var = (np4) obj;
                if (view instanceof rwa) {
                    np4Var.e(i, view, ((rwa) view).getMessage(), 0);
                    return;
                }
                if (view instanceof uwa) {
                    np4Var.e(i, view, ((uwa) view).getMessage(), 0);
                    return;
                }
                if (view instanceof nwa) {
                    np4Var.e(i, view, ((nwa) view).getMessage(), 0);
                    return;
                } else if (view instanceof k13) {
                    np4Var.e(i, view, ((k13) view).getMessageObject(), 0);
                    return;
                } else {
                    if (view instanceof ul3) {
                        np4Var.e(i, view, ((ul3) view).getMessage(), 0);
                        return;
                    }
                    return;
                }
            case 1:
                pp4 pp4Var = (pp4) obj;
                nq2 nq2Var = pp4Var.s1;
                ArrayList arrayList = ((pp4) pp4Var.m1.e).t1;
                cp7 cp7Var2 = i < arrayList.size() ? (cp7) arrayList.get(i) : null;
                boolean z5 = view instanceof xz0 ? ((xz0) view).e : false;
                yp3 yp3Var = (yp3) ((rk2) nq2Var.b).b;
                ArrayList arrayList2 = yp3Var.N2;
                ArrayList z0 = pp4.z0(yp3Var, cp7Var2, arrayList2, true, false);
                if (!z5) {
                    int size = z0.size() + (cp7Var2 != null ? cp7Var2.h.size() : 0);
                    if ((size > yp3Var.getMessagesController().r4.r1.f() && !yp3Var.getUserConfig().p()) || size > yp3Var.getMessagesController().r4.s1.f()) {
                        Context context = yp3Var.fragmentView.getContext();
                        i2 = ((e) yp3Var).currentAccount;
                        yp3Var.showDialog(new ih6(4, i2, null, context, yp3Var));
                        pp4Var.dismiss();
                        return;
                    }
                }
                if (cp7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = cp7Var2.j;
                    if (z5) {
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            cp7Var2.i.add((Long) arrayList2.get(i9));
                            cp7Var2.h.remove(arrayList2.get(i9));
                        }
                        cp7 cp7Var3 = cp7Var2;
                        yn4.H0(cp7Var3, cp7Var2.g, cp7Var2.b, cp7Var2.c, cp7Var2.n, cp7Var2.m, cp7Var2.h, cp7Var2.i, longSparseIntArray, false, false, true, true, false, yp3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView D3 = yp3Var.D3();
                        if (D3 != null) {
                            D3.k(longValue, 21, Integer.valueOf(arrayList2.size()), cp7Var3, null, null);
                        }
                        yp3Var = yp3Var;
                    } else {
                        cp7 cp7Var4 = cp7Var2;
                        if (z0.isEmpty()) {
                            cp7Var = cp7Var4;
                        } else {
                            for (int i10 = 0; i10 < z0.size(); i10++) {
                                cp7Var4.i.remove(z0.get(i10));
                            }
                            cp7Var4.h.addAll(z0);
                            cp7Var = cp7Var4;
                            yn4.H0(cp7Var, cp7Var4.g, cp7Var4.b, cp7Var4.c, cp7Var4.n, cp7Var4.m, cp7Var4.h, cp7Var4.i, longSparseIntArray, false, false, true, true, false, yp3Var, null);
                        }
                        yp3Var = yp3Var;
                        long longValue2 = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                        cp7 cp7Var5 = cp7Var;
                        UndoView D32 = yp3Var.D3();
                        if (D32 != null) {
                            D32.k(longValue2, 20, Integer.valueOf(z0.size()), cp7Var5, null, null);
                        }
                    }
                } else {
                    yp3Var.presentFragment(new yn4(null, z0));
                }
                yp3Var.H3(true);
                pp4Var.dismiss();
                return;
            case 2:
                zt4 zt4Var = (zt4) obj;
                Runnable runnable = ((rt4) zt4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    zt4Var.c(false);
                    return;
                }
                return;
            case 3:
                gw4 gw4Var = (gw4) obj;
                ArrayList arrayList3 = gw4Var.a2;
                ArrayList arrayList4 = gw4Var.c2;
                if (!(view instanceof bp5) || (i3 = (i - 1) - gw4Var.l2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = cm3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((bp5) view).c(true, true);
                } else {
                    if (gw4Var.b2.contains(Long.valueOf(n))) {
                        int i11 = -gw4Var.w2;
                        gw4Var.w2 = i11;
                        an.F3(i11, view, null);
                        oz0.H.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = gw4Var.q1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().b2(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat O0 = eVar.getMessagesController().O0(Long.valueOf(-n));
                            String M0 = xg2.V(O0) ? oo6.M0(2131750594, null) : oo6.M0(2131750595, null);
                            arrayList5.add(O0);
                            str = M0;
                        }
                        if (gw4Var.x2 != n || System.currentTimeMillis() - gw4Var.y2 > 1500) {
                            gw4Var.x2 = n;
                            gw4Var.y2 = System.currentTimeMillis();
                            p51 g = new w51(gw4Var.e2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((bp5) view).c(false, true);
                }
                gw4Var.Y0(true);
                gw4Var.Z0();
                gw4Var.U0(false);
                return;
            case 4:
                c65 c65Var = (c65) obj;
                byte b2 = c65Var.k1;
                ArrayList arrayList6 = c65Var.l1;
                ArrayList arrayList7 = c65Var.m1;
                HashSet hashSet = c65Var.n1;
                if (c65Var.Q1 || (view instanceof x55)) {
                    return;
                }
                if (i != 0) {
                    c65Var.T1 = false;
                    y55 y55Var = (y55) arrayList7.get(i - 1);
                    if (!hashSet.remove(Long.valueOf(y55Var.a))) {
                        if (hashSet.size() >= c65Var.o1) {
                            an.F3(-3.0f, view, null);
                            try {
                                view.performHapticFeedback(3);
                            } catch (Throwable unused) {
                            }
                            String str2 = c65Var.p1;
                            if (str2 == null || (meVar = c65Var.K1) == null) {
                                return;
                            }
                            new w51(meVar, c65Var.K0).Q(R.raw.chats_infotip, 36, str2).j();
                            return;
                        }
                        hashSet.add(Long.valueOf(y55Var.a));
                        if (b2 == 0 && arrayList6.size() > 1 && hashSet.size() == arrayList6.size()) {
                            hashSet.clear();
                        }
                    }
                } else {
                    if (b2 != 0 && c65Var.o1 != Integer.MAX_VALUE) {
                        return;
                    }
                    if (b2 == 0) {
                        c65Var.T1 = hashSet.isEmpty() && !c65Var.T1;
                        hashSet.clear();
                    } else {
                        boolean z02 = c65Var.z0();
                        int size2 = arrayList7.size();
                        while (i8 < size2) {
                            Object obj2 = arrayList7.get(i8);
                            i8++;
                            Long valueOf = Long.valueOf(((y55) obj2).a);
                            if (z02) {
                                hashSet.remove(valueOf);
                            } else {
                                hashSet.add(valueOf);
                            }
                        }
                    }
                }
                c65Var.C0();
                return;
            case 5:
                dp5 dp5Var = (dp5) obj;
                if (dp5Var.getParentActivity() != null) {
                    if (i == dp5Var.n || i == 0) {
                        if (dp5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", dp5Var.f.link));
                                w51.j(dp5Var).j();
                                return;
                            } catch (Exception e) {
                                lk4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != dp5Var.s) {
                        if (i == dp5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dp5Var.getParentActivity());
                            alertDialog$Builder.a.X = oo6.M0(2131745587, null);
                            alertDialog$Builder.a.V = oo6.M0(2131745584, null);
                            alertDialog$Builder.j(oo6.M0(2131745585, null), new s55((Object) dp5Var, (byte) 13));
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            dp5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (dp5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", dp5Var.f.link);
                            dp5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131748752, null)), 500);
                            return;
                        } catch (Exception e2) {
                            lk4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 6:
                ((np5) obj).n0(i, view);
                return;
            case 7:
                sp5 sp5Var = (sp5) obj;
                if (i == sp5Var.b2) {
                    sp5Var.Z1.a.W0(true);
                    sp5Var.dismiss();
                    return;
                } else {
                    if (view instanceof qw6) {
                        qw6 qw6Var = (qw6) view;
                        if (sp5Var.Y1.contains(Long.valueOf(qw6Var.getUserId()))) {
                            return;
                        }
                        sp5Var.Z1.a.a1(qw6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 8:
                ((w46) obj).m0(i, view);
                return;
            case 9:
                bs8 bs8Var = (bs8) obj;
                jb8 jb8Var = (jb8) jb8.a().get(i);
                bs8Var.Y0.setTypeface(jb8Var.a);
                rm8 e3 = rm8.e(bs8Var.u1);
                String str3 = jb8Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                cb4 cb4Var = bs8Var.w0;
                if (cb4Var instanceof ynd) {
                    ((ynd) cb4Var).setTypeface(jb8Var);
                }
                bs8Var.w0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).q0(i, view);
                return;
            case 11:
                ih6 ih6Var = (ih6) obj;
                HashSet hashSet2 = ih6Var.s2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    ih6Var.r1();
                    return;
                }
                if (view instanceof bp5) {
                    if (ih6Var.S1 || !((i4 = ih6Var.b2) == 11 || i4 == 34)) {
                        bp5 bp5Var = (bp5) view;
                        Object object = bp5Var.getObject();
                        if (!bp5Var.S) {
                            if (hashSet2.contains(object)) {
                                hashSet2.remove(object);
                            } else {
                                hashSet2.add(object);
                            }
                            bp5Var.c(hashSet2.contains(object), true);
                            ih6Var.r1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i12 = -ih6Var.O2;
                            ih6Var.O2 = i12;
                            an.F3(i12, bp5Var, null);
                            oz0.H.a();
                            String l = j >= 0 ? nee.l(wp7.w1(ih6Var.a).b2(Long.valueOf(j))) : "";
                            boolean T3 = wp7.w1(ih6Var.a).T3();
                            ViewGroup viewGroup = ih6Var.b;
                            (T3 ? new w51((FrameLayout) viewGroup, ih6Var.K0).Q(R.raw.star_premium_2, 36, an.X2(oo6.a0(null, null, 2131743209, l))) : new w51((FrameLayout) viewGroup, ih6Var.K0).K(R.raw.star_premium_2, an.X2(oo6.a0(null, null, 2131743209, l)), oo6.M0(2131743208, null), new sg6(ih6Var, z3 ? 1 : 0))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 12:
            case 13:
                ((id7) obj).h(view);
                return;
            case 14:
                ((hj7) obj).onBackPressed();
                return;
            case 15:
                sj7 sj7Var = (sj7) obj;
                int i13 = sj7Var.M;
                if (i < i13 || i >= sj7Var.N) {
                    return;
                }
                hh7 hh7Var = (hh7) sj7Var.y.get(i - i13);
                if (hh7Var.I4()) {
                    if (sj7Var.l0(hh7Var)) {
                        return;
                    }
                    sj7Var.getOrCreateStoryViewer().J(sj7Var.getParentActivity(), hh7Var.l, vob.a(sj7Var.f));
                    return;
                }
                long E0 = hh7.E0(hh7Var.k);
                Bundle bundle = new Bundle();
                if (cm3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", hh7Var.i1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (sj7Var.getMessagesController().C(bundle, sj7Var, null, null)) {
                    sj7Var.presentFragment(new qx1(bundle));
                    return;
                }
                return;
            case 16:
                ta8 ta8Var = (ta8) obj;
                ta8Var.m3.accept(Integer.valueOf(ta8Var.l3.b(i)));
                rm8 rm8Var = ta8Var.l3;
                rm8Var.c.put(Integer.valueOf(rm8Var.f), Integer.valueOf(rm8Var.b(i)));
                rm8Var.e = true;
                return;
            case 17:
                rtb rtbVar = (rtb) obj;
                jb8 jb8Var2 = (jb8) jb8.a().get(i);
                rtbVar.P0.setTypeface(jb8Var2.a);
                rm8 e4 = rm8.e(rtbVar.l1);
                String str4 = jb8Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                cb4 cb4Var2 = rtbVar.n0;
                if (cb4Var2 instanceof ynd) {
                    ((ynd) cb4Var2).setTypeface(jb8Var2);
                }
                rtbVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).A0(i, view);
                return;
            case 19:
                wj8 wj8Var = (wj8) obj;
                wj8Var.a(i, true);
                ij8 ij8Var = wj8Var.h;
                if (ij8Var != null) {
                    ij8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                bp8 bp8Var = (bp8) obj;
                ArrayList arrayList8 = bp8Var.n;
                ArrayList arrayList9 = bp8Var.f;
                v07 v07Var = bp8Var.N;
                if (v07Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    list = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str5 = (String) arrayList8.get(i);
                            ap8 ap8Var = bp8Var.x0;
                            if (ap8Var != null) {
                                ap8Var.i(str5);
                                return;
                            }
                            bp8Var.T.getSearchField().setText(str5);
                            bp8Var.T.getSearchField().setSelection(str5.length());
                            bp8Var.o0(bp8Var.T.getSearchField());
                            return;
                        }
                        if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bp8Var.getParentActivity());
                            alertDialog$Builder2.a.V = oo6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = oo6.M0(2131751984, null);
                            alertDialog$Builder2.j(oo6.M0(2131752022, null), new to8(bp8Var, z4 ? 1 : 0));
                            alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                            df dfVar = alertDialog$Builder2.a;
                            bp8Var.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                hrd.X(textView, fqd.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    k25 k25Var = v07Var.f;
                    list = k25Var != null ? new c35(Collections.EMPTY_LIST, k25Var.e, v07Var.g) : new ArrayList(v07Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                t7 t7Var = bp8Var.T;
                if (t7Var != null) {
                    an.x1(t7Var.getSearchField());
                }
                if (bp8Var.c0) {
                    bp8Var.n0(view, list.get(i));
                    return;
                }
                byte b3 = bp8Var.X;
                if (b3 == 1 || b3 == 3) {
                    i5 = 1;
                } else {
                    if (b3 != 2) {
                        i7 = 10;
                        if (b3 != 10) {
                            if (bp8Var.Y == null) {
                                i7 = 4;
                            } else {
                                i5 = 0;
                            }
                        }
                    }
                    i5 = i7;
                }
                PhotoViewer.s0().U1(null, bp8Var, null);
                PhotoViewer s0 = PhotoViewer.s0();
                int i14 = bp8Var.L;
                boolean z6 = bp8Var.M;
                s0.h = i14;
                s0.n = z6;
                PhotoViewer.s0().p1(list, i, i5, bp8Var.p0, bp8Var.B0, bp8Var.Y);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!photoViewer.j7.isEmpty() && (i6 = photoViewer.R4) >= 0 && i6 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof y07) {
                        ((y07) obj3).s = photoViewer.m0();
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
                sx8 sx8Var = (sx8) obj;
                boolean[] zArr = sx8Var.x;
                if (i == sx8Var.s0) {
                    sx8Var.p0();
                    return;
                }
                if (view instanceof cnd) {
                    cnd cndVar = (cnd) view;
                    boolean z7 = sx8Var.P;
                    vxb vxbVar = sx8Var.U;
                    if (vxbVar != null) {
                        vxbVar.f();
                    }
                    if (sx8Var.M) {
                        int i15 = -sx8Var.S;
                        sx8Var.S = i15;
                        an.F3(i15, cndVar, null);
                        oz0.H.a();
                        return;
                    }
                    if (i == sx8Var.v0) {
                        z = !sx8Var.K;
                        sx8Var.K = z;
                    } else {
                        int i16 = sx8Var.y0;
                        if (i == i16) {
                            z = !sx8Var.L;
                            sx8Var.L = z;
                        } else {
                            if (i == sx8Var.z0) {
                                z2 = !sx8Var.N;
                                sx8Var.N = z2;
                                sx8Var.D0();
                                int i17 = sx8Var.y0;
                                if (i17 >= 0 && i16 < 0) {
                                    sx8Var.b.i(i17);
                                } else if (i16 >= 0 && i17 < 0) {
                                    sx8Var.b.s(i16);
                                }
                            } else if (i == sx8Var.w0) {
                                boolean z8 = sx8Var.O;
                                z2 = !z8;
                                sx8Var.O = z2;
                                if (!z8 && sx8Var.P) {
                                    int i18 = sx8Var.n0;
                                    sx8Var.P = false;
                                    sx8Var.D0();
                                    qo9 N = sx8Var.c.N(sx8Var.x0);
                                    if (N != null) {
                                        ((cnd) N.a).setChecked(false);
                                    } else {
                                        sx8Var.b.g(sx8Var.x0);
                                    }
                                    sx8Var.b.q(i18, 2);
                                }
                            } else {
                                if (sx8Var.R != 0) {
                                    return;
                                }
                                z = !sx8Var.P;
                                sx8Var.P = z;
                                int i19 = sx8Var.n0;
                                sx8Var.D0();
                                boolean z9 = sx8Var.P;
                                qx8 qx8Var = sx8Var.b;
                                if (z9) {
                                    qx8Var.p(sx8Var.n0, 2);
                                } else {
                                    qx8Var.q(i19, 2);
                                }
                                if (sx8Var.P && sx8Var.O) {
                                    sx8Var.O = false;
                                    qo9 N2 = sx8Var.c.N(sx8Var.w0);
                                    if (N2 != null) {
                                        ((cnd) N2.a).setChecked(false);
                                    } else {
                                        sx8Var.b.g(sx8Var.w0);
                                    }
                                }
                                if (sx8Var.P) {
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
                    if (sx8Var.Q && !sx8Var.P) {
                        sx8Var.c.getChildCount();
                        sx8Var.h.a();
                    }
                    for (int i21 = sx8Var.r0; i21 < sx8Var.r0 + sx8Var.H; i21++) {
                        qo9 N3 = sx8Var.c.N(i21);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof vx8) {
                                vx8 vx8Var = (vx8) view2;
                                vx8Var.n(sx8Var.P, true);
                                vx8Var.r.a(zArr[i21 - sx8Var.r0], z7);
                                if (vx8Var.getTop() > an.M(40.0f) && i == sx8Var.x0 && !sx8Var.Q) {
                                    sx8Var.h.c(vx8Var.getCheckBox());
                                    sx8Var.Q = true;
                                }
                            }
                        }
                    }
                    cndVar.setChecked(z);
                    sx8Var.s0();
                    return;
                }
                return;
            case 23:
                ((PremiumPreviewFragment) obj).B0(i, view);
                return;
            case 24:
                r19 r19Var = (r19) obj;
                PremiumPreviewFragment premiumPreviewFragment = r19Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                o19 o19Var = r19Var.e;
                if (view.isEnabled() && (view instanceof e29)) {
                    e29 e29Var = (e29) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(e29Var.getTier());
                    premiumPreviewFragment.G0(true);
                    e29Var.c(true, true);
                    for (int i22 = 0; i22 < o19Var.getChildCount(); i22++) {
                        View childAt = o19Var.getChildAt(i22);
                        if (childAt instanceof e29) {
                            e29 e29Var2 = (e29) childAt;
                            if (e29Var2.getTier() != e29Var.getTier()) {
                                e29Var2.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < o19Var.getHiddenChildCount(); i23++) {
                        View Z = o19Var.Z(i23);
                        if (Z instanceof e29) {
                            e29 e29Var3 = (e29) Z;
                            if (e29Var3.getTier() != e29Var.getTier()) {
                                e29Var3.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < o19Var.getCachedChildCount(); i24++) {
                        View S = o19Var.S(i24);
                        if (S instanceof e29) {
                            e29 e29Var4 = (e29) S;
                            if (e29Var4.getTier() != e29Var.getTier()) {
                                e29Var4.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < o19Var.getAttachedScrapChildCount(); i25++) {
                        View R = o19Var.R(i25);
                        if (R instanceof e29) {
                            e29 e29Var5 = (e29) R;
                            if (e29Var5.getTier() != e29Var.getTier()) {
                                e29Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((t19Var = premiumPreviewFragment.f) == null || t19Var.a.months >= ((t19) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        r14 = false;
                    }
                    an.W3(frameLayout, r14);
                    return;
                }
                return;
            case 25:
                q09 q09Var = (q09) obj;
                if (view != null) {
                    q09Var.I1(view, true);
                    q09Var.o3 = false;
                    q09Var.C0(0, view.getTop() - ((q09Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), an.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                v39 v39Var = (v39) obj;
                boolean z11 = v39Var.H;
                if (i == v39Var.x) {
                    df dfVar2 = dl.L(v39Var.getParentActivity(), oo6.M0(2131747478, null), oo6.M0(2131747479, null), oo6.M0(2131751521, null), new i07((Object) v39Var, (byte) 14), null).a;
                    dfVar2.show();
                    dfVar2.i();
                    return;
                }
                if (i != v39Var.f) {
                    if (i < v39Var.r || i >= v39Var.s) {
                        return;
                    }
                    if (z11 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", v39Var.getMessagesController().C0.keyAt(i - v39Var.r));
                    v39Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z11 != 1) {
                    Bundle m = rw2.m("isNeverShare", true);
                    if (z11 == 2) {
                        m.putInt("chatAddType", 2);
                    }
                    to5 to5Var = new to5(m);
                    to5Var.x = new r39(v39Var);
                    v39Var.presentFragment(to5Var);
                    return;
                }
                hm3 hm3Var = new hm3(null);
                hm3Var.d = new Paint();
                hm3Var.f = new gm3[2];
                hm3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                yp3 yp3Var2 = new yp3(bundle3);
                hm3Var.a = yp3Var2;
                yp3Var2.H2 = new dm3(hm3Var);
                yp3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                hm3Var.b = contactsActivity;
                contactsActivity.Y = new dm3(hm3Var);
                contactsActivity.onFragmentCreate();
                v39Var.presentFragment(hm3Var);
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
