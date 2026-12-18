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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        ksc kscVar;
        g61 g61Var = (g61) this.b;
        g61Var.P.dismiss();
        g61Var.H = (String) obj;
        g61Var.I = (TLRPC.InputDocument) obj2;
        g61Var.x = false;
        cm.r(g61Var.e);
        g61Var.n.setSticker(g61Var.H);
        g61Var.n0(true);
        za zaVar = g61Var.a;
        if (zaVar == null || (kscVar = zaVar.k3) == null) {
            return;
        }
        kscVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        nb1 nb1Var = (nb1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = nb1Var.J.isEmpty();
        ArrayList arrayList2 = nb1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            zqc c = zqc.c(1, R.drawable.menu_call_create, on6.M0(2131749175, null));
            c.r = true;
            arrayList.add(c);
            if (!nb1Var.getUserConfig().a0 && !nb1Var.getMessagesController().F3()) {
                zqc c2 = zqc.c(2, R.drawable.menu_add_tab_24, on6.M0(2131749146, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(zqc.E(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = nb1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = nb1Var.getMessagesController().M0(l)) != null) {
                    qa1 qa1Var = new qa1(nb1Var, objArr == true ? 1 : 0);
                    int i3 = lb1.b;
                    zqc M = zqc.M(lb1.class);
                    M.H = M0;
                    M.E = qa1Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(zqc.E(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            kb1 kb1Var = (kb1) obj4;
            s sVar = new s(nb1Var, kb1Var, (byte) 29);
            int i4 = ib1.b;
            zqc M2 = zqc.M(ib1.class);
            M2.H = kb1Var;
            M2.E = sVar;
            M2.N(nb1Var.m0(kb1Var.c));
            arrayList.add(M2);
        }
        if (nb1Var.I) {
            return;
        }
        arrayList.add(zqc.q(-1, 8));
        arrayList.add(zqc.q(-2, 8));
        arrayList.add(zqc.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        ud1 ud1Var = (ud1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = ud1Var.M;
        RectF rectF = ud1Var.C0;
        od1 od1Var = ud1Var.f;
        if (!ud1Var.g()) {
            Paint c = ud1Var.T.c(1.0f);
            od1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            lz3 editText = od1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), v18.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (ud1Var.K == null) {
            runnable.run();
            return;
        }
        canvas.translate(-od1Var.getEditText().t0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, ud1Var.K.getWidth(), ud1Var.K.getHeight(), v18.d4, 31);
        rectF.set(0.0f, 1.0f, ud1Var.K.getWidth(), ud1Var.K.getHeight() - 1);
        ud1Var.h(ud1Var.T, canvas, rectF, 0.0f, true, (-od1Var.getX()) - r13.getPaddingLeft(), ((-od1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(v18.u2);
        canvas.drawBitmap(ud1Var.K, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((ti1) this.b).L0((ArrayList) obj, (ksc) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        ajb ajbVar;
        rl1 rl1Var = (rl1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rl1Var.U0 = -1;
        TLRPC.Chat M0 = ep7.s1(rl1Var.r0).M0(Long.valueOf(-rl1Var.s0));
        TLRPC.ChatFull N0 = ep7.s1(rl1Var.r0).N0(-rl1Var.s0);
        int i = N0 != null ? N0.stats_dc : -1;
        if (rl1Var.e1) {
            arrayList.add(zqc.g(rl1Var.v0));
            ajb ajbVar2 = rl1Var.o1;
            if (ajbVar2 != null && !ajbVar2.l) {
                arrayList.add(zqc.h(5, i, ajbVar2));
                arrayList.add(zqc.D(-1, null));
            }
            ajb ajbVar3 = rl1Var.p1;
            if (ajbVar3 != null && !ajbVar3.l) {
                arrayList.add(zqc.h(2, i, ajbVar3));
                arrayList.add(zqc.D(-2, null));
            }
        }
        if (rl1Var.f1 && (ajbVar = rl1Var.q1) != null && !ajbVar.l) {
            arrayList.add(zqc.h(2, i, ajbVar));
            arrayList.add(zqc.D(-3, null));
        }
        if (rl1Var.r1) {
            arrayList.add(zqc.b(on6.M0(2131748060, null)));
            arrayList.add(zqc.w(rl1Var.s1));
            arrayList.add(zqc.w(rl1Var.t1));
            arrayList.add(zqc.w(rl1Var.u1));
            arrayList.add(zqc.D(-4, rl1Var.x0));
        }
        if (M0 != null && M0.creator) {
            if (rl1Var.e1) {
                arrayList.add(zqc.b(on6.M0(2131748081, null)));
                arrayList.add(zqc.k(rl1Var.z0));
                arrayList.add(zqc.D(-5, rl1Var.w0));
                int f = ep7.s1(rl1Var.r0).q4.d2.f();
                String M02 = on6.M0(2131748040, null);
                boolean z = false;
                int i2 = rl1Var.u0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    mq2 mq2Var = new mq2(0, new sc(i2, null, context, false));
                    mq2Var.s = cm.M(1.0f);
                    spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                zqc i3 = zqc.i(1, M02);
                if (rl1Var.u0 >= f && rl1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(zqc.D(-8, on6.M0(2131748039, null)));
            }
            if (rl1Var.f1) {
                arrayList.add(zqc.b(on6.M0(2131748048, null)));
                arrayList.add(zqc.j(3, rl1Var.F0));
                arrayList.add(zqc.D(-6, rl1Var.y0));
            }
        }
        if (dg2.V(ep7.s1(rl1Var.r0).M0(Long.valueOf(-rl1Var.s0))) && ep7.s1(rl1Var.r0).q4.M2.f) {
            arrayList.add(bc.i(4, j6c.u0(j6c.dk, rl1Var.q0), ic2.i0(on6.M0(2131752443, null)), on6.M0(2131752444, null)));
            arrayList.add(zqc.D(-7, null));
        }
        if (!rl1Var.d1.a()) {
            arrayList.add(zqc.D(-10, null));
        } else {
            rl1Var.U0 = arrayList.size();
            arrayList.add(zqc.n(rl1Var.W0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        ll1 ll1Var = (ll1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        nl1 nl1Var = ll1Var.f;
        int i = ll1Var.d;
        int i2 = nl1.H;
        ArrayList arrayList2 = i == 0 ? nl1Var.s : nl1Var.r;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = ygb.b;
            zqc M = zqc.M(ygb.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList.add(M);
        }
        if (TextUtils.isEmpty(i == 0 ? nl1Var.w : nl1Var.n)) {
            return;
        }
        arrayList.add(zqc.q(arrayList.size(), 7));
        arrayList.add(zqc.q(arrayList.size(), 7));
        arrayList.add(zqc.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).x0((Canvas) obj, (qvc) obj2);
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
        ksc kscVar;
        String str2;
        CharSequence charSequence;
        g07 g07Var;
        n42 n42Var = (n42) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ksc kscVar2 = (ksc) obj2;
        boolean z2 = n42Var.h0;
        ArrayList arrayList2 = n42Var.e0;
        zo7 zo7Var = n42Var.b0;
        ArrayList arrayList3 = n42Var.c0;
        HashSet hashSet = n42Var.a0;
        ArrayList arrayList4 = n42Var.d0;
        arrayList.add(zqc.G(-100, cm.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(n42Var.S)) {
            kscVar2.V();
            for (int i = 0; i < n42Var.W.size(); i++) {
                g07 g07Var2 = (g07) n42Var.W.get(i);
                g07Var2.e.R5(null, true);
                zqc i2 = ewa.i(g07Var2, new f42(n42Var, b));
                i2.N(hashSet.contains(g07Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (n42Var.V) {
                arrayList.add(zqc.q(11, 4));
                arrayList.add(zqc.q(12, 4));
                arrayList.add(zqc.q(13, 4));
            }
            kscVar2.U();
            if (zo7Var != null) {
                ArrayList arrayList5 = zo7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        g07Var = new g07();
                        arrayList3.add(g07Var);
                    } else {
                        g07Var = (g07) arrayList3.get(i3);
                    }
                    if (g07Var.e != arrayList5.get(i3)) {
                        n42Var.A0--;
                        g07Var.e = (ug7) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (zo7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(zqc.D(-98, null));
                }
                kscVar2.V();
                arrayList.add(zqc.u(45, on6.M0(2131753890, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    g07 g07Var3 = (g07) arrayList3.get(i4);
                    zqc i5 = ewa.i(g07Var3, new f42(n42Var, (byte) 0));
                    i5.N(hashSet.contains(g07Var3));
                    arrayList.add(i5);
                }
                if (zo7Var.f) {
                    arrayList.add(zqc.q(41, 4));
                    arrayList.add(zqc.q(42, 4));
                    arrayList.add(zqc.q(43, 4));
                }
                if (!zo7Var.f && !zo7Var.e) {
                    zqc c = zqc.c(n42Var.j0, R.drawable.arrow_more, on6.M0(2131744937, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                kscVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || n42Var.m0 >= 0 || n42Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(zqc.D(-98, null));
                }
                kscVar2.V();
                arrayList.add(zqc.u(((n42Var.m0 >= 0 || n42Var.o0) && arrayList4.isEmpty()) ? 25 : 20, on6.M0(2131753893, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    g07 g07Var4 = (g07) arrayList4.get(i6);
                    g07Var4.e.R5(n42Var.S, true);
                    zqc i7 = ewa.i(g07Var4, new f42(n42Var, (byte) 0));
                    i7.N(hashSet.contains(g07Var4));
                    arrayList.add(i7);
                }
                if (n42Var.m0 >= 0 || n42Var.o0) {
                    arrayList.add(zqc.q(21, 4));
                    arrayList.add(zqc.q(22, 4));
                    arrayList.add(zqc.q(23, 4));
                }
                if (n42Var.r0) {
                    zqc c2 = zqc.c(z2 ? 1 : 0, R.drawable.arrow_more, on6.M0(2131744937, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                kscVar2.U();
            }
        } else {
            String lowerCase = n42Var.S.toLowerCase();
            String L3 = cm.L3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < n42Var.W.size()) {
                g07 g07Var5 = (g07) n42Var.W.get(i8);
                String str3 = g07Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String L32 = cm.L3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || le9.t(" ", lowerCase, lowerCase2) || L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                        z = true;
                        str = g07Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            kscVar = kscVar2;
                            String L33 = cm.L3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || le9.t(" ", lowerCase, lowerCase3) || L33.startsWith(L3) || L33.contains(" ".concat(L3));
                        } else {
                            kscVar = kscVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(zqc.D(-97, null));
                                } else {
                                    str2 = null;
                                }
                                kscVar.V();
                                arrayList.add(zqc.u(10, on6.M0(2131753891, str2)));
                                z6 = true;
                            }
                            g07Var5.e.R5(n42Var.S, true);
                            zqc i9 = ewa.i(g07Var5, new f42(n42Var, (byte) 0));
                            i9.N(hashSet.contains(g07Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        kscVar2 = kscVar;
                    }
                }
                z = false;
                str = g07Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                kscVar2 = kscVar;
            }
            ksc kscVar3 = kscVar2;
            kscVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || n42Var.m0 >= 0 || n42Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(zqc.D(-98, null));
                }
                kscVar3.V();
                arrayList.add(zqc.u(((n42Var.m0 >= 0 || n42Var.o0) && arrayList4.isEmpty()) ? 25 : 20, on6.M0(2131753893, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    g07 g07Var6 = (g07) arrayList4.get(i10);
                    g07Var6.e.R5(n42Var.S, true);
                    zqc i11 = ewa.i(g07Var6, new f42(n42Var, (byte) 0));
                    i11.N(hashSet.contains(g07Var6));
                    arrayList.add(i11);
                }
                if (n42Var.m0 >= 0 || n42Var.o0) {
                    arrayList.add(zqc.q(21, 4));
                    arrayList.add(zqc.q(22, 4));
                    arrayList.add(zqc.q(23, 4));
                }
                if (n42Var.r0) {
                    zqc c3 = zqc.c(z2 ? 1 : 0, R.drawable.arrow_more, on6.M0(2131744937, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                kscVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || n42Var.s0 >= 0 || n42Var.B0)) {
                if (arrayList.size() > size) {
                    arrayList.add(zqc.D(-96, null));
                }
                kscVar3.V();
                arrayList.add(zqc.u(((n42Var.s0 >= 0 || n42Var.B0) && arrayList2.isEmpty()) ? 35 : 30, on6.M0(2131753892, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    g07 g07Var7 = (g07) arrayList2.get(i12);
                    g07Var7.e.R5(n42Var.S, true);
                    zqc i13 = ewa.i(g07Var7, new f42(n42Var, (byte) 0));
                    i13.N(hashSet.contains(g07Var7));
                    arrayList.add(i13);
                }
                if (n42Var.s0 >= 0 || n42Var.B0) {
                    arrayList.add(zqc.q(31, 4));
                    arrayList.add(zqc.q(32, 4));
                    arrayList.add(zqc.q(33, 4));
                }
                if (n42Var.v0) {
                    zqc c4 = zqc.c(n42Var.i0, R.drawable.arrow_more, on6.M0(2131744937, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                kscVar3.U();
            }
        }
        if (arrayList.size() > size || n42Var.V) {
            charSequence = null;
        } else if (TextUtils.isEmpty(n42Var.S)) {
            charSequence = null;
            arrayList.add(l42.i(on6.M0(2131747854, null), on6.M0(2131747855, null)));
        } else {
            charSequence = null;
            arrayList.add(l42.i(cm.V2(on6.a0(null, null, n42Var.S.length() >= 3 ? 2131747851 : 2131747852, n42Var.S)), on6.M0(2131747853, null)));
        }
        arrayList.add(zqc.D(-99, charSequence));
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
    @Override // rvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        zqc i;
        TL_iv.RichMessage richMessage;
        zqc i2;
        TL_iv.RichMessage richMessage2;
        String substring;
        String str2;
        zqc i3;
        TL_iv.RichMessage richMessage3;
        String substring2;
        String substring3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        tkd tkdVar;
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
                ksc kscVar = (ksc) obj2;
                boolean[] zArr = a1Var.j2;
                boolean[] zArr2 = a1Var.k2;
                z0 z0Var = a1Var.t2;
                arrayList.add(zqc.E(null));
                arrayList.add(zqc.m(a1Var.r2));
                arrayList.add(zqc.E(null));
                kscVar.J = true;
                kscVar.V();
                z0 z0Var2 = a1Var.s2;
                int selectedTab = z0Var2 != null ? z0Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = a1Var.l2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList.add(vmc.i(3, on6.M0(2131754983, null), null, null, null));
                    } else {
                        String F0 = rmc.F0(a1Var.l2, null, zArr2, false);
                        String M0 = on6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            F0 = rmc.A0(F0);
                        }
                        arrayList.add(vmc.i(3, substring2, F0, substring3, null));
                    }
                    arrayList.add(a1Var.d1() ? a1Var.f1(4, a1Var.S1, false) : zmc.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b2), null, null));
                    String F02 = rmc.F0(a1Var.m2, zArr, null, false);
                    String M02 = on6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        F02 = rmc.A0(F02);
                    }
                    StringBuilder s = nk4.s(F02);
                    s.append(a1Var.n2 != null ? y40.k(new StringBuilder(" ("), a1Var.n2, ")") : "");
                    arrayList.add(vmc.j(5, str2, s.toString(), substring, new b(a1Var, (byte) 5), a1Var.p2, new b(a1Var, (byte) 6), null));
                    boolean d1 = a1Var.d1();
                    boolean z = a1Var.T1;
                    if (d1) {
                        if (z || (richMessage3 = a1Var.V1) == null) {
                            richMessage3 = a1Var.S1;
                        }
                        i3 = a1Var.f1(6, richMessage3, z);
                    } else {
                        i3 = zmc.i(z ? 7 : 6, a1Var.U1, false, null, null, !z ? new b(a1Var, b4) : null);
                    }
                    arrayList.add(i3);
                } else if (selectedTab == 1) {
                    arrayList.add(zqc.k(z0Var));
                    if (z0Var.getSelectedTone() instanceof t0) {
                        arrayList.add(zqc.j(10, a1Var.v2));
                        kscVar.U();
                        arrayList.add(zqc.D(11, null));
                        kscVar.V();
                    }
                    if ((z0Var.getSelectedTab() >= 0 || a1Var.p2) && (!(z0Var.getSelectedTone() instanceof t0) || TextUtils.equals(a1Var.w2.getText().toString(), a1Var.E2))) {
                        arrayList.add(vmc.j(7, on6.M0(2131754981, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        boolean d12 = a1Var.d1();
                        boolean z2 = a1Var.W1;
                        if (d12) {
                            if (z2 || (richMessage2 = a1Var.Y1) == null) {
                                richMessage2 = a1Var.S1;
                            }
                            i2 = a1Var.f1(8, richMessage2, z2);
                        } else {
                            i2 = zmc.i(z2 ? 7 : 6, a1Var.X1, false, null, null, !z2 ? new b(a1Var, b4) : null);
                        }
                        arrayList.add(i2);
                    } else {
                        arrayList.add(vmc.j(5, on6.M0(2131754984, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        arrayList.add(a1Var.d1() ? a1Var.f1(6, a1Var.S1, false) : zmc.i(a1Var.W1 ? 7 : 6, a1Var.R1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList.add(vmc.i(3, on6.M0(2131754984, null), null, null, null));
                    arrayList.add(a1Var.d1() ? a1Var.f1(4, a1Var.S1, false) : zmc.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b2), null, null));
                    arrayList.add(vmc.i(5, on6.M0(2131754981, null), null, null, null));
                    boolean d13 = a1Var.d1();
                    boolean z3 = a1Var.Z1;
                    if (d13) {
                        if (z3 || (richMessage = a1Var.b2) == null) {
                            richMessage = a1Var.S1;
                        }
                        i = a1Var.f1(6, richMessage, z3);
                    } else {
                        i = zmc.i(z3 ? 7 : 6, a1Var.a2, false, null, null, !z3 ? new b(a1Var, b4) : null);
                    }
                    arrayList.add(i);
                }
                kscVar.U();
                if (a1Var.c1()) {
                    arrayList.add(zqc.D(21, null));
                    kscVar.V();
                    arrayList.add(zqc.j(20, a1Var.R2));
                    kscVar.U();
                    arrayList.add(zqc.D(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList.add(zqc.E(null));
                    break;
                }
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                ksc kscVar2 = (ksc) obj2;
                kscVar2.J = true;
                arrayList2.add(zqc.E(null));
                FrameLayout frameLayout = e0Var.U1;
                zqc zqcVar = new zqc(-4);
                zqcVar.c = frameLayout;
                zqcVar.A = -1;
                zqcVar.e = true;
                arrayList2.add(zqcVar);
                arrayList2.add(zqc.E(null));
                arrayList2.add(zqc.m(e0Var.V1));
                arrayList2.add(zqc.F(cm.M(1.0f)));
                arrayList2.add(zqc.m(e0Var.W1));
                arrayList2.add(zqc.F(cm.M(24.0f)));
                TL_aicompose.AiComposeTone aiComposeTone = e0Var.R1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    TL_aicompose.aiComposeToneExample aicomposetoneexample = e0Var.c2[e0Var.b2];
                    kscVar2.V();
                    arrayList2.add(vmc.j(3, on6.M0(2131754998, null), null, null, null, false, null, new a0(e0Var, b5)));
                    arrayList2.add(zmc.i(4, aicomposetoneexample == null ? e0.U0() : ug7.h0(aicomposetoneexample.from, false), false, null, null, null));
                    arrayList2.add(vmc.i(5, on6.M0(2131755001, null), null, null, null));
                    arrayList2.add(zmc.i(6, aicomposetoneexample == null ? e0.U0() : ug7.h0(aicomposetoneexample.to, false), false, null, null, null));
                    kscVar2.U();
                    TLRPC.User X1 = tL_aiComposeTone.author_id != 0 ? ep7.s1(e0Var.a).X1(Long.valueOf(tL_aiComposeTone.author_id)) : null;
                    String p = muc.p(X1);
                    int i5 = tL_aiComposeTone.installs_count;
                    if (X1 != null) {
                        arrayList2.add(zqc.E(cm.P2((i5 > 0 ? on6.G(i5, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? on6.a0(null, null, 2131754996, muc.r(X1)) : on6.a0(null, null, 2131754996, y40.i("@", p))), j6c.Rc, e0Var.K0, new fi2(e0Var, tL_aiComposeTone, (byte) 16), false)));
                    } else if (i5 > 0) {
                        arrayList2.add(zqc.E(on6.G(i5, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList2.add(zqc.F(cm.M(32.0f)));
                break;
            case 2:
                r0 r0Var = (r0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                arrayList3.add(zqc.E(null));
                arrayList3.add(zqc.m(r0Var.R1));
                arrayList3.add(zqc.E(null));
                arrayList3.add(zqc.k(r0Var.U1));
                arrayList3.add(zqc.E(null));
                arrayList3.add(zqc.k(r0Var.V1));
                arrayList3.add(zqc.E(null));
                if (r0Var.d2 != null) {
                    zqc e = zqc.e(1, on6.M0(2131754995, null));
                    e.s = true;
                    arrayList3.add(e);
                    arrayList3.add(zqc.E(null));
                }
                arrayList3.add(zqc.m(r0Var.W1));
                break;
            case 3:
                p5 p5Var = (p5) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                List<TL_stars.TL_StarGiftAuctionAcquiredGift> list = p5Var.R1;
                if (list != null) {
                    for (TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift : list) {
                        e45 e45Var = p5Var.S1;
                        s sVar = new s(p5Var, tL_StarGiftAuctionAcquiredGift, b3);
                        int i6 = n5.b;
                        zqc M = zqc.M(n5.class);
                        M.H = tL_StarGiftAuctionAcquiredGift;
                        M.I = e45Var;
                        M.E = sVar;
                        arrayList4.add(M);
                    }
                    arrayList4.add(zqc.F(cm.M(16.0f)));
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
                    arrayList5.add(zqc.k(ibVar.d));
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
                    arrayList5.add(zqc.k(ibVar.w));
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
                                    wt wtVar = ibVar2.Q;
                                    if (wtVar != null) {
                                        wtVar.a(str5);
                                        break;
                                    }
                                    break;
                                default:
                                    wt wtVar2 = ibVar2.Q;
                                    if (wtVar2 != null) {
                                        wtVar2.a(str5);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    int i10 = ab.b;
                    zqc M2 = zqc.M(ab.class);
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
                    arrayList5.add(zqc.t(on6.M0(2131742331, null), on6.M0(2131742335, null), new j1(ibVar, (byte) 5)));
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
                                        wt wtVar = ibVar2.Q;
                                        if (wtVar != null) {
                                            wtVar.a(str52);
                                            break;
                                        }
                                        break;
                                    default:
                                        wt wtVar2 = ibVar2.Q;
                                        if (wtVar2 != null) {
                                            wtVar2.a(str52);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        int i12 = ab.b;
                        zqc M3 = zqc.M(ab.class);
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
                        arrayList5.add(zqc.s(on6.M0(2131742332, null)));
                        while (b6 < arrayList9.size()) {
                            ug7 ug7Var = (ug7) arrayList9.get(b6);
                            if (!TextUtils.isEmpty(ib.a(ug7Var))) {
                                int i13 = eb.b;
                                zqc M4 = zqc.M(eb.class);
                                M4.A = 3;
                                M4.r = true;
                                M4.I = ug7Var;
                                arrayList5.add(M4);
                            }
                            b6++;
                        }
                        if (!gbVar.f) {
                            arrayList5.add(zqc.q(arrayList5.size(), 32));
                            arrayList5.add(zqc.q(arrayList5.size(), 32));
                            arrayList5.add(zqc.q(arrayList5.size(), 32));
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
                    arrayList10.add(zqc.E(null));
                    arrayList10.add(zqc.v(on6.M0(2131750961, null)));
                    zqc B = zqc.B(mbVar.T0(0), on6.M0(z8 ? 2131750940 : 2131750938, null), 2);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.S1;
                    B.N(tL_channelAdminLogEventsFilter.promote || tL_channelAdminLogEventsFilter.demote || (z8 && (tL_channelAdminLogEventsFilter.kick || tL_channelAdminLogEventsFilter.ban || tL_channelAdminLogEventsFilter.unkick || tL_channelAdminLogEventsFilter.unban)) || tL_channelAdminLogEventsFilter.invite || tL_channelAdminLogEventsFilter.join || tL_channelAdminLogEventsFilter.leave || tL_channelAdminLogEventsFilter.edit_rank);
                    B.f = !mbVar.X1;
                    B.E = new lb(mbVar, b6, b6);
                    arrayList10.add(B);
                    if (mbVar.X1) {
                        zqc A = zqc.A(3, on6.M0(2131750943, null));
                        A.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.S1;
                        A.N(tL_channelAdminLogEventsFilter2.promote || tL_channelAdminLogEventsFilter2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            zqc A2 = zqc.A(4, on6.M0(2131750946, null));
                            A2.i = 1;
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = mbVar.S1;
                            A2.N(tL_channelAdminLogEventsFilter3.kick || tL_channelAdminLogEventsFilter3.ban || tL_channelAdminLogEventsFilter3.unkick || tL_channelAdminLogEventsFilter3.unban);
                            arrayList10.add(A2);
                        }
                        zqc A3 = zqc.A(5, on6.M0(z8 ? 2131750947 : 2131750945, null));
                        A3.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = mbVar.S1;
                        A3.N(tL_channelAdminLogEventsFilter4.invite || tL_channelAdminLogEventsFilter4.join);
                        arrayList10.add(A3);
                        zqc A4 = zqc.A(6, on6.M0(z8 ? 2131750951 : 2131750950, null));
                        A4.i = 1;
                        A4.N(mbVar.S1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            zqc A5 = zqc.A(7, on6.M0(2131750949, null));
                            A5.i = 1;
                            A5.N(mbVar.S1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    zqc B2 = zqc.B(mbVar.T0(1), on6.M0(z8 ? 2131750941 : 2131750942, null), 8);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = mbVar.S1;
                    B2.N(tL_channelAdminLogEventsFilter5.info || tL_channelAdminLogEventsFilter5.settings || tL_channelAdminLogEventsFilter5.invites || tL_channelAdminLogEventsFilter5.group_call);
                    B2.f = !mbVar.Y1;
                    B2.E = new lb(mbVar, b5, b6);
                    arrayList10.add(B2);
                    if (mbVar.Y1) {
                        zqc A6 = zqc.A(9, on6.M0(z8 ? 2131750954 : 2131750957, null));
                        A6.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = mbVar.S1;
                        A6.N(tL_channelAdminLogEventsFilter6.info || tL_channelAdminLogEventsFilter6.settings);
                        arrayList10.add(A6);
                        zqc A7 = zqc.A(10, on6.M0(2131750953, null));
                        A7.i = 1;
                        A7.N(mbVar.S1.invites);
                        arrayList10.add(A7);
                        zqc A8 = zqc.A(11, on6.M0(2131750958, null));
                        A8.i = 1;
                        A8.N(mbVar.S1.group_call);
                        arrayList10.add(A8);
                    }
                    zqc B3 = zqc.B(mbVar.T0(2), on6.M0(2131750939, null), 12);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = mbVar.S1;
                    B3.N(tL_channelAdminLogEventsFilter7.delete || tL_channelAdminLogEventsFilter7.edit || tL_channelAdminLogEventsFilter7.pinned);
                    B3.f = !mbVar.Z1;
                    B3.E = new lb(mbVar, i4, b6);
                    arrayList10.add(B3);
                    if (mbVar.Z1) {
                        zqc A9 = zqc.A(13, on6.M0(2131750956, null));
                        A9.i = 1;
                        A9.N(mbVar.S1.delete);
                        arrayList10.add(A9);
                        zqc A10 = zqc.A(14, on6.M0(2131750955, null));
                        A10.i = 1;
                        A10.N(mbVar.S1.edit);
                        arrayList10.add(A10);
                        zqc A11 = zqc.A(15, on6.M0(2131750944, null));
                        A11.i = 1;
                        A11.N(mbVar.S1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(zqc.E(null));
                    arrayList10.add(zqc.v(on6.M0(2131750960, null)));
                    zqc A12 = zqc.A(16, on6.M0(2131750959, null));
                    cu6 cu6Var = mbVar.U1;
                    int m = cu6Var == null ? 0 : cu6Var.m();
                    ArrayList arrayList11 = mbVar.T1;
                    A12.N(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (mbVar.T1 != null) {
                        for (int i14 = 0; i14 < mbVar.T1.size(); i14++) {
                            long n = gl3.n(((TLRPC.ChannelParticipant) mbVar.T1.get(i14)).peer);
                            TLRPC.User X12 = ep7.s1(mbVar.a).X1(Long.valueOf(n));
                            zqc zqcVar2 = new zqc(37);
                            zqcVar2.d = (-1) - i14;
                            zqcVar2.H = X12;
                            zqcVar2.i = 1;
                            cu6 cu6Var2 = mbVar.U1;
                            zqcVar2.N(cu6Var2 != null && cu6Var2.d(n));
                            arrayList10.add(zqcVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((fc) this.b).L0((ArrayList) obj, (ksc) obj2);
                break;
            case 8:
                ai2 ai2Var = (ai2) this.b;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null) {
                    ai2Var.a(ug7.h0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (tL_error == null) {
                        tL_error = new TLRPC.TL_error();
                    }
                    ai2Var.a(null, tL_error);
                    break;
                }
            case 9:
                uc ucVar = (uc) this.b;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                ArrayList arrayList12 = ucVar.b;
                ucVar.f = -1;
                ucVar.g = System.currentTimeMillis();
                if (tones instanceof TL_aicompose.TL_tones) {
                    ep7.s1(ucVar.a).k4(tones.users, false);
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
                arrayList13.add(((k00) this.b).S1);
                arrayList13.add(zqc.F(cm.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(zqc.j(-1, ((v00) this.b).T1));
                break;
            case 12:
                ((ArrayList) obj).add(zqc.j(-1, ((c10) this.b).T1));
                break;
            case 13:
                xd0 xd0Var = (xd0) this.b;
                xd0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                xd0Var.x = false;
                x95 x95Var = xd0Var.h;
                x95Var.c((Bitmap) obj2);
                um0.d(x95Var, xd0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xd0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((xe0) this.b).h0((ArrayList) obj, (ksc) obj2);
                break;
            case 15:
                ((uq0) this.b).g0((ArrayList) obj);
                break;
            case 16:
                ko koVar = (ko) this.b;
                String str6 = (String) obj;
                Long l = (Long) obj2;
                StringBuilder sb = new StringBuilder();
                if (l.longValue() > 0) {
                    sb.append("~");
                    sb.append(cm.j0(l.longValue(), false, false));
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
                            case v18.S /* 30 */:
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
                    sb.append(on6.M0(2131753960, null));
                }
                koVar.setText(sb);
                break;
            case 17:
                iu0 iu0Var = (iu0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(zqc.j(-1, iu0Var.U1));
                arrayList14.add(zqc.E(cm.V2(on6.a0(null, null, 2131752955, iu0Var.S1))));
                break;
            case 18:
                wu0 wu0Var = (wu0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = wu0Var.b;
                int size2 = arrayList16.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj4 = arrayList16.get(i15);
                    i15++;
                    int i16 = ygb.b;
                    zqc M5 = zqc.M(ygb.class);
                    M5.H = (TL_stars.StarsTransaction) obj4;
                    M5.r = true;
                    arrayList15.add(M5);
                }
                if (wu0Var.h) {
                    arrayList15.add(zqc.e(-1, on6.M0(2131745655, null)));
                    break;
                } else if (!wu0Var.f) {
                    for (int i17 = 0; i17 < 3; i17++) {
                        arrayList15.add(zqc.q(i17, 7));
                    }
                    break;
                }
                break;
            case 19:
                ty0 ty0Var = (ty0) this.b;
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) obj;
                if (((TLRPC.TL_error) obj2) == null && (tkdVar = ty0Var.A0) != null) {
                    tkdVar.a(tL_webViewResultUrl);
                    ty0Var.s();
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
                Utilities.i.b(new hq1((String) obj, (String[]) this.b, (rvc) obj2, b));
                break;
        }
    }
}
