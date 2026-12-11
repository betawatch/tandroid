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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        rhc rhcVar;
        p51 p51Var = (p51) this.b;
        p51Var.M.dismiss();
        p51Var.E = (String) obj;
        p51Var.F = (TLRPC.InputDocument) obj2;
        p51Var.x = false;
        am.r(p51Var.e);
        p51Var.n.setSticker(p51Var.E);
        p51Var.h0(true);
        ya yaVar = p51Var.a;
        if (yaVar == null || (rhcVar = yaVar.h3) == null) {
            return;
        }
        rhcVar.O(true);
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
            ggc c = ggc.c(1, R.drawable.menu_call_create, jh6.M0(2131749220, null));
            c.r = true;
            arrayList.add(c);
            if (!ta1Var.getUserConfig().X && !ta1Var.getMessagesController().F3()) {
                ggc c2 = ggc.c(2, R.drawable.menu_add_tab_24, jh6.M0(2131749191, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(ggc.D(null));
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
                    ggc L = ggc.L(ra1.class);
                    L.H = M0;
                    L.E = w91Var;
                    arrayList.add(L);
                }
            }
            arrayList.add(ggc.D(null));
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
            ggc L2 = ggc.L(oa1.class);
            L2.H = qa1Var;
            L2.E = tVar;
            L2.M(ta1Var.g0(qa1Var.c));
            arrayList.add(L2);
        }
        if (ta1Var.F) {
            return;
        }
        arrayList.add(ggc.q(-1, 8));
        arrayList.add(ggc.q(-2, 8));
        arrayList.add(ggc.q(-3, 8));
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
            hw3 editText = uc1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), ru7.d4, 31);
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
        canvas.saveLayerAlpha(0.0f, 0.0f, ad1Var.H.getWidth(), ad1Var.H.getHeight(), ru7.d4, 31);
        rectF.set(0.0f, 1.0f, ad1Var.H.getWidth(), ad1Var.H.getHeight() - 1);
        ad1Var.h(ad1Var.Q, canvas, rectF, 0.0f, true, (-uc1Var.getX()) - r13.getPaddingLeft(), ((-uc1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(ru7.u2);
        canvas.drawBitmap(ad1Var.H, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((wh1) this.b).E0((ArrayList) obj, (rhc) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        o9b o9bVar;
        sk1 sk1Var = (sk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        sk1Var.R0 = -1;
        TLRPC.Chat M0 = li7.s1(sk1Var.o0).M0(Long.valueOf(-sk1Var.p0));
        TLRPC.ChatFull N0 = li7.s1(sk1Var.o0).N0(-sk1Var.p0);
        int i = N0 != null ? N0.stats_dc : -1;
        if (sk1Var.b1) {
            arrayList.add(ggc.g(sk1Var.s0));
            o9b o9bVar2 = sk1Var.l1;
            if (o9bVar2 != null && !o9bVar2.l) {
                arrayList.add(ggc.h(5, i, o9bVar2));
                arrayList.add(ggc.C(-1, null));
            }
            o9b o9bVar3 = sk1Var.m1;
            if (o9bVar3 != null && !o9bVar3.l) {
                arrayList.add(ggc.h(2, i, o9bVar3));
                arrayList.add(ggc.C(-2, null));
            }
        }
        if (sk1Var.c1 && (o9bVar = sk1Var.n1) != null && !o9bVar.l) {
            arrayList.add(ggc.h(2, i, o9bVar));
            arrayList.add(ggc.C(-3, null));
        }
        if (sk1Var.o1) {
            arrayList.add(ggc.b(jh6.M0(2131748112, null)));
            arrayList.add(ggc.w(sk1Var.p1));
            arrayList.add(ggc.w(sk1Var.q1));
            arrayList.add(ggc.w(sk1Var.r1));
            arrayList.add(ggc.C(-4, sk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (sk1Var.b1) {
                arrayList.add(ggc.b(jh6.M0(2131748133, null)));
                arrayList.add(ggc.k(sk1Var.w0));
                arrayList.add(ggc.C(-5, sk1Var.t0));
                int f = li7.s1(sk1Var.o0).n4.d2.f();
                String M02 = jh6.M0(2131748092, null);
                boolean z = false;
                int i2 = sk1Var.r0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    wo2 wo2Var = new wo2(0, new rc(i2, null, context, false));
                    wo2Var.s = am.M(1.0f);
                    spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                ggc i3 = ggc.i(1, M02);
                if (sk1Var.r0 >= f && sk1Var.j1) {
                    z = true;
                }
                i3.M(z);
                arrayList.add(i3);
                arrayList.add(ggc.C(-8, jh6.M0(2131748091, null)));
            }
            if (sk1Var.c1) {
                arrayList.add(ggc.b(jh6.M0(2131748100, null)));
                arrayList.add(ggc.j(3, sk1Var.C0));
                arrayList.add(ggc.C(-6, sk1Var.v0));
            }
        }
        if (ve2.V(li7.s1(sk1Var.o0).M0(Long.valueOf(-sk1Var.p0))) && li7.s1(sk1Var.o0).n4.M2.f) {
            arrayList.add(ac.i(4, jwb.w0(jwb.jk, sk1Var.n0), cb2.c0(jh6.M0(2131752443, null)), jh6.M0(2131752444, null)));
            arrayList.add(ggc.C(-7, null));
        }
        if (!sk1Var.a1.a()) {
            arrayList.add(ggc.C(-10, null));
        } else {
            sk1Var.R0 = arrayList.size();
            arrayList.add(ggc.n(sk1Var.T0, -2));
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
            int i4 = m7b.b;
            ggc L = ggc.L(m7b.class);
            L.H = (TL_stars.StarsTransaction) obj3;
            L.r = true;
            arrayList.add(L);
        }
        if (TextUtils.isEmpty(i == 0 ? ok1Var.w : ok1Var.n)) {
            return;
        }
        arrayList.add(ggc.q(arrayList.size(), 7));
        arrayList.add(ggc.q(arrayList.size(), 7));
        arrayList.add(ggc.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).x0((Canvas) obj, (pkc) obj2);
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
        rhc rhcVar;
        String str2;
        CharSequence charSequence;
        mt6 mt6Var;
        l32 l32Var = (l32) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar2 = (rhc) obj2;
        boolean z2 = l32Var.e0;
        ArrayList arrayList2 = l32Var.b0;
        gi7 gi7Var = l32Var.V;
        ArrayList arrayList3 = l32Var.W;
        HashSet hashSet = l32Var.U;
        ArrayList arrayList4 = l32Var.a0;
        arrayList.add(ggc.F(-100, am.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(l32Var.P)) {
            rhcVar2.V();
            for (int i = 0; i < l32Var.T.size(); i++) {
                mt6 mt6Var2 = (mt6) l32Var.T.get(i);
                mt6Var2.e.M5(null, true);
                ggc i2 = qma.i(mt6Var2, new d32(l32Var, b));
                i2.M(hashSet.contains(mt6Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (l32Var.S) {
                arrayList.add(ggc.q(11, 4));
                arrayList.add(ggc.q(12, 4));
                arrayList.add(ggc.q(13, 4));
            }
            rhcVar2.U();
            if (gi7Var != null) {
                ArrayList arrayList5 = gi7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        mt6Var = new mt6();
                        arrayList3.add(mt6Var);
                    } else {
                        mt6Var = (mt6) arrayList3.get(i3);
                    }
                    if (mt6Var.e != arrayList5.get(i3)) {
                        l32Var.x0--;
                        mt6Var.e = (ca7) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (gi7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(ggc.C(-98, null));
                }
                rhcVar2.V();
                arrayList.add(ggc.u(45, jh6.M0(2131753890, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    mt6 mt6Var3 = (mt6) arrayList3.get(i4);
                    ggc i5 = qma.i(mt6Var3, new d32(l32Var, (byte) 0));
                    i5.M(hashSet.contains(mt6Var3));
                    arrayList.add(i5);
                }
                if (gi7Var.f) {
                    arrayList.add(ggc.q(41, 4));
                    arrayList.add(ggc.q(42, 4));
                    arrayList.add(ggc.q(43, 4));
                }
                if (!gi7Var.f && !gi7Var.e) {
                    ggc c = ggc.c(l32Var.g0, R.drawable.arrow_more, jh6.M0(2131744989, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                rhcVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || l32Var.j0 >= 0 || l32Var.l0)) {
                if (arrayList.size() > size) {
                    arrayList.add(ggc.C(-98, null));
                }
                rhcVar2.V();
                arrayList.add(ggc.u(((l32Var.j0 >= 0 || l32Var.l0) && arrayList4.isEmpty()) ? 25 : 20, jh6.M0(2131753893, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    mt6 mt6Var4 = (mt6) arrayList4.get(i6);
                    mt6Var4.e.M5(l32Var.P, true);
                    ggc i7 = qma.i(mt6Var4, new d32(l32Var, (byte) 0));
                    i7.M(hashSet.contains(mt6Var4));
                    arrayList.add(i7);
                }
                if (l32Var.j0 >= 0 || l32Var.l0) {
                    arrayList.add(ggc.q(21, 4));
                    arrayList.add(ggc.q(22, 4));
                    arrayList.add(ggc.q(23, 4));
                }
                if (l32Var.o0) {
                    ggc c2 = ggc.c(z2 ? 1 : 0, R.drawable.arrow_more, jh6.M0(2131744989, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                rhcVar2.U();
            }
        } else {
            String lowerCase = l32Var.P.toLowerCase();
            String L3 = am.L3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < l32Var.T.size()) {
                mt6 mt6Var5 = (mt6) l32Var.T.get(i8);
                String str3 = mt6Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String L32 = am.L3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || gp9.t(" ", lowerCase, lowerCase2) || L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                        z = true;
                        str = mt6Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            rhcVar = rhcVar2;
                            String L33 = am.L3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || gp9.t(" ", lowerCase, lowerCase3) || L33.startsWith(L3) || L33.contains(" ".concat(L3));
                        } else {
                            rhcVar = rhcVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(ggc.C(-97, null));
                                } else {
                                    str2 = null;
                                }
                                rhcVar.V();
                                arrayList.add(ggc.u(10, jh6.M0(2131753891, str2)));
                                z6 = true;
                            }
                            mt6Var5.e.M5(l32Var.P, true);
                            ggc i9 = qma.i(mt6Var5, new d32(l32Var, (byte) 0));
                            i9.M(hashSet.contains(mt6Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        rhcVar2 = rhcVar;
                    }
                }
                z = false;
                str = mt6Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                rhcVar2 = rhcVar;
            }
            rhc rhcVar3 = rhcVar2;
            rhcVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || l32Var.j0 >= 0 || l32Var.l0)) {
                if (arrayList.size() > size) {
                    arrayList.add(ggc.C(-98, null));
                }
                rhcVar3.V();
                arrayList.add(ggc.u(((l32Var.j0 >= 0 || l32Var.l0) && arrayList4.isEmpty()) ? 25 : 20, jh6.M0(2131753893, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    mt6 mt6Var6 = (mt6) arrayList4.get(i10);
                    mt6Var6.e.M5(l32Var.P, true);
                    ggc i11 = qma.i(mt6Var6, new d32(l32Var, (byte) 0));
                    i11.M(hashSet.contains(mt6Var6));
                    arrayList.add(i11);
                }
                if (l32Var.j0 >= 0 || l32Var.l0) {
                    arrayList.add(ggc.q(21, 4));
                    arrayList.add(ggc.q(22, 4));
                    arrayList.add(ggc.q(23, 4));
                }
                if (l32Var.o0) {
                    ggc c3 = ggc.c(z2 ? 1 : 0, R.drawable.arrow_more, jh6.M0(2131744989, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                rhcVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || l32Var.p0 >= 0 || l32Var.y0)) {
                if (arrayList.size() > size) {
                    arrayList.add(ggc.C(-96, null));
                }
                rhcVar3.V();
                arrayList.add(ggc.u(((l32Var.p0 >= 0 || l32Var.y0) && arrayList2.isEmpty()) ? 35 : 30, jh6.M0(2131753892, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    mt6 mt6Var7 = (mt6) arrayList2.get(i12);
                    mt6Var7.e.M5(l32Var.P, true);
                    ggc i13 = qma.i(mt6Var7, new d32(l32Var, (byte) 0));
                    i13.M(hashSet.contains(mt6Var7));
                    arrayList.add(i13);
                }
                if (l32Var.p0 >= 0 || l32Var.y0) {
                    arrayList.add(ggc.q(31, 4));
                    arrayList.add(ggc.q(32, 4));
                    arrayList.add(ggc.q(33, 4));
                }
                if (l32Var.s0) {
                    ggc c4 = ggc.c(l32Var.f0, R.drawable.arrow_more, jh6.M0(2131744989, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                rhcVar3.U();
            }
        }
        if (arrayList.size() > size || l32Var.S) {
            charSequence = null;
        } else if (TextUtils.isEmpty(l32Var.P)) {
            charSequence = null;
            arrayList.add(j32.i(jh6.M0(2131747906, null), jh6.M0(2131747907, null)));
        } else {
            charSequence = null;
            arrayList.add(j32.i(am.V2(jh6.a0(null, null, l32Var.P.length() >= 3 ? 2131747903 : 2131747904, l32Var.P)), jh6.M0(2131747905, null)));
        }
        arrayList.add(ggc.C(-99, charSequence));
    }

    private final void j(Object obj, Object obj2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.J1;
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
    @Override // qkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        ggc i;
        TL_iv.RichMessage richMessage;
        ggc i2;
        TL_iv.RichMessage richMessage2;
        String substring;
        String str2;
        ggc i3;
        TL_iv.RichMessage richMessage3;
        String substring2;
        String substring3;
        ArrayList arrayList;
        int i4;
        int size;
        int i5;
        int i6;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        e8d e8dVar;
        int i7 = 2;
        str = "";
        byte b = 4;
        byte b2 = 3;
        byte b3 = 7;
        int i8 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                b1 b1Var = (b1) this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                rhc rhcVar = (rhc) obj2;
                boolean[] zArr = b1Var.g2;
                boolean[] zArr2 = b1Var.h2;
                a1 a1Var = b1Var.q2;
                arrayList2.add(ggc.D(null));
                arrayList2.add(ggc.m(b1Var.o2));
                arrayList2.add(ggc.D(null));
                rhcVar.G = true;
                rhcVar.V();
                a1 a1Var2 = b1Var.p2;
                int selectedTab = a1Var2 != null ? a1Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = b1Var.i2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList2.add(bcc.i(3, jh6.M0(2131754983, null), null, null, null));
                    } else {
                        String F0 = xbc.F0(b1Var.i2, null, zArr2, false);
                        String M0 = jh6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            F0 = xbc.A0(F0);
                        }
                        arrayList2.add(bcc.i(3, substring2, F0, substring3, null));
                    }
                    arrayList2.add(b1Var.d1() ? b1Var.f1(4, b1Var.P1, false) : fcc.i(4, b1Var.O1, b1Var.N2, new b(b1Var, b), null, null));
                    String F02 = xbc.F0(b1Var.j2, zArr, null, false);
                    String M02 = jh6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        F02 = xbc.A0(F02);
                    }
                    StringBuilder r = ah4.r(F02);
                    r.append(b1Var.k2 != null ? j10.k(new StringBuilder(" ("), b1Var.k2, ")") : "");
                    arrayList2.add(bcc.j(5, str2, r.toString(), substring, new b(b1Var, (byte) 5), b1Var.m2, new b(b1Var, (byte) 6), null));
                    boolean d1 = b1Var.d1();
                    boolean z = b1Var.Q1;
                    if (d1) {
                        if (z || (richMessage3 = b1Var.S1) == null) {
                            richMessage3 = b1Var.P1;
                        }
                        i3 = b1Var.f1(6, richMessage3, z);
                    } else {
                        i3 = fcc.i(z ? 7 : 6, b1Var.R1, false, null, null, !z ? new b(b1Var, b3) : null);
                    }
                    arrayList2.add(i3);
                } else if (selectedTab == 1) {
                    arrayList2.add(ggc.k(a1Var));
                    if (a1Var.getSelectedTone() instanceof u0) {
                        arrayList2.add(ggc.j(10, b1Var.s2));
                        rhcVar.U();
                        arrayList2.add(ggc.C(11, null));
                        rhcVar.V();
                    }
                    if ((a1Var.getSelectedTab() >= 0 || b1Var.m2) && (!(a1Var.getSelectedTone() instanceof u0) || TextUtils.equals(b1Var.t2.getText().toString(), b1Var.B2))) {
                        arrayList2.add(bcc.j(7, jh6.M0(2131754981, null), null, null, null, b1Var.m2, new b(b1Var, (byte) 6), null));
                        boolean d12 = b1Var.d1();
                        boolean z2 = b1Var.T1;
                        if (d12) {
                            if (z2 || (richMessage2 = b1Var.V1) == null) {
                                richMessage2 = b1Var.P1;
                            }
                            i2 = b1Var.f1(8, richMessage2, z2);
                        } else {
                            i2 = fcc.i(z2 ? 7 : 6, b1Var.U1, false, null, null, !z2 ? new b(b1Var, b3) : null);
                        }
                        arrayList2.add(i2);
                    } else {
                        arrayList2.add(bcc.j(5, jh6.M0(2131754984, null), null, null, null, b1Var.m2, new b(b1Var, (byte) 6), null));
                        arrayList2.add(b1Var.d1() ? b1Var.f1(6, b1Var.P1, false) : fcc.i(b1Var.T1 ? 7 : 6, b1Var.O1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList2.add(bcc.i(3, jh6.M0(2131754984, null), null, null, null));
                    arrayList2.add(b1Var.d1() ? b1Var.f1(4, b1Var.P1, false) : fcc.i(4, b1Var.O1, b1Var.N2, new b(b1Var, b), null, null));
                    arrayList2.add(bcc.i(5, jh6.M0(2131754981, null), null, null, null));
                    boolean d13 = b1Var.d1();
                    boolean z3 = b1Var.W1;
                    if (d13) {
                        if (z3 || (richMessage = b1Var.Y1) == null) {
                            richMessage = b1Var.P1;
                        }
                        i = b1Var.f1(6, richMessage, z3);
                    } else {
                        i = fcc.i(z3 ? 7 : 6, b1Var.X1, false, null, null, !z3 ? new b(b1Var, b3) : null);
                    }
                    arrayList2.add(i);
                }
                rhcVar.U();
                if (b1Var.c1()) {
                    arrayList2.add(ggc.C(21, null));
                    rhcVar.V();
                    arrayList2.add(ggc.j(20, b1Var.O2));
                    rhcVar.U();
                    arrayList2.add(ggc.C(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList2.add(ggc.D(null));
                    break;
                }
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                rhc rhcVar2 = (rhc) obj2;
                rhcVar2.G = true;
                arrayList3.add(ggc.D(null));
                FrameLayout frameLayout = f0Var.R1;
                ggc ggcVar = new ggc(-4);
                ggcVar.c = frameLayout;
                ggcVar.A = -1;
                ggcVar.e = true;
                arrayList3.add(ggcVar);
                arrayList3.add(ggc.D(null));
                arrayList3.add(ggc.m(f0Var.S1));
                arrayList3.add(ggc.E(am.M(1.0f)));
                arrayList3.add(ggc.m(f0Var.T1));
                arrayList3.add(ggc.E(am.M(24.0f)));
                TL_aicompose.AiComposeTone aiComposeTone = f0Var.O1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    TL_aicompose.aiComposeToneExample aicomposetoneexample = f0Var.Z1[f0Var.Y1];
                    rhcVar2.V();
                    arrayList3.add(bcc.j(3, jh6.M0(2131754998, null), null, null, null, false, null, new b0(f0Var, (byte) 1)));
                    arrayList3.add(fcc.i(4, aicomposetoneexample == null ? f0.U0() : ca7.h0(aicomposetoneexample.from, false), false, null, null, null));
                    arrayList3.add(bcc.i(5, jh6.M0(2131755001, null), null, null, null));
                    arrayList3.add(fcc.i(6, aicomposetoneexample == null ? f0.U0() : ca7.h0(aicomposetoneexample.to, false), false, null, null, null));
                    rhcVar2.U();
                    TLRPC.User X1 = tL_aiComposeTone.author_id != 0 ? li7.s1(f0Var.a).X1(Long.valueOf(tL_aiComposeTone.author_id)) : null;
                    String p = rjc.p(X1);
                    int i9 = tL_aiComposeTone.installs_count;
                    if (X1 != null) {
                        arrayList3.add(ggc.D(am.P2((i9 > 0 ? jh6.G(i9, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? jh6.a0(null, null, 2131754996, rjc.r(X1)) : jh6.a0(null, null, 2131754996, j10.i("@", p))), jwb.Xc, f0Var.H0, new tg2(f0Var, tL_aiComposeTone, (byte) 16), false)));
                    } else if (i9 > 0) {
                        arrayList3.add(ggc.D(jh6.G(i9, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList3.add(ggc.E(am.M(32.0f)));
                break;
            case 2:
                s0 s0Var = (s0) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                arrayList4.add(ggc.D(null));
                arrayList4.add(ggc.m(s0Var.O1));
                arrayList4.add(ggc.D(null));
                arrayList4.add(ggc.k(s0Var.R1));
                arrayList4.add(ggc.D(null));
                arrayList4.add(ggc.k(s0Var.S1));
                arrayList4.add(ggc.D(null));
                if (s0Var.a2 != null) {
                    ggc e = ggc.e(1, jh6.M0(2131754995, null));
                    e.s = true;
                    arrayList4.add(e);
                    arrayList4.add(ggc.D(null));
                }
                arrayList4.add(ggc.m(s0Var.T1));
                break;
            case 3:
                p5 p5Var = (p5) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                List<TL_stars.TL_StarGiftAuctionAcquiredGift> list = p5Var.O1;
                if (list != null) {
                    for (TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift : list) {
                        kz4 kz4Var = p5Var.P1;
                        t tVar = new t(p5Var, tL_StarGiftAuctionAcquiredGift, b2);
                        int i10 = n5.b;
                        ggc L = ggc.L(n5.class);
                        L.H = tL_StarGiftAuctionAcquiredGift;
                        L.I = kz4Var;
                        L.E = tVar;
                        arrayList5.add(L);
                    }
                    arrayList5.add(ggc.E(am.M(16.0f)));
                    break;
                }
                break;
            case 4:
                ((ArrayList) obj).add(((l9) this.b).O1);
                break;
            case 5:
                final hb hbVar = (hb) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                fb fbVar = hbVar.E;
                ArrayList arrayList7 = hbVar.y;
                if (!hbVar.b && arrayList7.isEmpty()) {
                    arrayList6.add(ggc.k(hbVar.d));
                }
                SharedPreferences sharedPreferences = hbVar.getContext().getSharedPreferences("webhistory", 0);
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
                                gb gbVar = new gb(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                                gbVar.c = jSONObject.optDouble("rank", 0.0d);
                                arrayList.add(gbVar);
                                i11++;
                                i8 = i4;
                            } catch (Exception unused) {
                            }
                        }
                        i4 = i8;
                        Collections.sort(arrayList, new va((byte) 0));
                        size = arrayList.size();
                        i5 = 0;
                    } catch (Exception unused2) {
                    }
                    while (i5 < size) {
                        Object obj3 = arrayList.get(i5);
                        i5++;
                        gb gbVar2 = (gb) obj3;
                        if (arrayList8.size() >= 20) {
                            arrayList7.size();
                            arrayList8.size();
                            if (!arrayList7.isEmpty()) {
                                arrayList6.add(ggc.k(hbVar.w));
                            }
                            i6 = 0;
                            while (i6 < arrayList7.size()) {
                                final String str4 = (String) arrayList7.get(i6);
                                boolean z4 = i6 == 0 ? i4 : 0;
                                boolean z5 = i6 == arrayList7.size() + (-1) ? i4 : 0;
                                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: xa
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b5 = b4;
                                        String str5 = str4;
                                        hb hbVar2 = hbVar;
                                        switch (b5) {
                                            case 0:
                                                tt ttVar = hbVar2.N;
                                                if (ttVar != null) {
                                                    ttVar.a(str5);
                                                    break;
                                                }
                                                break;
                                            default:
                                                tt ttVar2 = hbVar2.N;
                                                if (ttVar2 != null) {
                                                    ttVar2.a(str5);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                int i12 = za.b;
                                ggc L2 = ggc.L(za.class);
                                L2.A = i4;
                                L2.m = str4;
                                L2.E = onClickListener;
                                L2.r = z4;
                                L2.s = z5;
                                L2.H = Boolean.TRUE;
                                L2.I = hbVar;
                                arrayList6.add(L2);
                                i6++;
                                i4 = 1;
                            }
                            if (!arrayList8.isEmpty()) {
                                arrayList6.add(ggc.t(jh6.M0(2131742389, null), jh6.M0(2131742393, null), new k1(hbVar, (byte) 5)));
                                int i13 = 0;
                                while (i13 < arrayList8.size()) {
                                    final String str5 = (String) arrayList8.get(i13);
                                    boolean z6 = i13 == 0;
                                    final byte b5 = 1;
                                    boolean z7 = i13 == arrayList8.size() - 1;
                                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: xa
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b52 = b5;
                                            String str52 = str5;
                                            hb hbVar2 = hbVar;
                                            switch (b52) {
                                                case 0:
                                                    tt ttVar = hbVar2.N;
                                                    if (ttVar != null) {
                                                        ttVar.a(str52);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    tt ttVar2 = hbVar2.N;
                                                    if (ttVar2 != null) {
                                                        ttVar2.a(str52);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    int i14 = za.b;
                                    ggc L3 = ggc.L(za.class);
                                    L3.A = 0;
                                    L3.m = str5;
                                    L3.E = onClickListener2;
                                    L3.r = z6;
                                    L3.s = z7;
                                    L3.H = Boolean.TRUE;
                                    L3.I = hbVar;
                                    arrayList6.add(L3);
                                    i13++;
                                }
                            }
                            if (fbVar != null) {
                                ArrayList arrayList9 = fbVar.a;
                                if (!arrayList9.isEmpty()) {
                                    arrayList6.add(ggc.s(jh6.M0(2131742390, null)));
                                    while (b4 < arrayList9.size()) {
                                        ca7 ca7Var = (ca7) arrayList9.get(b4);
                                        if (!TextUtils.isEmpty(hb.a(ca7Var))) {
                                            int i15 = db.b;
                                            ggc L4 = ggc.L(db.class);
                                            L4.A = 3;
                                            L4.r = true;
                                            L4.I = ca7Var;
                                            arrayList6.add(L4);
                                        }
                                        b4++;
                                    }
                                    if (!fbVar.f) {
                                        arrayList6.add(ggc.q(arrayList6.size(), 32));
                                        arrayList6.add(ggc.q(arrayList6.size(), 32));
                                        arrayList6.add(ggc.q(arrayList6.size(), 32));
                                        break;
                                    }
                                }
                            }
                        } else {
                            arrayList8.add(gbVar2.a);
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
                    if (fbVar != null) {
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
                if (fbVar != null) {
                }
                break;
            case 6:
                lb lbVar = (lb) this.b;
                ArrayList arrayList10 = (ArrayList) obj;
                boolean z8 = lbVar.S1;
                if (lbVar.P1 != null) {
                    arrayList10.add(ggc.D(null));
                    arrayList10.add(ggc.v(jh6.M0(2131750961, null)));
                    ggc B = ggc.B(lbVar.T0(0), jh6.M0(z8 ? 2131750940 : 2131750938, null), 2);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = lbVar.P1;
                    B.M(tL_channelAdminLogEventsFilter.promote || tL_channelAdminLogEventsFilter.demote || (z8 && (tL_channelAdminLogEventsFilter.kick || tL_channelAdminLogEventsFilter.ban || tL_channelAdminLogEventsFilter.unkick || tL_channelAdminLogEventsFilter.unban)) || tL_channelAdminLogEventsFilter.invite || tL_channelAdminLogEventsFilter.join || tL_channelAdminLogEventsFilter.leave || tL_channelAdminLogEventsFilter.edit_rank);
                    B.f = !lbVar.U1;
                    B.E = new kb(lbVar, b4, b4);
                    arrayList10.add(B);
                    if (lbVar.U1) {
                        ggc A = ggc.A(3, jh6.M0(2131750943, null));
                        A.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = lbVar.P1;
                        A.M(tL_channelAdminLogEventsFilter2.promote || tL_channelAdminLogEventsFilter2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            ggc A2 = ggc.A(4, jh6.M0(2131750946, null));
                            A2.i = 1;
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = lbVar.P1;
                            A2.M(tL_channelAdminLogEventsFilter3.kick || tL_channelAdminLogEventsFilter3.ban || tL_channelAdminLogEventsFilter3.unkick || tL_channelAdminLogEventsFilter3.unban);
                            arrayList10.add(A2);
                        }
                        ggc A3 = ggc.A(5, jh6.M0(z8 ? 2131750947 : 2131750945, null));
                        A3.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = lbVar.P1;
                        A3.M(tL_channelAdminLogEventsFilter4.invite || tL_channelAdminLogEventsFilter4.join);
                        arrayList10.add(A3);
                        ggc A4 = ggc.A(6, jh6.M0(z8 ? 2131750951 : 2131750950, null));
                        A4.i = 1;
                        A4.M(lbVar.P1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            ggc A5 = ggc.A(7, jh6.M0(2131750949, null));
                            A5.i = 1;
                            A5.M(lbVar.P1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    ggc B2 = ggc.B(lbVar.T0(1), jh6.M0(z8 ? 2131750941 : 2131750942, null), 8);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = lbVar.P1;
                    B2.M(tL_channelAdminLogEventsFilter5.info || tL_channelAdminLogEventsFilter5.settings || tL_channelAdminLogEventsFilter5.invites || tL_channelAdminLogEventsFilter5.group_call);
                    B2.f = !lbVar.V1;
                    B2.E = new kb(lbVar, i8, b4);
                    arrayList10.add(B2);
                    if (lbVar.V1) {
                        ggc A6 = ggc.A(9, jh6.M0(z8 ? 2131750954 : 2131750957, null));
                        A6.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = lbVar.P1;
                        A6.M(tL_channelAdminLogEventsFilter6.info || tL_channelAdminLogEventsFilter6.settings);
                        arrayList10.add(A6);
                        ggc A7 = ggc.A(10, jh6.M0(2131750953, null));
                        A7.i = 1;
                        A7.M(lbVar.P1.invites);
                        arrayList10.add(A7);
                        ggc A8 = ggc.A(11, jh6.M0(2131750958, null));
                        A8.i = 1;
                        A8.M(lbVar.P1.group_call);
                        arrayList10.add(A8);
                    }
                    ggc B3 = ggc.B(lbVar.T0(2), jh6.M0(2131750939, null), 12);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = lbVar.P1;
                    B3.M(tL_channelAdminLogEventsFilter7.delete || tL_channelAdminLogEventsFilter7.edit || tL_channelAdminLogEventsFilter7.pinned);
                    B3.f = !lbVar.W1;
                    B3.E = new kb(lbVar, i7, b4);
                    arrayList10.add(B3);
                    if (lbVar.W1) {
                        ggc A9 = ggc.A(13, jh6.M0(2131750956, null));
                        A9.i = 1;
                        A9.M(lbVar.P1.delete);
                        arrayList10.add(A9);
                        ggc A10 = ggc.A(14, jh6.M0(2131750955, null));
                        A10.i = 1;
                        A10.M(lbVar.P1.edit);
                        arrayList10.add(A10);
                        ggc A11 = ggc.A(15, jh6.M0(2131750944, null));
                        A11.i = 1;
                        A11.M(lbVar.P1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(ggc.D(null));
                    arrayList10.add(ggc.v(jh6.M0(2131750960, null)));
                    ggc A12 = ggc.A(16, jh6.M0(2131750959, null));
                    vn6 vn6Var = lbVar.R1;
                    int m = vn6Var == null ? 0 : vn6Var.m();
                    ArrayList arrayList11 = lbVar.Q1;
                    A12.M(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (lbVar.Q1 != null) {
                        for (int i16 = 0; i16 < lbVar.Q1.size(); i16++) {
                            long n = fi3.n(((TLRPC.ChannelParticipant) lbVar.Q1.get(i16)).peer);
                            TLRPC.User X12 = li7.s1(lbVar.a).X1(Long.valueOf(n));
                            ggc ggcVar2 = new ggc(37);
                            ggcVar2.d = (-1) - i16;
                            ggcVar2.H = X12;
                            ggcVar2.i = 1;
                            vn6 vn6Var2 = lbVar.R1;
                            ggcVar2.M(vn6Var2 != null && vn6Var2.d(n));
                            arrayList10.add(ggcVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((ec) this.b).E0((ArrayList) obj, (rhc) obj2);
                break;
            case 8:
                og2 og2Var = (og2) this.b;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null) {
                    og2Var.a(ca7.h0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (tL_error == null) {
                        tL_error = new TLRPC.TL_error();
                    }
                    og2Var.a(null, tL_error);
                    break;
                }
            case 9:
                tc tcVar = (tc) this.b;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                ArrayList arrayList12 = tcVar.b;
                tcVar.f = -1;
                tcVar.g = System.currentTimeMillis();
                if (tones instanceof TL_aicompose.TL_tones) {
                    li7.s1(tcVar.a).k4(tones.users, false);
                    arrayList12.clear();
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    arrayList12.addAll(tL_tones.tones);
                    tcVar.c = tL_tones.hash;
                    tcVar.d();
                    tcVar.c();
                    break;
                }
                break;
            case 10:
                ArrayList arrayList13 = (ArrayList) obj;
                arrayList13.add(((d00) this.b).P1);
                arrayList13.add(ggc.E(am.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(ggc.j(-1, ((o00) this.b).Q1));
                break;
            case 12:
                ((ArrayList) obj).add(ggc.j(-1, ((v00) this.b).Q1));
                break;
            case 13:
                ld0 ld0Var = (ld0) this.b;
                ld0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                ld0Var.x = false;
                r45 r45Var = ld0Var.h;
                r45Var.b((Bitmap) obj2);
                em0.d(r45Var, ld0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ld0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((le0) this.b).b0((ArrayList) obj, (rhc) obj2);
                break;
            case 15:
                ((eq0) this.b).a0((ArrayList) obj);
                break;
            case 16:
                io ioVar = (io) this.b;
                String str6 = (String) obj;
                Long l = (Long) obj2;
                StringBuilder sb = new StringBuilder();
                if (l.longValue() > 0) {
                    sb.append("~");
                    sb.append(am.j0(l.longValue(), false, false));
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
                            case ru7.S /* 30 */:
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
                    sb.append(jh6.M0(2131753960, null));
                }
                ioVar.setText(sb);
                break;
            case 17:
                ut0 ut0Var = (ut0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(ggc.j(-1, ut0Var.R1));
                arrayList14.add(ggc.D(am.V2(jh6.a0(null, null, 2131752955, ut0Var.P1))));
                break;
            case 18:
                iu0 iu0Var = (iu0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = iu0Var.b;
                int size2 = arrayList16.size();
                int i17 = 0;
                while (i17 < size2) {
                    Object obj4 = arrayList16.get(i17);
                    i17++;
                    int i18 = m7b.b;
                    ggc L5 = ggc.L(m7b.class);
                    L5.H = (TL_stars.StarsTransaction) obj4;
                    L5.r = true;
                    arrayList15.add(L5);
                }
                if (iu0Var.h) {
                    arrayList15.add(ggc.e(-1, jh6.M0(2131745707, null)));
                    break;
                } else if (!iu0Var.f) {
                    for (int i19 = 0; i19 < 3; i19++) {
                        arrayList15.add(ggc.q(i19, 7));
                    }
                    break;
                }
                break;
            case 19:
                fy0 fy0Var = (fy0) this.b;
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) obj;
                if (((TLRPC.TL_error) obj2) == null && (e8dVar = fy0Var.x0) != null) {
                    e8dVar.a(tL_webViewResultUrl);
                    fy0Var.s();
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
                Utilities.i.b(new wo1((String) obj, (String[]) this.b, (qkc) obj2));
                break;
        }
    }
}
