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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        jtc jtcVar;
        e71 e71Var = (e71) this.b;
        e71Var.P.dismiss();
        e71Var.H = (String) obj;
        e71Var.I = (TLRPC.InputDocument) obj2;
        e71Var.x = false;
        cn.r(e71Var.e);
        e71Var.n.setSticker(e71Var.H);
        e71Var.n0(true);
        za zaVar = e71Var.a;
        if (zaVar == null || (jtcVar = zaVar.j3) == null) {
            return;
        }
        jtcVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        TLRPC.Chat O0;
        kc1 kc1Var = (kc1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = kc1Var.J.isEmpty();
        ArrayList arrayList2 = kc1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            yrc c = yrc.c(1, R.drawable.menu_call_create, uo6.M0(2131749132, null));
            c.r = true;
            arrayList.add(c);
            if (!kc1Var.getUserConfig().a0 && !kc1Var.getMessagesController().K3()) {
                yrc c2 = yrc.c(2, R.drawable.menu_add_tab_24, uo6.M0(2131749103, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(yrc.E(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = kc1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (O0 = kc1Var.getMessagesController().O0(l)) != null) {
                    nb1 nb1Var = new nb1(kc1Var, objArr == true ? 1 : 0);
                    int i3 = ic1.b;
                    yrc M = yrc.M(ic1.class);
                    M.H = O0;
                    M.E = nb1Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(yrc.E(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            hc1 hc1Var = (hc1) obj4;
            s sVar = new s(kc1Var, hc1Var, (byte) 29);
            int i4 = fc1.b;
            yrc M2 = yrc.M(fc1.class);
            M2.H = hc1Var;
            M2.E = sVar;
            M2.N(kc1Var.m0(hc1Var.c));
            arrayList.add(M2);
        }
        if (kc1Var.I) {
            return;
        }
        arrayList.add(yrc.q(-1, 8));
        arrayList.add(yrc.q(-2, 8));
        arrayList.add(yrc.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        re1 re1Var = (re1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = re1Var.M;
        RectF rectF = re1Var.C0;
        le1 le1Var = re1Var.f;
        if (!re1Var.g()) {
            Paint c = re1Var.T.c(1.0f);
            le1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            r04 editText = le1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), v28.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (re1Var.K == null) {
            runnable.run();
            return;
        }
        canvas.translate(-le1Var.getEditText().t0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, re1Var.K.getWidth(), re1Var.K.getHeight(), v28.d4, 31);
        rectF.set(0.0f, 1.0f, re1Var.K.getWidth(), re1Var.K.getHeight() - 1);
        re1Var.h(re1Var.T, canvas, rectF, 0.0f, true, (-le1Var.getX()) - r13.getPaddingLeft(), ((-le1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(v28.u2);
        canvas.drawBitmap(re1Var.K, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((pj1) this.b).L0((ArrayList) obj, (jtc) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        zjb zjbVar;
        nm1 nm1Var = (nm1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        nm1Var.U0 = -1;
        TLRPC.Chat O0 = cq7.w1(nm1Var.r0).O0(Long.valueOf(-nm1Var.s0));
        TLRPC.ChatFull P0 = cq7.w1(nm1Var.r0).P0(-nm1Var.s0);
        int i = P0 != null ? P0.stats_dc : -1;
        if (nm1Var.e1) {
            arrayList.add(yrc.g(nm1Var.v0));
            zjb zjbVar2 = nm1Var.o1;
            if (zjbVar2 != null && !zjbVar2.l) {
                arrayList.add(yrc.h(5, i, zjbVar2));
                arrayList.add(yrc.D(-1, null));
            }
            zjb zjbVar3 = nm1Var.p1;
            if (zjbVar3 != null && !zjbVar3.l) {
                arrayList.add(yrc.h(2, i, zjbVar3));
                arrayList.add(yrc.D(-2, null));
            }
        }
        if (nm1Var.f1 && (zjbVar = nm1Var.q1) != null && !zjbVar.l) {
            arrayList.add(yrc.h(2, i, zjbVar));
            arrayList.add(yrc.D(-3, null));
        }
        if (nm1Var.r1) {
            arrayList.add(yrc.b(uo6.M0(2131748019, null)));
            arrayList.add(yrc.w(nm1Var.s1));
            arrayList.add(yrc.w(nm1Var.t1));
            arrayList.add(yrc.w(nm1Var.u1));
            arrayList.add(yrc.D(-4, nm1Var.x0));
        }
        if (O0 != null && O0.creator) {
            if (nm1Var.e1) {
                arrayList.add(yrc.b(uo6.M0(2131748040, null)));
                arrayList.add(yrc.k(nm1Var.z0));
                arrayList.add(yrc.D(-5, nm1Var.w0));
                int f = cq7.w1(nm1Var.r0).r4.i2.f();
                String M0 = uo6.M0(2131747999, null);
                boolean z = false;
                int i2 = nm1Var.u0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    nr2 nr2Var = new nr2(0, new ud(i2, null, context, false));
                    nr2Var.s = cn.M(1.0f);
                    spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                yrc i3 = yrc.i(1, M0);
                if (nm1Var.u0 >= f && nm1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(yrc.D(-8, uo6.M0(2131747998, null)));
            }
            if (nm1Var.f1) {
                arrayList.add(yrc.b(uo6.M0(2131748007, null)));
                arrayList.add(yrc.j(3, nm1Var.F0));
                arrayList.add(yrc.D(-6, nm1Var.y0));
            }
        }
        if (fh2.V(cq7.w1(nm1Var.r0).O0(Long.valueOf(-nm1Var.s0))) && cq7.w1(nm1Var.r0).r4.R2.f) {
            arrayList.add(bc.i(4, d7c.u0(d7c.dk, nm1Var.q0), id2.i0(uo6.M0(2131752411, null)), uo6.M0(2131752412, null)));
            arrayList.add(yrc.D(-7, null));
        }
        if (!nm1Var.d1.a()) {
            arrayList.add(yrc.D(-10, null));
        } else {
            nm1Var.U0 = arrayList.size();
            arrayList.add(yrc.n(nm1Var.W0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        hm1 hm1Var = (hm1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jm1 jm1Var = hm1Var.f;
        int i = hm1Var.d;
        int i2 = jm1.H;
        ArrayList arrayList2 = i == 0 ? jm1Var.s : jm1Var.r;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = xhb.b;
            yrc M = yrc.M(xhb.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList.add(M);
        }
        if (TextUtils.isEmpty(i == 0 ? jm1Var.w : jm1Var.n)) {
            return;
        }
        arrayList.add(yrc.q(arrayList.size(), 7));
        arrayList.add(yrc.q(arrayList.size(), 7));
        arrayList.add(yrc.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).z0((Canvas) obj, (uwc) obj2);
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
        jtc jtcVar;
        String str2;
        CharSequence charSequence;
        c17 c17Var;
        i52 i52Var = (i52) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jtc jtcVar2 = (jtc) obj2;
        boolean z2 = i52Var.h0;
        ArrayList arrayList2 = i52Var.e0;
        xp7 xp7Var = i52Var.b0;
        ArrayList arrayList3 = i52Var.c0;
        HashSet hashSet = i52Var.a0;
        ArrayList arrayList4 = i52Var.d0;
        arrayList.add(yrc.G(-100, cn.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(i52Var.S)) {
            jtcVar2.V();
            for (int i = 0; i < i52Var.W.size(); i++) {
                c17 c17Var2 = (c17) i52Var.W.get(i);
                c17Var2.e.Y5(null, true);
                yrc i2 = uwa.i(c17Var2, new a52(i52Var, b));
                i2.N(hashSet.contains(c17Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (i52Var.V) {
                arrayList.add(yrc.q(11, 4));
                arrayList.add(yrc.q(12, 4));
                arrayList.add(yrc.q(13, 4));
            }
            jtcVar2.U();
            if (xp7Var != null) {
                ArrayList arrayList5 = xp7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        c17Var = new c17();
                        arrayList3.add(c17Var);
                    } else {
                        c17Var = (c17) arrayList3.get(i3);
                    }
                    if (c17Var.e != arrayList5.get(i3)) {
                        i52Var.A0--;
                        c17Var.e = (qh7) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (xp7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(yrc.D(-98, null));
                }
                jtcVar2.V();
                arrayList.add(yrc.u(45, uo6.M0(2131753858, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    c17 c17Var3 = (c17) arrayList3.get(i4);
                    yrc i5 = uwa.i(c17Var3, new a52(i52Var, (byte) 0));
                    i5.N(hashSet.contains(c17Var3));
                    arrayList.add(i5);
                }
                if (xp7Var.f) {
                    arrayList.add(yrc.q(41, 4));
                    arrayList.add(yrc.q(42, 4));
                    arrayList.add(yrc.q(43, 4));
                }
                if (!xp7Var.f && !xp7Var.e) {
                    yrc c = yrc.c(i52Var.j0, R.drawable.arrow_more, uo6.M0(2131744895, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                jtcVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || i52Var.m0 >= 0 || i52Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(yrc.D(-98, null));
                }
                jtcVar2.V();
                arrayList.add(yrc.u(((i52Var.m0 >= 0 || i52Var.o0) && arrayList4.isEmpty()) ? 25 : 20, uo6.M0(2131753861, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    c17 c17Var4 = (c17) arrayList4.get(i6);
                    c17Var4.e.Y5(i52Var.S, true);
                    yrc i7 = uwa.i(c17Var4, new a52(i52Var, (byte) 0));
                    i7.N(hashSet.contains(c17Var4));
                    arrayList.add(i7);
                }
                if (i52Var.m0 >= 0 || i52Var.o0) {
                    arrayList.add(yrc.q(21, 4));
                    arrayList.add(yrc.q(22, 4));
                    arrayList.add(yrc.q(23, 4));
                }
                if (i52Var.r0) {
                    yrc c2 = yrc.c(z2 ? 1 : 0, R.drawable.arrow_more, uo6.M0(2131744895, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                jtcVar2.U();
            }
        } else {
            String lowerCase = i52Var.S.toLowerCase();
            String M3 = cn.M3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < i52Var.W.size()) {
                c17 c17Var5 = (c17) i52Var.W.get(i8);
                String str3 = c17Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String M32 = cn.M3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || hd9.s(" ", lowerCase, lowerCase2) || M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
                        z = true;
                        str = c17Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            jtcVar = jtcVar2;
                            String M33 = cn.M3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || hd9.s(" ", lowerCase, lowerCase3) || M33.startsWith(M3) || M33.contains(" ".concat(M3));
                        } else {
                            jtcVar = jtcVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(yrc.D(-97, null));
                                } else {
                                    str2 = null;
                                }
                                jtcVar.V();
                                arrayList.add(yrc.u(10, uo6.M0(2131753859, str2)));
                                z6 = true;
                            }
                            c17Var5.e.Y5(i52Var.S, true);
                            yrc i9 = uwa.i(c17Var5, new a52(i52Var, (byte) 0));
                            i9.N(hashSet.contains(c17Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        jtcVar2 = jtcVar;
                    }
                }
                z = false;
                str = c17Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                jtcVar2 = jtcVar;
            }
            jtc jtcVar3 = jtcVar2;
            jtcVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || i52Var.m0 >= 0 || i52Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(yrc.D(-98, null));
                }
                jtcVar3.V();
                arrayList.add(yrc.u(((i52Var.m0 >= 0 || i52Var.o0) && arrayList4.isEmpty()) ? 25 : 20, uo6.M0(2131753861, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    c17 c17Var6 = (c17) arrayList4.get(i10);
                    c17Var6.e.Y5(i52Var.S, true);
                    yrc i11 = uwa.i(c17Var6, new a52(i52Var, (byte) 0));
                    i11.N(hashSet.contains(c17Var6));
                    arrayList.add(i11);
                }
                if (i52Var.m0 >= 0 || i52Var.o0) {
                    arrayList.add(yrc.q(21, 4));
                    arrayList.add(yrc.q(22, 4));
                    arrayList.add(yrc.q(23, 4));
                }
                if (i52Var.r0) {
                    yrc c3 = yrc.c(z2 ? 1 : 0, R.drawable.arrow_more, uo6.M0(2131744895, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                jtcVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || i52Var.s0 >= 0 || i52Var.B0)) {
                if (arrayList.size() > size) {
                    arrayList.add(yrc.D(-96, null));
                }
                jtcVar3.V();
                arrayList.add(yrc.u(((i52Var.s0 >= 0 || i52Var.B0) && arrayList2.isEmpty()) ? 35 : 30, uo6.M0(2131753860, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    c17 c17Var7 = (c17) arrayList2.get(i12);
                    c17Var7.e.Y5(i52Var.S, true);
                    yrc i13 = uwa.i(c17Var7, new a52(i52Var, (byte) 0));
                    i13.N(hashSet.contains(c17Var7));
                    arrayList.add(i13);
                }
                if (i52Var.s0 >= 0 || i52Var.B0) {
                    arrayList.add(yrc.q(31, 4));
                    arrayList.add(yrc.q(32, 4));
                    arrayList.add(yrc.q(33, 4));
                }
                if (i52Var.v0) {
                    yrc c4 = yrc.c(i52Var.i0, R.drawable.arrow_more, uo6.M0(2131744895, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                jtcVar3.U();
            }
        }
        if (arrayList.size() > size || i52Var.V) {
            charSequence = null;
        } else if (TextUtils.isEmpty(i52Var.S)) {
            charSequence = null;
            arrayList.add(g52.i(uo6.M0(2131747813, null), uo6.M0(2131747814, null)));
        } else {
            charSequence = null;
            arrayList.add(g52.i(cn.W2(uo6.a0(null, null, i52Var.S.length() >= 3 ? 2131747810 : 2131747811, i52Var.S)), uo6.M0(2131747812, null)));
        }
        arrayList.add(yrc.D(-99, charSequence));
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
    @Override // vwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        yrc i;
        TL_iv.RichMessage richMessage;
        yrc i2;
        TL_iv.RichMessage richMessage2;
        String substring;
        String str2;
        yrc i3;
        TL_iv.RichMessage richMessage3;
        String substring2;
        String substring3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        amd amdVar;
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
                jtc jtcVar = (jtc) obj2;
                boolean[] zArr = a1Var.j2;
                boolean[] zArr2 = a1Var.k2;
                z0 z0Var = a1Var.t2;
                arrayList.add(yrc.E(null));
                arrayList.add(yrc.m(a1Var.r2));
                arrayList.add(yrc.E(null));
                jtcVar.J = true;
                jtcVar.V();
                z0 z0Var2 = a1Var.s2;
                int selectedTab = z0Var2 != null ? z0Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = a1Var.l2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList.add(snc.i(3, uo6.M0(2131754983, null), null, null, null));
                    } else {
                        String G0 = onc.G0(a1Var.l2, null, zArr2);
                        String M0 = uo6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            G0 = onc.B0(G0);
                        }
                        arrayList.add(snc.i(3, substring2, G0, substring3, null));
                    }
                    arrayList.add(a1Var.e1() ? a1Var.g1(4, a1Var.S1, false) : wnc.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b2), null, null));
                    String G02 = onc.G0(a1Var.m2, zArr, null);
                    String M02 = uo6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        G02 = onc.B0(G02);
                    }
                    StringBuilder s = pl4.s(G02);
                    s.append(a1Var.n2 != null ? y50.k(new StringBuilder(" ("), a1Var.n2, ")") : "");
                    arrayList.add(snc.j(5, str2, s.toString(), substring, new b(a1Var, (byte) 5), a1Var.p2, new b(a1Var, (byte) 6), null));
                    boolean e1 = a1Var.e1();
                    boolean z = a1Var.T1;
                    if (e1) {
                        if (z || (richMessage3 = a1Var.V1) == null) {
                            richMessage3 = a1Var.S1;
                        }
                        i3 = a1Var.g1(6, richMessage3, z);
                    } else {
                        i3 = wnc.i(z ? 7 : 6, a1Var.U1, false, null, null, !z ? new b(a1Var, b4) : null);
                    }
                    arrayList.add(i3);
                } else if (selectedTab == 1) {
                    arrayList.add(yrc.k(z0Var));
                    if (z0Var.getSelectedTone() instanceof t0) {
                        arrayList.add(yrc.j(10, a1Var.v2));
                        jtcVar.U();
                        arrayList.add(yrc.D(11, null));
                        jtcVar.V();
                    }
                    if ((z0Var.getSelectedTab() >= 0 || a1Var.p2) && (!(z0Var.getSelectedTone() instanceof t0) || TextUtils.equals(a1Var.w2.getText().toString(), a1Var.E2))) {
                        arrayList.add(snc.j(7, uo6.M0(2131754981, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        boolean e12 = a1Var.e1();
                        boolean z2 = a1Var.W1;
                        if (e12) {
                            if (z2 || (richMessage2 = a1Var.Y1) == null) {
                                richMessage2 = a1Var.S1;
                            }
                            i2 = a1Var.g1(8, richMessage2, z2);
                        } else {
                            i2 = wnc.i(z2 ? 7 : 6, a1Var.X1, false, null, null, !z2 ? new b(a1Var, b4) : null);
                        }
                        arrayList.add(i2);
                    } else {
                        arrayList.add(snc.j(5, uo6.M0(2131754984, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        arrayList.add(a1Var.e1() ? a1Var.g1(6, a1Var.S1, false) : wnc.i(a1Var.W1 ? 7 : 6, a1Var.R1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList.add(snc.i(3, uo6.M0(2131754984, null), null, null, null));
                    arrayList.add(a1Var.e1() ? a1Var.g1(4, a1Var.S1, false) : wnc.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b2), null, null));
                    arrayList.add(snc.i(5, uo6.M0(2131754981, null), null, null, null));
                    boolean e13 = a1Var.e1();
                    boolean z3 = a1Var.Z1;
                    if (e13) {
                        if (z3 || (richMessage = a1Var.b2) == null) {
                            richMessage = a1Var.S1;
                        }
                        i = a1Var.g1(6, richMessage, z3);
                    } else {
                        i = wnc.i(z3 ? 7 : 6, a1Var.a2, false, null, null, !z3 ? new b(a1Var, b4) : null);
                    }
                    arrayList.add(i);
                }
                jtcVar.U();
                if (a1Var.d1()) {
                    arrayList.add(yrc.D(21, null));
                    jtcVar.V();
                    arrayList.add(yrc.j(20, a1Var.R2));
                    jtcVar.U();
                    arrayList.add(yrc.D(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList.add(yrc.E(null));
                    break;
                }
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                jtc jtcVar2 = (jtc) obj2;
                jtcVar2.J = true;
                arrayList2.add(yrc.E(null));
                FrameLayout frameLayout = e0Var.U1;
                yrc yrcVar = new yrc(-4);
                yrcVar.c = frameLayout;
                yrcVar.A = -1;
                yrcVar.e = true;
                arrayList2.add(yrcVar);
                arrayList2.add(yrc.E(null));
                arrayList2.add(yrc.m(e0Var.V1));
                arrayList2.add(yrc.F(cn.M(1.0f)));
                arrayList2.add(yrc.m(e0Var.W1));
                arrayList2.add(yrc.F(cn.M(24.0f)));
                TL_aicompose.AiComposeTone aiComposeTone = e0Var.R1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    TL_aicompose.aiComposeToneExample aicomposetoneexample = e0Var.c2[e0Var.b2];
                    jtcVar2.V();
                    arrayList2.add(snc.j(3, uo6.M0(2131754998, null), null, null, null, false, null, new a0(e0Var, b5)));
                    arrayList2.add(wnc.i(4, aicomposetoneexample == null ? e0.V0() : qh7.i0(aicomposetoneexample.from, false), false, null, null, null));
                    arrayList2.add(snc.i(5, uo6.M0(2131755001, null), null, null, null));
                    arrayList2.add(wnc.i(6, aicomposetoneexample == null ? e0.V0() : qh7.i0(aicomposetoneexample.to, false), false, null, null, null));
                    jtcVar2.U();
                    TLRPC.User b22 = tL_aiComposeTone.author_id != 0 ? cq7.w1(e0Var.a).b2(Long.valueOf(tL_aiComposeTone.author_id)) : null;
                    String p = lvc.p(b22);
                    int i5 = tL_aiComposeTone.installs_count;
                    if (b22 != null) {
                        arrayList2.add(yrc.E(cn.Q2((i5 > 0 ? uo6.G(i5, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? uo6.a0(null, null, 2131754996, lvc.r(b22)) : uo6.a0(null, null, 2131754996, y50.i("@", p))), d7c.Rc, e0Var.K0, new hj2(e0Var, tL_aiComposeTone, (byte) 16), false)));
                    } else if (i5 > 0) {
                        arrayList2.add(yrc.E(uo6.G(i5, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList2.add(yrc.F(cn.M(32.0f)));
                break;
            case 2:
                r0 r0Var = (r0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                arrayList3.add(yrc.E(null));
                arrayList3.add(yrc.m(r0Var.R1));
                arrayList3.add(yrc.E(null));
                arrayList3.add(yrc.k(r0Var.U1));
                arrayList3.add(yrc.E(null));
                arrayList3.add(yrc.k(r0Var.V1));
                arrayList3.add(yrc.E(null));
                if (r0Var.d2 != null) {
                    yrc e = yrc.e(1, uo6.M0(2131754995, null));
                    e.s = true;
                    arrayList3.add(e);
                    arrayList3.add(yrc.E(null));
                }
                arrayList3.add(yrc.m(r0Var.W1));
                break;
            case 3:
                p5 p5Var = (p5) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                List<TL_stars.TL_StarGiftAuctionAcquiredGift> list = p5Var.R1;
                if (list != null) {
                    for (TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift : list) {
                        g55 g55Var = p5Var.S1;
                        s sVar = new s(p5Var, tL_StarGiftAuctionAcquiredGift, b3);
                        int i6 = n5.b;
                        yrc M = yrc.M(n5.class);
                        M.H = tL_StarGiftAuctionAcquiredGift;
                        M.I = g55Var;
                        M.E = sVar;
                        arrayList4.add(M);
                    }
                    arrayList4.add(yrc.F(cn.M(16.0f)));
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
                    arrayList5.add(yrc.k(ibVar.d));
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
                    arrayList5.add(yrc.k(ibVar.w));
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
                                    wu wuVar = ibVar2.Q;
                                    if (wuVar != null) {
                                        wuVar.a(str5);
                                        break;
                                    }
                                    break;
                                default:
                                    wu wuVar2 = ibVar2.Q;
                                    if (wuVar2 != null) {
                                        wuVar2.a(str5);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    int i10 = ab.b;
                    yrc M2 = yrc.M(ab.class);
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
                    arrayList5.add(yrc.t(uo6.M0(2131742258, null), uo6.M0(2131742262, null), new j1(ibVar, (byte) 5)));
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
                                        wu wuVar = ibVar2.Q;
                                        if (wuVar != null) {
                                            wuVar.a(str52);
                                            break;
                                        }
                                        break;
                                    default:
                                        wu wuVar2 = ibVar2.Q;
                                        if (wuVar2 != null) {
                                            wuVar2.a(str52);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        int i12 = ab.b;
                        yrc M3 = yrc.M(ab.class);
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
                        arrayList5.add(yrc.s(uo6.M0(2131742259, null)));
                        while (b6 < arrayList9.size()) {
                            qh7 qh7Var = (qh7) arrayList9.get(b6);
                            if (!TextUtils.isEmpty(ib.a(qh7Var))) {
                                int i13 = eb.b;
                                yrc M4 = yrc.M(eb.class);
                                M4.A = 3;
                                M4.r = true;
                                M4.I = qh7Var;
                                arrayList5.add(M4);
                            }
                            b6++;
                        }
                        if (!gbVar.f) {
                            arrayList5.add(yrc.q(arrayList5.size(), 32));
                            arrayList5.add(yrc.q(arrayList5.size(), 32));
                            arrayList5.add(yrc.q(arrayList5.size(), 32));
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
                    arrayList10.add(yrc.E(null));
                    arrayList10.add(yrc.v(uo6.M0(2131750925, null)));
                    yrc B = yrc.B(mbVar.U0(0), uo6.M0(z8 ? 2131750904 : 2131750902, null), 2);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.S1;
                    B.N(tL_channelAdminLogEventsFilter.promote || tL_channelAdminLogEventsFilter.demote || (z8 && (tL_channelAdminLogEventsFilter.kick || tL_channelAdminLogEventsFilter.ban || tL_channelAdminLogEventsFilter.unkick || tL_channelAdminLogEventsFilter.unban)) || tL_channelAdminLogEventsFilter.invite || tL_channelAdminLogEventsFilter.join || tL_channelAdminLogEventsFilter.leave || tL_channelAdminLogEventsFilter.edit_rank);
                    B.f = !mbVar.X1;
                    B.E = new lb(mbVar, b6, b6);
                    arrayList10.add(B);
                    if (mbVar.X1) {
                        yrc A = yrc.A(3, uo6.M0(2131750907, null));
                        A.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.S1;
                        A.N(tL_channelAdminLogEventsFilter2.promote || tL_channelAdminLogEventsFilter2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            yrc A2 = yrc.A(4, uo6.M0(2131750910, null));
                            A2.i = 1;
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = mbVar.S1;
                            A2.N(tL_channelAdminLogEventsFilter3.kick || tL_channelAdminLogEventsFilter3.ban || tL_channelAdminLogEventsFilter3.unkick || tL_channelAdminLogEventsFilter3.unban);
                            arrayList10.add(A2);
                        }
                        yrc A3 = yrc.A(5, uo6.M0(z8 ? 2131750911 : 2131750909, null));
                        A3.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = mbVar.S1;
                        A3.N(tL_channelAdminLogEventsFilter4.invite || tL_channelAdminLogEventsFilter4.join);
                        arrayList10.add(A3);
                        yrc A4 = yrc.A(6, uo6.M0(z8 ? 2131750915 : 2131750914, null));
                        A4.i = 1;
                        A4.N(mbVar.S1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            yrc A5 = yrc.A(7, uo6.M0(2131750913, null));
                            A5.i = 1;
                            A5.N(mbVar.S1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    yrc B2 = yrc.B(mbVar.U0(1), uo6.M0(z8 ? 2131750905 : 2131750906, null), 8);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = mbVar.S1;
                    B2.N(tL_channelAdminLogEventsFilter5.info || tL_channelAdminLogEventsFilter5.settings || tL_channelAdminLogEventsFilter5.invites || tL_channelAdminLogEventsFilter5.group_call);
                    B2.f = !mbVar.Y1;
                    B2.E = new lb(mbVar, b5, b6);
                    arrayList10.add(B2);
                    if (mbVar.Y1) {
                        yrc A6 = yrc.A(9, uo6.M0(z8 ? 2131750918 : 2131750921, null));
                        A6.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = mbVar.S1;
                        A6.N(tL_channelAdminLogEventsFilter6.info || tL_channelAdminLogEventsFilter6.settings);
                        arrayList10.add(A6);
                        yrc A7 = yrc.A(10, uo6.M0(2131750917, null));
                        A7.i = 1;
                        A7.N(mbVar.S1.invites);
                        arrayList10.add(A7);
                        yrc A8 = yrc.A(11, uo6.M0(2131750922, null));
                        A8.i = 1;
                        A8.N(mbVar.S1.group_call);
                        arrayList10.add(A8);
                    }
                    yrc B3 = yrc.B(mbVar.U0(2), uo6.M0(2131750903, null), 12);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = mbVar.S1;
                    B3.N(tL_channelAdminLogEventsFilter7.delete || tL_channelAdminLogEventsFilter7.edit || tL_channelAdminLogEventsFilter7.pinned);
                    B3.f = !mbVar.Z1;
                    B3.E = new lb(mbVar, i4, b6);
                    arrayList10.add(B3);
                    if (mbVar.Z1) {
                        yrc A9 = yrc.A(13, uo6.M0(2131750920, null));
                        A9.i = 1;
                        A9.N(mbVar.S1.delete);
                        arrayList10.add(A9);
                        yrc A10 = yrc.A(14, uo6.M0(2131750919, null));
                        A10.i = 1;
                        A10.N(mbVar.S1.edit);
                        arrayList10.add(A10);
                        yrc A11 = yrc.A(15, uo6.M0(2131750908, null));
                        A11.i = 1;
                        A11.N(mbVar.S1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(yrc.E(null));
                    arrayList10.add(yrc.v(uo6.M0(2131750924, null)));
                    yrc A12 = yrc.A(16, uo6.M0(2131750923, null));
                    jv6 jv6Var = mbVar.U1;
                    int m = jv6Var == null ? 0 : jv6Var.m();
                    ArrayList arrayList11 = mbVar.T1;
                    A12.N(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (mbVar.T1 != null) {
                        for (int i14 = 0; i14 < mbVar.T1.size(); i14++) {
                            long n = im3.n(((TLRPC.ChannelParticipant) mbVar.T1.get(i14)).peer);
                            TLRPC.User b23 = cq7.w1(mbVar.a).b2(Long.valueOf(n));
                            yrc yrcVar2 = new yrc(37);
                            yrcVar2.d = (-1) - i14;
                            yrcVar2.H = b23;
                            yrcVar2.i = 1;
                            jv6 jv6Var2 = mbVar.U1;
                            yrcVar2.N(jv6Var2 != null && jv6Var2.d(n));
                            arrayList10.add(yrcVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((fc) this.b).L0((ArrayList) obj, (jtc) obj2);
                break;
            case 8:
                cj2 cj2Var = (cj2) this.b;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null) {
                    cj2Var.a(qh7.i0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (tL_error == null) {
                        tL_error = new TLRPC.TL_error();
                    }
                    cj2Var.a(null, tL_error);
                    break;
                }
            case 9:
                vd vdVar = (vd) this.b;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                ArrayList arrayList12 = vdVar.b;
                vdVar.f = -1;
                vdVar.g = System.currentTimeMillis();
                if (tones instanceof TL_aicompose.TL_tones) {
                    cq7.w1(vdVar.a).p4(tones.users, false);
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
                arrayList13.add(((k10) this.b).S1);
                arrayList13.add(yrc.F(cn.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(yrc.j(-1, ((v10) this.b).T1));
                break;
            case 12:
                ((ArrayList) obj).add(yrc.j(-1, ((c20) this.b).T1));
                break;
            case 13:
                xe0 xe0Var = (xe0) this.b;
                xe0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                xe0Var.x = false;
                eb5 eb5Var = xe0Var.h;
                eb5Var.b((Bitmap) obj2);
                un0.d(eb5Var, xe0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xe0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((xf0) this.b).h0((ArrayList) obj, (jtc) obj2);
                break;
            case 15:
                ((tr0) this.b).g0((ArrayList) obj);
                break;
            case 16:
                kp kpVar = (kp) this.b;
                String str6 = (String) obj;
                Long l = (Long) obj2;
                StringBuilder sb = new StringBuilder();
                if (l.longValue() > 0) {
                    sb.append("~");
                    sb.append(cn.j0(l.longValue(), false, false));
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
                            case v28.S /* 30 */:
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
                    sb.append(uo6.M0(2131753928, null));
                }
                kpVar.setText(sb);
                break;
            case 17:
                hv0 hv0Var = (hv0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(yrc.j(-1, hv0Var.U1));
                arrayList14.add(yrc.E(cn.W2(uo6.a0(null, null, 2131752923, hv0Var.S1))));
                break;
            case 18:
                uv0 uv0Var = (uv0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = uv0Var.b;
                int size2 = arrayList16.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj4 = arrayList16.get(i15);
                    i15++;
                    int i16 = xhb.b;
                    yrc M5 = yrc.M(xhb.class);
                    M5.H = (TL_stars.StarsTransaction) obj4;
                    M5.r = true;
                    arrayList15.add(M5);
                }
                if (uv0Var.h) {
                    arrayList15.add(yrc.e(-1, uo6.M0(2131745613, null)));
                    break;
                } else if (!uv0Var.f) {
                    for (int i17 = 0; i17 < 3; i17++) {
                        arrayList15.add(yrc.q(i17, 7));
                    }
                    break;
                }
                break;
            case 19:
                rz0 rz0Var = (rz0) this.b;
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) obj;
                if (((TLRPC.TL_error) obj2) == null && (amdVar = rz0Var.A0) != null) {
                    amdVar.a(tL_webViewResultUrl);
                    rz0Var.s();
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
                Utilities.i.b(new hr1((String) obj, (String[]) this.b, (vwc) obj2, b));
                break;
        }
    }
}
