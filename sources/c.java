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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        jmc jmcVar;
        m51 m51Var = (m51) this.b;
        m51Var.M.dismiss();
        m51Var.E = (String) obj;
        m51Var.F = (TLRPC.InputDocument) obj2;
        m51Var.x = false;
        bm.r(m51Var.e);
        m51Var.n.setSticker(m51Var.E);
        m51Var.g0(true);
        za zaVar = m51Var.a;
        if (zaVar == null || (jmcVar = zaVar.g3) == null) {
            return;
        }
        jmcVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        ta1 ta1Var = (ta1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = ta1Var.G.isEmpty();
        ArrayList arrayList2 = ta1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            ykc c = ykc.c(1, R.drawable.menu_call_create, wi6.M0(2131749162, null));
            c.r = true;
            arrayList.add(c);
            if (!ta1Var.getUserConfig().X && !ta1Var.getMessagesController().H3()) {
                ykc c2 = ykc.c(2, R.drawable.menu_add_tab_24, wi6.M0(2131749133, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(ykc.E(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = ta1Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = ta1Var.getMessagesController().M0(l)) != null) {
                    w91 w91Var = new w91(ta1Var, objArr == true ? 1 : 0);
                    int i3 = ra1.b;
                    ykc M = ykc.M(ra1.class);
                    M.H = M0;
                    M.E = w91Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(ykc.E(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            qa1 qa1Var = (qa1) obj4;
            t tVar = new t(ta1Var, qa1Var, (byte) 29);
            int i4 = oa1.b;
            ykc M2 = ykc.M(oa1.class);
            M2.H = qa1Var;
            M2.E = tVar;
            M2.N(ta1Var.f0(qa1Var.c));
            arrayList.add(M2);
        }
        if (ta1Var.F) {
            return;
        }
        arrayList.add(ykc.q(-1, 8));
        arrayList.add(ykc.q(-2, 8));
        arrayList.add(ykc.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        ad1 ad1Var = (ad1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = ad1Var.J;
        RectF rectF = ad1Var.z0;
        uc1 uc1Var = ad1Var.f;
        if (!ad1Var.g()) {
            Paint c = ad1Var.Q.c(1.0f);
            uc1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            zw3 editText = uc1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), xw7.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (ad1Var.H == null) {
            runnable.run();
            return;
        }
        canvas.translate(-uc1Var.getEditText().q0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, ad1Var.H.getWidth(), ad1Var.H.getHeight(), xw7.d4, 31);
        rectF.set(0.0f, 1.0f, ad1Var.H.getWidth(), ad1Var.H.getHeight() - 1);
        ad1Var.h(ad1Var.Q, canvas, rectF, 0.0f, true, (-uc1Var.getX()) - r13.getPaddingLeft(), ((-uc1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(xw7.u2);
        canvas.drawBitmap(ad1Var.H, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((wh1) this.b).E0((ArrayList) obj, (jmc) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        bdb bdbVar;
        sk1 sk1Var = (sk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        sk1Var.R0 = -1;
        TLRPC.Chat M0 = pk7.u1(sk1Var.o0).M0(Long.valueOf(-sk1Var.p0));
        TLRPC.ChatFull N0 = pk7.u1(sk1Var.o0).N0(-sk1Var.p0);
        int i = N0 != null ? N0.stats_dc : -1;
        if (sk1Var.b1) {
            arrayList.add(ykc.g(sk1Var.s0));
            bdb bdbVar2 = sk1Var.l1;
            if (bdbVar2 != null && !bdbVar2.l) {
                arrayList.add(ykc.h(5, i, bdbVar2));
                arrayList.add(ykc.D(-1, null));
            }
            bdb bdbVar3 = sk1Var.m1;
            if (bdbVar3 != null && !bdbVar3.l) {
                arrayList.add(ykc.h(2, i, bdbVar3));
                arrayList.add(ykc.D(-2, null));
            }
        }
        if (sk1Var.c1 && (bdbVar = sk1Var.n1) != null && !bdbVar.l) {
            arrayList.add(ykc.h(2, i, bdbVar));
            arrayList.add(ykc.D(-3, null));
        }
        if (sk1Var.o1) {
            arrayList.add(ykc.b(wi6.M0(2131748047, null)));
            arrayList.add(ykc.w(sk1Var.p1));
            arrayList.add(ykc.w(sk1Var.q1));
            arrayList.add(ykc.w(sk1Var.r1));
            arrayList.add(ykc.D(-4, sk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (sk1Var.b1) {
                arrayList.add(ykc.b(wi6.M0(2131748068, null)));
                arrayList.add(ykc.k(sk1Var.w0));
                arrayList.add(ykc.D(-5, sk1Var.t0));
                int f = pk7.u1(sk1Var.o0).n4.i2.f();
                String M02 = wi6.M0(2131748027, null);
                boolean z = false;
                int i2 = sk1Var.r0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    gp2 gp2Var = new gp2(0, new sc(i2, null, context, false));
                    gp2Var.s = bm.M(1.0f);
                    spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                ykc i3 = ykc.i(1, M02);
                if (sk1Var.r0 >= f && sk1Var.j1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(ykc.D(-8, wi6.M0(2131748026, null)));
            }
            if (sk1Var.c1) {
                arrayList.add(ykc.b(wi6.M0(2131748035, null)));
                arrayList.add(ykc.j(3, sk1Var.C0));
                arrayList.add(ykc.D(-6, sk1Var.v0));
            }
        }
        if (bf2.V(pk7.u1(sk1Var.o0).M0(Long.valueOf(-sk1Var.p0))) && pk7.u1(sk1Var.o0).n4.R2.f) {
            arrayList.add(bc.i(4, p0c.u0(p0c.dk, sk1Var.n0), eb2.b0(wi6.M0(2131752443, null)), wi6.M0(2131752444, null)));
            arrayList.add(ykc.D(-7, null));
        }
        if (!sk1Var.a1.a()) {
            arrayList.add(ykc.D(-10, null));
        } else {
            sk1Var.R0 = arrayList.size();
            arrayList.add(ykc.n(sk1Var.T0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        mk1 mk1Var = (mk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ok1 ok1Var = mk1Var.f;
        int i = mk1Var.d;
        int i2 = ok1.E;
        ArrayList arrayList2 = i == 0 ? ok1Var.s : ok1Var.r;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = yab.b;
            ykc M = ykc.M(yab.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList.add(M);
        }
        if (TextUtils.isEmpty(i == 0 ? ok1Var.w : ok1Var.n)) {
            return;
        }
        arrayList.add(ykc.q(arrayList.size(), 7));
        arrayList.add(ykc.q(arrayList.size(), 7));
        arrayList.add(ykc.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).y0((Canvas) obj, (upc) obj2);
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
        jmc jmcVar;
        String str2;
        CharSequence charSequence;
        nv6 nv6Var;
        e32 e32Var = (e32) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar2 = (jmc) obj2;
        boolean z2 = e32Var.e0;
        ArrayList arrayList2 = e32Var.b0;
        kk7 kk7Var = e32Var.V;
        ArrayList arrayList3 = e32Var.W;
        HashSet hashSet = e32Var.U;
        ArrayList arrayList4 = e32Var.a0;
        arrayList.add(ykc.G(-100, bm.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(e32Var.P)) {
            jmcVar2.V();
            for (int i = 0; i < e32Var.T.size(); i++) {
                nv6 nv6Var2 = (nv6) e32Var.T.get(i);
                nv6Var2.e.W5(null, true);
                ykc i2 = eqa.i(nv6Var2, new w22(e32Var, b));
                i2.N(hashSet.contains(nv6Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (e32Var.S) {
                arrayList.add(ykc.q(11, 4));
                arrayList.add(ykc.q(12, 4));
                arrayList.add(ykc.q(13, 4));
            }
            jmcVar2.U();
            if (kk7Var != null) {
                ArrayList arrayList5 = kk7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        nv6Var = new nv6();
                        arrayList3.add(nv6Var);
                    } else {
                        nv6Var = (nv6) arrayList3.get(i3);
                    }
                    if (nv6Var.e != arrayList5.get(i3)) {
                        e32Var.x0--;
                        nv6Var.e = (fc7) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (kk7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(ykc.D(-98, null));
                }
                jmcVar2.V();
                arrayList.add(ykc.u(45, wi6.M0(2131753890, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    nv6 nv6Var3 = (nv6) arrayList3.get(i4);
                    ykc i5 = eqa.i(nv6Var3, new w22(e32Var, (byte) 0));
                    i5.N(hashSet.contains(nv6Var3));
                    arrayList.add(i5);
                }
                if (kk7Var.f) {
                    arrayList.add(ykc.q(41, 4));
                    arrayList.add(ykc.q(42, 4));
                    arrayList.add(ykc.q(43, 4));
                }
                if (!kk7Var.f && !kk7Var.e) {
                    ykc c = ykc.c(e32Var.g0, R.drawable.arrow_more, wi6.M0(2131744923, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                jmcVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || e32Var.j0 >= 0 || e32Var.l0)) {
                if (arrayList.size() > size) {
                    arrayList.add(ykc.D(-98, null));
                }
                jmcVar2.V();
                arrayList.add(ykc.u(((e32Var.j0 >= 0 || e32Var.l0) && arrayList4.isEmpty()) ? 25 : 20, wi6.M0(2131753893, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    nv6 nv6Var4 = (nv6) arrayList4.get(i6);
                    nv6Var4.e.W5(e32Var.P, true);
                    ykc i7 = eqa.i(nv6Var4, new w22(e32Var, (byte) 0));
                    i7.N(hashSet.contains(nv6Var4));
                    arrayList.add(i7);
                }
                if (e32Var.j0 >= 0 || e32Var.l0) {
                    arrayList.add(ykc.q(21, 4));
                    arrayList.add(ykc.q(22, 4));
                    arrayList.add(ykc.q(23, 4));
                }
                if (e32Var.o0) {
                    ykc c2 = ykc.c(z2 ? 1 : 0, R.drawable.arrow_more, wi6.M0(2131744923, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                jmcVar2.U();
            }
        } else {
            String lowerCase = e32Var.P.toLowerCase();
            String M3 = bm.M3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < e32Var.T.size()) {
                nv6 nv6Var5 = (nv6) e32Var.T.get(i8);
                String str3 = nv6Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String M32 = bm.M3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || nu9.t(" ", lowerCase, lowerCase2) || M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
                        z = true;
                        str = nv6Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            jmcVar = jmcVar2;
                            String M33 = bm.M3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || nu9.t(" ", lowerCase, lowerCase3) || M33.startsWith(M3) || M33.contains(" ".concat(M3));
                        } else {
                            jmcVar = jmcVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(ykc.D(-97, null));
                                } else {
                                    str2 = null;
                                }
                                jmcVar.V();
                                arrayList.add(ykc.u(10, wi6.M0(2131753891, str2)));
                                z6 = true;
                            }
                            nv6Var5.e.W5(e32Var.P, true);
                            ykc i9 = eqa.i(nv6Var5, new w22(e32Var, (byte) 0));
                            i9.N(hashSet.contains(nv6Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        jmcVar2 = jmcVar;
                    }
                }
                z = false;
                str = nv6Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                jmcVar2 = jmcVar;
            }
            jmc jmcVar3 = jmcVar2;
            jmcVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || e32Var.j0 >= 0 || e32Var.l0)) {
                if (arrayList.size() > size) {
                    arrayList.add(ykc.D(-98, null));
                }
                jmcVar3.V();
                arrayList.add(ykc.u(((e32Var.j0 >= 0 || e32Var.l0) && arrayList4.isEmpty()) ? 25 : 20, wi6.M0(2131753893, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    nv6 nv6Var6 = (nv6) arrayList4.get(i10);
                    nv6Var6.e.W5(e32Var.P, true);
                    ykc i11 = eqa.i(nv6Var6, new w22(e32Var, (byte) 0));
                    i11.N(hashSet.contains(nv6Var6));
                    arrayList.add(i11);
                }
                if (e32Var.j0 >= 0 || e32Var.l0) {
                    arrayList.add(ykc.q(21, 4));
                    arrayList.add(ykc.q(22, 4));
                    arrayList.add(ykc.q(23, 4));
                }
                if (e32Var.o0) {
                    ykc c3 = ykc.c(z2 ? 1 : 0, R.drawable.arrow_more, wi6.M0(2131744923, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                jmcVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || e32Var.p0 >= 0 || e32Var.y0)) {
                if (arrayList.size() > size) {
                    arrayList.add(ykc.D(-96, null));
                }
                jmcVar3.V();
                arrayList.add(ykc.u(((e32Var.p0 >= 0 || e32Var.y0) && arrayList2.isEmpty()) ? 35 : 30, wi6.M0(2131753892, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    nv6 nv6Var7 = (nv6) arrayList2.get(i12);
                    nv6Var7.e.W5(e32Var.P, true);
                    ykc i13 = eqa.i(nv6Var7, new w22(e32Var, (byte) 0));
                    i13.N(hashSet.contains(nv6Var7));
                    arrayList.add(i13);
                }
                if (e32Var.p0 >= 0 || e32Var.y0) {
                    arrayList.add(ykc.q(31, 4));
                    arrayList.add(ykc.q(32, 4));
                    arrayList.add(ykc.q(33, 4));
                }
                if (e32Var.s0) {
                    ykc c4 = ykc.c(e32Var.f0, R.drawable.arrow_more, wi6.M0(2131744923, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                jmcVar3.U();
            }
        }
        if (arrayList.size() > size || e32Var.S) {
            charSequence = null;
        } else if (TextUtils.isEmpty(e32Var.P)) {
            charSequence = null;
            arrayList.add(c32.i(wi6.M0(2131747841, null), wi6.M0(2131747842, null)));
        } else {
            charSequence = null;
            arrayList.add(c32.i(bm.W2(wi6.a0(null, null, e32Var.P.length() >= 3 ? 2131747838 : 2131747839, e32Var.P)), wi6.M0(2131747840, null)));
        }
        arrayList.add(ykc.D(-99, charSequence));
    }

    private final void j(Object obj, Object obj2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        ((Runnable) obj2).run();
        chatAttachAlertPhotoLayout.setStarsPrice(((Long) obj).longValue());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x02ab, code lost:
    
        if (r1.equals("application/vnd.openxmlformats-officedocument.presentationml.presentation") == false) goto L172;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // vpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        ykc i;
        TL_iv.RichMessage richMessage;
        ykc i2;
        TL_iv.RichMessage richMessage2;
        String substring;
        String str2;
        ykc i3;
        TL_iv.RichMessage richMessage3;
        String substring2;
        String substring3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        sdd sddVar;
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
                b1 b1Var = (b1) this.b;
                ArrayList arrayList = (ArrayList) obj;
                jmc jmcVar = (jmc) obj2;
                boolean[] zArr = b1Var.g2;
                boolean[] zArr2 = b1Var.h2;
                a1 a1Var = b1Var.q2;
                arrayList.add(ykc.E(null));
                arrayList.add(ykc.m(b1Var.o2));
                arrayList.add(ykc.E(null));
                jmcVar.G = true;
                jmcVar.V();
                a1 a1Var2 = b1Var.p2;
                int selectedTab = a1Var2 != null ? a1Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = b1Var.i2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList.add(ugc.i(3, wi6.M0(2131754983, null), null, null, null));
                    } else {
                        String G0 = qgc.G0(b1Var.i2, null, zArr2);
                        String M0 = wi6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            G0 = qgc.B0(G0);
                        }
                        arrayList.add(ugc.i(3, substring2, G0, substring3, null));
                    }
                    arrayList.add(b1Var.e1() ? b1Var.g1(4, b1Var.P1, false) : ygc.i(4, b1Var.O1, b1Var.N2, new b(b1Var, b2), null, null));
                    String G02 = qgc.G0(b1Var.j2, zArr, null);
                    String M02 = wi6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        G02 = qgc.B0(G02);
                    }
                    StringBuilder r = ho4.r(G02);
                    r.append(b1Var.k2 != null ? o40.l(new StringBuilder(" ("), b1Var.k2, ")") : "");
                    arrayList.add(ugc.j(5, str2, r.toString(), substring, new b(b1Var, (byte) 5), b1Var.m2, new b(b1Var, (byte) 6), null));
                    boolean e1 = b1Var.e1();
                    boolean z = b1Var.Q1;
                    if (e1) {
                        if (z || (richMessage3 = b1Var.S1) == null) {
                            richMessage3 = b1Var.P1;
                        }
                        i3 = b1Var.g1(6, richMessage3, z);
                    } else {
                        i3 = ygc.i(z ? 7 : 6, b1Var.R1, false, null, null, !z ? new b(b1Var, b4) : null);
                    }
                    arrayList.add(i3);
                } else if (selectedTab == 1) {
                    arrayList.add(ykc.k(a1Var));
                    if (a1Var.getSelectedTone() instanceof u0) {
                        arrayList.add(ykc.j(10, b1Var.s2));
                        jmcVar.U();
                        arrayList.add(ykc.D(11, null));
                        jmcVar.V();
                    }
                    if ((a1Var.getSelectedTab() >= 0 || b1Var.m2) && (!(a1Var.getSelectedTone() instanceof u0) || TextUtils.equals(b1Var.t2.getText().toString(), b1Var.B2))) {
                        arrayList.add(ugc.j(7, wi6.M0(2131754981, null), null, null, null, b1Var.m2, new b(b1Var, (byte) 6), null));
                        boolean e12 = b1Var.e1();
                        boolean z2 = b1Var.T1;
                        if (e12) {
                            if (z2 || (richMessage2 = b1Var.V1) == null) {
                                richMessage2 = b1Var.P1;
                            }
                            i2 = b1Var.g1(8, richMessage2, z2);
                        } else {
                            i2 = ygc.i(z2 ? 7 : 6, b1Var.U1, false, null, null, !z2 ? new b(b1Var, b4) : null);
                        }
                        arrayList.add(i2);
                    } else {
                        arrayList.add(ugc.j(5, wi6.M0(2131754984, null), null, null, null, b1Var.m2, new b(b1Var, (byte) 6), null));
                        arrayList.add(b1Var.e1() ? b1Var.g1(6, b1Var.P1, false) : ygc.i(b1Var.T1 ? 7 : 6, b1Var.O1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList.add(ugc.i(3, wi6.M0(2131754984, null), null, null, null));
                    arrayList.add(b1Var.e1() ? b1Var.g1(4, b1Var.P1, false) : ygc.i(4, b1Var.O1, b1Var.N2, new b(b1Var, b2), null, null));
                    arrayList.add(ugc.i(5, wi6.M0(2131754981, null), null, null, null));
                    boolean e13 = b1Var.e1();
                    boolean z3 = b1Var.W1;
                    if (e13) {
                        if (z3 || (richMessage = b1Var.Y1) == null) {
                            richMessage = b1Var.P1;
                        }
                        i = b1Var.g1(6, richMessage, z3);
                    } else {
                        i = ygc.i(z3 ? 7 : 6, b1Var.X1, false, null, null, !z3 ? new b(b1Var, b4) : null);
                    }
                    arrayList.add(i);
                }
                jmcVar.U();
                if (b1Var.d1()) {
                    arrayList.add(ykc.D(21, null));
                    jmcVar.V();
                    arrayList.add(ykc.j(20, b1Var.O2));
                    jmcVar.U();
                    arrayList.add(ykc.D(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList.add(ykc.E(null));
                    break;
                }
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                jmc jmcVar2 = (jmc) obj2;
                jmcVar2.G = true;
                arrayList2.add(ykc.E(null));
                FrameLayout frameLayout = f0Var.R1;
                ykc ykcVar = new ykc(-4);
                ykcVar.c = frameLayout;
                ykcVar.A = -1;
                ykcVar.e = true;
                arrayList2.add(ykcVar);
                arrayList2.add(ykc.E(null));
                arrayList2.add(ykc.m(f0Var.S1));
                arrayList2.add(ykc.F(bm.M(1.0f)));
                arrayList2.add(ykc.m(f0Var.T1));
                arrayList2.add(ykc.F(bm.M(24.0f)));
                TL_aicompose.AiComposeTone aiComposeTone = f0Var.O1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    TL_aicompose.aiComposeToneExample aicomposetoneexample = f0Var.Z1[f0Var.Y1];
                    jmcVar2.V();
                    arrayList2.add(ugc.j(3, wi6.M0(2131754998, null), null, null, null, false, null, new b0(f0Var, b5)));
                    arrayList2.add(ygc.i(4, aicomposetoneexample == null ? f0.V0() : fc7.i0(aicomposetoneexample.from, false), false, null, null, null));
                    arrayList2.add(ugc.i(5, wi6.M0(2131755001, null), null, null, null));
                    arrayList2.add(ygc.i(6, aicomposetoneexample == null ? f0.V0() : fc7.i0(aicomposetoneexample.to, false), false, null, null, null));
                    jmcVar2.U();
                    TLRPC.User Z1 = tL_aiComposeTone.author_id != 0 ? pk7.u1(f0Var.a).Z1(Long.valueOf(tL_aiComposeTone.author_id)) : null;
                    String p = moc.p(Z1);
                    int i5 = tL_aiComposeTone.installs_count;
                    if (Z1 != null) {
                        arrayList2.add(ykc.E(bm.Q2((i5 > 0 ? wi6.G(i5, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? wi6.a0(null, null, 2131754996, moc.r(Z1)) : wi6.a0(null, null, 2131754996, o40.j("@", p))), p0c.Rc, f0Var.H0, new ch2(f0Var, tL_aiComposeTone, (byte) 16), false)));
                    } else if (i5 > 0) {
                        arrayList2.add(ykc.E(wi6.G(i5, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList2.add(ykc.F(bm.M(32.0f)));
                break;
            case 2:
                s0 s0Var = (s0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                arrayList3.add(ykc.E(null));
                arrayList3.add(ykc.m(s0Var.O1));
                arrayList3.add(ykc.E(null));
                arrayList3.add(ykc.k(s0Var.R1));
                arrayList3.add(ykc.E(null));
                arrayList3.add(ykc.k(s0Var.S1));
                arrayList3.add(ykc.E(null));
                if (s0Var.a2 != null) {
                    ykc e = ykc.e(1, wi6.M0(2131754995, null));
                    e.s = true;
                    arrayList3.add(e);
                    arrayList3.add(ykc.E(null));
                }
                arrayList3.add(ykc.m(s0Var.T1));
                break;
            case 3:
                p5 p5Var = (p5) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                List<TL_stars.TL_StarGiftAuctionAcquiredGift> list = p5Var.O1;
                if (list != null) {
                    for (TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift : list) {
                        h05 h05Var = p5Var.P1;
                        t tVar = new t(p5Var, tL_StarGiftAuctionAcquiredGift, b3);
                        int i6 = n5.b;
                        ykc M = ykc.M(n5.class);
                        M.H = tL_StarGiftAuctionAcquiredGift;
                        M.I = h05Var;
                        M.E = tVar;
                        arrayList4.add(M);
                    }
                    arrayList4.add(ykc.F(bm.M(16.0f)));
                    break;
                }
                break;
            case 4:
                ((ArrayList) obj).add(((m9) this.b).O1);
                break;
            case 5:
                final ib ibVar = (ib) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                gb gbVar = ibVar.E;
                ArrayList arrayList6 = ibVar.y;
                if (!ibVar.b && arrayList6.isEmpty()) {
                    arrayList5.add(ykc.k(ibVar.d));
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
                    arrayList5.add(ykc.k(ibVar.w));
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
                                    ut utVar = ibVar2.N;
                                    if (utVar != null) {
                                        utVar.a(str5);
                                        break;
                                    }
                                    break;
                                default:
                                    ut utVar2 = ibVar2.N;
                                    if (utVar2 != null) {
                                        utVar2.a(str5);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    int i10 = ab.b;
                    ykc M2 = ykc.M(ab.class);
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
                    arrayList5.add(ykc.t(wi6.M0(2131742286, null), wi6.M0(2131742290, null), new k1(ibVar, (byte) 5)));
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
                                        ut utVar = ibVar2.N;
                                        if (utVar != null) {
                                            utVar.a(str52);
                                            break;
                                        }
                                        break;
                                    default:
                                        ut utVar2 = ibVar2.N;
                                        if (utVar2 != null) {
                                            utVar2.a(str52);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        int i12 = ab.b;
                        ykc M3 = ykc.M(ab.class);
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
                        arrayList5.add(ykc.s(wi6.M0(2131742287, null)));
                        while (b6 < arrayList9.size()) {
                            fc7 fc7Var = (fc7) arrayList9.get(b6);
                            if (!TextUtils.isEmpty(ib.a(fc7Var))) {
                                int i13 = eb.b;
                                ykc M4 = ykc.M(eb.class);
                                M4.A = 3;
                                M4.r = true;
                                M4.I = fc7Var;
                                arrayList5.add(M4);
                            }
                            b6++;
                        }
                        if (!gbVar.f) {
                            arrayList5.add(ykc.q(arrayList5.size(), 32));
                            arrayList5.add(ykc.q(arrayList5.size(), 32));
                            arrayList5.add(ykc.q(arrayList5.size(), 32));
                            break;
                        }
                    }
                }
                break;
            case 6:
                mb mbVar = (mb) this.b;
                ArrayList arrayList10 = (ArrayList) obj;
                boolean z8 = mbVar.S1;
                if (mbVar.P1 != null) {
                    arrayList10.add(ykc.E(null));
                    arrayList10.add(ykc.v(wi6.M0(2131750958, null)));
                    ykc B = ykc.B(mbVar.U0(0), wi6.M0(z8 ? 2131750937 : 2131750935, null), 2);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.P1;
                    B.N(tL_channelAdminLogEventsFilter.promote || tL_channelAdminLogEventsFilter.demote || (z8 && (tL_channelAdminLogEventsFilter.kick || tL_channelAdminLogEventsFilter.ban || tL_channelAdminLogEventsFilter.unkick || tL_channelAdminLogEventsFilter.unban)) || tL_channelAdminLogEventsFilter.invite || tL_channelAdminLogEventsFilter.join || tL_channelAdminLogEventsFilter.leave || tL_channelAdminLogEventsFilter.edit_rank);
                    B.f = !mbVar.U1;
                    B.E = new lb(mbVar, b6, b6);
                    arrayList10.add(B);
                    if (mbVar.U1) {
                        ykc A = ykc.A(3, wi6.M0(2131750940, null));
                        A.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.P1;
                        A.N(tL_channelAdminLogEventsFilter2.promote || tL_channelAdminLogEventsFilter2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            ykc A2 = ykc.A(4, wi6.M0(2131750943, null));
                            A2.i = 1;
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = mbVar.P1;
                            A2.N(tL_channelAdminLogEventsFilter3.kick || tL_channelAdminLogEventsFilter3.ban || tL_channelAdminLogEventsFilter3.unkick || tL_channelAdminLogEventsFilter3.unban);
                            arrayList10.add(A2);
                        }
                        ykc A3 = ykc.A(5, wi6.M0(z8 ? 2131750944 : 2131750942, null));
                        A3.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = mbVar.P1;
                        A3.N(tL_channelAdminLogEventsFilter4.invite || tL_channelAdminLogEventsFilter4.join);
                        arrayList10.add(A3);
                        ykc A4 = ykc.A(6, wi6.M0(z8 ? 2131750948 : 2131750947, null));
                        A4.i = 1;
                        A4.N(mbVar.P1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            ykc A5 = ykc.A(7, wi6.M0(2131750946, null));
                            A5.i = 1;
                            A5.N(mbVar.P1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    ykc B2 = ykc.B(mbVar.U0(1), wi6.M0(z8 ? 2131750938 : 2131750939, null), 8);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = mbVar.P1;
                    B2.N(tL_channelAdminLogEventsFilter5.info || tL_channelAdminLogEventsFilter5.settings || tL_channelAdminLogEventsFilter5.invites || tL_channelAdminLogEventsFilter5.group_call);
                    B2.f = !mbVar.V1;
                    B2.E = new lb(mbVar, b5, b6);
                    arrayList10.add(B2);
                    if (mbVar.V1) {
                        ykc A6 = ykc.A(9, wi6.M0(z8 ? 2131750951 : 2131750954, null));
                        A6.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = mbVar.P1;
                        A6.N(tL_channelAdminLogEventsFilter6.info || tL_channelAdminLogEventsFilter6.settings);
                        arrayList10.add(A6);
                        ykc A7 = ykc.A(10, wi6.M0(2131750950, null));
                        A7.i = 1;
                        A7.N(mbVar.P1.invites);
                        arrayList10.add(A7);
                        ykc A8 = ykc.A(11, wi6.M0(2131750955, null));
                        A8.i = 1;
                        A8.N(mbVar.P1.group_call);
                        arrayList10.add(A8);
                    }
                    ykc B3 = ykc.B(mbVar.U0(2), wi6.M0(2131750936, null), 12);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = mbVar.P1;
                    B3.N(tL_channelAdminLogEventsFilter7.delete || tL_channelAdminLogEventsFilter7.edit || tL_channelAdminLogEventsFilter7.pinned);
                    B3.f = !mbVar.W1;
                    B3.E = new lb(mbVar, i4, b6);
                    arrayList10.add(B3);
                    if (mbVar.W1) {
                        ykc A9 = ykc.A(13, wi6.M0(2131750953, null));
                        A9.i = 1;
                        A9.N(mbVar.P1.delete);
                        arrayList10.add(A9);
                        ykc A10 = ykc.A(14, wi6.M0(2131750952, null));
                        A10.i = 1;
                        A10.N(mbVar.P1.edit);
                        arrayList10.add(A10);
                        ykc A11 = ykc.A(15, wi6.M0(2131750941, null));
                        A11.i = 1;
                        A11.N(mbVar.P1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(ykc.E(null));
                    arrayList10.add(ykc.v(wi6.M0(2131750957, null)));
                    ykc A12 = ykc.A(16, wi6.M0(2131750956, null));
                    kp6 kp6Var = mbVar.R1;
                    int m = kp6Var == null ? 0 : kp6Var.m();
                    ArrayList arrayList11 = mbVar.Q1;
                    A12.N(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (mbVar.Q1 != null) {
                        for (int i14 = 0; i14 < mbVar.Q1.size(); i14++) {
                            long n = qi3.n(((TLRPC.ChannelParticipant) mbVar.Q1.get(i14)).peer);
                            TLRPC.User Z12 = pk7.u1(mbVar.a).Z1(Long.valueOf(n));
                            ykc ykcVar2 = new ykc(37);
                            ykcVar2.d = (-1) - i14;
                            ykcVar2.H = Z12;
                            ykcVar2.i = 1;
                            kp6 kp6Var2 = mbVar.R1;
                            ykcVar2.N(kp6Var2 != null && kp6Var2.d(n));
                            arrayList10.add(ykcVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((fc) this.b).E0((ArrayList) obj, (jmc) obj2);
                break;
            case 8:
                xg2 xg2Var = (xg2) this.b;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null) {
                    xg2Var.a(fc7.i0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (tL_error == null) {
                        tL_error = new TLRPC.TL_error();
                    }
                    xg2Var.a(null, tL_error);
                    break;
                }
            case 9:
                uc ucVar = (uc) this.b;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                ArrayList arrayList12 = ucVar.b;
                ucVar.f = -1;
                ucVar.g = System.currentTimeMillis();
                if (tones instanceof TL_aicompose.TL_tones) {
                    pk7.u1(ucVar.a).m4(tones.users, false);
                    arrayList12.clear();
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    arrayList12.addAll(tL_tones.tones);
                    ucVar.c = tL_tones.hash;
                    ucVar.d();
                    ucVar.c();
                    break;
                }
                break;
            case 10:
                ArrayList arrayList13 = (ArrayList) obj;
                arrayList13.add(((f00) this.b).P1);
                arrayList13.add(ykc.F(bm.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(ykc.j(-1, ((q00) this.b).Q1));
                break;
            case 12:
                ((ArrayList) obj).add(ykc.j(-1, ((x00) this.b).Q1));
                break;
            case 13:
                md0 md0Var = (md0) this.b;
                md0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                md0Var.x = false;
                t55 t55Var = md0Var.h;
                t55Var.b((Bitmap) obj2);
                dm0.d(t55Var, md0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = md0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((me0) this.b).a0((ArrayList) obj, (jmc) obj2);
                break;
            case 15:
                ((cq0) this.b).Z((ArrayList) obj);
                break;
            case 16:
                jo joVar = (jo) this.b;
                String str6 = (String) obj;
                Long l = (Long) obj2;
                StringBuilder sb = new StringBuilder();
                if (l.longValue() > 0) {
                    sb.append("~");
                    sb.append(bm.j0(l.longValue(), false, false));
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
                            case xw7.S /* 30 */:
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
                    sb.append(wi6.M0(2131753960, null));
                }
                joVar.setText(sb);
                break;
            case 17:
                qt0 qt0Var = (qt0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(ykc.j(-1, qt0Var.R1));
                arrayList14.add(ykc.E(bm.W2(wi6.a0(null, null, 2131752955, qt0Var.P1))));
                break;
            case 18:
                eu0 eu0Var = (eu0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = eu0Var.b;
                int size2 = arrayList16.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj4 = arrayList16.get(i15);
                    i15++;
                    int i16 = yab.b;
                    ykc M5 = ykc.M(yab.class);
                    M5.H = (TL_stars.StarsTransaction) obj4;
                    M5.r = true;
                    arrayList15.add(M5);
                }
                if (eu0Var.h) {
                    arrayList15.add(ykc.e(-1, wi6.M0(2131745641, null)));
                    break;
                } else if (!eu0Var.f) {
                    for (int i17 = 0; i17 < 3; i17++) {
                        arrayList15.add(ykc.q(i17, 7));
                    }
                    break;
                }
                break;
            case 19:
                by0 by0Var = (by0) this.b;
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) obj;
                if (((TLRPC.TL_error) obj2) == null && (sddVar = by0Var.x0) != null) {
                    sddVar.a(tL_webViewResultUrl);
                    by0Var.s();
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
                Utilities.i.b(new op1((String) obj, (String[]) this.b, (vpc) obj2, b));
                break;
        }
    }
}
