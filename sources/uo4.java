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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo4 implements co9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co9
    public final void e(int i, View view) {
        qp7 qp7Var;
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
        t29 t29Var;
        byte b = this.a;
        int i7 = 3;
        int i8 = 0;
        boolean z3 = false;
        boolean z4 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                op4 op4Var = (op4) obj;
                if (view instanceof rxa) {
                    op4Var.e(i, view, ((rxa) view).getMessage(), 0);
                    return;
                }
                if (view instanceof uxa) {
                    op4Var.e(i, view, ((uxa) view).getMessage(), 0);
                    return;
                }
                if (view instanceof nxa) {
                    op4Var.e(i, view, ((nxa) view).getMessage(), 0);
                    return;
                } else if (view instanceof l13) {
                    op4Var.e(i, view, ((l13) view).getMessageObject(), 0);
                    return;
                } else {
                    if (view instanceof vl3) {
                        op4Var.e(i, view, ((vl3) view).getMessage(), 0);
                        return;
                    }
                    return;
                }
            case 1:
                qp4 qp4Var = (qp4) obj;
                oq2 oq2Var = qp4Var.s1;
                ArrayList arrayList = ((qp4) qp4Var.m1.e).t1;
                qp7 qp7Var2 = i < arrayList.size() ? (qp7) arrayList.get(i) : null;
                boolean z5 = view instanceof xz0 ? ((xz0) view).e : false;
                zp3 zp3Var = (zp3) ((sk2) oq2Var.b).b;
                ArrayList arrayList2 = zp3Var.N2;
                ArrayList z0 = qp4.z0(zp3Var, qp7Var2, arrayList2, true, false);
                if (!z5) {
                    int size = z0.size() + (qp7Var2 != null ? qp7Var2.h.size() : 0);
                    if ((size > zp3Var.getMessagesController().r4.s1.f() && !zp3Var.getUserConfig().p()) || size > zp3Var.getMessagesController().r4.t1.f()) {
                        Context context = zp3Var.fragmentView.getContext();
                        i2 = ((e) zp3Var).currentAccount;
                        zp3Var.showDialog(new kh6(4, i2, null, context, zp3Var));
                        qp4Var.dismiss();
                        return;
                    }
                }
                if (qp7Var2 != null) {
                    LongSparseIntArray longSparseIntArray = qp7Var2.j;
                    if (z5) {
                        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                            qp7Var2.i.add((Long) arrayList2.get(i9));
                            qp7Var2.h.remove(arrayList2.get(i9));
                        }
                        qp7 qp7Var3 = qp7Var2;
                        zn4.H0(qp7Var3, qp7Var2.g, qp7Var2.b, qp7Var2.c, qp7Var2.n, qp7Var2.m, qp7Var2.h, qp7Var2.i, longSparseIntArray, false, false, true, true, false, zp3Var, null);
                        long longValue = arrayList2.size() == 1 ? ((Long) arrayList2.get(0)).longValue() : 0L;
                        UndoView D3 = zp3Var.D3();
                        if (D3 != null) {
                            D3.k(longValue, 21, Integer.valueOf(arrayList2.size()), qp7Var3, null, null);
                        }
                        zp3Var = zp3Var;
                    } else {
                        qp7 qp7Var4 = qp7Var2;
                        if (z0.isEmpty()) {
                            qp7Var = qp7Var4;
                        } else {
                            for (int i10 = 0; i10 < z0.size(); i10++) {
                                qp7Var4.i.remove(z0.get(i10));
                            }
                            qp7Var4.h.addAll(z0);
                            qp7Var = qp7Var4;
                            zn4.H0(qp7Var, qp7Var4.g, qp7Var4.b, qp7Var4.c, qp7Var4.n, qp7Var4.m, qp7Var4.h, qp7Var4.i, longSparseIntArray, false, false, true, true, false, zp3Var, null);
                        }
                        zp3Var = zp3Var;
                        long longValue2 = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                        qp7 qp7Var5 = qp7Var;
                        UndoView D32 = zp3Var.D3();
                        if (D32 != null) {
                            D32.k(longValue2, 20, Integer.valueOf(z0.size()), qp7Var5, null, null);
                        }
                    }
                } else {
                    zp3Var.presentFragment(new zn4(null, z0));
                }
                zp3Var.H3(true);
                qp4Var.dismiss();
                return;
            case 2:
                au4 au4Var = (au4) obj;
                Runnable runnable = ((st4) au4Var.I.get(i)).c;
                if (runnable != null) {
                    runnable.run();
                    au4Var.c(false);
                    return;
                }
                return;
            case 3:
                hw4 hw4Var = (hw4) obj;
                ArrayList arrayList3 = hw4Var.a2;
                ArrayList arrayList4 = hw4Var.c2;
                if (!(view instanceof dp5) || (i3 = (i - 1) - hw4Var.l2) < 0 || i3 >= arrayList3.size()) {
                    return;
                }
                long n = dm3.n((TLRPC.Peer) arrayList3.get(i3));
                if (!arrayList4.contains(Long.valueOf(n))) {
                    arrayList4.add(Long.valueOf(n));
                    ((dp5) view).c(true, true);
                } else {
                    if (hw4Var.b2.contains(Long.valueOf(n))) {
                        int i11 = -hw4Var.w2;
                        hw4Var.w2 = i11;
                        an.F3(i11, view, null);
                        oz0.H.a();
                        ArrayList arrayList5 = new ArrayList();
                        e eVar = hw4Var.q1;
                        if (n >= 0) {
                            arrayList5.add(eVar.getMessagesController().b2(Long.valueOf(n)));
                            str = "beep boop.";
                        } else {
                            TLRPC.Chat O0 = eVar.getMessagesController().O0(Long.valueOf(-n));
                            String M0 = yg2.V(O0) ? qo6.M0(2131750594, null) : qo6.M0(2131750595, null);
                            arrayList5.add(O0);
                            str = M0;
                        }
                        if (hw4Var.x2 != n || System.currentTimeMillis() - hw4Var.y2 > 1500) {
                            hw4Var.x2 = n;
                            hw4Var.y2 = System.currentTimeMillis();
                            q51 g = new x51(hw4Var.e2, null).g(str, arrayList5);
                            g.j = 1500;
                            g.j();
                            return;
                        }
                        return;
                    }
                    arrayList4.remove(Long.valueOf(n));
                    ((dp5) view).c(false, true);
                }
                hw4Var.Y0(true);
                hw4Var.Z0();
                hw4Var.U0(false);
                return;
            case 4:
                d65 d65Var = (d65) obj;
                byte b2 = d65Var.k1;
                ArrayList arrayList6 = d65Var.l1;
                ArrayList arrayList7 = d65Var.m1;
                HashSet hashSet = d65Var.n1;
                if (d65Var.Q1 || (view instanceof y55)) {
                    return;
                }
                if (i != 0) {
                    d65Var.T1 = false;
                    z55 z55Var = (z55) arrayList7.get(i - 1);
                    if (!hashSet.remove(Long.valueOf(z55Var.a))) {
                        if (hashSet.size() >= d65Var.o1) {
                            an.F3(-3.0f, view, null);
                            try {
                                view.performHapticFeedback(3);
                            } catch (Throwable unused) {
                            }
                            String str2 = d65Var.p1;
                            if (str2 == null || (meVar = d65Var.K1) == null) {
                                return;
                            }
                            new x51(meVar, d65Var.K0).Q(R.raw.chats_infotip, 36, str2).j();
                            return;
                        }
                        hashSet.add(Long.valueOf(z55Var.a));
                        if (b2 == 0 && arrayList6.size() > 1 && hashSet.size() == arrayList6.size()) {
                            hashSet.clear();
                        }
                    }
                } else {
                    if (b2 != 0 && d65Var.o1 != Integer.MAX_VALUE) {
                        return;
                    }
                    if (b2 == 0) {
                        d65Var.T1 = hashSet.isEmpty() && !d65Var.T1;
                        hashSet.clear();
                    } else {
                        boolean z02 = d65Var.z0();
                        int size2 = arrayList7.size();
                        while (i8 < size2) {
                            Object obj2 = arrayList7.get(i8);
                            i8++;
                            Long valueOf = Long.valueOf(((z55) obj2).a);
                            if (z02) {
                                hashSet.remove(valueOf);
                            } else {
                                hashSet.add(valueOf);
                            }
                        }
                    }
                }
                d65Var.C0();
                return;
            case 5:
                fp5 fp5Var = (fp5) obj;
                if (fp5Var.getParentActivity() != null) {
                    if (i == fp5Var.n || i == 0) {
                        if (fp5Var.f != null) {
                            try {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fp5Var.f.link));
                                x51.j(fp5Var).j();
                                return;
                            } catch (Exception e) {
                                mk4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    if (i != fp5Var.s) {
                        if (i == fp5Var.r) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fp5Var.getParentActivity());
                            alertDialog$Builder.a.X = qo6.M0(2131745587, null);
                            alertDialog$Builder.a.V = qo6.M0(2131745584, null);
                            alertDialog$Builder.j(qo6.M0(2131745585, null), new t55((Object) fp5Var, (byte) 13));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            fp5Var.showDialog(alertDialog$Builder.a);
                            return;
                        }
                        return;
                    }
                    if (fp5Var.f != null) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", fp5Var.f.link);
                            fp5Var.getParentActivity().startActivityForResult(Intent.createChooser(intent, qo6.M0(2131748752, null)), 500);
                            return;
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 6:
                ((pp5) obj).n0(i, view);
                return;
            case 7:
                up5 up5Var = (up5) obj;
                if (i == up5Var.b2) {
                    up5Var.Z1.a.W0(true);
                    up5Var.dismiss();
                    return;
                } else {
                    if (view instanceof sw6) {
                        sw6 sw6Var = (sw6) view;
                        if (up5Var.Y1.contains(Long.valueOf(sw6Var.getUserId()))) {
                            return;
                        }
                        up5Var.Z1.a.a1(sw6Var.getUserId(), true);
                        return;
                    }
                    return;
                }
            case 8:
                ((y46) obj).m0(i, view);
                return;
            case 9:
                bt8 bt8Var = (bt8) obj;
                jc8 jc8Var = (jc8) jc8.a().get(i);
                bt8Var.Y0.setTypeface(jc8Var.a);
                rn8 e3 = rn8.e(bt8Var.u1);
                String str3 = jc8Var.a;
                e3.j = str3;
                e3.a.edit().putString("typeface", str3).apply();
                db4 db4Var = bt8Var.w0;
                if (db4Var instanceof hpd) {
                    ((hpd) db4Var).setTypeface(jc8Var);
                }
                bt8Var.w0(false);
                return;
            case 10:
                ((LanguageSelectActivity) obj).q0(i, view);
                return;
            case 11:
                kh6 kh6Var = (kh6) obj;
                HashSet hashSet2 = kh6Var.s2;
                if (view instanceof nb) {
                    nb nbVar = (nb) view;
                    TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
                    if (hashSet2.contains(currentChannel)) {
                        hashSet2.remove(currentChannel);
                    } else {
                        hashSet2.add(currentChannel);
                    }
                    nbVar.r.a(hashSet2.contains(currentChannel), true);
                    kh6Var.r1();
                    return;
                }
                if (view instanceof dp5) {
                    if (kh6Var.S1 || !((i4 = kh6Var.b2) == 11 || i4 == 34)) {
                        dp5 dp5Var = (dp5) view;
                        Object object = dp5Var.getObject();
                        if (!dp5Var.S) {
                            if (hashSet2.contains(object)) {
                                hashSet2.remove(object);
                            } else {
                                hashSet2.add(object);
                            }
                            dp5Var.c(hashSet2.contains(object), true);
                            kh6Var.r1();
                            return;
                        }
                        if (object instanceof TLRPC.User) {
                            long j = ((TLRPC.User) object).id;
                            int i12 = -kh6Var.O2;
                            kh6Var.O2 = i12;
                            an.F3(i12, dp5Var, null);
                            oz0.H.a();
                            String l = j >= 0 ? zfe.l(kq7.w1(kh6Var.a).b2(Long.valueOf(j))) : "";
                            boolean T3 = kq7.w1(kh6Var.a).T3();
                            ViewGroup viewGroup = kh6Var.b;
                            (T3 ? new x51((FrameLayout) viewGroup, kh6Var.K0).Q(R.raw.star_premium_2, 36, an.X2(qo6.a0(null, null, 2131743209, l))) : new x51((FrameLayout) viewGroup, kh6Var.K0).K(R.raw.star_premium_2, an.X2(qo6.a0(null, null, 2131743209, l)), qo6.M0(2131743208, null), new ug6(kh6Var, z3 ? 1 : 0))).j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 12:
            case 13:
                ((wd7) obj).h(view);
                return;
            case 14:
                ((vj7) obj).onBackPressed();
                return;
            case 15:
                gk7 gk7Var = (gk7) obj;
                int i13 = gk7Var.M;
                if (i < i13 || i >= gk7Var.N) {
                    return;
                }
                vh7 vh7Var = (vh7) gk7Var.y.get(i - i13);
                if (vh7Var.I4()) {
                    if (gk7Var.l0(vh7Var)) {
                        return;
                    }
                    gk7Var.getOrCreateStoryViewer().J(gk7Var.getParentActivity(), vh7Var.l, vpb.a(gk7Var.f));
                    return;
                }
                long E0 = vh7.E0(vh7Var.k);
                Bundle bundle = new Bundle();
                if (dm3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", vh7Var.i1());
                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                if (gk7Var.getMessagesController().C(bundle, gk7Var, null, null)) {
                    gk7Var.presentFragment(new rx1(bundle));
                    return;
                }
                return;
            case 16:
                tb8 tb8Var = (tb8) obj;
                tb8Var.m3.accept(Integer.valueOf(tb8Var.l3.b(i)));
                rn8 rn8Var = tb8Var.l3;
                rn8Var.c.put(Integer.valueOf(rn8Var.f), Integer.valueOf(rn8Var.b(i)));
                rn8Var.e = true;
                return;
            case 17:
                qub qubVar = (qub) obj;
                jc8 jc8Var2 = (jc8) jc8.a().get(i);
                qubVar.P0.setTypeface(jc8Var2.a);
                rn8 e4 = rn8.e(qubVar.l1);
                String str4 = jc8Var2.a;
                e4.j = str4;
                e4.a.edit().putString("typeface", str4).apply();
                db4 db4Var2 = qubVar.n0;
                if (db4Var2 instanceof hpd) {
                    ((hpd) db4Var2).setTypeface(jc8Var2);
                }
                qubVar.J0(false);
                return;
            case 18:
                ((PasscodeActivity) obj).A0(i, view);
                return;
            case 19:
                xk8 xk8Var = (xk8) obj;
                xk8Var.a(i, true);
                jk8 jk8Var = xk8Var.h;
                if (jk8Var != null) {
                    jk8Var.a(Integer.valueOf(i));
                    return;
                }
                return;
            case 20:
                bq8 bq8Var = (bq8) obj;
                ArrayList arrayList8 = bq8Var.n;
                ArrayList arrayList9 = bq8Var.f;
                j17 j17Var = bq8Var.N;
                if (j17Var == null) {
                    boolean isEmpty = arrayList9.isEmpty();
                    list = arrayList9;
                    if (isEmpty) {
                        if (i < arrayList8.size()) {
                            String str5 = (String) arrayList8.get(i);
                            aq8 aq8Var = bq8Var.x0;
                            if (aq8Var != null) {
                                aq8Var.i(str5);
                                return;
                            }
                            bq8Var.T.getSearchField().setText(str5);
                            bq8Var.T.getSearchField().setSelection(str5.length());
                            bq8Var.o0(bq8Var.T.getSearchField());
                            return;
                        }
                        if (i == arrayList8.size() + 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bq8Var.getParentActivity());
                            alertDialog$Builder2.a.V = qo6.M0(2131751979, null);
                            alertDialog$Builder2.a.X = qo6.M0(2131751984, null);
                            alertDialog$Builder2.j(qo6.M0(2131752022, null), new tp8(bq8Var, z4 ? 1 : 0));
                            alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                            df dfVar = alertDialog$Builder2.a;
                            bq8Var.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    l25 l25Var = j17Var.f;
                    list = l25Var != null ? new d35(Collections.EMPTY_LIST, l25Var.e, j17Var.g) : new ArrayList(j17Var.e);
                }
                if (i < 0 || i >= list.size()) {
                    return;
                }
                t7 t7Var = bq8Var.T;
                if (t7Var != null) {
                    an.x1(t7Var.getSearchField());
                }
                if (bq8Var.c0) {
                    bq8Var.n0(view, list.get(i));
                    return;
                }
                byte b3 = bq8Var.X;
                if (b3 == 1 || b3 == 3) {
                    i5 = 1;
                } else {
                    if (b3 != 2) {
                        i7 = 10;
                        if (b3 != 10) {
                            if (bq8Var.Y == null) {
                                i7 = 4;
                            } else {
                                i5 = 0;
                            }
                        }
                    }
                    i5 = i7;
                }
                PhotoViewer.s0().U1(null, bq8Var, null);
                PhotoViewer s0 = PhotoViewer.s0();
                int i14 = bq8Var.L;
                boolean z6 = bq8Var.M;
                s0.h = i14;
                s0.n = z6;
                PhotoViewer.s0().p1(list, i, i5, bq8Var.p0, bq8Var.B0, bq8Var.Y);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (!photoViewer.j7.isEmpty() && (i6 = photoViewer.R4) >= 0 && i6 < photoViewer.j7.size()) {
                    Object obj3 = photoViewer.j7.get(photoViewer.R4);
                    if (obj3 instanceof m17) {
                        ((m17) obj3).s = photoViewer.m0();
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
                sy8 sy8Var = (sy8) obj;
                boolean[] zArr = sy8Var.x;
                if (i == sy8Var.s0) {
                    sy8Var.p0();
                    return;
                }
                if (view instanceof lod) {
                    lod lodVar = (lod) view;
                    boolean z7 = sy8Var.P;
                    czb czbVar = sy8Var.U;
                    if (czbVar != null) {
                        czbVar.f();
                    }
                    if (sy8Var.M) {
                        int i15 = -sy8Var.S;
                        sy8Var.S = i15;
                        an.F3(i15, lodVar, null);
                        oz0.H.a();
                        return;
                    }
                    if (i == sy8Var.v0) {
                        z = !sy8Var.K;
                        sy8Var.K = z;
                    } else {
                        int i16 = sy8Var.y0;
                        if (i == i16) {
                            z = !sy8Var.L;
                            sy8Var.L = z;
                        } else {
                            if (i == sy8Var.z0) {
                                z2 = !sy8Var.N;
                                sy8Var.N = z2;
                                sy8Var.D0();
                                int i17 = sy8Var.y0;
                                if (i17 >= 0 && i16 < 0) {
                                    sy8Var.b.i(i17);
                                } else if (i16 >= 0 && i17 < 0) {
                                    sy8Var.b.s(i16);
                                }
                            } else if (i == sy8Var.w0) {
                                boolean z8 = sy8Var.O;
                                z2 = !z8;
                                sy8Var.O = z2;
                                if (!z8 && sy8Var.P) {
                                    int i18 = sy8Var.n0;
                                    sy8Var.P = false;
                                    sy8Var.D0();
                                    pp9 N = sy8Var.c.N(sy8Var.x0);
                                    if (N != null) {
                                        ((lod) N.a).setChecked(false);
                                    } else {
                                        sy8Var.b.g(sy8Var.x0);
                                    }
                                    sy8Var.b.q(i18, 2);
                                }
                            } else {
                                if (sy8Var.R != 0) {
                                    return;
                                }
                                z = !sy8Var.P;
                                sy8Var.P = z;
                                int i19 = sy8Var.n0;
                                sy8Var.D0();
                                boolean z9 = sy8Var.P;
                                qy8 qy8Var = sy8Var.b;
                                if (z9) {
                                    qy8Var.p(sy8Var.n0, 2);
                                } else {
                                    qy8Var.q(i19, 2);
                                }
                                if (sy8Var.P && sy8Var.O) {
                                    sy8Var.O = false;
                                    pp9 N2 = sy8Var.c.N(sy8Var.w0);
                                    if (N2 != null) {
                                        ((lod) N2.a).setChecked(false);
                                    } else {
                                        sy8Var.b.g(sy8Var.w0);
                                    }
                                }
                                if (sy8Var.P) {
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
                    if (sy8Var.Q && !sy8Var.P) {
                        sy8Var.c.getChildCount();
                        sy8Var.h.a();
                    }
                    for (int i21 = sy8Var.r0; i21 < sy8Var.r0 + sy8Var.H; i21++) {
                        pp9 N3 = sy8Var.c.N(i21);
                        if (N3 != null) {
                            View view2 = N3.a;
                            if (view2 instanceof vy8) {
                                vy8 vy8Var = (vy8) view2;
                                vy8Var.n(sy8Var.P, true);
                                vy8Var.r.a(zArr[i21 - sy8Var.r0], z7);
                                if (vy8Var.getTop() > an.M(40.0f) && i == sy8Var.x0 && !sy8Var.Q) {
                                    sy8Var.h.c(vy8Var.getCheckBox());
                                    sy8Var.Q = true;
                                }
                            }
                        }
                    }
                    lodVar.setChecked(z);
                    sy8Var.s0();
                    return;
                }
                return;
            case 23:
                ((PremiumPreviewFragment) obj).B0(i, view);
                return;
            case 24:
                r29 r29Var = (r29) obj;
                PremiumPreviewFragment premiumPreviewFragment = r29Var.n;
                ArrayList arrayList10 = premiumPreviewFragment.d;
                o29 o29Var = r29Var.e;
                if (view.isEnabled() && (view instanceof e39)) {
                    e39 e39Var = (e39) view;
                    premiumPreviewFragment.e = arrayList10.indexOf(e39Var.getTier());
                    premiumPreviewFragment.G0(true);
                    e39Var.c(true, true);
                    for (int i22 = 0; i22 < o29Var.getChildCount(); i22++) {
                        View childAt = o29Var.getChildAt(i22);
                        if (childAt instanceof e39) {
                            e39 e39Var2 = (e39) childAt;
                            if (e39Var2.getTier() != e39Var.getTier()) {
                                e39Var2.c(false, true);
                            }
                        }
                    }
                    for (int i23 = 0; i23 < o29Var.getHiddenChildCount(); i23++) {
                        View Z = o29Var.Z(i23);
                        if (Z instanceof e39) {
                            e39 e39Var3 = (e39) Z;
                            if (e39Var3.getTier() != e39Var.getTier()) {
                                e39Var3.c(false, true);
                            }
                        }
                    }
                    for (int i24 = 0; i24 < o29Var.getCachedChildCount(); i24++) {
                        View S = o29Var.S(i24);
                        if (S instanceof e39) {
                            e39 e39Var4 = (e39) S;
                            if (e39Var4.getTier() != e39Var.getTier()) {
                                e39Var4.c(false, true);
                            }
                        }
                    }
                    for (int i25 = 0; i25 < o29Var.getAttachedScrapChildCount(); i25++) {
                        View R = o29Var.R(i25);
                        if (R instanceof e39) {
                            e39 e39Var5 = (e39) R;
                            if (e39Var5.getTier() != e39Var.getTier()) {
                                e39Var5.c(false, true);
                            }
                        }
                    }
                    FrameLayout frameLayout = premiumPreviewFragment.N;
                    if (premiumPreviewFragment.getUserConfig().p() && ((t29Var = premiumPreviewFragment.f) == null || t29Var.a.months >= ((t29) arrayList10.get(premiumPreviewFragment.e)).a.months || premiumPreviewFragment.t0)) {
                        r14 = false;
                    }
                    an.W3(frameLayout, r14);
                    return;
                }
                return;
            case 25:
                q19 q19Var = (q19) obj;
                if (view != null) {
                    q19Var.I1(view, true);
                    q19Var.o3 = false;
                    q19Var.C0(0, view.getTop() - ((q19Var.getMeasuredHeight() - view.getMeasuredHeight()) / 2), an.H);
                    return;
                }
                return;
            case 26:
                ((PrivacyControlActivity) obj).P0(i, view);
                return;
            case 27:
                u49 u49Var = (u49) obj;
                boolean z11 = u49Var.H;
                if (i == u49Var.x) {
                    df dfVar2 = dl.L(u49Var.getParentActivity(), qo6.M0(2131747478, null), qo6.M0(2131747479, null), qo6.M0(2131751521, null), new w07((Object) u49Var, (byte) 14), null).a;
                    dfVar2.show();
                    dfVar2.i();
                    return;
                }
                if (i != u49Var.f) {
                    if (i < u49Var.r || i >= u49Var.s) {
                        return;
                    }
                    if (z11 != 1) {
                        throw null;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", u49Var.getMessagesController().C0.keyAt(i - u49Var.r));
                    u49Var.presentFragment(new ProfileActivity(bundle2, null));
                    return;
                }
                if (z11 != 1) {
                    Bundle m = sw2.m("isNeverShare", true);
                    if (z11 == 2) {
                        m.putInt("chatAddType", 2);
                    }
                    vo5 vo5Var = new vo5(m);
                    vo5Var.x = new s49(u49Var);
                    u49Var.presentFragment(vo5Var);
                    return;
                }
                im3 im3Var = new im3(null);
                im3Var.d = new Paint();
                im3Var.f = new hm3[2];
                im3Var.x = true;
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("onlySelect", true);
                bundle3.putBoolean("checkCanWrite", false);
                bundle3.putBoolean("resetDelegate", false);
                bundle3.putInt("dialogsType", 9);
                zp3 zp3Var2 = new zp3(bundle3);
                im3Var.a = zp3Var2;
                zp3Var2.H2 = new em3(im3Var);
                zp3Var2.onFragmentCreate();
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("onlyUsers", true);
                bundle4.putBoolean("destroyAfterSelect", true);
                bundle4.putBoolean("returnAsResult", true);
                bundle4.putBoolean("disableSections", true);
                bundle4.putBoolean("needFinishFragment", false);
                bundle4.putBoolean("resetDelegate", false);
                bundle4.putBoolean("allowSelf", false);
                ContactsActivity contactsActivity = new ContactsActivity(bundle4);
                im3Var.b = contactsActivity;
                contactsActivity.Y = new em3(im3Var);
                contactsActivity.onFragmentCreate();
                u49Var.presentFragment(im3Var);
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
