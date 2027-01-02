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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        jgf jgfVar;
        g51 g51Var = (g51) this.b;
        g51Var.P.dismiss();
        g51Var.H = (String) obj;
        g51Var.I = (hzb) obj2;
        g51Var.x = false;
        pm.r(g51Var.e);
        g51Var.n.setSticker(g51Var.H);
        g51Var.m0(true);
        za zaVar = g51Var.a;
        if (zaVar == null || (jgfVar = zaVar.j3) == null) {
            return;
        }
        jgfVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        jlb O0;
        fa1 fa1Var = (fa1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = fa1Var.J.isEmpty();
        ArrayList arrayList2 = fa1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            zef c = zef.c(1, R.drawable.menu_call_create, md6.M0(2131749132, null));
            c.r = true;
            arrayList.add(c);
            if (!fa1Var.getUserConfig().a0 && !fa1Var.getMessagesController().I3()) {
                zef c2 = zef.c(2, R.drawable.menu_add_tab_24, md6.M0(2131749103, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(zef.E(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = fa1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (O0 = fa1Var.getMessagesController().O0(l)) != null) {
                    l91 l91Var = new l91(fa1Var, objArr == true ? 1 : 0);
                    int i3 = da1.b;
                    zef M = zef.M(da1.class);
                    M.H = O0;
                    M.E = l91Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(zef.E(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            ca1 ca1Var = (ca1) obj4;
            s sVar = new s(fa1Var, ca1Var, (byte) 29);
            int i4 = aa1.b;
            zef M2 = zef.M(aa1.class);
            M2.H = ca1Var;
            M2.E = sVar;
            M2.N(fa1Var.l0(ca1Var.c));
            arrayList.add(M2);
        }
        if (fa1Var.I) {
            return;
        }
        arrayList.add(zef.q(-1, 8));
        arrayList.add(zef.q(-2, 8));
        arrayList.add(zef.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        kc1 kc1Var = (kc1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = kc1Var.M;
        RectF rectF = kc1Var.C0;
        fc1 fc1Var = kc1Var.f;
        if (!kc1Var.g()) {
            Paint c = kc1Var.T.c(1.0f);
            fc1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            ou3 editText = fc1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), jq7.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (kc1Var.K == null) {
            runnable.run();
            return;
        }
        canvas.translate(-fc1Var.getEditText().t0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, kc1Var.K.getWidth(), kc1Var.K.getHeight(), jq7.d4, 31);
        rectF.set(0.0f, 1.0f, kc1Var.K.getWidth(), kc1Var.K.getHeight() - 1);
        kc1Var.h(kc1Var.T, canvas, rectF, 0.0f, true, (-fc1Var.getX()) - r13.getPaddingLeft(), ((-fc1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(jq7.u2);
        canvas.drawBitmap(kc1Var.K, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((gh1) this.b).L0((ArrayList) obj, (jgf) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        hza hzaVar;
        zj1 zj1Var = (zj1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        zj1Var.U0 = -1;
        jlb O0 = rd7.w1(zj1Var.r0).O0(Long.valueOf(-zj1Var.s0));
        nlb P0 = rd7.w1(zj1Var.r0).P0(-zj1Var.s0);
        int i = P0 != null ? P0.stats_dc : -1;
        if (zj1Var.e1) {
            arrayList.add(zef.g(zj1Var.v0));
            hza hzaVar2 = zj1Var.o1;
            if (hzaVar2 != null && !hzaVar2.l) {
                arrayList.add(zef.h(5, i, hzaVar2));
                arrayList.add(zef.D(-1, null));
            }
            hza hzaVar3 = zj1Var.p1;
            if (hzaVar3 != null && !hzaVar3.l) {
                arrayList.add(zef.h(2, i, hzaVar3));
                arrayList.add(zef.D(-2, null));
            }
        }
        if (zj1Var.f1 && (hzaVar = zj1Var.q1) != null && !hzaVar.l) {
            arrayList.add(zef.h(2, i, hzaVar));
            arrayList.add(zef.D(-3, null));
        }
        if (zj1Var.r1) {
            arrayList.add(zef.b(md6.M0(2131747986, null)));
            arrayList.add(zef.w(zj1Var.s1));
            arrayList.add(zef.w(zj1Var.t1));
            arrayList.add(zef.w(zj1Var.u1));
            arrayList.add(zef.D(-4, zj1Var.x0));
        }
        if (O0 != null && O0.creator) {
            if (zj1Var.e1) {
                arrayList.add(zef.b(md6.M0(2131748007, null)));
                arrayList.add(zef.k(zj1Var.z0));
                arrayList.add(zef.D(-5, zj1Var.w0));
                int f = rd7.w1(zj1Var.r0).r4.l2.f();
                String M0 = md6.M0(2131747966, null);
                boolean z = false;
                int i2 = zj1Var.u0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    jm2 jm2Var = new jm2(0, new sd(i2, null, context, false));
                    jm2Var.s = pm.M(1.0f);
                    spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                zef i3 = zef.i(1, M0);
                if (zj1Var.u0 >= f && zj1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(zef.D(-8, md6.M0(2131747965, null)));
            }
            if (zj1Var.f1) {
                arrayList.add(zef.b(md6.M0(2131747974, null)));
                arrayList.add(zef.j(3, zj1Var.F0));
                arrayList.add(zef.D(-6, zj1Var.y0));
            }
        }
        if (lc2.V(rd7.w1(zj1Var.r0).O0(Long.valueOf(-zj1Var.s0))) && rd7.w1(zj1Var.r0).r4.U2.f) {
            arrayList.add(bc.i(4, eve.u0(eve.dk, zj1Var.q0), b92.h0(md6.M0(2131752411, null)), md6.M0(2131752412, null)));
            arrayList.add(zef.D(-7, null));
        }
        if (!zj1Var.d1.a()) {
            arrayList.add(zef.D(-10, null));
        } else {
            zj1Var.U0 = arrayList.size();
            arrayList.add(zef.n(zj1Var.W0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        uj1 uj1Var = (uj1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wj1 wj1Var = uj1Var.f;
        int i = uj1Var.d;
        int i2 = wj1.H;
        ArrayList arrayList2 = i == 0 ? wj1Var.s : wj1Var.r;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = hxa.b;
            zef M = zef.M(hxa.class);
            M.H = (nyc) obj3;
            M.r = true;
            arrayList.add(M);
        }
        if (TextUtils.isEmpty(i == 0 ? wj1Var.w : wj1Var.n)) {
            return;
        }
        arrayList.add(zef.q(arrayList.size(), 7));
        arrayList.add(zef.q(arrayList.size(), 7));
        arrayList.add(zef.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).z0((Canvas) obj, (pjf) obj2);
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
        jgf jgfVar;
        String str2;
        CharSequence charSequence;
        np6 np6Var;
        p12 p12Var = (p12) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jgf jgfVar2 = (jgf) obj2;
        boolean z2 = p12Var.h0;
        ArrayList arrayList2 = p12Var.e0;
        md7 md7Var = p12Var.b0;
        ArrayList arrayList3 = p12Var.c0;
        HashSet hashSet = p12Var.a0;
        ArrayList arrayList4 = p12Var.d0;
        arrayList.add(zef.G(-100, pm.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(p12Var.S)) {
            jgfVar2.V();
            for (int i = 0; i < p12Var.W.size(); i++) {
                np6 np6Var2 = (np6) p12Var.W.get(i);
                np6Var2.e.a6(null, true);
                zef i2 = vda.i(np6Var2, new h12(p12Var, b));
                i2.N(hashSet.contains(np6Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (p12Var.V) {
                arrayList.add(zef.q(11, 4));
                arrayList.add(zef.q(12, 4));
                arrayList.add(zef.q(13, 4));
            }
            jgfVar2.U();
            if (md7Var != null) {
                ArrayList arrayList5 = md7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        np6Var = new np6();
                        arrayList3.add(np6Var);
                    } else {
                        np6Var = (np6) arrayList3.get(i3);
                    }
                    if (np6Var.e != arrayList5.get(i3)) {
                        p12Var.A0--;
                        np6Var.e = (n57) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (md7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(zef.D(-98, null));
                }
                jgfVar2.V();
                arrayList.add(zef.u(45, md6.M0(2131753858, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    np6 np6Var3 = (np6) arrayList3.get(i4);
                    zef i5 = vda.i(np6Var3, new h12(p12Var, (byte) 0));
                    i5.N(hashSet.contains(np6Var3));
                    arrayList.add(i5);
                }
                if (md7Var.f) {
                    arrayList.add(zef.q(41, 4));
                    arrayList.add(zef.q(42, 4));
                    arrayList.add(zef.q(43, 4));
                }
                if (!md7Var.f && !md7Var.e) {
                    zef c = zef.c(p12Var.j0, R.drawable.arrow_more, md6.M0(2131744862, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                jgfVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || p12Var.m0 >= 0 || p12Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(zef.D(-98, null));
                }
                jgfVar2.V();
                arrayList.add(zef.u(((p12Var.m0 >= 0 || p12Var.o0) && arrayList4.isEmpty()) ? 25 : 20, md6.M0(2131753861, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    np6 np6Var4 = (np6) arrayList4.get(i6);
                    np6Var4.e.a6(p12Var.S, true);
                    zef i7 = vda.i(np6Var4, new h12(p12Var, (byte) 0));
                    i7.N(hashSet.contains(np6Var4));
                    arrayList.add(i7);
                }
                if (p12Var.m0 >= 0 || p12Var.o0) {
                    arrayList.add(zef.q(21, 4));
                    arrayList.add(zef.q(22, 4));
                    arrayList.add(zef.q(23, 4));
                }
                if (p12Var.r0) {
                    zef c2 = zef.c(z2 ? 1 : 0, R.drawable.arrow_more, md6.M0(2131744862, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                jgfVar2.U();
            }
        } else {
            String lowerCase = p12Var.S.toLowerCase();
            String N3 = pm.N3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < p12Var.W.size()) {
                np6 np6Var5 = (np6) p12Var.W.get(i8);
                String str3 = np6Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String N32 = pm.N3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || sr2.A(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                        z = true;
                        str = np6Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            jgfVar = jgfVar2;
                            String N33 = pm.N3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || sr2.A(" ", lowerCase, lowerCase3) || N33.startsWith(N3) || N33.contains(" ".concat(N3));
                        } else {
                            jgfVar = jgfVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(zef.D(-97, null));
                                } else {
                                    str2 = null;
                                }
                                jgfVar.V();
                                arrayList.add(zef.u(10, md6.M0(2131753859, str2)));
                                z6 = true;
                            }
                            np6Var5.e.a6(p12Var.S, true);
                            zef i9 = vda.i(np6Var5, new h12(p12Var, (byte) 0));
                            i9.N(hashSet.contains(np6Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        jgfVar2 = jgfVar;
                    }
                }
                z = false;
                str = np6Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                jgfVar2 = jgfVar;
            }
            jgf jgfVar3 = jgfVar2;
            jgfVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || p12Var.m0 >= 0 || p12Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(zef.D(-98, null));
                }
                jgfVar3.V();
                arrayList.add(zef.u(((p12Var.m0 >= 0 || p12Var.o0) && arrayList4.isEmpty()) ? 25 : 20, md6.M0(2131753861, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    np6 np6Var6 = (np6) arrayList4.get(i10);
                    np6Var6.e.a6(p12Var.S, true);
                    zef i11 = vda.i(np6Var6, new h12(p12Var, (byte) 0));
                    i11.N(hashSet.contains(np6Var6));
                    arrayList.add(i11);
                }
                if (p12Var.m0 >= 0 || p12Var.o0) {
                    arrayList.add(zef.q(21, 4));
                    arrayList.add(zef.q(22, 4));
                    arrayList.add(zef.q(23, 4));
                }
                if (p12Var.r0) {
                    zef c3 = zef.c(z2 ? 1 : 0, R.drawable.arrow_more, md6.M0(2131744862, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                jgfVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || p12Var.s0 >= 0 || p12Var.B0)) {
                if (arrayList.size() > size) {
                    arrayList.add(zef.D(-96, null));
                }
                jgfVar3.V();
                arrayList.add(zef.u(((p12Var.s0 >= 0 || p12Var.B0) && arrayList2.isEmpty()) ? 35 : 30, md6.M0(2131753860, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    np6 np6Var7 = (np6) arrayList2.get(i12);
                    np6Var7.e.a6(p12Var.S, true);
                    zef i13 = vda.i(np6Var7, new h12(p12Var, (byte) 0));
                    i13.N(hashSet.contains(np6Var7));
                    arrayList.add(i13);
                }
                if (p12Var.s0 >= 0 || p12Var.B0) {
                    arrayList.add(zef.q(31, 4));
                    arrayList.add(zef.q(32, 4));
                    arrayList.add(zef.q(33, 4));
                }
                if (p12Var.v0) {
                    zef c4 = zef.c(p12Var.i0, R.drawable.arrow_more, md6.M0(2131744862, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                jgfVar3.U();
            }
        }
        if (arrayList.size() > size || p12Var.V) {
            charSequence = null;
        } else if (TextUtils.isEmpty(p12Var.S)) {
            charSequence = null;
            arrayList.add(n12.i(md6.M0(2131747780, null), md6.M0(2131747781, null)));
        } else {
            charSequence = null;
            arrayList.add(n12.i(pm.X2(md6.a0(null, null, p12Var.S.length() >= 3 ? 2131747777 : 2131747778, p12Var.S)), md6.M0(2131747779, null)));
        }
        arrayList.add(zef.D(-99, charSequence));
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
    @Override // qjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        zef i;
        prc prcVar;
        zef i2;
        prc prcVar2;
        String substring;
        String str2;
        zef i3;
        prc prcVar3;
        String substring2;
        String substring3;
        ArrayList arrayList;
        int i4;
        int size;
        int i5;
        int i6;
        h1d h1dVar;
        String upperCase;
        g8g g8gVar;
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
                jgf jgfVar = (jgf) obj2;
                boolean[] zArr = a1Var.j2;
                boolean[] zArr2 = a1Var.k2;
                z0 z0Var = a1Var.t2;
                arrayList2.add(zef.E(null));
                arrayList2.add(zef.m(a1Var.r2));
                arrayList2.add(zef.E(null));
                jgfVar.J = true;
                jgfVar.V();
                z0 z0Var2 = a1Var.s2;
                int selectedTab = z0Var2 != null ? z0Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = a1Var.l2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList2.add(uaf.i(3, md6.M0(2131754983, null), null, null, null));
                    } else {
                        String H0 = qaf.H0(a1Var.l2, null, zArr2);
                        String M0 = md6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            H0 = qaf.B0(H0);
                        }
                        arrayList2.add(uaf.i(3, substring2, H0, substring3, null));
                    }
                    arrayList2.add(a1Var.e1() ? a1Var.g1(4, a1Var.S1, false) : yaf.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b), null, null));
                    String H02 = qaf.H0(a1Var.m2, zArr, null);
                    String M02 = md6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        H02 = qaf.B0(H02);
                    }
                    StringBuilder t = vd4.t(H02);
                    t.append(a1Var.n2 != null ? b50.k(new StringBuilder(" ("), a1Var.n2, ")") : "");
                    arrayList2.add(uaf.j(5, str2, t.toString(), substring, new b(a1Var, (byte) 5), a1Var.p2, new b(a1Var, (byte) 6), null));
                    boolean e1 = a1Var.e1();
                    boolean z = a1Var.T1;
                    if (e1) {
                        if (z || (prcVar3 = a1Var.V1) == null) {
                            prcVar3 = a1Var.S1;
                        }
                        i3 = a1Var.g1(6, prcVar3, z);
                    } else {
                        i3 = yaf.i(z ? 7 : 6, a1Var.U1, false, null, null, !z ? new b(a1Var, b3) : null);
                    }
                    arrayList2.add(i3);
                } else if (selectedTab == 1) {
                    arrayList2.add(zef.k(z0Var));
                    if (z0Var.getSelectedTone() instanceof t0) {
                        arrayList2.add(zef.j(10, a1Var.v2));
                        jgfVar.U();
                        arrayList2.add(zef.D(11, null));
                        jgfVar.V();
                    }
                    if ((z0Var.getSelectedTab() >= 0 || a1Var.p2) && (!(z0Var.getSelectedTone() instanceof t0) || TextUtils.equals(a1Var.w2.getText().toString(), a1Var.E2))) {
                        arrayList2.add(uaf.j(7, md6.M0(2131754981, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        boolean e12 = a1Var.e1();
                        boolean z2 = a1Var.W1;
                        if (e12) {
                            if (z2 || (prcVar2 = a1Var.Y1) == null) {
                                prcVar2 = a1Var.S1;
                            }
                            i2 = a1Var.g1(8, prcVar2, z2);
                        } else {
                            i2 = yaf.i(z2 ? 7 : 6, a1Var.X1, false, null, null, !z2 ? new b(a1Var, b3) : null);
                        }
                        arrayList2.add(i2);
                    } else {
                        arrayList2.add(uaf.j(5, md6.M0(2131754984, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        arrayList2.add(a1Var.e1() ? a1Var.g1(6, a1Var.S1, false) : yaf.i(a1Var.W1 ? 7 : 6, a1Var.R1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList2.add(uaf.i(3, md6.M0(2131754984, null), null, null, null));
                    arrayList2.add(a1Var.e1() ? a1Var.g1(4, a1Var.S1, false) : yaf.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b), null, null));
                    arrayList2.add(uaf.i(5, md6.M0(2131754981, null), null, null, null));
                    boolean e13 = a1Var.e1();
                    boolean z3 = a1Var.Z1;
                    if (e13) {
                        if (z3 || (prcVar = a1Var.b2) == null) {
                            prcVar = a1Var.S1;
                        }
                        i = a1Var.g1(6, prcVar, z3);
                    } else {
                        i = yaf.i(z3 ? 7 : 6, a1Var.a2, false, null, null, !z3 ? new b(a1Var, b3) : null);
                    }
                    arrayList2.add(i);
                }
                jgfVar.U();
                if (a1Var.d1()) {
                    arrayList2.add(zef.D(21, null));
                    jgfVar.V();
                    arrayList2.add(zef.j(20, a1Var.R2));
                    jgfVar.U();
                    arrayList2.add(zef.D(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList2.add(zef.E(null));
                    break;
                }
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                jgf jgfVar2 = (jgf) obj2;
                jgfVar2.J = true;
                arrayList3.add(zef.E(null));
                FrameLayout frameLayout = e0Var.U1;
                zef zefVar = new zef(-4);
                zefVar.c = frameLayout;
                zefVar.A = -1;
                zefVar.e = true;
                arrayList3.add(zefVar);
                arrayList3.add(zef.E(null));
                arrayList3.add(zef.m(e0Var.V1));
                arrayList3.add(zef.F(pm.M(1.0f)));
                arrayList3.add(zef.m(e0Var.W1));
                arrayList3.add(zef.F(pm.M(24.0f)));
                afb afbVar = e0Var.R1;
                if (afbVar instanceof cfb) {
                    cfb cfbVar = (cfb) afbVar;
                    bfb bfbVar = e0Var.c2[e0Var.b2];
                    jgfVar2.V();
                    arrayList3.add(uaf.j(3, md6.M0(2131754998, null), null, null, null, false, null, new a0(e0Var, (byte) 1)));
                    arrayList3.add(yaf.i(4, bfbVar == null ? e0.V0() : n57.i0(bfbVar.from, false), false, null, null, null));
                    arrayList3.add(uaf.i(5, md6.M0(2131755001, null), null, null, null));
                    arrayList3.add(yaf.i(6, bfbVar == null ? e0.V0() : n57.i0(bfbVar.to, false), false, null, null, null));
                    jgfVar2.U();
                    w8d b22 = cfbVar.author_id != 0 ? rd7.w1(e0Var.a).b2(Long.valueOf(cfbVar.author_id)) : null;
                    String p = hif.p(b22);
                    int i9 = cfbVar.installs_count;
                    if (b22 != null) {
                        arrayList3.add(zef.E(pm.R2((i9 > 0 ? md6.G(i9, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? md6.a0(null, null, 2131754996, hif.r(b22)) : md6.a0(null, null, 2131754996, b50.i("@", p))), eve.Rc, e0Var.K0, new he2(e0Var, cfbVar, (byte) 16), false)));
                    } else if (i9 > 0) {
                        arrayList3.add(zef.E(md6.G(i9, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList3.add(zef.F(pm.M(32.0f)));
                break;
            case 2:
                r0 r0Var = (r0) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                arrayList4.add(zef.E(null));
                arrayList4.add(zef.m(r0Var.R1));
                arrayList4.add(zef.E(null));
                arrayList4.add(zef.k(r0Var.U1));
                arrayList4.add(zef.E(null));
                arrayList4.add(zef.k(r0Var.V1));
                arrayList4.add(zef.E(null));
                if (r0Var.d2 != null) {
                    zef e = zef.e(1, md6.M0(2131754995, null));
                    e.s = true;
                    arrayList4.add(e);
                    arrayList4.add(zef.E(null));
                }
                arrayList4.add(zef.m(r0Var.W1));
                break;
            case 3:
                q5 q5Var = (q5) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                List<ywc> list = q5Var.R1;
                if (list != null) {
                    for (ywc ywcVar : list) {
                        tw4 tw4Var = q5Var.S1;
                        s sVar = new s(q5Var, ywcVar, b2);
                        int i10 = o5.b;
                        zef M = zef.M(o5.class);
                        M.H = ywcVar;
                        M.I = tw4Var;
                        M.E = sVar;
                        arrayList5.add(M);
                    }
                    arrayList5.add(zef.F(pm.M(16.0f)));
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
                    arrayList6.add(zef.k(ibVar.d));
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
                                arrayList6.add(zef.k(ibVar.w));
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
                                zef M2 = zef.M(ab.class);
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
                                arrayList6.add(zef.t(md6.M0(2131742159, null), md6.M0(2131742163, null), new j1(ibVar, (byte) 5)));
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
                                    zef M3 = zef.M(ab.class);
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
                                    arrayList6.add(zef.s(md6.M0(2131742160, null)));
                                    while (b4 < arrayList9.size()) {
                                        n57 n57Var = (n57) arrayList9.get(b4);
                                        if (!TextUtils.isEmpty(ib.a(n57Var))) {
                                            int i15 = eb.b;
                                            zef M4 = zef.M(eb.class);
                                            M4.A = 3;
                                            M4.r = true;
                                            M4.I = n57Var;
                                            arrayList6.add(M4);
                                        }
                                        b4++;
                                    }
                                    if (!gbVar.f) {
                                        arrayList6.add(zef.q(arrayList6.size(), 32));
                                        arrayList6.add(zef.q(arrayList6.size(), 32));
                                        arrayList6.add(zef.q(arrayList6.size(), 32));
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
                    arrayList10.add(zef.E(null));
                    arrayList10.add(zef.v(md6.M0(2131750925, null)));
                    zef B = zef.B(mbVar.U0(0), md6.M0(z8 ? 2131750904 : 2131750902, null), 2);
                    vkb vkbVar = mbVar.S1;
                    B.N(vkbVar.promote || vkbVar.demote || (z8 && (vkbVar.kick || vkbVar.ban || vkbVar.unkick || vkbVar.unban)) || vkbVar.invite || vkbVar.join || vkbVar.leave || vkbVar.edit_rank);
                    B.f = !mbVar.X1;
                    B.E = new lb(mbVar, b4, b4);
                    arrayList10.add(B);
                    if (mbVar.X1) {
                        zef A = zef.A(3, md6.M0(2131750907, null));
                        A.i = 1;
                        vkb vkbVar2 = mbVar.S1;
                        A.N(vkbVar2.promote || vkbVar2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            zef A2 = zef.A(4, md6.M0(2131750910, null));
                            A2.i = 1;
                            vkb vkbVar3 = mbVar.S1;
                            A2.N(vkbVar3.kick || vkbVar3.ban || vkbVar3.unkick || vkbVar3.unban);
                            arrayList10.add(A2);
                        }
                        zef A3 = zef.A(5, md6.M0(z8 ? 2131750911 : 2131750909, null));
                        A3.i = 1;
                        vkb vkbVar4 = mbVar.S1;
                        A3.N(vkbVar4.invite || vkbVar4.join);
                        arrayList10.add(A3);
                        zef A4 = zef.A(6, md6.M0(z8 ? 2131750915 : 2131750914, null));
                        A4.i = 1;
                        A4.N(mbVar.S1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            zef A5 = zef.A(7, md6.M0(2131750913, null));
                            A5.i = 1;
                            A5.N(mbVar.S1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    zef B2 = zef.B(mbVar.U0(1), md6.M0(z8 ? 2131750905 : 2131750906, null), 8);
                    vkb vkbVar5 = mbVar.S1;
                    B2.N(vkbVar5.info || vkbVar5.settings || vkbVar5.invites || vkbVar5.group_call);
                    B2.f = !mbVar.Y1;
                    B2.E = new lb(mbVar, i8, b4);
                    arrayList10.add(B2);
                    if (mbVar.Y1) {
                        zef A6 = zef.A(9, md6.M0(z8 ? 2131750918 : 2131750921, null));
                        A6.i = 1;
                        vkb vkbVar6 = mbVar.S1;
                        A6.N(vkbVar6.info || vkbVar6.settings);
                        arrayList10.add(A6);
                        zef A7 = zef.A(10, md6.M0(2131750917, null));
                        A7.i = 1;
                        A7.N(mbVar.S1.invites);
                        arrayList10.add(A7);
                        zef A8 = zef.A(11, md6.M0(2131750922, null));
                        A8.i = 1;
                        A8.N(mbVar.S1.group_call);
                        arrayList10.add(A8);
                    }
                    zef B3 = zef.B(mbVar.U0(2), md6.M0(2131750903, null), 12);
                    vkb vkbVar7 = mbVar.S1;
                    B3.N(vkbVar7.delete || vkbVar7.edit || vkbVar7.pinned);
                    B3.f = !mbVar.Z1;
                    B3.E = new lb(mbVar, i7, b4);
                    arrayList10.add(B3);
                    if (mbVar.Z1) {
                        zef A9 = zef.A(13, md6.M0(2131750920, null));
                        A9.i = 1;
                        A9.N(mbVar.S1.delete);
                        arrayList10.add(A9);
                        zef A10 = zef.A(14, md6.M0(2131750919, null));
                        A10.i = 1;
                        A10.N(mbVar.S1.edit);
                        arrayList10.add(A10);
                        zef A11 = zef.A(15, md6.M0(2131750908, null));
                        A11.i = 1;
                        A11.N(mbVar.S1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(zef.E(null));
                    arrayList10.add(zef.v(md6.M0(2131750924, null)));
                    zef A12 = zef.A(16, md6.M0(2131750923, null));
                    xj6 xj6Var = mbVar.U1;
                    int m = xj6Var == null ? 0 : xj6Var.m();
                    ArrayList arrayList11 = mbVar.T1;
                    A12.N(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (mbVar.T1 != null) {
                        for (int i16 = 0; i16 < mbVar.T1.size(); i16++) {
                            long n = pth.n(((TLRPC.ChannelParticipant) mbVar.T1.get(i16)).peer);
                            w8d b23 = rd7.w1(mbVar.a).b2(Long.valueOf(n));
                            zef zefVar2 = new zef(37);
                            zefVar2.d = (-1) - i16;
                            zefVar2.H = b23;
                            zefVar2.i = 1;
                            xj6 xj6Var2 = mbVar.U1;
                            zefVar2.N(xj6Var2 != null && xj6Var2.d(n));
                            arrayList10.add(zefVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((fc) this.b).L0((ArrayList) obj, (jgf) obj2);
                break;
            case 8:
                de2 de2Var = (de2) this.b;
                dmd dmdVar = (dmd) obj;
                bvb bvbVar = (bvb) obj2;
                if (bvbVar == null && dmdVar != null && (h1dVar = dmdVar.result_text) != null) {
                    de2Var.a(n57.i0(h1dVar, false), null);
                    break;
                } else {
                    if (bvbVar == null) {
                        bvbVar = new bvb();
                    }
                    de2Var.a(null, bvbVar);
                    break;
                }
            case 9:
                td tdVar = (td) this.b;
                egd egdVar = (egd) obj;
                ArrayList arrayList12 = tdVar.b;
                tdVar.f = -1;
                tdVar.g = System.currentTimeMillis();
                if (egdVar instanceof fgd) {
                    fgd fgdVar = (fgd) egdVar;
                    rd7.w1(tdVar.a).o4(fgdVar.users, false);
                    arrayList12.clear();
                    arrayList12.addAll(fgdVar.tones);
                    tdVar.c = fgdVar.hash;
                    tdVar.d();
                    tdVar.c();
                    break;
                }
                break;
            case 10:
                ArrayList arrayList13 = (ArrayList) obj;
                arrayList13.add(((o00) this.b).S1);
                arrayList13.add(zef.F(pm.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(zef.j(-1, ((z00) this.b).T1));
                break;
            case 12:
                ((ArrayList) obj).add(zef.j(-1, ((f10) this.b).T1));
                break;
            case 13:
                xd0 xd0Var = (xd0) this.b;
                xd0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                xd0Var.x = false;
                j25 j25Var = xd0Var.h;
                j25Var.b((Bitmap) obj2);
                mm0.d(j25Var, xd0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xd0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((we0) this.b).g0((ArrayList) obj, (jgf) obj2);
                break;
            case 15:
                ((gq0) this.b).e0((ArrayList) obj);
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
                            case jq7.S /* 30 */:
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
                    sb.append(md6.M0(2131753928, null));
                }
                xoVar.setText(sb);
                break;
            case 17:
                pt0 pt0Var = (pt0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(zef.j(-1, pt0Var.U1));
                arrayList14.add(zef.E(pm.X2(md6.a0(null, null, 2131752923, pt0Var.S1))));
                break;
            case 18:
                cu0 cu0Var = (cu0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = cu0Var.b;
                int size2 = arrayList16.size();
                int i17 = 0;
                while (i17 < size2) {
                    Object obj4 = arrayList16.get(i17);
                    i17++;
                    int i18 = hxa.b;
                    zef M5 = zef.M(hxa.class);
                    M5.H = (nyc) obj4;
                    M5.r = true;
                    arrayList15.add(M5);
                }
                if (cu0Var.h) {
                    arrayList15.add(zef.e(-1, md6.M0(2131745580, null)));
                    break;
                } else if (!cu0Var.f) {
                    for (int i19 = 0; i19 < 3; i19++) {
                        arrayList15.add(zef.q(i19, 7));
                    }
                    break;
                }
                break;
            case 19:
                xx0 xx0Var = (xx0) this.b;
                rdd rddVar = (rdd) obj;
                if (((bvb) obj2) == null && (g8gVar = xx0Var.A0) != null) {
                    g8gVar.a(rddVar);
                    xx0Var.s();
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
                Utilities.i.b(new jo1((String) obj, (String[]) this.b, (qjf) obj2));
                break;
        }
    }
}
