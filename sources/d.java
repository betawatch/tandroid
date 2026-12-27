// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        kce kceVar;
        z61 z61Var = (z61) this.b;
        z61Var.P.dismiss();
        z61Var.H = (String) obj;
        z61Var.I = (TLRPC.InputDocument) obj2;
        z61Var.x = false;
        an.r(z61Var.e);
        z61Var.n.setSticker(z61Var.H);
        z61Var.o0(true);
        za zaVar = z61Var.a;
        if (zaVar == null || (kceVar = zaVar.j3) == null) {
            return;
        }
        kceVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        TLRPC.Chat O0;
        fc1 fc1Var = (fc1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = fc1Var.J.isEmpty();
        ArrayList arrayList2 = fc1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            zae c = zae.c(1, R.drawable.menu_call_create, oo6.M0(2131749132, null));
            c.r = true;
            arrayList.add(c);
            if (!fc1Var.getUserConfig().a0 && !fc1Var.getMessagesController().K3()) {
                zae c2 = zae.c(2, R.drawable.menu_add_tab_24, oo6.M0(2131749103, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(zae.E(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = fc1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (O0 = fc1Var.getMessagesController().O0(l)) != null) {
                    ib1 ib1Var = new ib1(fc1Var, objArr == true ? 1 : 0);
                    int i3 = dc1.b;
                    zae M = zae.M(dc1.class);
                    M.H = O0;
                    M.E = ib1Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(zae.E(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            cc1 cc1Var = (cc1) obj4;
            s sVar = new s(fc1Var, cc1Var, (byte) 29);
            int i4 = ac1.b;
            zae M2 = zae.M(ac1.class);
            M2.H = cc1Var;
            M2.E = sVar;
            M2.N(fc1Var.n0(cc1Var.c));
            arrayList.add(M2);
        }
        if (fc1Var.I) {
            return;
        }
        arrayList.add(zae.q(-1, 8));
        arrayList.add(zae.q(-2, 8));
        arrayList.add(zae.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        me1 me1Var = (me1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = me1Var.M;
        RectF rectF = me1Var.C0;
        ge1 ge1Var = me1Var.f;
        if (!me1Var.g()) {
            Paint c = me1Var.T.c(1.0f);
            ge1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            n04 editText = ge1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), q28.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (me1Var.K == null) {
            runnable.run();
            return;
        }
        canvas.translate(-ge1Var.getEditText().t0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, me1Var.K.getWidth(), me1Var.K.getHeight(), q28.d4, 31);
        rectF.set(0.0f, 1.0f, me1Var.K.getWidth(), me1Var.K.getHeight() - 1);
        me1Var.h(me1Var.T, canvas, rectF, 0.0f, true, (-ge1Var.getX()) - r13.getPaddingLeft(), ((-ge1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(q28.u2);
        canvas.drawBitmap(me1Var.K, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((kj1) this.b).L0((ArrayList) obj, (kce) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        sjb sjbVar;
        im1 im1Var = (im1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        im1Var.U0 = -1;
        TLRPC.Chat O0 = wp7.w1(im1Var.r0).O0(Long.valueOf(-im1Var.s0));
        TLRPC.ChatFull P0 = wp7.w1(im1Var.r0).P0(-im1Var.s0);
        int i = P0 != null ? P0.stats_dc : -1;
        if (im1Var.e1) {
            arrayList.add(zae.g(im1Var.v0));
            sjb sjbVar2 = im1Var.o1;
            if (sjbVar2 != null && !sjbVar2.l) {
                arrayList.add(zae.h(5, i, sjbVar2));
                arrayList.add(zae.D(-1, null));
            }
            sjb sjbVar3 = im1Var.p1;
            if (sjbVar3 != null && !sjbVar3.l) {
                arrayList.add(zae.h(2, i, sjbVar3));
                arrayList.add(zae.D(-2, null));
            }
        }
        if (im1Var.f1 && (sjbVar = im1Var.q1) != null && !sjbVar.l) {
            arrayList.add(zae.h(2, i, sjbVar));
            arrayList.add(zae.D(-3, null));
        }
        if (im1Var.r1) {
            arrayList.add(zae.b(oo6.M0(2131748019, null)));
            arrayList.add(zae.w(im1Var.s1));
            arrayList.add(zae.w(im1Var.t1));
            arrayList.add(zae.w(im1Var.u1));
            arrayList.add(zae.D(-4, im1Var.x0));
        }
        if (O0 != null && O0.creator) {
            if (im1Var.e1) {
                arrayList.add(zae.b(oo6.M0(2131748040, null)));
                arrayList.add(zae.k(im1Var.z0));
                arrayList.add(zae.D(-5, im1Var.w0));
                int f = wp7.w1(im1Var.r0).r4.j2.f();
                String M0 = oo6.M0(2131747999, null);
                boolean z = false;
                int i2 = im1Var.u0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    gr2 gr2Var = new gr2(0, new ud(i2, null, context, false));
                    gr2Var.s = an.M(1.0f);
                    spannableStringBuilder.setSpan(gr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                zae i3 = zae.i(1, M0);
                if (im1Var.u0 >= f && im1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(zae.D(-8, oo6.M0(2131747998, null)));
            }
            if (im1Var.f1) {
                arrayList.add(zae.b(oo6.M0(2131748007, null)));
                arrayList.add(zae.j(3, im1Var.F0));
                arrayList.add(zae.D(-6, im1Var.y0));
            }
        }
        if (xg2.V(wp7.w1(im1Var.r0).O0(Long.valueOf(-im1Var.s0))) && wp7.w1(im1Var.r0).r4.S2.f) {
            arrayList.add(bc.i(4, fqd.u0(fqd.dk, im1Var.q0), bd2.j0(oo6.M0(2131752411, null)), oo6.M0(2131752412, null)));
            arrayList.add(zae.D(-7, null));
        }
        if (!im1Var.d1.a()) {
            arrayList.add(zae.D(-10, null));
        } else {
            im1Var.U0 = arrayList.size();
            arrayList.add(zae.n(im1Var.W0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        cm1 cm1Var = (cm1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        em1 em1Var = cm1Var.f;
        int i = cm1Var.d;
        int i2 = em1.H;
        ArrayList arrayList2 = i == 0 ? em1Var.s : em1Var.r;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = qhb.b;
            zae M = zae.M(qhb.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList.add(M);
        }
        if (TextUtils.isEmpty(i == 0 ? em1Var.w : em1Var.n)) {
            return;
        }
        arrayList.add(zae.q(arrayList.size(), 7));
        arrayList.add(zae.q(arrayList.size(), 7));
        arrayList.add(zae.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).z0((Canvas) obj, (wfe) obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x029c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void i(Object obj, Object obj2) {
        boolean z;
        String str;
        kce kceVar;
        String str2;
        CharSequence charSequence;
        w07 w07Var;
        c52 c52Var = (c52) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kce kceVar2 = (kce) obj2;
        boolean z2 = c52Var.h0;
        ArrayList arrayList2 = c52Var.e0;
        rp7 rp7Var = c52Var.b0;
        ArrayList arrayList3 = c52Var.c0;
        HashSet hashSet = c52Var.a0;
        ArrayList arrayList4 = c52Var.d0;
        arrayList.add(zae.G(-100, an.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(c52Var.S)) {
            kceVar2.V();
            for (int i = 0; i < c52Var.W.size(); i++) {
                w07 w07Var2 = (w07) c52Var.W.get(i);
                w07Var2.e.Y5(null, true);
                zae i2 = mwa.i(w07Var2, new u42(c52Var, b));
                i2.N(hashSet.contains(w07Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (c52Var.V) {
                arrayList.add(zae.q(11, 4));
                arrayList.add(zae.q(12, 4));
                arrayList.add(zae.q(13, 4));
            }
            kceVar2.U();
            if (rp7Var != null) {
                ArrayList arrayList5 = rp7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        w07Var = new w07();
                        arrayList3.add(w07Var);
                    } else {
                        w07Var = (w07) arrayList3.get(i3);
                    }
                    if (w07Var.e != arrayList5.get(i3)) {
                        c52Var.A0--;
                        w07Var.e = (hh7) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (rp7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(zae.D(-98, null));
                }
                kceVar2.V();
                arrayList.add(zae.u(45, oo6.M0(2131753858, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    w07 w07Var3 = (w07) arrayList3.get(i4);
                    zae i5 = mwa.i(w07Var3, new u42(c52Var, (byte) 0));
                    i5.N(hashSet.contains(w07Var3));
                    arrayList.add(i5);
                }
                if (rp7Var.f) {
                    arrayList.add(zae.q(41, 4));
                    arrayList.add(zae.q(42, 4));
                    arrayList.add(zae.q(43, 4));
                }
                if (!rp7Var.f && !rp7Var.e) {
                    zae c = zae.c(c52Var.j0, R.drawable.arrow_more, oo6.M0(2131744895, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                kceVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || c52Var.m0 >= 0 || c52Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(zae.D(-98, null));
                }
                kceVar2.V();
                arrayList.add(zae.u(((c52Var.m0 >= 0 || c52Var.o0) && arrayList4.isEmpty()) ? 25 : 20, oo6.M0(2131753861, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    w07 w07Var4 = (w07) arrayList4.get(i6);
                    w07Var4.e.Y5(c52Var.S, true);
                    zae i7 = mwa.i(w07Var4, new u42(c52Var, (byte) 0));
                    i7.N(hashSet.contains(w07Var4));
                    arrayList.add(i7);
                }
                if (c52Var.m0 >= 0 || c52Var.o0) {
                    arrayList.add(zae.q(21, 4));
                    arrayList.add(zae.q(22, 4));
                    arrayList.add(zae.q(23, 4));
                }
                if (c52Var.r0) {
                    zae c2 = zae.c(z2 ? 1 : 0, R.drawable.arrow_more, oo6.M0(2131744895, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                kceVar2.U();
            }
        } else {
            String lowerCase = c52Var.S.toLowerCase();
            String N3 = an.N3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < c52Var.W.size()) {
                w07 w07Var5 = (w07) c52Var.W.get(i8);
                String str3 = w07Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String N32 = an.N3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || dd9.s(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                        z = true;
                        str = w07Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            kceVar = kceVar2;
                            String N33 = an.N3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || dd9.s(" ", lowerCase, lowerCase3) || N33.startsWith(N3) || N33.contains(" ".concat(N3));
                        } else {
                            kceVar = kceVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(zae.D(-97, null));
                                } else {
                                    str2 = null;
                                }
                                kceVar.V();
                                arrayList.add(zae.u(10, oo6.M0(2131753859, str2)));
                                z6 = true;
                            }
                            w07Var5.e.Y5(c52Var.S, true);
                            zae i9 = mwa.i(w07Var5, new u42(c52Var, (byte) 0));
                            i9.N(hashSet.contains(w07Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        kceVar2 = kceVar;
                    }
                }
                z = false;
                str = w07Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                kceVar2 = kceVar;
            }
            kce kceVar3 = kceVar2;
            kceVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || c52Var.m0 >= 0 || c52Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(zae.D(-98, null));
                }
                kceVar3.V();
                arrayList.add(zae.u(((c52Var.m0 >= 0 || c52Var.o0) && arrayList4.isEmpty()) ? 25 : 20, oo6.M0(2131753861, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    w07 w07Var6 = (w07) arrayList4.get(i10);
                    w07Var6.e.Y5(c52Var.S, true);
                    zae i11 = mwa.i(w07Var6, new u42(c52Var, (byte) 0));
                    i11.N(hashSet.contains(w07Var6));
                    arrayList.add(i11);
                }
                if (c52Var.m0 >= 0 || c52Var.o0) {
                    arrayList.add(zae.q(21, 4));
                    arrayList.add(zae.q(22, 4));
                    arrayList.add(zae.q(23, 4));
                }
                if (c52Var.r0) {
                    zae c3 = zae.c(z2 ? 1 : 0, R.drawable.arrow_more, oo6.M0(2131744895, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                kceVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || c52Var.s0 >= 0 || c52Var.B0)) {
                if (arrayList.size() > size) {
                    arrayList.add(zae.D(-96, null));
                }
                kceVar3.V();
                arrayList.add(zae.u(((c52Var.s0 >= 0 || c52Var.B0) && arrayList2.isEmpty()) ? 35 : 30, oo6.M0(2131753860, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    w07 w07Var7 = (w07) arrayList2.get(i12);
                    w07Var7.e.Y5(c52Var.S, true);
                    zae i13 = mwa.i(w07Var7, new u42(c52Var, (byte) 0));
                    i13.N(hashSet.contains(w07Var7));
                    arrayList.add(i13);
                }
                if (c52Var.s0 >= 0 || c52Var.B0) {
                    arrayList.add(zae.q(31, 4));
                    arrayList.add(zae.q(32, 4));
                    arrayList.add(zae.q(33, 4));
                }
                if (c52Var.v0) {
                    zae c4 = zae.c(c52Var.i0, R.drawable.arrow_more, oo6.M0(2131744895, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                kceVar3.U();
            }
        }
        if (arrayList.size() > size || c52Var.V) {
            charSequence = null;
        } else if (TextUtils.isEmpty(c52Var.S)) {
            charSequence = null;
            arrayList.add(a52.i(oo6.M0(2131747813, null), oo6.M0(2131747814, null)));
        } else {
            charSequence = null;
            arrayList.add(a52.i(an.X2(oo6.a0(null, null, c52Var.S.length() >= 3 ? 2131747810 : 2131747811, c52Var.S)), oo6.M0(2131747812, null)));
        }
        arrayList.add(zae.D(-99, charSequence));
    }

    private final void j(Object obj, Object obj2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ((Runnable) obj2).run();
        chatAttachAlertPhotoLayout.setStarsPrice(((Long) obj).longValue());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x02ab, code lost:
    
        if (r1.equals("application/vnd.openxmlformats-officedocument.presentationml.presentation") == false) goto L172;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // xfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        zae i;
        j6c j6cVar;
        zae i2;
        j6c j6cVar2;
        String substring;
        String str2;
        zae i3;
        j6c j6cVar3;
        String substring2;
        String substring3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        z4f z4fVar;
        int i4 = 2;
        str = "";
        byte b = 12;
        byte b2 = 4;
        byte b3 = 3;
        byte b4 = 7;
        final byte b5 = 1;
        final byte b6 = 0;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                ArrayList arrayList = (ArrayList) obj;
                kce kceVar = (kce) obj2;
                boolean[] zArr = a1Var.j2;
                boolean[] zArr2 = a1Var.k2;
                z0 z0Var = a1Var.t2;
                arrayList.add(zae.E(null));
                arrayList.add(zae.m(a1Var.r2));
                arrayList.add(zae.E(null));
                kceVar.J = true;
                kceVar.V();
                z0 z0Var2 = a1Var.s2;
                int selectedTab = z0Var2 != null ? z0Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = a1Var.l2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList.add(s6e.i(3, oo6.M0(2131754983, null), null, null, null));
                    } else {
                        String G0 = o6e.G0(a1Var.l2, null, zArr2);
                        String M0 = oo6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            G0 = o6e.B0(G0);
                        }
                        arrayList.add(s6e.i(3, substring2, G0, substring3, null));
                    }
                    arrayList.add(a1Var.e1() ? a1Var.g1(4, a1Var.S1, false) : x6e.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b2), null, null));
                    String G02 = o6e.G0(a1Var.m2, zArr, null);
                    String M02 = oo6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
                    int indexOf2 = M02.indexOf("%s");
                    if (indexOf2 < 0) {
                        str2 = "";
                        substring = str2;
                    } else {
                        String substring4 = M02.substring(0, indexOf2);
                        substring = M02.substring(indexOf2 + 2);
                        str2 = substring4;
                    }
                    if (TextUtils.isEmpty(str2)) {
                        G02 = o6e.B0(G02);
                    }
                    StringBuilder s = jl4.s(G02);
                    s.append(a1Var.n2 != null ? w50.k(new StringBuilder(" ("), a1Var.n2, ")") : "");
                    arrayList.add(s6e.j(5, str2, s.toString(), substring, new b(a1Var, (byte) 5), a1Var.p2, new b(a1Var, (byte) 6), null));
                    boolean e1 = a1Var.e1();
                    boolean z = a1Var.T1;
                    if (e1) {
                        if (z || (j6cVar3 = a1Var.V1) == null) {
                            j6cVar3 = a1Var.S1;
                        }
                        i3 = a1Var.g1(6, j6cVar3, z);
                    } else {
                        i3 = x6e.i(z ? 7 : 6, a1Var.U1, false, null, null, !z ? new b(a1Var, b4) : null);
                    }
                    arrayList.add(i3);
                } else if (selectedTab == 1) {
                    arrayList.add(zae.k(z0Var));
                    if (z0Var.getSelectedTone() instanceof t0) {
                        arrayList.add(zae.j(10, a1Var.v2));
                        kceVar.U();
                        arrayList.add(zae.D(11, null));
                        kceVar.V();
                    }
                    if ((z0Var.getSelectedTab() >= 0 || a1Var.p2) && (!(z0Var.getSelectedTone() instanceof t0) || TextUtils.equals(a1Var.w2.getText().toString(), a1Var.E2))) {
                        arrayList.add(s6e.j(7, oo6.M0(2131754981, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        boolean e12 = a1Var.e1();
                        boolean z2 = a1Var.W1;
                        if (e12) {
                            if (z2 || (j6cVar2 = a1Var.Y1) == null) {
                                j6cVar2 = a1Var.S1;
                            }
                            i2 = a1Var.g1(8, j6cVar2, z2);
                        } else {
                            i2 = x6e.i(z2 ? 7 : 6, a1Var.X1, false, null, null, !z2 ? new b(a1Var, b4) : null);
                        }
                        arrayList.add(i2);
                    } else {
                        arrayList.add(s6e.j(5, oo6.M0(2131754984, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        arrayList.add(a1Var.e1() ? a1Var.g1(6, a1Var.S1, false) : x6e.i(a1Var.W1 ? 7 : 6, a1Var.R1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList.add(s6e.i(3, oo6.M0(2131754984, null), null, null, null));
                    arrayList.add(a1Var.e1() ? a1Var.g1(4, a1Var.S1, false) : x6e.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b2), null, null));
                    arrayList.add(s6e.i(5, oo6.M0(2131754981, null), null, null, null));
                    boolean e13 = a1Var.e1();
                    boolean z3 = a1Var.Z1;
                    if (e13) {
                        if (z3 || (j6cVar = a1Var.b2) == null) {
                            j6cVar = a1Var.S1;
                        }
                        i = a1Var.g1(6, j6cVar, z3);
                    } else {
                        i = x6e.i(z3 ? 7 : 6, a1Var.a2, false, null, null, !z3 ? new b(a1Var, b4) : null);
                    }
                    arrayList.add(i);
                }
                kceVar.U();
                if (a1Var.d1()) {
                    arrayList.add(zae.D(21, null));
                    kceVar.V();
                    arrayList.add(zae.j(20, a1Var.R2));
                    kceVar.U();
                    arrayList.add(zae.D(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList.add(zae.E(null));
                    break;
                }
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                kce kceVar2 = (kce) obj2;
                kceVar2.J = true;
                arrayList2.add(zae.E(null));
                FrameLayout frameLayout = e0Var.U1;
                zae zaeVar = new zae(-4);
                zaeVar.c = frameLayout;
                zaeVar.A = -1;
                zaeVar.e = true;
                arrayList2.add(zaeVar);
                arrayList2.add(zae.E(null));
                arrayList2.add(zae.m(e0Var.V1));
                arrayList2.add(zae.F(an.M(1.0f)));
                arrayList2.add(zae.m(e0Var.W1));
                arrayList2.add(zae.F(an.M(24.0f)));
                TL_aicompose.AiComposeTone aiComposeTone = e0Var.R1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    c0c c0cVar = e0Var.c2[e0Var.b2];
                    kceVar2.V();
                    arrayList2.add(s6e.j(3, oo6.M0(2131754998, null), null, null, null, false, null, new a0(e0Var, b5)));
                    arrayList2.add(x6e.i(4, c0cVar == null ? e0.V0() : hh7.i0(c0cVar.from, false), false, null, null, null));
                    arrayList2.add(s6e.i(5, oo6.M0(2131755001, null), null, null, null));
                    arrayList2.add(x6e.i(6, c0cVar == null ? e0.V0() : hh7.i0(c0cVar.to, false), false, null, null, null));
                    kceVar2.U();
                    TLRPC.User b22 = tL_aiComposeTone.author_id != 0 ? wp7.w1(e0Var.a).b2(Long.valueOf(tL_aiComposeTone.author_id)) : null;
                    String p = nee.p(b22);
                    int i5 = tL_aiComposeTone.installs_count;
                    if (b22 != null) {
                        arrayList2.add(zae.E(an.R2((i5 > 0 ? oo6.G(i5, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? oo6.a0(null, null, 2131754996, nee.r(b22)) : oo6.a0(null, null, 2131754996, w50.i("@", p))), fqd.Rc, e0Var.K0, new zi2(e0Var, tL_aiComposeTone, (byte) 16), false)));
                    } else if (i5 > 0) {
                        arrayList2.add(zae.E(oo6.G(i5, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList2.add(zae.F(an.M(32.0f)));
                break;
            case 2:
                r0 r0Var = (r0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                arrayList3.add(zae.E(null));
                arrayList3.add(zae.m(r0Var.R1));
                arrayList3.add(zae.E(null));
                arrayList3.add(zae.k(r0Var.U1));
                arrayList3.add(zae.E(null));
                arrayList3.add(zae.k(r0Var.V1));
                arrayList3.add(zae.E(null));
                if (r0Var.d2 != null) {
                    zae e = zae.e(1, oo6.M0(2131754995, null));
                    e.s = true;
                    arrayList3.add(e);
                    arrayList3.add(zae.E(null));
                }
                arrayList3.add(zae.m(r0Var.W1));
                break;
            case 3:
                p5 p5Var = (p5) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                List<TL_stars.TL_StarGiftAuctionAcquiredGift> list = p5Var.R1;
                if (list != null) {
                    for (TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift : list) {
                        c55 c55Var = p5Var.S1;
                        s sVar = new s(p5Var, tL_StarGiftAuctionAcquiredGift, b3);
                        int i6 = n5.b;
                        zae M = zae.M(n5.class);
                        M.H = tL_StarGiftAuctionAcquiredGift;
                        M.I = c55Var;
                        M.E = sVar;
                        arrayList4.add(M);
                    }
                    arrayList4.add(zae.F(an.M(16.0f)));
                    break;
                }
                break;
            case 4:
                ((ArrayList) obj).add(((m9) this.b).R1);
                break;
            case 5:
                final ib ibVar = (ib) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                gb gbVar = ibVar.H;
                ArrayList arrayList6 = ibVar.y;
                if (!ibVar.b && arrayList6.isEmpty()) {
                    arrayList5.add(zae.k(ibVar.d));
                }
                SharedPreferences sharedPreferences = ibVar.getContext().getSharedPreferences("webhistory", 0);
                ArrayList arrayList7 = new ArrayList();
                String string = sharedPreferences.getString("queries_json", null);
                if (string != null) {
                    try {
                        ArrayList arrayList8 = new ArrayList();
                        JSONArray jSONArray = new JSONArray(string);
                        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i7);
                            hb hbVar = new hb(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                            hbVar.c = jSONObject.optDouble("rank", 0.0d);
                            arrayList8.add(hbVar);
                        }
                        Collections.sort(arrayList8, new wa((byte) 0));
                        int size = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj3 = arrayList8.get(i8);
                            i8++;
                            hb hbVar2 = (hb) obj3;
                            if (arrayList7.size() < 20) {
                                arrayList7.add(hbVar2.a);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                arrayList6.size();
                arrayList7.size();
                if (!arrayList6.isEmpty()) {
                    arrayList5.add(zae.k(ibVar.w));
                }
                int i9 = 0;
                while (i9 < arrayList6.size()) {
                    final String str4 = (String) arrayList6.get(i9);
                    boolean z4 = i9 == 0;
                    boolean z5 = i9 == arrayList6.size() - 1;
                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ya
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str5 = str4;
                            ib ibVar2 = ibVar;
                            switch (b7) {
                                case 0:
                                    uu uuVar = ibVar2.Q;
                                    if (uuVar != null) {
                                        uuVar.a(str5);
                                        break;
                                    }
                                    break;
                                default:
                                    uu uuVar2 = ibVar2.Q;
                                    if (uuVar2 != null) {
                                        uuVar2.a(str5);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    int i10 = ab.b;
                    zae M2 = zae.M(ab.class);
                    M2.A = 1;
                    M2.m = str4;
                    M2.E = onClickListener;
                    M2.r = z4;
                    M2.s = z5;
                    M2.H = Boolean.TRUE;
                    M2.I = ibVar;
                    arrayList5.add(M2);
                    i9++;
                }
                if (!arrayList7.isEmpty()) {
                    arrayList5.add(zae.t(oo6.M0(2131742258, null), oo6.M0(2131742262, null), new j1(ibVar, (byte) 5)));
                    int i11 = 0;
                    while (i11 < arrayList7.size()) {
                        final String str5 = (String) arrayList7.get(i11);
                        boolean z6 = i11 == 0;
                        boolean z7 = i11 == arrayList7.size() - 1;
                        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: ya
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                String str52 = str5;
                                ib ibVar2 = ibVar;
                                switch (b7) {
                                    case 0:
                                        uu uuVar = ibVar2.Q;
                                        if (uuVar != null) {
                                            uuVar.a(str52);
                                            break;
                                        }
                                        break;
                                    default:
                                        uu uuVar2 = ibVar2.Q;
                                        if (uuVar2 != null) {
                                            uuVar2.a(str52);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        int i12 = ab.b;
                        zae M3 = zae.M(ab.class);
                        M3.A = 0;
                        M3.m = str5;
                        M3.E = onClickListener2;
                        M3.r = z6;
                        M3.s = z7;
                        M3.H = Boolean.TRUE;
                        M3.I = ibVar;
                        arrayList5.add(M3);
                        i11++;
                    }
                }
                if (gbVar != null) {
                    ArrayList arrayList9 = gbVar.a;
                    if (!arrayList9.isEmpty()) {
                        arrayList5.add(zae.s(oo6.M0(2131742259, null)));
                        while (b6 < arrayList9.size()) {
                            hh7 hh7Var = (hh7) arrayList9.get(b6);
                            if (!TextUtils.isEmpty(ib.a(hh7Var))) {
                                int i13 = eb.b;
                                zae M4 = zae.M(eb.class);
                                M4.A = 3;
                                M4.r = true;
                                M4.I = hh7Var;
                                arrayList5.add(M4);
                            }
                            b6++;
                        }
                        if (!gbVar.f) {
                            arrayList5.add(zae.q(arrayList5.size(), 32));
                            arrayList5.add(zae.q(arrayList5.size(), 32));
                            arrayList5.add(zae.q(arrayList5.size(), 32));
                            break;
                        }
                    }
                }
                break;
            case 6:
                mb mbVar = (mb) this.b;
                ArrayList arrayList10 = (ArrayList) obj;
                boolean z8 = mbVar.V1;
                if (mbVar.S1 != null) {
                    arrayList10.add(zae.E(null));
                    arrayList10.add(zae.v(oo6.M0(2131750925, null)));
                    zae B = zae.B(mbVar.U0(0), oo6.M0(z8 ? 2131750904 : 2131750902, null), 2);
                    s0c s0cVar = mbVar.S1;
                    B.N(s0cVar.promote || s0cVar.demote || (z8 && (s0cVar.kick || s0cVar.ban || s0cVar.unkick || s0cVar.unban)) || s0cVar.invite || s0cVar.join || s0cVar.leave || s0cVar.edit_rank);
                    B.f = !mbVar.X1;
                    B.E = new lb(mbVar, b6, b6);
                    arrayList10.add(B);
                    if (mbVar.X1) {
                        zae A = zae.A(3, oo6.M0(2131750907, null));
                        A.i = 1;
                        s0c s0cVar2 = mbVar.S1;
                        A.N(s0cVar2.promote || s0cVar2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            zae A2 = zae.A(4, oo6.M0(2131750910, null));
                            A2.i = 1;
                            s0c s0cVar3 = mbVar.S1;
                            A2.N(s0cVar3.kick || s0cVar3.ban || s0cVar3.unkick || s0cVar3.unban);
                            arrayList10.add(A2);
                        }
                        zae A3 = zae.A(5, oo6.M0(z8 ? 2131750911 : 2131750909, null));
                        A3.i = 1;
                        s0c s0cVar4 = mbVar.S1;
                        A3.N(s0cVar4.invite || s0cVar4.join);
                        arrayList10.add(A3);
                        zae A4 = zae.A(6, oo6.M0(z8 ? 2131750915 : 2131750914, null));
                        A4.i = 1;
                        A4.N(mbVar.S1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            zae A5 = zae.A(7, oo6.M0(2131750913, null));
                            A5.i = 1;
                            A5.N(mbVar.S1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    zae B2 = zae.B(mbVar.U0(1), oo6.M0(z8 ? 2131750905 : 2131750906, null), 8);
                    s0c s0cVar5 = mbVar.S1;
                    B2.N(s0cVar5.info || s0cVar5.settings || s0cVar5.invites || s0cVar5.group_call);
                    B2.f = !mbVar.Y1;
                    B2.E = new lb(mbVar, b5, b6);
                    arrayList10.add(B2);
                    if (mbVar.Y1) {
                        zae A6 = zae.A(9, oo6.M0(z8 ? 2131750918 : 2131750921, null));
                        A6.i = 1;
                        s0c s0cVar6 = mbVar.S1;
                        A6.N(s0cVar6.info || s0cVar6.settings);
                        arrayList10.add(A6);
                        zae A7 = zae.A(10, oo6.M0(2131750917, null));
                        A7.i = 1;
                        A7.N(mbVar.S1.invites);
                        arrayList10.add(A7);
                        zae A8 = zae.A(11, oo6.M0(2131750922, null));
                        A8.i = 1;
                        A8.N(mbVar.S1.group_call);
                        arrayList10.add(A8);
                    }
                    zae B3 = zae.B(mbVar.U0(2), oo6.M0(2131750903, null), 12);
                    s0c s0cVar7 = mbVar.S1;
                    B3.N(s0cVar7.delete || s0cVar7.edit || s0cVar7.pinned);
                    B3.f = !mbVar.Z1;
                    B3.E = new lb(mbVar, i4, b6);
                    arrayList10.add(B3);
                    if (mbVar.Z1) {
                        zae A9 = zae.A(13, oo6.M0(2131750920, null));
                        A9.i = 1;
                        A9.N(mbVar.S1.delete);
                        arrayList10.add(A9);
                        zae A10 = zae.A(14, oo6.M0(2131750919, null));
                        A10.i = 1;
                        A10.N(mbVar.S1.edit);
                        arrayList10.add(A10);
                        zae A11 = zae.A(15, oo6.M0(2131750908, null));
                        A11.i = 1;
                        A11.N(mbVar.S1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(zae.E(null));
                    arrayList10.add(zae.v(oo6.M0(2131750924, null)));
                    zae A12 = zae.A(16, oo6.M0(2131750923, null));
                    dv6 dv6Var = mbVar.U1;
                    int m = dv6Var == null ? 0 : dv6Var.m();
                    ArrayList arrayList11 = mbVar.T1;
                    A12.N(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (mbVar.T1 != null) {
                        for (int i14 = 0; i14 < mbVar.T1.size(); i14++) {
                            long n = cm3.n(((TLRPC.ChannelParticipant) mbVar.T1.get(i14)).peer);
                            TLRPC.User b23 = wp7.w1(mbVar.a).b2(Long.valueOf(n));
                            zae zaeVar2 = new zae(37);
                            zaeVar2.d = (-1) - i14;
                            zaeVar2.H = b23;
                            zaeVar2.i = 1;
                            dv6 dv6Var2 = mbVar.U1;
                            zaeVar2.N(dv6Var2 != null && dv6Var2.d(n));
                            arrayList10.add(zaeVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((fc) this.b).L0((ArrayList) obj, (kce) obj2);
                break;
            case 8:
                ui2 ui2Var = (ui2) this.b;
                ckc ckcVar = (ckc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && ckcVar != null && (tL_textWithEntities = ckcVar.result_text) != null) {
                    ui2Var.a(hh7.i0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (tL_error == null) {
                        tL_error = new TLRPC.TL_error();
                    }
                    ui2Var.a(null, tL_error);
                    break;
                }
            case 9:
                vd vdVar = (vd) this.b;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                ArrayList arrayList12 = vdVar.b;
                vdVar.f = -1;
                vdVar.g = System.currentTimeMillis();
                if (tones instanceof TL_aicompose.TL_tones) {
                    wp7.w1(vdVar.a).q4(tones.users, false);
                    arrayList12.clear();
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    arrayList12.addAll(tL_tones.tones);
                    vdVar.c = tL_tones.hash;
                    vdVar.d();
                    vdVar.c();
                    break;
                }
                break;
            case 10:
                ArrayList arrayList13 = (ArrayList) obj;
                arrayList13.add(((i10) this.b).S1);
                arrayList13.add(zae.F(an.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(zae.j(-1, ((t10) this.b).T1));
                break;
            case 12:
                ((ArrayList) obj).add(zae.j(-1, ((a20) this.b).T1));
                break;
            case 13:
                ve0 ve0Var = (ve0) this.b;
                ve0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                ve0Var.x = false;
                za5 za5Var = ve0Var.h;
                za5Var.b((Bitmap) obj2);
                rn0.d(za5Var, ve0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ve0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((vf0) this.b).i0((ArrayList) obj, (kce) obj2);
                break;
            case 15:
                ((pr0) this.b).h0((ArrayList) obj);
                break;
            case 16:
                ip ipVar = (ip) this.b;
                String str6 = (String) obj;
                Long l = (Long) obj2;
                StringBuilder sb = new StringBuilder();
                if (l.longValue() > 0) {
                    sb.append("~");
                    sb.append(an.j0(l.longValue(), false, false));
                }
                if (str6 == null) {
                    upperCase = null;
                } else {
                    if (!str6.isEmpty()) {
                        switch (str6.hashCode()) {
                            case -2008589971:
                                if (str6.equals("application/epub+zip")) {
                                    b4 = 0;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -1719571662:
                                if (str6.equals("application/vnd.oasis.opendocument.text")) {
                                    b4 = 1;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -1664118616:
                                if (str6.equals("video/3gpp")) {
                                    b4 = 2;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -1578389996:
                                if (str6.equals("application/vnd.ms-fontobject")) {
                                    b4 = 3;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -1348237359:
                                if (str6.equals("application/x-cdf")) {
                                    b4 = 4;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -1348236892:
                                if (str6.equals("application/x-csh")) {
                                    b4 = 5;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -1079884372:
                                if (str6.equals("video/x-msvideo")) {
                                    b4 = 6;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -1073633483:
                                break;
                            case -1071817359:
                                if (str6.equals("application/vnd.ms-powerpoint")) {
                                    b4 = 8;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -1050893613:
                                if (str6.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document")) {
                                    b4 = 9;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -1007601745:
                                if (str6.equals("audio/x-midi")) {
                                    b4 = 10;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -958424608:
                                if (str6.equals("text/calendar")) {
                                    b4 = 11;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -816908365:
                                if (str6.equals("application/x-httpd-php")) {
                                    b4 = 12;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -648684635:
                                if (str6.equals("audio/3gpp2")) {
                                    b4 = 13;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -433129473:
                                if (str6.equals("application/vnd.apple.installer+xml")) {
                                    b4 = 14;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -366307023:
                                if (str6.equals("application/vnd.ms-excel")) {
                                    b4 = 15;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -48069494:
                                if (str6.equals("video/3gpp2")) {
                                    b4 = 16;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -43923783:
                                if (str6.equals("application/gzip")) {
                                    b4 = 17;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case -43491031:
                                if (str6.equals("application/x-sh")) {
                                    b4 = 18;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 187091926:
                                if (str6.equals("audio/ogg")) {
                                    b4 = 19;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 817335912:
                                if (str6.equals("text/plain")) {
                                    b4 = 20;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 859118878:
                                if (str6.equals("application/x-abiword")) {
                                    b4 = 21;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 886992732:
                                if (str6.equals("application/ld+json")) {
                                    b4 = 22;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 904647503:
                                if (str6.equals("application/msword")) {
                                    b4 = 23;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1154306387:
                                if (str6.equals("application/x-bzip")) {
                                    b4 = 24;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1154455342:
                                if (str6.equals("application/x-gzip")) {
                                    b4 = 25;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1178484637:
                                if (str6.equals("application/octet-stream")) {
                                    b4 = 26;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1423759679:
                                if (str6.equals("application/x-bzip2")) {
                                    b4 = 27;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1436962847:
                                if (str6.equals("application/vnd.oasis.opendocument.presentation")) {
                                    b4 = 28;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1454024983:
                                if (str6.equals("application/x-7z-compressed")) {
                                    b4 = 29;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1455492626:
                                if (str6.equals("application/x-freearc")) {
                                    b4 = 30;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1503095341:
                                if (str6.equals("audio/3gpp")) {
                                    b4 = 31;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1504831518:
                                if (str6.equals("audio/mpeg")) {
                                    b4 = 32;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1509238306:
                                if (str6.equals("application/vnd.rar")) {
                                    b4 = 33;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1578362927:
                                if (str6.equals("image/vnd.microsoft.icon")) {
                                    b4 = 34;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1643664935:
                                if (str6.equals("application/vnd.oasis.opendocument.spreadsheet")) {
                                    b4 = 35;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1672200517:
                                if (str6.equals("application/vnd.amazon.ebook")) {
                                    b4 = 36;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 1993842850:
                                if (str6.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")) {
                                    b4 = 37;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 2049276534:
                                if (str6.equals("application/java-archive")) {
                                    b4 = 38;
                                    break;
                                }
                                b4 = -1;
                                break;
                            case 2132236175:
                                if (str6.equals("text/javascript")) {
                                    b4 = 39;
                                    break;
                                }
                                b4 = -1;
                                break;
                            default:
                                b4 = -1;
                                break;
                        }
                        switch (b4) {
                            case 0:
                                str = "epub";
                                break;
                            case 1:
                                str = "odt";
                                break;
                            case 2:
                            case 31:
                                str = "3gp";
                                break;
                            case 3:
                                str = "eot";
                                break;
                            case 4:
                                str = "cda";
                                break;
                            case 5:
                                str = "csh";
                                break;
                            case 6:
                                str = "avi";
                                break;
                            case 7:
                                str = "pptx";
                                break;
                            case 8:
                                str = "ppt";
                                break;
                            case 9:
                                str = "docx";
                                break;
                            case 10:
                                str = "midi";
                                break;
                            case 11:
                                str = "ics";
                                break;
                            case 12:
                                str = "php";
                                break;
                            case 13:
                            case 16:
                                str = "3g2";
                                break;
                            case 14:
                                str = "mpkg";
                                break;
                            case 15:
                                str = "xls";
                                break;
                            case 17:
                            case 25:
                                str = "gz";
                                break;
                            case 18:
                                str = "sh";
                                break;
                            case 19:
                                str = "opus";
                                break;
                            case 20:
                                str = "txt";
                                break;
                            case 21:
                                str = "abw";
                                break;
                            case 22:
                                str = "jsonld";
                                break;
                            case 23:
                                str = "doc";
                                break;
                            case 24:
                                str = "bz";
                                break;
                            case 26:
                                str = "bin";
                                break;
                            case 27:
                                str = "bz2";
                                break;
                            case 28:
                                str = "odp";
                                break;
                            case 29:
                                str = "7z";
                                break;
                            case q28.S /* 30 */:
                                str = "arc";
                                break;
                            case 32:
                                str = "mp3";
                                break;
                            case 33:
                                str = "rar";
                                break;
                            case 34:
                                str = "ico";
                                break;
                            case 35:
                                str = "ods";
                                break;
                            case 36:
                                str = "azw";
                                break;
                            case 37:
                                str = "xlsx";
                                break;
                            case 38:
                                str = "jar";
                                break;
                            case 39:
                                str = "js";
                                break;
                            default:
                                if (str6.contains("/")) {
                                    str6 = str6.substring(str6.indexOf("/") + 1);
                                }
                                if (str6.contains("-")) {
                                    str6 = str6.substring(str6.indexOf("-") + 1);
                                }
                                if (str6.contains("+")) {
                                    str6 = str6.substring(0, str6.indexOf("+"));
                                }
                                str = str6.toLowerCase();
                                break;
                        }
                    }
                    upperCase = str.toUpperCase();
                }
                if (!TextUtils.isEmpty(upperCase)) {
                    if (sb.length() > 0) {
                        sb.append(" ");
                    }
                    sb.append(upperCase.toUpperCase());
                }
                if (sb.length() <= 0) {
                    sb.append(oo6.M0(2131753928, null));
                }
                ipVar.setText(sb);
                break;
            case 17:
                dv0 dv0Var = (dv0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(zae.j(-1, dv0Var.U1));
                arrayList14.add(zae.E(an.X2(oo6.a0(null, null, 2131752923, dv0Var.S1))));
                break;
            case 18:
                qv0 qv0Var = (qv0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = qv0Var.b;
                int size2 = arrayList16.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj4 = arrayList16.get(i15);
                    i15++;
                    int i16 = qhb.b;
                    zae M5 = zae.M(qhb.class);
                    M5.H = (TL_stars.StarsTransaction) obj4;
                    M5.r = true;
                    arrayList15.add(M5);
                }
                if (qv0Var.h) {
                    arrayList15.add(zae.e(-1, oo6.M0(2131745613, null)));
                    break;
                } else if (!qv0Var.f) {
                    for (int i17 = 0; i17 < 3; i17++) {
                        arrayList15.add(zae.q(i17, 7));
                    }
                    break;
                }
                break;
            case 19:
                nz0 nz0Var = (nz0) this.b;
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) obj;
                if (((TLRPC.TL_error) obj2) == null && (z4fVar = nz0Var.A0) != null) {
                    z4fVar.a(tL_webViewResultUrl);
                    nz0Var.s();
                    break;
                }
                break;
            case 20:
                b(obj, obj2);
                break;
            case 21:
                c(obj, obj2);
                break;
            case 22:
                d(obj, obj2);
                break;
            case 23:
                e(obj, obj2);
                break;
            case 24:
                f(obj, obj2);
                break;
            case 25:
                g(obj, obj2);
                break;
            case 26:
                h(obj, obj2);
                break;
            case 27:
                i(obj, obj2);
                break;
            case 28:
                j(obj, obj2);
                break;
            default:
                Utilities.i.b(new cr1((String) obj, (String[]) this.b, (xfe) obj2, b));
                break;
        }
    }
}
