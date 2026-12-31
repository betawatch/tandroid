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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class si4 implements fb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ si4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fb9
    public final void f(int i, View view) {
        mf7 mf7Var;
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
        br8 br8Var;
        byte b = this.a;
        int i7 = 3;
        int i8 = 0;
        boolean z3 = false;
        boolean z4 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                hj4 hj4Var = (hj4) obj;
                if (view instanceof qia) {
                    hj4Var.e(i, view, ((qia) view).getMessage(), 0);
                    return;
                }
                if (view instanceof tia) {
                    hj4Var.e(i, view, ((tia) view).getMessage(), 0);
                    return;
                }
                if (view instanceof mia) {
                    hj4Var.e(i, view, ((mia) view).getMessage(), 0);
                    return;
                } else if (view instanceof dx2) {
                    hj4Var.e(i, view, ((dx2) view).getMessageObject(), 0);
                    return;
                } else {
                    if (view instanceof hh3) {
                        hj4Var.e(i, view, ((hh3) view).getMessage(), 0);
                        return;
                    }
                    return;
                }
            case 1:
                jj4 jj4Var = (jj4) obj;
                mm2 mm2Var = jj4Var.s1;
                ArrayList arrayList = ((jj4) jj4Var.m1.e).t1;
                mf7 mf7Var2 = i < arrayList.size() ? (mf7) arrayList.get(i) : null;
                boolean z5 = view instanceof my0 ? ((my0) view).e : false;
                jl3 jl3Var = (jl3) ((tg2) mm2Var.b).b;
                ArrayList arrayList2 = jl3Var.N2;
                ArrayList y0 = jj4.y0(jl3Var, mf7Var2, arrayList2, true, false);
                if (!z5) {
                    int size = y0.size() + (mf7Var2 != null ? mf7Var2.h.size() : 0);
                    if ((size > jl3Var.getMessagesController().r4.t1.f() && !jl3Var.getUserConfig().p()) || size > jl3Var.getMessagesController().r4.u1.f()) {
                        Context context = jl3Var.fragmentView.getContext();
                        i2 = ((e) jl3Var).currentAccount;
                        jl3Var.showDialog(new z76(4, i2, null, context, jl3Var));
                        jj4Var.dismiss();
                        return;
                    }
                }
                if (mf7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = mf7Var2.j;
                    if (z5) {
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            mf7Var2.i.add((Long) arrayList2.get(i9));
                            mf7Var2.h.remove(arrayList2.get(i9));
                        }
                        mf7 mf7Var3 = mf7Var2;
                        yh4.H0(mf7Var3, mf7Var2.g, mf7Var2.b, mf7Var2.c, mf7Var2.n, mf7Var2.m, mf7Var2.h, mf7Var2.i, longSparseIntArray, false, false, true, true, false, jl3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView D3 = jl3Var.D3();
                        if (D3 != null) {
                            D3.k(longValue, 21, Integer.valueOf(arrayList2.size()), mf7Var3, null, null);
                        }
                        jl3Var = jl3Var;
                    } else {
                        mf7 mf7Var4 = mf7Var2;
                        if (y0.isEmpty()) {
                            mf7Var = mf7Var4;
                        } else {
                            for (int i10 = 0; i10 < y0.size(); i10++) {
                                mf7Var4.i.remove(y0.get(i10));
                            }
                            mf7Var4.h.addAll(y0);
                            mf7Var = mf7Var4;
                            yh4.H0(mf7Var, mf7Var4.g, mf7Var4.b, mf7Var4.c, mf7Var4.n, mf7Var4.m, mf7Var4.h, mf7Var4.i, longSparseIntArray, false, false, true, true, false, jl3Var, null);
                        }
                        jl3Var = jl3Var;
                        long longValue2 = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        mf7 mf7Var5 = mf7Var;
                        UndoView D32 = jl3Var.D3();
                        if (D32 != null) {
                            D32.k(longValue2, 20, Integer.valueOf(y0.size()), mf7Var5, null, null);
                        }
                    }
                } else {
                    jl3Var.presentFragment(new yh4(null, y0));
                }
                jl3Var.H3(true);
                jj4Var.dismiss();
                return;
            case 2:
                rn4 rn4Var = (rn4) obj;
                Runnable runnable = ((jn4) rn4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    rn4Var.c(false);
                    return;
                }
                return;
            case 3:
                vp4 vp4Var = (vp4) obj;
                ArrayList arrayList3 = vp4Var.a2;
                ArrayList arrayList4 = vp4Var.c2;
                if (!(view instanceof tg5) || (i3 = (i - 1) - vp4Var.l2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = nth.n((bnc) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((tg5) view).c(true, true);
                } else {
                    if (vp4Var.b2.contains(Long.valueOf(n))) {
                        int i11 = -vp4Var.w2;
                        vp4Var.w2 = i11;
                        pm.F3(i11, view, null);
                        dy0.H.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = vp4Var.q1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().b2(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            iqb O0 = eVar.getMessagesController().O0(Long.valueOf(-n));
                            String M0 = gd2.V(O0) ? rf6.M0(2131750594, null) : rf6.M0(2131750595, null);
                            arrayList5.add(O0);
                            str = M0;
                        }
                        if (vp4Var.x2 != n || System.currentTimeMillis() - vp4Var.y2 > 1500) {
                            vp4Var.x2 = n;
                            vp4Var.y2 = System.currentTimeMillis();
                            c41 g = new j41(vp4Var.e2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((tg5) view).c(false, true);
                }
                vp4Var.Y0(true);
                vp4Var.Z0();
                vp4Var.U0(false);
                return;
            case 4:
                nz4 nz4Var = (nz4) obj;
                byte b2 = nz4Var.k1;
                ArrayList arrayList6 = nz4Var.l1;
                ArrayList arrayList7 = nz4Var.m1;
                HashSet hashSet = nz4Var.n1;
                if (nz4Var.Q1 || (view instanceof jz4)) {
                    return;
                }
                if (i != 0) {
                    nz4Var.T1 = false;
                    kz4 kz4Var = (kz4) arrayList7.get(i - 1);
                    if (!hashSet.remove(Long.valueOf(kz4Var.a))) {
                        if (hashSet.size() >= nz4Var.o1) {
                            pm.F3(-3.0f, view, null);
                            try {
                                view.performHapticFeedback(3);
                            } catch (Throwable unused) {
                            }
                            String str2 = nz4Var.p1;
                            if (str2 == null || (keVar = nz4Var.K1) == null) {
                                return;
                            }
                            new j41(keVar, nz4Var.K0).Q(R.raw.chats_infotip, 36, str2).j();
                            return;
                        }
                        hashSet.add(Long.valueOf(kz4Var.a));
                        if (b2 == 0 && arrayList6.size() > 1 && hashSet.size() == arrayList6.size()) {
                            hashSet.clear();
                        }
                    }
                } else {
                    if (b2 != 0 && nz4Var.o1 != Integer.MAX_VALUE) {
                        return;
                    }
                    if (b2 == 0) {
                        nz4Var.T1 = hashSet.isEmpty() && !nz4Var.T1;
                        hashSet.clear();
                    } else {
                        boolean y02 = nz4Var.y0();
                        int size2 = arrayList7.size();
                        while (i8 < size2) {
                            Object obj2 = arrayList7.get(i8);
                            i8++;
                            Long valueOf = Long.valueOf(((kz4) obj2).a);
                            if (y02) {
                                hashSet.remove(valueOf);
                            } else {
                                hashSet.add(valueOf);
                            }
                        }
                    }
                }
                nz4Var.B0();
                return;
            case 5:
                ug5 ug5Var = (ug5) obj;
                if (ug5Var.getParentActivity() != null) {
                    if (i == ug5Var.n || i == 0) {
                        if (ug5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ug5Var.f.link));
                                j41.j(ug5Var).j();
                                return;
                            } catch (Exception e) {
                                qe4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != ug5Var.s) {
                        if (i == ug5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ug5Var.getParentActivity());
                            alertDialog$Builder.a.X = rf6.M0(2131745554, null);
                            alertDialog$Builder.a.V = rf6.M0(2131745551, null);
                            alertDialog$Builder.j(rf6.M0(2131745552, null), new dz4((Object) ug5Var, (byte) 13));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            ug5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (ug5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", ug5Var.f.link);
                            ug5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131748752, null)), 500);
                            return;
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 6:
                ((ch5) obj).m0(i, view);
                return;
            case 7:
                gh5 gh5Var = (gh5) obj;
                if (i == gh5Var.b2) {
                    gh5Var.Z1.a.W0(true);
                    gh5Var.dismiss();
                    return;
                } else {
                    if (view instanceof nn6) {
                        nn6 nn6Var = (nn6) view;
                        if (gh5Var.Y1.contains(Long.valueOf(nn6Var.getUserId()))) {
                            return;
                        }
                        gh5Var.Z1.a.a1(nn6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 8:
                ((bw5) obj).l0(i, view);
                return;
            case 9:
                oh8 oh8Var = (oh8) obj;
                y18 y18Var = (y18) y18.a().get(i);
                oh8Var.Y0.setTypeface(y18Var.a);
                jc8 e3 = jc8.e(oh8Var.u1);
                String str3 = y18Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                p54 p54Var = oh8Var.w0;
                if (p54Var instanceof rse) {
                    ((rse) p54Var).setTypeface(y18Var);
                }
                oh8Var.v0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).k0(i, view);
                return;
            case 11:
                z76 z76Var = (z76) obj;
                HashSet hashSet2 = z76Var.s2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    iqb currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    z76Var.r1();
                    return;
                }
                if (view instanceof tg5) {
                    if (z76Var.S1 || !((i4 = z76Var.b2) == 11 || i4 == 34)) {
                        tg5 tg5Var = (tg5) view;
                        Object object = tg5Var.getObject();
                        if (!tg5Var.S) {
                            if (hashSet2.contains(object)) {
                                hashSet2.remove(object);
                            } else {
                                hashSet2.add(object);
                            }
                            tg5Var.c(hashSet2.contains(object), true);
                            z76Var.r1();
                            return;
                        }
                        if (object instanceof s8d) {
                            long j = ((s8d) object).id;
                            int i12 = -z76Var.O2;
                            z76Var.O2 = i12;
                            pm.F3(i12, tg5Var, null);
                            dy0.H.a();
                            String l = j >= 0 ? iif.l(gg7.w1(z76Var.a).b2(Long.valueOf(j))) : "";
                            boolean R3 = gg7.w1(z76Var.a).R3();
                            ViewGroup viewGroup = z76Var.b;
                            (R3 ? new j41((FrameLayout) viewGroup, z76Var.K0).Q(R.raw.star_premium_2, 36, pm.X2(rf6.a0(null, null, 2131743173, l))) : new j41((FrameLayout) viewGroup, z76Var.K0).K(R.raw.star_premium_2, pm.X2(rf6.a0(null, null, 2131743173, l)), rf6.M0(2131743172, null), new m76(z76Var, z3 ? 1 : 0))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 12:
            case 13:
                ((i47) obj).i(view);
                return;
            case 14:
                ((w97) obj).onBackPressed();
                return;
            case 15:
                da7 da7Var = (da7) obj;
                int i13 = da7Var.M;
                if (i < i13 || i >= da7Var.N) {
                    return;
                }
                z77 z77Var = (z77) da7Var.y.get(i - i13);
                if (z77Var.K4()) {
                    if (da7Var.k0(z77Var)) {
                        return;
                    }
                    da7Var.getOrCreateStoryViewer().J(da7Var.getParentActivity(), z77Var.l, b9b.a(da7Var.f));
                    return;
                }
                long E0 = z77.E0(z77Var.k);
                Bundle bundle = new Bundle();
                if (nth.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", z77Var.j1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (da7Var.getMessagesController().C(bundle, da7Var, null, null)) {
                    da7Var.presentFragment(new wu1(bundle));
                    return;
                }
                return;
            case 16:
                i18 i18Var = (i18) obj;
                i18Var.m3.accept(Integer.valueOf(i18Var.l3.b(i)));
                jc8 jc8Var = i18Var.l3;
                jc8Var.c.put(Integer.valueOf(jc8Var.f), Integer.valueOf(jc8Var.b(i)));
                jc8Var.e = true;
                return;
            case 17:
                sdb sdbVar = (sdb) obj;
                y18 y18Var2 = (y18) y18.a().get(i);
                sdbVar.P0.setTypeface(y18Var2.a);
                jc8 e4 = jc8.e(sdbVar.l1);
                String str4 = y18Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                p54 p54Var2 = sdbVar.n0;
                if (p54Var2 instanceof rse) {
                    ((rse) p54Var2).setTypeface(y18Var2);
                }
                sdbVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).z0(i, view);
                return;
            case 19:
                v98 v98Var = (v98) obj;
                v98Var.a(i, true);
                h98 h98Var = v98Var.h;
                if (h98Var != null) {
                    h98Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                pe8 pe8Var = (pe8) obj;
                ArrayList arrayList8 = pe8Var.n;
                ArrayList arrayList9 = pe8Var.f;
                ur6 ur6Var = pe8Var.N;
                if (ur6Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    list = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str5 = (String) arrayList8.get(i);
                            oe8 oe8Var = pe8Var.x0;
                            if (oe8Var != null) {
                                oe8Var.K(str5);
                                return;
                            }
                            pe8Var.T.getSearchField().setText(str5);
                            pe8Var.T.getSearchField().setSelection(str5.length());
                            pe8Var.n0(pe8Var.T.getSearchField());
                            return;
                        }
                        if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pe8Var.getParentActivity());
                            alertDialog$Builder2.a.V = rf6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = rf6.M0(2131751984, null);
                            alertDialog$Builder2.j(rf6.M0(2131752022, null), new he8(pe8Var, z4 ? 1 : 0));
                            alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                            bf bfVar = alertDialog$Builder2.a;
                            pe8Var.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    wv4 wv4Var = ur6Var.f;
                    list = wv4Var != null ? new ow4(Collections.EMPTY_LIST, wv4Var.e, ur6Var.g) : new ArrayList(ur6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                t7 t7Var = pe8Var.T;
                if (t7Var != null) {
                    pm.x1(t7Var.getSearchField());
                }
                if (pe8Var.c0) {
                    pe8Var.m0(view, list.get(i));
                    return;
                }
                byte b3 = pe8Var.X;
                if (b3 == 1 || b3 == 3) {
                    i5 = 1;
                } else {
                    if (b3 != 2) {
                        i7 = 10;
                        if (b3 != 10) {
                            if (pe8Var.Y == null) {
                                i7 = 4;
                            } else {
                                i5 = 0;
                            }
                        }
                    }
                    i5 = i7;
                }
                PhotoViewer.q0().U1(null, pe8Var, null);
                PhotoViewer q0 = PhotoViewer.q0();
                int i14 = pe8Var.L;
                boolean z6 = pe8Var.M;
                q0.h = i14;
                q0.n = z6;
                PhotoViewer.q0().p1(list, i, i5, pe8Var.p0, pe8Var.B0, pe8Var.Y);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (!photoViewer.j7.isEmpty() && (i6 = photoViewer.R4) >= 0 && i6 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof xr6) {
                        ((xr6) obj3).s = photoViewer.k0();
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
                fn8 fn8Var = (fn8) obj;
                boolean[] zArr = fn8Var.x;
                if (i == fn8Var.s0) {
                    fn8Var.o0();
                    return;
                }
                if (view instanceof vre) {
                    vre vreVar = (vre) view;
                    boolean z7 = fn8Var.P;
                    bib bibVar = fn8Var.U;
                    if (bibVar != null) {
                        bibVar.f();
                    }
                    if (fn8Var.M) {
                        int i15 = -fn8Var.S;
                        fn8Var.S = i15;
                        pm.F3(i15, vreVar, null);
                        dy0.H.a();
                        return;
                    }
                    if (i == fn8Var.v0) {
                        z = !fn8Var.K;
                        fn8Var.K = z;
                    } else {
                        int i16 = fn8Var.y0;
                        if (i == i16) {
                            z = !fn8Var.L;
                            fn8Var.L = z;
                        } else {
                            if (i == fn8Var.z0) {
                                z2 = !fn8Var.N;
                                fn8Var.N = z2;
                                fn8Var.C0();
                                int i17 = fn8Var.y0;
                                if (i17 >= 0 && i16 < 0) {
                                    fn8Var.b.i(i17);
                                } else if (i16 >= 0 && i17 < 0) {
                                    fn8Var.b.s(i16);
                                }
                            } else if (i == fn8Var.w0) {
                                boolean z8 = fn8Var.O;
                                z2 = !z8;
                                fn8Var.O = z2;
                                if (!z8 && fn8Var.P) {
                                    int i18 = fn8Var.n0;
                                    fn8Var.P = false;
                                    fn8Var.C0();
                                    rc9 N = fn8Var.c.N(fn8Var.x0);
                                    if (N != null) {
                                        ((vre) N.a).setChecked(false);
                                    } else {
                                        fn8Var.b.g(fn8Var.x0);
                                    }
                                    fn8Var.b.q(i18, 2);
                                }
                            } else {
                                if (fn8Var.R != 0) {
                                    return;
                                }
                                z = !fn8Var.P;
                                fn8Var.P = z;
                                int i19 = fn8Var.n0;
                                fn8Var.C0();
                                boolean z9 = fn8Var.P;
                                st stVar = fn8Var.b;
                                if (z9) {
                                    stVar.p(fn8Var.n0, 2);
                                } else {
                                    stVar.q(i19, 2);
                                }
                                if (fn8Var.P && fn8Var.O) {
                                    fn8Var.O = false;
                                    rc9 N2 = fn8Var.c.N(fn8Var.w0);
                                    if (N2 != null) {
                                        ((vre) N2.a).setChecked(false);
                                    } else {
                                        fn8Var.b.g(fn8Var.w0);
                                    }
                                }
                                if (fn8Var.P) {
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
                    if (fn8Var.Q && !fn8Var.P) {
                        fn8Var.c.getChildCount();
                        fn8Var.h.a();
                    }
                    for (int i21 = fn8Var.r0; i21 < fn8Var.r0 + fn8Var.H; i21++) {
                        rc9 N3 = fn8Var.c.N(i21);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof in8) {
                                in8 in8Var = (in8) view2;
                                in8Var.n(fn8Var.P, true);
                                in8Var.r.a(zArr[i21 - fn8Var.r0], z7);
                                if (in8Var.getTop() > pm.M(40.0f) && i == fn8Var.x0 && !fn8Var.Q) {
                                    fn8Var.h.c(in8Var.getCheckBox());
                                    fn8Var.Q = true;
                                }
                            }
                        }
                    }
                    vreVar.setChecked(z);
                    fn8Var.r0();
                    return;
                }
                return;
            case 23:
                ((PremiumPreviewFragment) obj).A0(i, view);
                return;
            case 24:
                zq8 zq8Var = (zq8) obj;
                PremiumPreviewFragment premiumPreviewFragment = zq8Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                xq8 xq8Var = zq8Var.e;
                if (view.isEnabled() && (view instanceof lr8)) {
                    lr8 lr8Var = (lr8) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(lr8Var.getTier());
                    premiumPreviewFragment.F0(true);
                    lr8Var.c(true, true);
                    for (int i22 = 0; i22 < xq8Var.getChildCount(); i22++) {
                        View childAt = xq8Var.getChildAt(i22);
                        if (childAt instanceof lr8) {
                            lr8 lr8Var2 = (lr8) childAt;
                            if (lr8Var2.getTier() != lr8Var.getTier()) {
                                lr8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < xq8Var.getHiddenChildCount(); i23++) {
                        View Z = xq8Var.Z(i23);
                        if (Z instanceof lr8) {
                            lr8 lr8Var3 = (lr8) Z;
                            if (lr8Var3.getTier() != lr8Var.getTier()) {
                                lr8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < xq8Var.getCachedChildCount(); i24++) {
                        View S = xq8Var.S(i24);
                        if (S instanceof lr8) {
                            lr8 lr8Var4 = (lr8) S;
                            if (lr8Var4.getTier() != lr8Var.getTier()) {
                                lr8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < xq8Var.getAttachedScrapChildCount(); i25++) {
                        View R = xq8Var.R(i25);
                        if (R instanceof lr8) {
                            lr8 lr8Var5 = (lr8) R;
                            if (lr8Var5.getTier() != lr8Var.getTier()) {
                                lr8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((br8Var = premiumPreviewFragment.f) == null || br8Var.a.months >= ((br8) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        r14 = false;
                    }
                    pm.W3(frameLayout, r14);
                    return;
                }
                return;
            case 25:
                aq8 aq8Var = (aq8) obj;
                if (view != null) {
                    aq8Var.I1(view, true);
                    aq8Var.o3 = false;
                    aq8Var.C0(0, view.getTop() - ((aq8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), pm.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                xs8 xs8Var = (xs8) obj;
                boolean z11 = xs8Var.H;
                if (i == xs8Var.x) {
                    bf bfVar2 = sk.L(xs8Var.getParentActivity(), rf6.M0(2131747445, null), rf6.M0(2131747446, null), rf6.M0(2131751521, null), new uj6((Object) xs8Var, (byte) 18), null).a;
                    bfVar2.show();
                    bfVar2.i();
                    return;
                }
                if (i != xs8Var.f) {
                    if (i < xs8Var.r || i >= xs8Var.s) {
                        return;
                    }
                    if (z11 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", xs8Var.getMessagesController().C0.keyAt(i - xs8Var.r));
                    xs8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z11 != 1) {
                    Bundle m = os2.m("isNeverShare", true);
                    if (z11 == 2) {
                        m.putInt("chatAddType", 2);
                    }
                    mg5 mg5Var = new mg5(m);
                    mg5Var.x = new ws8(xs8Var);
                    xs8Var.presentFragment(mg5Var);
                    return;
                }
                uh3 uh3Var = new uh3(null);
                uh3Var.d = new Paint();
                uh3Var.f = new th3[2];
                uh3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                jl3 jl3Var2 = new jl3(bundle3);
                uh3Var.a = jl3Var2;
                jl3Var2.H2 = new qh3(uh3Var);
                jl3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                uh3Var.b = contactsActivity;
                contactsActivity.Y = new qh3(uh3Var);
                contactsActivity.onFragmentCreate();
                xs8Var.presentFragment(uh3Var);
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
