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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        kgf kgfVar;
        m51 m51Var = (m51) this.b;
        m51Var.P.dismiss();
        m51Var.H = (String) obj;
        m51Var.I = (c1c) obj2;
        m51Var.x = false;
        pm.r(m51Var.e);
        m51Var.n.setSticker(m51Var.H);
        m51Var.n0(true);
        za zaVar = m51Var.a;
        if (zaVar == null || (kgfVar = zaVar.j3) == null) {
            return;
        }
        kgfVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        iqb O0;
        la1 la1Var = (la1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = la1Var.J.isEmpty();
        ArrayList arrayList2 = la1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            aff c = aff.c(1, R.drawable.menu_call_create, rf6.M0(2131749132, null));
            c.r = true;
            arrayList.add(c);
            if (!la1Var.getUserConfig().a0 && !la1Var.getMessagesController().I3()) {
                aff c2 = aff.c(2, R.drawable.menu_add_tab_24, rf6.M0(2131749103, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(aff.E(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = la1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (O0 = la1Var.getMessagesController().O0(l)) != null) {
                    r91 r91Var = new r91(la1Var, objArr == true ? 1 : 0);
                    int i3 = ja1.b;
                    aff M = aff.M(ja1.class);
                    M.H = O0;
                    M.E = r91Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(aff.E(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            ia1 ia1Var = (ia1) obj4;
            s sVar = new s(la1Var, ia1Var, (byte) 29);
            int i4 = ga1.b;
            aff M2 = aff.M(ga1.class);
            M2.H = ia1Var;
            M2.E = sVar;
            M2.N(la1Var.m0(ia1Var.c));
            arrayList.add(M2);
        }
        if (la1Var.I) {
            return;
        }
        arrayList.add(aff.q(-1, 8));
        arrayList.add(aff.q(-2, 8));
        arrayList.add(aff.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        qc1 qc1Var = (qc1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = qc1Var.M;
        RectF rectF = qc1Var.C0;
        lc1 lc1Var = qc1Var.f;
        if (!qc1Var.g()) {
            Paint c = qc1Var.T.c(1.0f);
            lc1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            xv3 editText = lc1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), ws7.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (qc1Var.K == null) {
            runnable.run();
            return;
        }
        canvas.translate(-lc1Var.getEditText().t0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, qc1Var.K.getWidth(), qc1Var.K.getHeight(), ws7.d4, 31);
        rectF.set(0.0f, 1.0f, qc1Var.K.getWidth(), qc1Var.K.getHeight() - 1);
        qc1Var.h(qc1Var.T, canvas, rectF, 0.0f, true, (-lc1Var.getX()) - r13.getPaddingLeft(), ((-lc1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(ws7.u2);
        canvas.drawBitmap(qc1Var.K, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((mh1) this.b).L0((ArrayList) obj, (kgf) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        g4b g4bVar;
        gk1 gk1Var = (gk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        gk1Var.U0 = -1;
        iqb O0 = gg7.w1(gk1Var.r0).O0(Long.valueOf(-gk1Var.s0));
        lqb P0 = gg7.w1(gk1Var.r0).P0(-gk1Var.s0);
        int i = P0 != null ? P0.stats_dc : -1;
        if (gk1Var.e1) {
            arrayList.add(aff.g(gk1Var.v0));
            g4b g4bVar2 = gk1Var.o1;
            if (g4bVar2 != null && !g4bVar2.l) {
                arrayList.add(aff.h(5, i, g4bVar2));
                arrayList.add(aff.D(-1, null));
            }
            g4b g4bVar3 = gk1Var.p1;
            if (g4bVar3 != null && !g4bVar3.l) {
                arrayList.add(aff.h(2, i, g4bVar3));
                arrayList.add(aff.D(-2, null));
            }
        }
        if (gk1Var.f1 && (g4bVar = gk1Var.q1) != null && !g4bVar.l) {
            arrayList.add(aff.h(2, i, g4bVar));
            arrayList.add(aff.D(-3, null));
        }
        if (gk1Var.r1) {
            arrayList.add(aff.b(rf6.M0(2131747986, null)));
            arrayList.add(aff.w(gk1Var.s1));
            arrayList.add(aff.w(gk1Var.t1));
            arrayList.add(aff.w(gk1Var.u1));
            arrayList.add(aff.D(-4, gk1Var.x0));
        }
        if (O0 != null && O0.creator) {
            if (gk1Var.e1) {
                arrayList.add(aff.b(rf6.M0(2131748007, null)));
                arrayList.add(aff.k(gk1Var.z0));
                arrayList.add(aff.D(-5, gk1Var.w0));
                int f = gg7.w1(gk1Var.r0).r4.l2.f();
                String M0 = rf6.M0(2131747966, null);
                boolean z = false;
                int i2 = gk1Var.u0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    fn2 fn2Var = new fn2(0, new sd(i2, null, context, false));
                    fn2Var.s = pm.M(1.0f);
                    spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                aff i3 = aff.i(1, M0);
                if (gk1Var.u0 >= f && gk1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(aff.D(-8, rf6.M0(2131747965, null)));
            }
            if (gk1Var.f1) {
                arrayList.add(aff.b(rf6.M0(2131747974, null)));
                arrayList.add(aff.j(3, gk1Var.F0));
                arrayList.add(aff.D(-6, gk1Var.y0));
            }
        }
        if (gd2.V(gg7.w1(gk1Var.r0).O0(Long.valueOf(-gk1Var.s0))) && gg7.w1(gk1Var.r0).r4.U2.f) {
            arrayList.add(bc.i(4, ave.u0(ave.dk, gk1Var.q0), u92.i0(rf6.M0(2131752411, null)), rf6.M0(2131752412, null)));
            arrayList.add(aff.D(-7, null));
        }
        if (!gk1Var.d1.a()) {
            arrayList.add(aff.D(-10, null));
        } else {
            gk1Var.U0 = arrayList.size();
            arrayList.add(aff.n(gk1Var.W0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        bk1 bk1Var = (bk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        dk1 dk1Var = bk1Var.f;
        int i = bk1Var.d;
        int i2 = dk1.H;
        ArrayList arrayList2 = i == 0 ? dk1Var.s : dk1Var.r;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = g2b.b;
            aff M = aff.M(g2b.class);
            M.H = (kyc) obj3;
            M.r = true;
            arrayList.add(M);
        }
        if (TextUtils.isEmpty(i == 0 ? dk1Var.w : dk1Var.n)) {
            return;
        }
        arrayList.add(aff.q(arrayList.size(), 7));
        arrayList.add(aff.q(arrayList.size(), 7));
        arrayList.add(aff.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).y0((Canvas) obj, (qjf) obj2);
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
        kgf kgfVar;
        String str2;
        CharSequence charSequence;
        vr6 vr6Var;
        c22 c22Var = (c22) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kgf kgfVar2 = (kgf) obj2;
        boolean z2 = c22Var.h0;
        ArrayList arrayList2 = c22Var.e0;
        bg7 bg7Var = c22Var.b0;
        ArrayList arrayList3 = c22Var.c0;
        HashSet hashSet = c22Var.a0;
        ArrayList arrayList4 = c22Var.d0;
        arrayList.add(aff.G(-100, pm.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(c22Var.S)) {
            kgfVar2.V();
            for (int i = 0; i < c22Var.W.size(); i++) {
                vr6 vr6Var2 = (vr6) c22Var.W.get(i);
                vr6Var2.e.a6(null, true);
                aff i2 = lia.i(vr6Var2, new u12(c22Var, b));
                i2.N(hashSet.contains(vr6Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (c22Var.V) {
                arrayList.add(aff.q(11, 4));
                arrayList.add(aff.q(12, 4));
                arrayList.add(aff.q(13, 4));
            }
            kgfVar2.U();
            if (bg7Var != null) {
                ArrayList arrayList5 = bg7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        vr6Var = new vr6();
                        arrayList3.add(vr6Var);
                    } else {
                        vr6Var = (vr6) arrayList3.get(i3);
                    }
                    if (vr6Var.e != arrayList5.get(i3)) {
                        c22Var.A0--;
                        vr6Var.e = (z77) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (bg7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(aff.D(-98, null));
                }
                kgfVar2.V();
                arrayList.add(aff.u(45, rf6.M0(2131753858, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    vr6 vr6Var3 = (vr6) arrayList3.get(i4);
                    aff i5 = lia.i(vr6Var3, new u12(c22Var, (byte) 0));
                    i5.N(hashSet.contains(vr6Var3));
                    arrayList.add(i5);
                }
                if (bg7Var.f) {
                    arrayList.add(aff.q(41, 4));
                    arrayList.add(aff.q(42, 4));
                    arrayList.add(aff.q(43, 4));
                }
                if (!bg7Var.f && !bg7Var.e) {
                    aff c = aff.c(c22Var.j0, R.drawable.arrow_more, rf6.M0(2131744862, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                kgfVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || c22Var.m0 >= 0 || c22Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(aff.D(-98, null));
                }
                kgfVar2.V();
                arrayList.add(aff.u(((c22Var.m0 >= 0 || c22Var.o0) && arrayList4.isEmpty()) ? 25 : 20, rf6.M0(2131753861, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    vr6 vr6Var4 = (vr6) arrayList4.get(i6);
                    vr6Var4.e.a6(c22Var.S, true);
                    aff i7 = lia.i(vr6Var4, new u12(c22Var, (byte) 0));
                    i7.N(hashSet.contains(vr6Var4));
                    arrayList.add(i7);
                }
                if (c22Var.m0 >= 0 || c22Var.o0) {
                    arrayList.add(aff.q(21, 4));
                    arrayList.add(aff.q(22, 4));
                    arrayList.add(aff.q(23, 4));
                }
                if (c22Var.r0) {
                    aff c2 = aff.c(z2 ? 1 : 0, R.drawable.arrow_more, rf6.M0(2131744862, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                kgfVar2.U();
            }
        } else {
            String lowerCase = c22Var.S.toLowerCase();
            String N3 = pm.N3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < c22Var.W.size()) {
                vr6 vr6Var5 = (vr6) c22Var.W.get(i8);
                String str3 = vr6Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String N32 = pm.N3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || dd8.t(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                        z = true;
                        str = vr6Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            kgfVar = kgfVar2;
                            String N33 = pm.N3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || dd8.t(" ", lowerCase, lowerCase3) || N33.startsWith(N3) || N33.contains(" ".concat(N3));
                        } else {
                            kgfVar = kgfVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(aff.D(-97, null));
                                } else {
                                    str2 = null;
                                }
                                kgfVar.V();
                                arrayList.add(aff.u(10, rf6.M0(2131753859, str2)));
                                z6 = true;
                            }
                            vr6Var5.e.a6(c22Var.S, true);
                            aff i9 = lia.i(vr6Var5, new u12(c22Var, (byte) 0));
                            i9.N(hashSet.contains(vr6Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        kgfVar2 = kgfVar;
                    }
                }
                z = false;
                str = vr6Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                kgfVar2 = kgfVar;
            }
            kgf kgfVar3 = kgfVar2;
            kgfVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || c22Var.m0 >= 0 || c22Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(aff.D(-98, null));
                }
                kgfVar3.V();
                arrayList.add(aff.u(((c22Var.m0 >= 0 || c22Var.o0) && arrayList4.isEmpty()) ? 25 : 20, rf6.M0(2131753861, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    vr6 vr6Var6 = (vr6) arrayList4.get(i10);
                    vr6Var6.e.a6(c22Var.S, true);
                    aff i11 = lia.i(vr6Var6, new u12(c22Var, (byte) 0));
                    i11.N(hashSet.contains(vr6Var6));
                    arrayList.add(i11);
                }
                if (c22Var.m0 >= 0 || c22Var.o0) {
                    arrayList.add(aff.q(21, 4));
                    arrayList.add(aff.q(22, 4));
                    arrayList.add(aff.q(23, 4));
                }
                if (c22Var.r0) {
                    aff c3 = aff.c(z2 ? 1 : 0, R.drawable.arrow_more, rf6.M0(2131744862, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                kgfVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || c22Var.s0 >= 0 || c22Var.B0)) {
                if (arrayList.size() > size) {
                    arrayList.add(aff.D(-96, null));
                }
                kgfVar3.V();
                arrayList.add(aff.u(((c22Var.s0 >= 0 || c22Var.B0) && arrayList2.isEmpty()) ? 35 : 30, rf6.M0(2131753860, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    vr6 vr6Var7 = (vr6) arrayList2.get(i12);
                    vr6Var7.e.a6(c22Var.S, true);
                    aff i13 = lia.i(vr6Var7, new u12(c22Var, (byte) 0));
                    i13.N(hashSet.contains(vr6Var7));
                    arrayList.add(i13);
                }
                if (c22Var.s0 >= 0 || c22Var.B0) {
                    arrayList.add(aff.q(31, 4));
                    arrayList.add(aff.q(32, 4));
                    arrayList.add(aff.q(33, 4));
                }
                if (c22Var.v0) {
                    aff c4 = aff.c(c22Var.i0, R.drawable.arrow_more, rf6.M0(2131744862, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                kgfVar3.U();
            }
        }
        if (arrayList.size() > size || c22Var.V) {
            charSequence = null;
        } else if (TextUtils.isEmpty(c22Var.S)) {
            charSequence = null;
            arrayList.add(a22.i(rf6.M0(2131747780, null), rf6.M0(2131747781, null)));
        } else {
            charSequence = null;
            arrayList.add(a22.i(pm.X2(rf6.a0(null, null, c22Var.S.length() >= 3 ? 2131747777 : 2131747778, c22Var.S)), rf6.M0(2131747779, null)));
        }
        arrayList.add(aff.D(-99, charSequence));
    }

    private final void j(Object obj, Object obj2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ((Runnable) obj2).run();
        chatAttachAlertPhotoLayout.setStarsPrice(((Long) obj).longValue());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x02a9, code lost:
    
        if (r1.equals("application/vnd.openxmlformats-officedocument.presentationml.presentation") == false) goto L172;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:412:0x085e  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x090f  */
    @Override // rjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        aff i;
        trc trcVar;
        aff i2;
        trc trcVar2;
        String substring;
        String str2;
        aff i3;
        trc trcVar3;
        String substring2;
        String substring3;
        ArrayList arrayList;
        int i4;
        int size;
        int i5;
        int i6;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        m8g m8gVar;
        int i7 = 2;
        str = "";
        byte b = 4;
        byte b2 = 3;
        byte b3 = 7;
        int i8 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                kgf kgfVar = (kgf) obj2;
                boolean[] zArr = a1Var.j2;
                boolean[] zArr2 = a1Var.k2;
                z0 z0Var = a1Var.t2;
                arrayList2.add(aff.E(null));
                arrayList2.add(aff.m(a1Var.r2));
                arrayList2.add(aff.E(null));
                kgfVar.J = true;
                kgfVar.V();
                z0 z0Var2 = a1Var.s2;
                int selectedTab = z0Var2 != null ? z0Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = a1Var.l2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList2.add(taf.i(3, rf6.M0(2131754983, null), null, null, null));
                    } else {
                        String H0 = paf.H0(a1Var.l2, null, zArr2);
                        String M0 = rf6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            H0 = paf.A0(H0);
                        }
                        arrayList2.add(taf.i(3, substring2, H0, substring3, null));
                    }
                    arrayList2.add(a1Var.e1() ? a1Var.g1(4, a1Var.S1, false) : xaf.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b), null, null));
                    String H02 = paf.H0(a1Var.m2, zArr, null);
                    String M02 = rf6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        H02 = paf.A0(H02);
                    }
                    StringBuilder t = of4.t(H02);
                    t.append(a1Var.n2 != null ? c50.k(new StringBuilder(" ("), a1Var.n2, ")") : "");
                    arrayList2.add(taf.j(5, str2, t.toString(), substring, new b(a1Var, (byte) 5), a1Var.p2, new b(a1Var, (byte) 6), null));
                    boolean e1 = a1Var.e1();
                    boolean z = a1Var.T1;
                    if (e1) {
                        if (z || (trcVar3 = a1Var.V1) == null) {
                            trcVar3 = a1Var.S1;
                        }
                        i3 = a1Var.g1(6, trcVar3, z);
                    } else {
                        i3 = xaf.i(z ? 7 : 6, a1Var.U1, false, null, null, !z ? new b(a1Var, b3) : null);
                    }
                    arrayList2.add(i3);
                } else if (selectedTab == 1) {
                    arrayList2.add(aff.k(z0Var));
                    if (z0Var.getSelectedTone() instanceof t0) {
                        arrayList2.add(aff.j(10, a1Var.v2));
                        kgfVar.U();
                        arrayList2.add(aff.D(11, null));
                        kgfVar.V();
                    }
                    if ((z0Var.getSelectedTab() >= 0 || a1Var.p2) && (!(z0Var.getSelectedTone() instanceof t0) || TextUtils.equals(a1Var.w2.getText().toString(), a1Var.E2))) {
                        arrayList2.add(taf.j(7, rf6.M0(2131754981, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        boolean e12 = a1Var.e1();
                        boolean z2 = a1Var.W1;
                        if (e12) {
                            if (z2 || (trcVar2 = a1Var.Y1) == null) {
                                trcVar2 = a1Var.S1;
                            }
                            i2 = a1Var.g1(8, trcVar2, z2);
                        } else {
                            i2 = xaf.i(z2 ? 7 : 6, a1Var.X1, false, null, null, !z2 ? new b(a1Var, b3) : null);
                        }
                        arrayList2.add(i2);
                    } else {
                        arrayList2.add(taf.j(5, rf6.M0(2131754984, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        arrayList2.add(a1Var.e1() ? a1Var.g1(6, a1Var.S1, false) : xaf.i(a1Var.W1 ? 7 : 6, a1Var.R1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList2.add(taf.i(3, rf6.M0(2131754984, null), null, null, null));
                    arrayList2.add(a1Var.e1() ? a1Var.g1(4, a1Var.S1, false) : xaf.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b), null, null));
                    arrayList2.add(taf.i(5, rf6.M0(2131754981, null), null, null, null));
                    boolean e13 = a1Var.e1();
                    boolean z3 = a1Var.Z1;
                    if (e13) {
                        if (z3 || (trcVar = a1Var.b2) == null) {
                            trcVar = a1Var.S1;
                        }
                        i = a1Var.g1(6, trcVar, z3);
                    } else {
                        i = xaf.i(z3 ? 7 : 6, a1Var.a2, false, null, null, !z3 ? new b(a1Var, b3) : null);
                    }
                    arrayList2.add(i);
                }
                kgfVar.U();
                if (a1Var.d1()) {
                    arrayList2.add(aff.D(21, null));
                    kgfVar.V();
                    arrayList2.add(aff.j(20, a1Var.R2));
                    kgfVar.U();
                    arrayList2.add(aff.D(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList2.add(aff.E(null));
                    break;
                }
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                kgf kgfVar2 = (kgf) obj2;
                kgfVar2.J = true;
                arrayList3.add(aff.E(null));
                FrameLayout frameLayout = e0Var.U1;
                aff affVar = new aff(-4);
                affVar.c = frameLayout;
                affVar.A = -1;
                affVar.e = true;
                arrayList3.add(affVar);
                arrayList3.add(aff.E(null));
                arrayList3.add(aff.m(e0Var.V1));
                arrayList3.add(aff.F(pm.M(1.0f)));
                arrayList3.add(aff.m(e0Var.W1));
                arrayList3.add(aff.F(pm.M(24.0f)));
                ikb ikbVar = e0Var.R1;
                if (ikbVar instanceof kkb) {
                    kkb kkbVar = (kkb) ikbVar;
                    jkb jkbVar = e0Var.c2[e0Var.b2];
                    kgfVar2.V();
                    arrayList3.add(taf.j(3, rf6.M0(2131754998, null), null, null, null, false, null, new a0(e0Var, (byte) 1)));
                    arrayList3.add(xaf.i(4, jkbVar == null ? e0.V0() : z77.i0(jkbVar.from, false), false, null, null, null));
                    arrayList3.add(taf.i(5, rf6.M0(2131755001, null), null, null, null));
                    arrayList3.add(xaf.i(6, jkbVar == null ? e0.V0() : z77.i0(jkbVar.to, false), false, null, null, null));
                    kgfVar2.U();
                    s8d b22 = kkbVar.author_id != 0 ? gg7.w1(e0Var.a).b2(Long.valueOf(kkbVar.author_id)) : null;
                    String p = iif.p(b22);
                    int i9 = kkbVar.installs_count;
                    if (b22 != null) {
                        arrayList3.add(aff.E(pm.R2((i9 > 0 ? rf6.G(i9, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? rf6.a0(null, null, 2131754996, iif.r(b22)) : rf6.a0(null, null, 2131754996, c50.i("@", p))), ave.Rc, e0Var.K0, new cf2(e0Var, kkbVar, (byte) 16), false)));
                    } else if (i9 > 0) {
                        arrayList3.add(aff.E(rf6.G(i9, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList3.add(aff.F(pm.M(32.0f)));
                break;
            case 2:
                r0 r0Var = (r0) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                arrayList4.add(aff.E(null));
                arrayList4.add(aff.m(r0Var.R1));
                arrayList4.add(aff.E(null));
                arrayList4.add(aff.k(r0Var.U1));
                arrayList4.add(aff.E(null));
                arrayList4.add(aff.k(r0Var.V1));
                arrayList4.add(aff.E(null));
                if (r0Var.d2 != null) {
                    aff e = aff.e(1, rf6.M0(2131754995, null));
                    e.s = true;
                    arrayList4.add(e);
                    arrayList4.add(aff.E(null));
                }
                arrayList4.add(aff.m(r0Var.W1));
                break;
            case 3:
                q5 q5Var = (q5) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                List<bxc> list = q5Var.R1;
                if (list != null) {
                    for (bxc bxcVar : list) {
                        ny4 ny4Var = q5Var.S1;
                        s sVar = new s(q5Var, bxcVar, b2);
                        int i10 = o5.b;
                        aff M = aff.M(o5.class);
                        M.H = bxcVar;
                        M.I = ny4Var;
                        M.E = sVar;
                        arrayList5.add(M);
                    }
                    arrayList5.add(aff.F(pm.M(16.0f)));
                    break;
                }
                break;
            case 4:
                ((ArrayList) obj).add(((m9) this.b).R1);
                break;
            case 5:
                final ib ibVar = (ib) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                gb gbVar = ibVar.H;
                ArrayList arrayList7 = ibVar.y;
                if (!ibVar.b && arrayList7.isEmpty()) {
                    arrayList6.add(aff.k(ibVar.d));
                }
                SharedPreferences sharedPreferences = ibVar.getContext().getSharedPreferences("webhistory", 0);
                ArrayList arrayList8 = new ArrayList();
                String string = sharedPreferences.getString("queries_json", null);
                if (string != null) {
                    try {
                        arrayList = new ArrayList();
                        JSONArray jSONArray = new JSONArray(string);
                        int i11 = 0;
                        while (i11 < jSONArray.length()) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i11);
                            i4 = i8;
                            try {
                                hb hbVar = new hb(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                                hbVar.c = jSONObject.optDouble("rank", 0.0d);
                                arrayList.add(hbVar);
                                i11++;
                                i8 = i4;
                            } catch (Exception unused) {
                            }
                        }
                        i4 = i8;
                        Collections.sort(arrayList, new wa((byte) 0));
                        size = arrayList.size();
                        i5 = 0;
                    } catch (Exception unused2) {
                    }
                    while (i5 < size) {
                        Object obj3 = arrayList.get(i5);
                        i5++;
                        hb hbVar2 = (hb) obj3;
                        if (arrayList8.size() >= 20) {
                            arrayList7.size();
                            arrayList8.size();
                            if (!arrayList7.isEmpty()) {
                                arrayList6.add(aff.k(ibVar.w));
                            }
                            i6 = 0;
                            while (i6 < arrayList7.size()) {
                                final String str4 = (String) arrayList7.get(i6);
                                boolean z4 = i6 == 0 ? i4 : 0;
                                boolean z5 = i6 == arrayList7.size() + (-1) ? i4 : 0;
                                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ya
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b5 = b4;
                                        String str5 = str4;
                                        ib ibVar2 = ibVar;
                                        switch (b5) {
                                            case 0:
                                                hu huVar = ibVar2.Q;
                                                if (huVar != null) {
                                                    huVar.a(str5);
                                                    break;
                                                }
                                                break;
                                            default:
                                                hu huVar2 = ibVar2.Q;
                                                if (huVar2 != null) {
                                                    huVar2.a(str5);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                int i12 = ab.b;
                                aff M2 = aff.M(ab.class);
                                M2.A = i4;
                                M2.m = str4;
                                M2.E = onClickListener;
                                M2.r = z4;
                                M2.s = z5;
                                M2.H = Boolean.TRUE;
                                M2.I = ibVar;
                                arrayList6.add(M2);
                                i6++;
                                i4 = 1;
                            }
                            if (!arrayList8.isEmpty()) {
                                arrayList6.add(aff.t(rf6.M0(2131742221, null), rf6.M0(2131742225, null), new j1(ibVar, (byte) 5)));
                                int i13 = 0;
                                while (i13 < arrayList8.size()) {
                                    final String str5 = (String) arrayList8.get(i13);
                                    boolean z6 = i13 == 0;
                                    final byte b5 = 1;
                                    boolean z7 = i13 == arrayList8.size() - 1;
                                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: ya
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b52 = b5;
                                            String str52 = str5;
                                            ib ibVar2 = ibVar;
                                            switch (b52) {
                                                case 0:
                                                    hu huVar = ibVar2.Q;
                                                    if (huVar != null) {
                                                        huVar.a(str52);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    hu huVar2 = ibVar2.Q;
                                                    if (huVar2 != null) {
                                                        huVar2.a(str52);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    int i14 = ab.b;
                                    aff M3 = aff.M(ab.class);
                                    M3.A = 0;
                                    M3.m = str5;
                                    M3.E = onClickListener2;
                                    M3.r = z6;
                                    M3.s = z7;
                                    M3.H = Boolean.TRUE;
                                    M3.I = ibVar;
                                    arrayList6.add(M3);
                                    i13++;
                                }
                            }
                            if (gbVar != null) {
                                ArrayList arrayList9 = gbVar.a;
                                if (!arrayList9.isEmpty()) {
                                    arrayList6.add(aff.s(rf6.M0(2131742222, null)));
                                    while (b4 < arrayList9.size()) {
                                        z77 z77Var = (z77) arrayList9.get(b4);
                                        if (!TextUtils.isEmpty(ib.a(z77Var))) {
                                            int i15 = eb.b;
                                            aff M4 = aff.M(eb.class);
                                            M4.A = 3;
                                            M4.r = true;
                                            M4.I = z77Var;
                                            arrayList6.add(M4);
                                        }
                                        b4++;
                                    }
                                    if (!gbVar.f) {
                                        arrayList6.add(aff.q(arrayList6.size(), 32));
                                        arrayList6.add(aff.q(arrayList6.size(), 32));
                                        arrayList6.add(aff.q(arrayList6.size(), 32));
                                        break;
                                    }
                                }
                            }
                        } else {
                            arrayList8.add(hbVar2.a);
                        }
                    }
                    arrayList7.size();
                    arrayList8.size();
                    if (!arrayList7.isEmpty()) {
                    }
                    i6 = 0;
                    while (i6 < arrayList7.size()) {
                    }
                    if (!arrayList8.isEmpty()) {
                    }
                    if (gbVar != null) {
                    }
                }
                i4 = i8;
                arrayList7.size();
                arrayList8.size();
                if (!arrayList7.isEmpty()) {
                }
                i6 = 0;
                while (i6 < arrayList7.size()) {
                }
                if (!arrayList8.isEmpty()) {
                }
                if (gbVar != null) {
                }
                break;
            case 6:
                mb mbVar = (mb) this.b;
                ArrayList arrayList10 = (ArrayList) obj;
                boolean z8 = mbVar.V1;
                if (mbVar.S1 != null) {
                    arrayList10.add(aff.E(null));
                    arrayList10.add(aff.v(rf6.M0(2131750925, null)));
                    aff B = aff.B(mbVar.U0(0), rf6.M0(z8 ? 2131750904 : 2131750902, null), 2);
                    wpb wpbVar = mbVar.S1;
                    B.N(wpbVar.promote || wpbVar.demote || (z8 && (wpbVar.kick || wpbVar.ban || wpbVar.unkick || wpbVar.unban)) || wpbVar.invite || wpbVar.join || wpbVar.leave || wpbVar.edit_rank);
                    B.f = !mbVar.X1;
                    B.E = new lb(mbVar, b4, b4);
                    arrayList10.add(B);
                    if (mbVar.X1) {
                        aff A = aff.A(3, rf6.M0(2131750907, null));
                        A.i = 1;
                        wpb wpbVar2 = mbVar.S1;
                        A.N(wpbVar2.promote || wpbVar2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            aff A2 = aff.A(4, rf6.M0(2131750910, null));
                            A2.i = 1;
                            wpb wpbVar3 = mbVar.S1;
                            A2.N(wpbVar3.kick || wpbVar3.ban || wpbVar3.unkick || wpbVar3.unban);
                            arrayList10.add(A2);
                        }
                        aff A3 = aff.A(5, rf6.M0(z8 ? 2131750911 : 2131750909, null));
                        A3.i = 1;
                        wpb wpbVar4 = mbVar.S1;
                        A3.N(wpbVar4.invite || wpbVar4.join);
                        arrayList10.add(A3);
                        aff A4 = aff.A(6, rf6.M0(z8 ? 2131750915 : 2131750914, null));
                        A4.i = 1;
                        A4.N(mbVar.S1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            aff A5 = aff.A(7, rf6.M0(2131750913, null));
                            A5.i = 1;
                            A5.N(mbVar.S1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    aff B2 = aff.B(mbVar.U0(1), rf6.M0(z8 ? 2131750905 : 2131750906, null), 8);
                    wpb wpbVar5 = mbVar.S1;
                    B2.N(wpbVar5.info || wpbVar5.settings || wpbVar5.invites || wpbVar5.group_call);
                    B2.f = !mbVar.Y1;
                    B2.E = new lb(mbVar, i8, b4);
                    arrayList10.add(B2);
                    if (mbVar.Y1) {
                        aff A6 = aff.A(9, rf6.M0(z8 ? 2131750918 : 2131750921, null));
                        A6.i = 1;
                        wpb wpbVar6 = mbVar.S1;
                        A6.N(wpbVar6.info || wpbVar6.settings);
                        arrayList10.add(A6);
                        aff A7 = aff.A(10, rf6.M0(2131750917, null));
                        A7.i = 1;
                        A7.N(mbVar.S1.invites);
                        arrayList10.add(A7);
                        aff A8 = aff.A(11, rf6.M0(2131750922, null));
                        A8.i = 1;
                        A8.N(mbVar.S1.group_call);
                        arrayList10.add(A8);
                    }
                    aff B3 = aff.B(mbVar.U0(2), rf6.M0(2131750903, null), 12);
                    wpb wpbVar7 = mbVar.S1;
                    B3.N(wpbVar7.delete || wpbVar7.edit || wpbVar7.pinned);
                    B3.f = !mbVar.Z1;
                    B3.E = new lb(mbVar, i7, b4);
                    arrayList10.add(B3);
                    if (mbVar.Z1) {
                        aff A9 = aff.A(13, rf6.M0(2131750920, null));
                        A9.i = 1;
                        A9.N(mbVar.S1.delete);
                        arrayList10.add(A9);
                        aff A10 = aff.A(14, rf6.M0(2131750919, null));
                        A10.i = 1;
                        A10.N(mbVar.S1.edit);
                        arrayList10.add(A10);
                        aff A11 = aff.A(15, rf6.M0(2131750908, null));
                        A11.i = 1;
                        A11.N(mbVar.S1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(aff.E(null));
                    arrayList10.add(aff.v(rf6.M0(2131750924, null)));
                    aff A12 = aff.A(16, rf6.M0(2131750923, null));
                    bm6 bm6Var = mbVar.U1;
                    int m = bm6Var == null ? 0 : bm6Var.m();
                    ArrayList arrayList11 = mbVar.T1;
                    A12.N(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (mbVar.T1 != null) {
                        for (int i16 = 0; i16 < mbVar.T1.size(); i16++) {
                            long n = nth.n(((TLRPC.ChannelParticipant) mbVar.T1.get(i16)).peer);
                            s8d b23 = gg7.w1(mbVar.a).b2(Long.valueOf(n));
                            aff affVar2 = new aff(37);
                            affVar2.d = (-1) - i16;
                            affVar2.H = b23;
                            affVar2.i = 1;
                            bm6 bm6Var2 = mbVar.U1;
                            affVar2.N(bm6Var2 != null && bm6Var2.d(n));
                            arrayList10.add(affVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((fc) this.b).L0((ArrayList) obj, (kgf) obj2);
                break;
            case 8:
                ye2 ye2Var = (ye2) this.b;
                zld zldVar = (zld) obj;
                jxb jxbVar = (jxb) obj2;
                if (jxbVar == null && zldVar != null && (tL_textWithEntities = zldVar.result_text) != null) {
                    ye2Var.a(z77.i0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (jxbVar == null) {
                        jxbVar = new jxb();
                    }
                    ye2Var.a(null, jxbVar);
                    break;
                }
            case 9:
                td tdVar = (td) this.b;
                bgd bgdVar = (bgd) obj;
                ArrayList arrayList12 = tdVar.b;
                tdVar.f = -1;
                tdVar.g = System.currentTimeMillis();
                if (bgdVar instanceof cgd) {
                    gg7.w1(tdVar.a).o4(bgdVar.users, false);
                    arrayList12.clear();
                    cgd cgdVar = (cgd) bgdVar;
                    arrayList12.addAll(cgdVar.tones);
                    tdVar.c = cgdVar.hash;
                    tdVar.d();
                    tdVar.c();
                    break;
                }
                break;
            case 10:
                ArrayList arrayList13 = (ArrayList) obj;
                arrayList13.add(((p00) this.b).S1);
                arrayList13.add(aff.F(pm.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(aff.j(-1, ((a10) this.b).T1));
                break;
            case 12:
                ((ArrayList) obj).add(aff.j(-1, ((g10) this.b).T1));
                break;
            case 13:
                yd0 yd0Var = (yd0) this.b;
                yd0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                yd0Var.x = false;
                f45 f45Var = yd0Var.h;
                f45Var.b((Bitmap) obj2);
                pm0.d(f45Var, yd0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = yd0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((xe0) this.b).f0((ArrayList) obj, (kgf) obj2);
                break;
            case 15:
                ((jq0) this.b).e0((ArrayList) obj);
                break;
            case 16:
                xo xoVar = (xo) this.b;
                String str6 = (String) obj;
                Long l = (Long) obj2;
                StringBuilder sb = new StringBuilder();
                if (l.longValue() > 0) {
                    sb.append("~");
                    sb.append(pm.j0(l.longValue(), false, false));
                }
                if (str6 == null) {
                    upperCase = null;
                } else {
                    if (!str6.isEmpty()) {
                        switch (str6.hashCode()) {
                            case -2008589971:
                                if (str6.equals("application/epub+zip")) {
                                    b3 = 0;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -1719571662:
                                if (str6.equals("application/vnd.oasis.opendocument.text")) {
                                    b3 = 1;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -1664118616:
                                if (str6.equals("video/3gpp")) {
                                    b3 = 2;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -1578389996:
                                if (str6.equals("application/vnd.ms-fontobject")) {
                                    b3 = 3;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -1348237359:
                                if (str6.equals("application/x-cdf")) {
                                    b3 = 4;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -1348236892:
                                if (str6.equals("application/x-csh")) {
                                    b3 = 5;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -1079884372:
                                if (str6.equals("video/x-msvideo")) {
                                    b3 = 6;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -1073633483:
                                break;
                            case -1071817359:
                                if (str6.equals("application/vnd.ms-powerpoint")) {
                                    b3 = 8;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -1050893613:
                                if (str6.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document")) {
                                    b3 = 9;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -1007601745:
                                if (str6.equals("audio/x-midi")) {
                                    b3 = 10;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -958424608:
                                if (str6.equals("text/calendar")) {
                                    b3 = 11;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -816908365:
                                if (str6.equals("application/x-httpd-php")) {
                                    b3 = 12;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -648684635:
                                if (str6.equals("audio/3gpp2")) {
                                    b3 = 13;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -433129473:
                                if (str6.equals("application/vnd.apple.installer+xml")) {
                                    b3 = 14;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -366307023:
                                if (str6.equals("application/vnd.ms-excel")) {
                                    b3 = 15;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -48069494:
                                if (str6.equals("video/3gpp2")) {
                                    b3 = 16;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -43923783:
                                if (str6.equals("application/gzip")) {
                                    b3 = 17;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case -43491031:
                                if (str6.equals("application/x-sh")) {
                                    b3 = 18;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 187091926:
                                if (str6.equals("audio/ogg")) {
                                    b3 = 19;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 817335912:
                                if (str6.equals("text/plain")) {
                                    b3 = 20;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 859118878:
                                if (str6.equals("application/x-abiword")) {
                                    b3 = 21;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 886992732:
                                if (str6.equals("application/ld+json")) {
                                    b3 = 22;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 904647503:
                                if (str6.equals("application/msword")) {
                                    b3 = 23;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1154306387:
                                if (str6.equals("application/x-bzip")) {
                                    b3 = 24;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1154455342:
                                if (str6.equals("application/x-gzip")) {
                                    b3 = 25;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1178484637:
                                if (str6.equals("application/octet-stream")) {
                                    b3 = 26;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1423759679:
                                if (str6.equals("application/x-bzip2")) {
                                    b3 = 27;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1436962847:
                                if (str6.equals("application/vnd.oasis.opendocument.presentation")) {
                                    b3 = 28;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1454024983:
                                if (str6.equals("application/x-7z-compressed")) {
                                    b3 = 29;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1455492626:
                                if (str6.equals("application/x-freearc")) {
                                    b3 = 30;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1503095341:
                                if (str6.equals("audio/3gpp")) {
                                    b3 = 31;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1504831518:
                                if (str6.equals("audio/mpeg")) {
                                    b3 = 32;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1509238306:
                                if (str6.equals("application/vnd.rar")) {
                                    b3 = 33;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1578362927:
                                if (str6.equals("image/vnd.microsoft.icon")) {
                                    b3 = 34;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1643664935:
                                if (str6.equals("application/vnd.oasis.opendocument.spreadsheet")) {
                                    b3 = 35;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1672200517:
                                if (str6.equals("application/vnd.amazon.ebook")) {
                                    b3 = 36;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 1993842850:
                                if (str6.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")) {
                                    b3 = 37;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 2049276534:
                                if (str6.equals("application/java-archive")) {
                                    b3 = 38;
                                    break;
                                }
                                b3 = -1;
                                break;
                            case 2132236175:
                                if (str6.equals("text/javascript")) {
                                    b3 = 39;
                                    break;
                                }
                                b3 = -1;
                                break;
                            default:
                                b3 = -1;
                                break;
                        }
                        switch (b3) {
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
                            case ws7.S /* 30 */:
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
                    sb.append(rf6.M0(2131753928, null));
                }
                xoVar.setText(sb);
                break;
            case 17:
                st0 st0Var = (st0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(aff.j(-1, st0Var.U1));
                arrayList14.add(aff.E(pm.X2(rf6.a0(null, null, 2131752923, st0Var.S1))));
                break;
            case 18:
                fu0 fu0Var = (fu0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = fu0Var.b;
                int size2 = arrayList16.size();
                int i17 = 0;
                while (i17 < size2) {
                    Object obj4 = arrayList16.get(i17);
                    i17++;
                    int i18 = g2b.b;
                    aff M5 = aff.M(g2b.class);
                    M5.H = (kyc) obj4;
                    M5.r = true;
                    arrayList15.add(M5);
                }
                if (fu0Var.h) {
                    arrayList15.add(aff.e(-1, rf6.M0(2131745580, null)));
                    break;
                } else if (!fu0Var.f) {
                    for (int i19 = 0; i19 < 3; i19++) {
                        arrayList15.add(aff.q(i19, 7));
                    }
                    break;
                }
                break;
            case 19:
                cy0 cy0Var = (cy0) this.b;
                odd oddVar = (odd) obj;
                if (((jxb) obj2) == null && (m8gVar = cy0Var.A0) != null) {
                    m8gVar.a(oddVar);
                    cy0Var.s();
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
                Utilities.i.b(new qo1((String) obj, (String[]) this.b, (rjf) obj2));
                break;
        }
    }
}
