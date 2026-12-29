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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class el4 implements qg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ el4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qg9
    public final void f(int i, View view) {
        sj7 sj7Var;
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
        aw8 aw8Var;
        byte b = this.a;
        int i7 = 3;
        int i8 = 0;
        boolean z3 = false;
        boolean z4 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                vl4 vl4Var = (vl4) obj;
                if (view instanceof cpa) {
                    vl4Var.e(i, view, ((cpa) view).getMessage(), 0);
                    return;
                }
                if (view instanceof fpa) {
                    vl4Var.e(i, view, ((fpa) view).getMessage(), 0);
                    return;
                }
                if (view instanceof yoa) {
                    vl4Var.e(i, view, ((yoa) view).getMessage(), 0);
                    return;
                } else if (view instanceof sy2) {
                    vl4Var.e(i, view, ((sy2) view).getMessageObject(), 0);
                    return;
                } else {
                    if (view instanceof yi3) {
                        vl4Var.e(i, view, ((yi3) view).getMessage(), 0);
                        return;
                    }
                    return;
                }
            case 1:
                xl4 xl4Var = (xl4) obj;
                ao2 ao2Var = xl4Var.s1;
                ArrayList arrayList = ((xl4) xl4Var.m1.e).t1;
                sj7 sj7Var2 = i < arrayList.size() ? (sj7) arrayList.get(i) : null;
                boolean z5 = view instanceof xy0 ? ((xy0) view).e : false;
                an3 an3Var = (an3) ((gi2) ao2Var.b).b;
                ArrayList arrayList2 = an3Var.N2;
                ArrayList z0 = xl4.z0(an3Var, sj7Var2, arrayList2, true, false);
                if (!z5) {
                    int size = z0.size() + (sj7Var2 != null ? sj7Var2.h.size() : 0);
                    if ((size > an3Var.getMessagesController().r4.t1.f() && !an3Var.getUserConfig().p()) || size > an3Var.getMessagesController().r4.u1.f()) {
                        Context context = an3Var.fragmentView.getContext();
                        i2 = ((e) an3Var).currentAccount;
                        an3Var.showDialog(new kb6(4, i2, null, context, an3Var));
                        xl4Var.dismiss();
                        return;
                    }
                }
                if (sj7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = sj7Var2.j;
                    if (z5) {
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            sj7Var2.i.add((Long) arrayList2.get(i9));
                            sj7Var2.h.remove(arrayList2.get(i9));
                        }
                        sj7 sj7Var3 = sj7Var2;
                        ik4.H0(sj7Var3, sj7Var2.g, sj7Var2.b, sj7Var2.c, sj7Var2.n, sj7Var2.m, sj7Var2.h, sj7Var2.i, longSparseIntArray, false, false, true, true, false, an3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView D3 = an3Var.D3();
                        if (D3 != null) {
                            D3.k(longValue, 21, Integer.valueOf(arrayList2.size()), sj7Var3, null, null);
                        }
                        an3Var = an3Var;
                    } else {
                        sj7 sj7Var4 = sj7Var2;
                        if (z0.isEmpty()) {
                            sj7Var = sj7Var4;
                        } else {
                            for (int i10 = 0; i10 < z0.size(); i10++) {
                                sj7Var4.i.remove(z0.get(i10));
                            }
                            sj7Var4.h.addAll(z0);
                            sj7Var = sj7Var4;
                            ik4.H0(sj7Var, sj7Var4.g, sj7Var4.b, sj7Var4.c, sj7Var4.n, sj7Var4.m, sj7Var4.h, sj7Var4.i, longSparseIntArray, false, false, true, true, false, an3Var, null);
                        }
                        an3Var = an3Var;
                        long longValue2 = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                        sj7 sj7Var5 = sj7Var;
                        UndoView D32 = an3Var.D3();
                        if (D32 != null) {
                            D32.k(longValue2, 20, Integer.valueOf(z0.size()), sj7Var5, null, null);
                        }
                    }
                } else {
                    an3Var.presentFragment(new ik4(null, z0));
                }
                an3Var.H3(true);
                xl4Var.dismiss();
                return;
            case 2:
                dq4 dq4Var = (dq4) obj;
                Runnable runnable = ((vp4) dq4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    dq4Var.c(false);
                    return;
                }
                return;
            case 3:
                js4 js4Var = (js4) obj;
                ArrayList arrayList3 = js4Var.a2;
                ArrayList arrayList4 = js4Var.c2;
                if (!(view instanceof sj5) || (i3 = (i - 1) - js4Var.l2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = gj3.n((ukc) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((sj5) view).c(true, true);
                } else {
                    if (js4Var.b2.contains(Long.valueOf(n))) {
                        int i11 = -js4Var.w2;
                        js4Var.w2 = i11;
                        nm.F3(i11, view, null);
                        oy0.H.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = js4Var.q1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().b2(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            bxb O0 = eVar.getMessagesController().O0(Long.valueOf(-n));
                            String M0 = qe2.V(O0) ? fj6.M0(2131750594, null) : fj6.M0(2131750595, null);
                            arrayList5.add(O0);
                            str = M0;
                        }
                        if (js4Var.x2 != n || System.currentTimeMillis() - js4Var.y2 > 1500) {
                            js4Var.x2 = n;
                            js4Var.y2 = System.currentTimeMillis();
                            o41 g = new v41(js4Var.e2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((sj5) view).c(false, true);
                }
                js4Var.Y0(true);
                js4Var.Z0();
                js4Var.U0(false);
                return;
            case 4:
                c25 c25Var = (c25) obj;
                byte b2 = c25Var.k1;
                ArrayList arrayList6 = c25Var.l1;
                ArrayList arrayList7 = c25Var.m1;
                HashSet hashSet = c25Var.n1;
                if (c25Var.Q1 || (view instanceof y15)) {
                    return;
                }
                if (i != 0) {
                    c25Var.T1 = false;
                    z15 z15Var = (z15) arrayList7.get(i - 1);
                    if (!hashSet.remove(Long.valueOf(z15Var.a))) {
                        if (hashSet.size() >= c25Var.o1) {
                            nm.F3(-3.0f, view, null);
                            try {
                                view.performHapticFeedback(3);
                            } catch (Throwable unused) {
                            }
                            String str2 = c25Var.p1;
                            if (str2 == null || (ieVar = c25Var.K1) == null) {
                                return;
                            }
                            new v41(ieVar, c25Var.K0).Q(R.raw.chats_infotip, 36, str2).j();
                            return;
                        }
                        hashSet.add(Long.valueOf(z15Var.a));
                        if (b2 == 0 && arrayList6.size() > 1 && hashSet.size() == arrayList6.size()) {
                            hashSet.clear();
                        }
                    }
                } else {
                    if (b2 != 0 && c25Var.o1 != Integer.MAX_VALUE) {
                        return;
                    }
                    if (b2 == 0) {
                        c25Var.T1 = hashSet.isEmpty() && !c25Var.T1;
                        hashSet.clear();
                    } else {
                        boolean z02 = c25Var.z0();
                        int size2 = arrayList7.size();
                        while (i8 < size2) {
                            Object obj2 = arrayList7.get(i8);
                            i8++;
                            Long valueOf = Long.valueOf(((z15) obj2).a);
                            if (z02) {
                                hashSet.remove(valueOf);
                            } else {
                                hashSet.add(valueOf);
                            }
                        }
                    }
                }
                c25Var.C0();
                return;
            case 5:
                tj5 tj5Var = (tj5) obj;
                if (tj5Var.getParentActivity() != null) {
                    if (i == tj5Var.n || i == 0) {
                        if (tj5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tj5Var.f.link));
                                v41.j(tj5Var).j();
                                return;
                            } catch (Exception e) {
                                ug4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != tj5Var.s) {
                        if (i == tj5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tj5Var.getParentActivity());
                            alertDialog$Builder.a.X = fj6.M0(2131745554, null);
                            alertDialog$Builder.a.V = fj6.M0(2131745551, null);
                            alertDialog$Builder.j(fj6.M0(2131745552, null), new t15((Object) tj5Var, (byte) 13));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            tj5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (tj5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", tj5Var.f.link);
                            tj5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131748752, null)), 500);
                            return;
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 6:
                ((ek5) obj).n0(i, view);
                return;
            case 7:
                ik5 ik5Var = (ik5) obj;
                if (i == ik5Var.b2) {
                    ik5Var.Z1.a.W0(true);
                    ik5Var.dismiss();
                    return;
                } else {
                    if (view instanceof fr6) {
                        fr6 fr6Var = (fr6) view;
                        if (ik5Var.Y1.contains(Long.valueOf(fr6Var.getUserId()))) {
                            return;
                        }
                        ik5Var.Z1.a.a1(fr6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 8:
                ((mz5) obj).m0(i, view);
                return;
            case 9:
                jm8 jm8Var = (jm8) obj;
                i68 i68Var = (i68) i68.a().get(i);
                jm8Var.Y0.setTypeface(i68Var.a);
                fh8 e3 = fh8.e(jm8Var.u1);
                String str3 = i68Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                o74 o74Var = jm8Var.w0;
                if (o74Var instanceof pje) {
                    ((pje) o74Var).setTypeface(i68Var);
                }
                jm8Var.v0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).l0(i, view);
                return;
            case 11:
                kb6 kb6Var = (kb6) obj;
                HashSet hashSet2 = kb6Var.s2;
                if (view instanceof lb) {
                    lb lbVar = (lb) view;
                    bxb currentChannel = lbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    lbVar.r.a(hashSet2.contains(currentChannel), true);
                    kb6Var.r1();
                    return;
                }
                if (view instanceof sj5) {
                    if (kb6Var.S1 || !((i4 = kb6Var.b2) == 11 || i4 == 34)) {
                        sj5 sj5Var = (sj5) view;
                        Object object = sj5Var.getObject();
                        if (!sj5Var.S) {
                            if (hashSet2.contains(object)) {
                                hashSet2.remove(object);
                            } else {
                                hashSet2.add(object);
                            }
                            sj5Var.c(hashSet2.contains(object), true);
                            kb6Var.r1();
                            return;
                        }
                        if (object instanceof k2d) {
                            long j = ((k2d) object).id;
                            int i12 = -kb6Var.O2;
                            kb6Var.O2 = i12;
                            nm.F3(i12, sj5Var, null);
                            oy0.H.a();
                            String l = j >= 0 ? faf.l(mk7.w1(kb6Var.a).b2(Long.valueOf(j))) : "";
                            boolean R3 = mk7.w1(kb6Var.a).R3();
                            ViewGroup viewGroup = kb6Var.b;
                            (R3 ? new v41((FrameLayout) viewGroup, kb6Var.K0).Q(R.raw.star_premium_2, 36, nm.X2(fj6.a0(null, null, 2131743175, l))) : new v41((FrameLayout) viewGroup, kb6Var.K0).K(R.raw.star_premium_2, nm.X2(fj6.a0(null, null, 2131743175, l)), fj6.M0(2131743174, null), new wa6(kb6Var, z3 ? 1 : 0))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 12:
            case 13:
                ((g87) obj).h(view);
                return;
            case 14:
                ((be7) obj).onBackPressed();
                return;
            case 15:
                je7 je7Var = (je7) obj;
                int i13 = je7Var.M;
                if (i < i13 || i >= je7Var.N) {
                    return;
                }
                dc7 dc7Var = (dc7) je7Var.y.get(i - i13);
                if (dc7Var.K4()) {
                    if (je7Var.l0(dc7Var)) {
                        return;
                    }
                    je7Var.getOrCreateStoryViewer().J(je7Var.getParentActivity(), dc7Var.l, fgb.a(je7Var.f));
                    return;
                }
                long E0 = dc7.E0(dc7Var.k);
                Bundle bundle = new Bundle();
                if (gj3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", dc7Var.j1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (je7Var.getMessagesController().C(bundle, je7Var, null, null)) {
                    je7Var.presentFragment(new yv1(bundle));
                    return;
                }
                return;
            case 16:
                s58 s58Var = (s58) obj;
                s58Var.m3.accept(Integer.valueOf(s58Var.l3.b(i)));
                fh8 fh8Var = s58Var.l3;
                fh8Var.c.put(Integer.valueOf(fh8Var.f), Integer.valueOf(fh8Var.b(i)));
                fh8Var.e = true;
                return;
            case 17:
                wkb wkbVar = (wkb) obj;
                i68 i68Var2 = (i68) i68.a().get(i);
                wkbVar.P0.setTypeface(i68Var2.a);
                fh8 e4 = fh8.e(wkbVar.l1);
                String str4 = i68Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                o74 o74Var2 = wkbVar.n0;
                if (o74Var2 instanceof pje) {
                    ((pje) o74Var2).setTypeface(i68Var2);
                }
                wkbVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).A0(i, view);
                return;
            case 19:
                me8 me8Var = (me8) obj;
                me8Var.a(i, true);
                xd8 xd8Var = me8Var.h;
                if (xd8Var != null) {
                    xd8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                kj8 kj8Var = (kj8) obj;
                ArrayList arrayList8 = kj8Var.n;
                ArrayList arrayList9 = kj8Var.f;
                rv6 rv6Var = kj8Var.N;
                if (rv6Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    list = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str5 = (String) arrayList8.get(i);
                            jj8 jj8Var = kj8Var.x0;
                            if (jj8Var != null) {
                                jj8Var.n0(str5);
                                return;
                            }
                            kj8Var.T.getSearchField().setText(str5);
                            kj8Var.T.getSearchField().setSelection(str5.length());
                            kj8Var.o0(kj8Var.T.getSearchField());
                            return;
                        }
                        if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kj8Var.getParentActivity());
                            alertDialog$Builder2.a.V = fj6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = fj6.M0(2131751984, null);
                            alertDialog$Builder2.j(fj6.M0(2131752022, null), new dj8(kj8Var, z4 ? 1 : 0));
                            alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                            ze zeVar = alertDialog$Builder2.a;
                            kj8Var.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    my4 my4Var = rv6Var.f;
                    list = my4Var != null ? new ez4(Collections.EMPTY_LIST, my4Var.e, rv6Var.g) : new ArrayList(rv6Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                r7 r7Var = kj8Var.T;
                if (r7Var != null) {
                    nm.x1(r7Var.getSearchField());
                }
                if (kj8Var.c0) {
                    kj8Var.n0(view, list.get(i));
                    return;
                }
                byte b3 = kj8Var.X;
                if (b3 == 1 || b3 == 3) {
                    i5 = 1;
                } else {
                    if (b3 != 2) {
                        i7 = 10;
                        if (b3 != 10) {
                            if (kj8Var.Y == null) {
                                i7 = 4;
                            } else {
                                i5 = 0;
                            }
                        }
                    }
                    i5 = i7;
                }
                PhotoViewer.s0().U1(null, kj8Var, null);
                PhotoViewer s0 = PhotoViewer.s0();
                int i14 = kj8Var.L;
                boolean z6 = kj8Var.M;
                s0.h = i14;
                s0.n = z6;
                PhotoViewer.s0().p1(list, i, i5, kj8Var.p0, kj8Var.B0, kj8Var.Y);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (!photoViewer.j7.isEmpty() && (i6 = photoViewer.R4) >= 0 && i6 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof uv6) {
                        ((uv6) obj3).s = photoViewer.m0();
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
                as8 as8Var = (as8) obj;
                boolean[] zArr = as8Var.x;
                if (i == as8Var.s0) {
                    as8Var.p0();
                    return;
                }
                if (view instanceof tie) {
                    tie tieVar = (tie) view;
                    boolean z7 = as8Var.P;
                    mpb mpbVar = as8Var.U;
                    if (mpbVar != null) {
                        mpbVar.f();
                    }
                    if (as8Var.M) {
                        int i15 = -as8Var.S;
                        as8Var.S = i15;
                        nm.F3(i15, tieVar, null);
                        oy0.H.a();
                        return;
                    }
                    if (i == as8Var.v0) {
                        z = !as8Var.K;
                        as8Var.K = z;
                    } else {
                        int i16 = as8Var.y0;
                        if (i == i16) {
                            z = !as8Var.L;
                            as8Var.L = z;
                        } else {
                            if (i == as8Var.z0) {
                                z2 = !as8Var.N;
                                as8Var.N = z2;
                                as8Var.D0();
                                int i17 = as8Var.y0;
                                if (i17 >= 0 && i16 < 0) {
                                    as8Var.b.i(i17);
                                } else if (i16 >= 0 && i17 < 0) {
                                    as8Var.b.s(i16);
                                }
                            } else if (i == as8Var.w0) {
                                boolean z8 = as8Var.O;
                                z2 = !z8;
                                as8Var.O = z2;
                                if (!z8 && as8Var.P) {
                                    int i18 = as8Var.n0;
                                    as8Var.P = false;
                                    as8Var.D0();
                                    ci9 N = as8Var.c.N(as8Var.x0);
                                    if (N != null) {
                                        ((tie) N.a).setChecked(false);
                                    } else {
                                        as8Var.b.g(as8Var.x0);
                                    }
                                    as8Var.b.q(i18, 2);
                                }
                            } else {
                                if (as8Var.R != 0) {
                                    return;
                                }
                                z = !as8Var.P;
                                as8Var.P = z;
                                int i19 = as8Var.n0;
                                as8Var.D0();
                                boolean z9 = as8Var.P;
                                yr8 yr8Var = as8Var.b;
                                if (z9) {
                                    yr8Var.p(as8Var.n0, 2);
                                } else {
                                    yr8Var.q(i19, 2);
                                }
                                if (as8Var.P && as8Var.O) {
                                    as8Var.O = false;
                                    ci9 N2 = as8Var.c.N(as8Var.w0);
                                    if (N2 != null) {
                                        ((tie) N2.a).setChecked(false);
                                    } else {
                                        as8Var.b.g(as8Var.w0);
                                    }
                                }
                                if (as8Var.P) {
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
                    if (as8Var.Q && !as8Var.P) {
                        as8Var.c.getChildCount();
                        as8Var.h.a();
                    }
                    for (int i21 = as8Var.r0; i21 < as8Var.r0 + as8Var.H; i21++) {
                        ci9 N3 = as8Var.c.N(i21);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof ds8) {
                                ds8 ds8Var = (ds8) view2;
                                ds8Var.n(as8Var.P, true);
                                ds8Var.r.a(zArr[i21 - as8Var.r0], z7);
                                if (ds8Var.getTop() > nm.M(40.0f) && i == as8Var.x0 && !as8Var.Q) {
                                    as8Var.h.c(ds8Var.getCheckBox());
                                    as8Var.Q = true;
                                }
                            }
                        }
                    }
                    tieVar.setChecked(z);
                    as8Var.s0();
                    return;
                }
                return;
            case 23:
                ((PremiumPreviewFragment) obj).B0(i, view);
                return;
            case 24:
                yv8 yv8Var = (yv8) obj;
                PremiumPreviewFragment premiumPreviewFragment = yv8Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                wv8 wv8Var = yv8Var.e;
                if (view.isEnabled() && (view instanceof kw8)) {
                    kw8 kw8Var = (kw8) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(kw8Var.getTier());
                    premiumPreviewFragment.G0(true);
                    kw8Var.c(true, true);
                    for (int i22 = 0; i22 < wv8Var.getChildCount(); i22++) {
                        View childAt = wv8Var.getChildAt(i22);
                        if (childAt instanceof kw8) {
                            kw8 kw8Var2 = (kw8) childAt;
                            if (kw8Var2.getTier() != kw8Var.getTier()) {
                                kw8Var2.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < wv8Var.getHiddenChildCount(); i23++) {
                        View Z = wv8Var.Z(i23);
                        if (Z instanceof kw8) {
                            kw8 kw8Var3 = (kw8) Z;
                            if (kw8Var3.getTier() != kw8Var.getTier()) {
                                kw8Var3.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < wv8Var.getCachedChildCount(); i24++) {
                        View S = wv8Var.S(i24);
                        if (S instanceof kw8) {
                            kw8 kw8Var4 = (kw8) S;
                            if (kw8Var4.getTier() != kw8Var.getTier()) {
                                kw8Var4.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < wv8Var.getAttachedScrapChildCount(); i25++) {
                        View R = wv8Var.R(i25);
                        if (R instanceof kw8) {
                            kw8 kw8Var5 = (kw8) R;
                            if (kw8Var5.getTier() != kw8Var.getTier()) {
                                kw8Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((aw8Var = premiumPreviewFragment.f) == null || aw8Var.a.months >= ((aw8) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        r14 = false;
                    }
                    nm.W3(frameLayout, r14);
                    return;
                }
                return;
            case 25:
                xu8 xu8Var = (xu8) obj;
                if (view != null) {
                    xu8Var.I1(view, true);
                    xu8Var.o3 = false;
                    xu8Var.C0(0, view.getTop() - ((xu8Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), nm.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                xx8 xx8Var = (xx8) obj;
                boolean z11 = xx8Var.H;
                if (i == xx8Var.x) {
                    ze zeVar2 = qk.L(xx8Var.getParentActivity(), fj6.M0(2131747445, null), fj6.M0(2131747446, null), fj6.M0(2131751521, null), new ln6((Object) xx8Var, (byte) 18), null).a;
                    zeVar2.show();
                    zeVar2.i();
                    return;
                }
                if (i != xx8Var.f) {
                    if (i < xx8Var.r || i >= xx8Var.s) {
                        return;
                    }
                    if (z11 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", xx8Var.getMessagesController().C0.keyAt(i - xx8Var.r));
                    xx8Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z11 != 1) {
                    Bundle m = eu2.m("isNeverShare", true);
                    if (z11 == 2) {
                        m.putInt("chatAddType", 2);
                    }
                    lj5 lj5Var = new lj5(m);
                    lj5Var.x = new wx8(xx8Var);
                    xx8Var.presentFragment(lj5Var);
                    return;
                }
                lj3 lj3Var = new lj3(null);
                lj3Var.d = new Paint();
                lj3Var.f = new kj3[2];
                lj3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                an3 an3Var2 = new an3(bundle3);
                lj3Var.a = an3Var2;
                an3Var2.H2 = new hj3(lj3Var);
                an3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                lj3Var.b = contactsActivity;
                contactsActivity.Y = new hj3(lj3Var);
                contactsActivity.onFragmentCreate();
                xx8Var.presentFragment(lj3Var);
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
