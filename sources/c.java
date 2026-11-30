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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        ccc cccVar;
        h41 h41Var = (h41) this.b;
        h41Var.M.dismiss();
        h41Var.E = (String) obj;
        h41Var.F = (TLRPC.InputDocument) obj2;
        h41Var.x = false;
        gl.r(h41Var.e);
        h41Var.n.setSticker(h41Var.E);
        h41Var.e0(true);
        va vaVar = h41Var.a;
        if (vaVar == null || (cccVar = vaVar.g3) == null) {
            return;
        }
        cccVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        k91 k91Var = (k91) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = k91Var.G.isEmpty();
        ArrayList arrayList2 = k91Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            tac c = tac.c(1, R.drawable.menu_call_create, sc6.M0(2131749236, null));
            c.r = true;
            arrayList.add(c);
            if (!k91Var.getUserConfig().X && !k91Var.getMessagesController().E3()) {
                tac c2 = tac.c(2, R.drawable.menu_add_tab_24, sc6.M0(2131749207, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(tac.C(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = k91Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = k91Var.getMessagesController().M0(l)) != null) {
                    m81 m81Var = new m81(k91Var, objArr == true ? 1 : 0);
                    int i3 = i91.b;
                    tac K = tac.K(i91.class);
                    K.H = M0;
                    K.E = m81Var;
                    arrayList.add(K);
                }
            }
            arrayList.add(tac.C(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            h91 h91Var = (h91) obj4;
            t tVar = new t(k91Var, h91Var, (byte) 29);
            int i4 = f91.b;
            tac K2 = tac.K(f91.class);
            K2.H = h91Var;
            K2.E = tVar;
            K2.L(k91Var.d0(h91Var.c));
            arrayList.add(K2);
        }
        if (k91Var.F) {
            return;
        }
        arrayList.add(tac.q(-1, 8));
        arrayList.add(tac.q(-2, 8));
        arrayList.add(tac.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        sb1 sb1Var = (sb1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = sb1Var.J;
        RectF rectF = sb1Var.z0;
        mb1 mb1Var = sb1Var.f;
        if (!sb1Var.g()) {
            Paint c = sb1Var.Q.c(1.0f);
            mb1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            hu3 editText = mb1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), ep7.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (sb1Var.H == null) {
            runnable.run();
            return;
        }
        canvas.translate(-mb1Var.getEditText().q0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, sb1Var.H.getWidth(), sb1Var.H.getHeight(), ep7.d4, 31);
        rectF.set(0.0f, 1.0f, sb1Var.H.getWidth(), sb1Var.H.getHeight() - 1);
        sb1Var.h(sb1Var.Q, canvas, rectF, 0.0f, true, (-mb1Var.getX()) - r13.getPaddingLeft(), ((-mb1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(ep7.u2);
        canvas.drawBitmap(sb1Var.H, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((pg1) this.b).C0((ArrayList) obj, (ccc) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        w3b w3bVar;
        kj1 kj1Var = (kj1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kj1Var.R0 = -1;
        TLRPC.Chat M0 = ce7.s1(kj1Var.o0).M0(Long.valueOf(-kj1Var.p0));
        TLRPC.ChatFull N0 = ce7.s1(kj1Var.o0).N0(-kj1Var.p0);
        int i = N0 != null ? N0.stats_dc : -1;
        if (kj1Var.b1) {
            arrayList.add(tac.g(kj1Var.s0));
            w3b w3bVar2 = kj1Var.l1;
            if (w3bVar2 != null && !w3bVar2.l) {
                arrayList.add(tac.h(5, i, w3bVar2));
                arrayList.add(tac.B(-1, null));
            }
            w3b w3bVar3 = kj1Var.m1;
            if (w3bVar3 != null && !w3bVar3.l) {
                arrayList.add(tac.h(2, i, w3bVar3));
                arrayList.add(tac.B(-2, null));
            }
        }
        if (kj1Var.c1 && (w3bVar = kj1Var.n1) != null && !w3bVar.l) {
            arrayList.add(tac.h(2, i, w3bVar));
            arrayList.add(tac.B(-3, null));
        }
        if (kj1Var.o1) {
            arrayList.add(tac.b(sc6.M0(2131748131, null)));
            arrayList.add(tac.v(kj1Var.p1));
            arrayList.add(tac.v(kj1Var.q1));
            arrayList.add(tac.v(kj1Var.r1));
            arrayList.add(tac.B(-4, kj1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (kj1Var.b1) {
                arrayList.add(tac.b(sc6.M0(2131748152, null)));
                arrayList.add(tac.k(kj1Var.w0));
                arrayList.add(tac.B(-5, kj1Var.t0));
                int f = ce7.s1(kj1Var.o0).l4.b2.f();
                String M02 = sc6.M0(2131748111, null);
                boolean z = false;
                int i2 = kj1Var.r0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    fn2 fn2Var = new fn2(0, new gc(i2, null, context, false));
                    fn2Var.s = gl.M(1.0f);
                    spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                tac i3 = tac.i(1, M02);
                if (kj1Var.r0 >= f && kj1Var.j1) {
                    z = true;
                }
                i3.L(z);
                arrayList.add(i3);
                arrayList.add(tac.B(-8, sc6.M0(2131748110, null)));
            }
            if (kj1Var.c1) {
                arrayList.add(tac.b(sc6.M0(2131748119, null)));
                arrayList.add(tac.j(3, kj1Var.C0));
                arrayList.add(tac.B(-6, kj1Var.v0));
            }
        }
        if (fd2.V(ce7.s1(kj1Var.o0).M0(Long.valueOf(-kj1Var.p0))) && ce7.s1(kj1Var.o0).l4.K2.f) {
            arrayList.add(xb.i(4, pqb.v0(pqb.lk, kj1Var.n0), m92.Z(sc6.M0(2131752441, null)), sc6.M0(2131752442, null)));
            arrayList.add(tac.B(-7, null));
        }
        if (!kj1Var.a1.a()) {
            arrayList.add(tac.B(-10, null));
        } else {
            kj1Var.R0 = arrayList.size();
            arrayList.add(tac.n(kj1Var.T0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        ej1 ej1Var = (ej1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        gj1 gj1Var = ej1Var.f;
        int i = ej1Var.d;
        int i2 = gj1.y;
        ArrayList arrayList2 = i == 0 ? gj1Var.r : gj1Var.n;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = v1b.b;
            tac K = tac.K(v1b.class);
            K.H = (TL_stars.StarsTransaction) obj3;
            K.r = true;
            arrayList.add(K);
        }
        if (TextUtils.isEmpty(i == 0 ? gj1Var.s : gj1Var.h)) {
            return;
        }
        arrayList.add(tac.q(arrayList.size(), 7));
        arrayList.add(tac.q(arrayList.size(), 7));
        arrayList.add(tac.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).y0((Canvas) obj, (yec) obj2);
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
        ccc cccVar;
        String str2;
        CharSequence charSequence;
        ip6 ip6Var;
        c22 c22Var = (c22) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar2 = (ccc) obj2;
        boolean z2 = c22Var.Q;
        ArrayList arrayList2 = c22Var.N;
        xd7 xd7Var = c22Var.K;
        ArrayList arrayList3 = c22Var.L;
        HashSet hashSet = c22Var.J;
        ArrayList arrayList4 = c22Var.M;
        arrayList.add(tac.E(-100, gl.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(c22Var.E)) {
            cccVar2.V();
            for (int i = 0; i < c22Var.I.size(); i++) {
                ip6 ip6Var2 = (ip6) c22Var.I.get(i);
                ip6Var2.e.J5(null, true);
                tac i2 = hha.i(ip6Var2, new u12(c22Var, b));
                i2.L(hashSet.contains(ip6Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (c22Var.H) {
                arrayList.add(tac.q(11, 4));
                arrayList.add(tac.q(12, 4));
                arrayList.add(tac.q(13, 4));
            }
            cccVar2.U();
            if (xd7Var != null) {
                ArrayList arrayList5 = xd7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        ip6Var = new ip6();
                        arrayList3.add(ip6Var);
                    } else {
                        ip6Var = (ip6) arrayList3.get(i3);
                    }
                    if (ip6Var.e != arrayList5.get(i3)) {
                        c22Var.m0--;
                        ip6Var.e = (y57) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (xd7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(tac.B(-98, null));
                }
                cccVar2.V();
                arrayList.add(tac.t(45, sc6.M0(2131753889, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    ip6 ip6Var3 = (ip6) arrayList3.get(i4);
                    tac i5 = hha.i(ip6Var3, new u12(c22Var, (byte) 0));
                    i5.L(hashSet.contains(ip6Var3));
                    arrayList.add(i5);
                }
                if (xd7Var.f) {
                    arrayList.add(tac.q(41, 4));
                    arrayList.add(tac.q(42, 4));
                    arrayList.add(tac.q(43, 4));
                }
                if (!xd7Var.f && !xd7Var.e) {
                    tac c = tac.c(c22Var.S, R.drawable.arrow_more, sc6.M0(2131745059, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                cccVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || c22Var.V >= 0 || c22Var.a0)) {
                if (arrayList.size() > size) {
                    arrayList.add(tac.B(-98, null));
                }
                cccVar2.V();
                arrayList.add(tac.t(((c22Var.V >= 0 || c22Var.a0) && arrayList4.isEmpty()) ? 25 : 20, sc6.M0(2131753892, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    ip6 ip6Var4 = (ip6) arrayList4.get(i6);
                    ip6Var4.e.J5(c22Var.E, true);
                    tac i7 = hha.i(ip6Var4, new u12(c22Var, (byte) 0));
                    i7.L(hashSet.contains(ip6Var4));
                    arrayList.add(i7);
                }
                if (c22Var.V >= 0 || c22Var.a0) {
                    arrayList.add(tac.q(21, 4));
                    arrayList.add(tac.q(22, 4));
                    arrayList.add(tac.q(23, 4));
                }
                if (c22Var.d0) {
                    tac c2 = tac.c(z2 ? 1 : 0, R.drawable.arrow_more, sc6.M0(2131745059, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                cccVar2.U();
            }
        } else {
            String lowerCase = c22Var.E.toLowerCase();
            String J3 = gl.J3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < c22Var.I.size()) {
                ip6 ip6Var5 = (ip6) c22Var.I.get(i8);
                String str3 = ip6Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String J32 = gl.J3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || ck9.t(" ", lowerCase, lowerCase2) || J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                        z = true;
                        str = ip6Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            cccVar = cccVar2;
                            String J33 = gl.J3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || ck9.t(" ", lowerCase, lowerCase3) || J33.startsWith(J3) || J33.contains(" ".concat(J3));
                        } else {
                            cccVar = cccVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(tac.B(-97, null));
                                } else {
                                    str2 = null;
                                }
                                cccVar.V();
                                arrayList.add(tac.t(10, sc6.M0(2131753890, str2)));
                                z6 = true;
                            }
                            ip6Var5.e.J5(c22Var.E, true);
                            tac i9 = hha.i(ip6Var5, new u12(c22Var, (byte) 0));
                            i9.L(hashSet.contains(ip6Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        cccVar2 = cccVar;
                    }
                }
                z = false;
                str = ip6Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                cccVar2 = cccVar;
            }
            ccc cccVar3 = cccVar2;
            cccVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || c22Var.V >= 0 || c22Var.a0)) {
                if (arrayList.size() > size) {
                    arrayList.add(tac.B(-98, null));
                }
                cccVar3.V();
                arrayList.add(tac.t(((c22Var.V >= 0 || c22Var.a0) && arrayList4.isEmpty()) ? 25 : 20, sc6.M0(2131753892, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    ip6 ip6Var6 = (ip6) arrayList4.get(i10);
                    ip6Var6.e.J5(c22Var.E, true);
                    tac i11 = hha.i(ip6Var6, new u12(c22Var, (byte) 0));
                    i11.L(hashSet.contains(ip6Var6));
                    arrayList.add(i11);
                }
                if (c22Var.V >= 0 || c22Var.a0) {
                    arrayList.add(tac.q(21, 4));
                    arrayList.add(tac.q(22, 4));
                    arrayList.add(tac.q(23, 4));
                }
                if (c22Var.d0) {
                    tac c3 = tac.c(z2 ? 1 : 0, R.drawable.arrow_more, sc6.M0(2131745059, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                cccVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || c22Var.e0 >= 0 || c22Var.n0)) {
                if (arrayList.size() > size) {
                    arrayList.add(tac.B(-96, null));
                }
                cccVar3.V();
                arrayList.add(tac.t(((c22Var.e0 >= 0 || c22Var.n0) && arrayList2.isEmpty()) ? 35 : 30, sc6.M0(2131753891, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    ip6 ip6Var7 = (ip6) arrayList2.get(i12);
                    ip6Var7.e.J5(c22Var.E, true);
                    tac i13 = hha.i(ip6Var7, new u12(c22Var, (byte) 0));
                    i13.L(hashSet.contains(ip6Var7));
                    arrayList.add(i13);
                }
                if (c22Var.e0 >= 0 || c22Var.n0) {
                    arrayList.add(tac.q(31, 4));
                    arrayList.add(tac.q(32, 4));
                    arrayList.add(tac.q(33, 4));
                }
                if (c22Var.h0) {
                    tac c4 = tac.c(c22Var.R, R.drawable.arrow_more, sc6.M0(2131745059, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                cccVar3.U();
            }
        }
        if (arrayList.size() > size || c22Var.H) {
            charSequence = null;
        } else if (TextUtils.isEmpty(c22Var.E)) {
            charSequence = null;
            arrayList.add(a22.i(sc6.M0(2131747967, null), sc6.M0(2131747968, null)));
        } else {
            charSequence = null;
            arrayList.add(a22.i(gl.T2(sc6.a0(null, null, c22Var.E.length() >= 3 ? 2131747964 : 2131747965, c22Var.E)), sc6.M0(2131747966, null)));
        }
        arrayList.add(tac.B(-99, charSequence));
    }

    private final void j(Object obj, Object obj2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.t1;
        ((Runnable) obj2).run();
        chatAttachAlertPhotoLayout.setStarsPrice(((Long) obj).longValue());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x02d3, code lost:
    
        if (r1.equals("application/vnd.ms-fontobject") == false) goto L172;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0908  */
    @Override // zec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        tac i;
        TL_iv.RichMessage richMessage;
        tac i2;
        TL_iv.RichMessage richMessage2;
        String substring;
        String str2;
        tac i3;
        TL_iv.RichMessage richMessage3;
        String substring2;
        String substring3;
        ArrayList arrayList;
        cb cbVar;
        int size;
        int i4;
        int i5;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        d2d d2dVar;
        int i6 = 2;
        str = "";
        byte b = 16;
        byte b2 = 4;
        char c = 3;
        byte b3 = 7;
        final byte b4 = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                b1 b1Var = (b1) this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                ccc cccVar = (ccc) obj2;
                boolean[] zArr = b1Var.k2;
                boolean[] zArr2 = b1Var.l2;
                a1 a1Var = b1Var.u2;
                arrayList2.add(tac.C(null));
                arrayList2.add(tac.m(b1Var.s2));
                arrayList2.add(tac.C(null));
                cccVar.G = true;
                cccVar.V();
                a1 a1Var2 = b1Var.t2;
                int selectedTab = a1Var2 != null ? a1Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = b1Var.m2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList2.add(m6c.i(3, sc6.M0(2131754983, null), null, null, null));
                    } else {
                        String K0 = i6c.K0(b1Var.m2, null, zArr2);
                        String M0 = sc6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            K0 = i6c.F0(K0);
                        }
                        arrayList2.add(m6c.i(3, substring2, K0, substring3, null));
                    }
                    arrayList2.add(b1Var.j1() ? b1Var.l1(4, b1Var.T1, false) : q6c.i(4, b1Var.S1, b1Var.R2, new b(b1Var, b2), null, null));
                    String K02 = i6c.K0(b1Var.n2, zArr, null);
                    String M02 = sc6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        K02 = i6c.F0(K02);
                    }
                    StringBuilder r = me4.r(K02);
                    r.append(b1Var.o2 != null ? b00.k(new StringBuilder(" ("), b1Var.o2, ")") : "");
                    arrayList2.add(m6c.j(5, str2, r.toString(), substring, new b(b1Var, (byte) 5), b1Var.q2, new b(b1Var, (byte) 6), null));
                    boolean j1 = b1Var.j1();
                    boolean z = b1Var.U1;
                    if (j1) {
                        if (z || (richMessage3 = b1Var.W1) == null) {
                            richMessage3 = b1Var.T1;
                        }
                        i3 = b1Var.l1(6, richMessage3, z);
                    } else {
                        i3 = q6c.i(z ? 7 : 6, b1Var.V1, false, null, null, !z ? new b(b1Var, b3) : null);
                    }
                    arrayList2.add(i3);
                } else if (selectedTab == 1) {
                    arrayList2.add(tac.k(a1Var));
                    if (a1Var.getSelectedTone() instanceof u0) {
                        arrayList2.add(tac.j(10, b1Var.w2));
                        cccVar.U();
                        arrayList2.add(tac.B(11, null));
                        cccVar.V();
                    }
                    if ((a1Var.getSelectedTab() >= 0 || b1Var.q2) && (!(a1Var.getSelectedTone() instanceof u0) || TextUtils.equals(b1Var.x2.getText().toString(), b1Var.F2))) {
                        arrayList2.add(m6c.j(7, sc6.M0(2131754981, null), null, null, null, b1Var.q2, new b(b1Var, (byte) 6), null));
                        boolean j12 = b1Var.j1();
                        boolean z2 = b1Var.X1;
                        if (j12) {
                            if (z2 || (richMessage2 = b1Var.Z1) == null) {
                                richMessage2 = b1Var.T1;
                            }
                            i2 = b1Var.l1(8, richMessage2, z2);
                        } else {
                            i2 = q6c.i(z2 ? 7 : 6, b1Var.Y1, false, null, null, !z2 ? new b(b1Var, b3) : null);
                        }
                        arrayList2.add(i2);
                    } else {
                        arrayList2.add(m6c.j(5, sc6.M0(2131754984, null), null, null, null, b1Var.q2, new b(b1Var, (byte) 6), null));
                        arrayList2.add(b1Var.j1() ? b1Var.l1(6, b1Var.T1, false) : q6c.i(b1Var.X1 ? 7 : 6, b1Var.S1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList2.add(m6c.i(3, sc6.M0(2131754984, null), null, null, null));
                    arrayList2.add(b1Var.j1() ? b1Var.l1(4, b1Var.T1, false) : q6c.i(4, b1Var.S1, b1Var.R2, new b(b1Var, b2), null, null));
                    arrayList2.add(m6c.i(5, sc6.M0(2131754981, null), null, null, null));
                    boolean j13 = b1Var.j1();
                    boolean z3 = b1Var.a2;
                    if (j13) {
                        if (z3 || (richMessage = b1Var.c2) == null) {
                            richMessage = b1Var.T1;
                        }
                        i = b1Var.l1(6, richMessage, z3);
                    } else {
                        i = q6c.i(z3 ? 7 : 6, b1Var.b2, false, null, null, !z3 ? new b(b1Var, b3) : null);
                    }
                    arrayList2.add(i);
                }
                cccVar.U();
                if (b1Var.i1()) {
                    arrayList2.add(tac.B(21, null));
                    cccVar.V();
                    arrayList2.add(tac.j(20, b1Var.S2));
                    cccVar.U();
                    arrayList2.add(tac.B(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList2.add(tac.C(null));
                    break;
                }
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                ccc cccVar2 = (ccc) obj2;
                cccVar2.G = true;
                arrayList3.add(tac.C(null));
                FrameLayout frameLayout = f0Var.V1;
                tac tacVar = new tac(-4);
                tacVar.c = frameLayout;
                tacVar.A = -1;
                tacVar.e = true;
                arrayList3.add(tacVar);
                arrayList3.add(tac.C(null));
                arrayList3.add(tac.m(f0Var.W1));
                arrayList3.add(tac.D(gl.M(1.0f)));
                arrayList3.add(tac.m(f0Var.X1));
                arrayList3.add(tac.D(gl.M(24.0f)));
                TL_aicompose.AiComposeTone aiComposeTone = f0Var.S1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    TL_aicompose.aiComposeToneExample aicomposetoneexample = f0Var.d2[f0Var.c2];
                    cccVar2.V();
                    arrayList3.add(m6c.j(3, sc6.M0(2131754998, null), null, null, null, false, null, new b0(f0Var, b4)));
                    arrayList3.add(q6c.i(4, aicomposetoneexample == null ? f0.a1() : y57.h0(aicomposetoneexample.from, false), false, null, null, null));
                    arrayList3.add(m6c.i(5, sc6.M0(2131755001, null), null, null, null));
                    arrayList3.add(q6c.i(6, aicomposetoneexample == null ? f0.a1() : y57.h0(aicomposetoneexample.to, false), false, null, null, null));
                    cccVar2.U();
                    TLRPC.User X1 = tL_aiComposeTone.author_id != 0 ? ce7.s1(f0Var.a).X1(Long.valueOf(tL_aiComposeTone.author_id)) : null;
                    String p = cec.p(X1);
                    int i7 = tL_aiComposeTone.installs_count;
                    if (X1 != null) {
                        arrayList3.add(tac.C(gl.N2((i7 > 0 ? sc6.G(i7, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? sc6.a0(null, null, 2131754996, cec.r(X1)) : sc6.a0(null, null, 2131754996, b00.i("@", p))), pqb.Xc, f0Var.J0, new ef2(f0Var, tL_aiComposeTone, (byte) 16), false)));
                    } else if (i7 > 0) {
                        arrayList3.add(tac.C(sc6.G(i7, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList3.add(tac.D(gl.M(32.0f)));
                break;
            case 2:
                s0 s0Var = (s0) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                arrayList4.add(tac.C(null));
                arrayList4.add(tac.m(s0Var.S1));
                arrayList4.add(tac.C(null));
                arrayList4.add(tac.k(s0Var.V1));
                arrayList4.add(tac.C(null));
                arrayList4.add(tac.k(s0Var.W1));
                arrayList4.add(tac.C(null));
                if (s0Var.e2 != null) {
                    tac e = tac.e(1, sc6.M0(2131754995, null));
                    e.s = true;
                    arrayList4.add(e);
                    arrayList4.add(tac.C(null));
                }
                arrayList4.add(tac.m(s0Var.X1));
                break;
            case 3:
                p5 p5Var = (p5) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                List<TL_stars.TL_StarGiftAuctionAcquiredGift> list = p5Var.S1;
                if (list != null) {
                    for (TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift : list) {
                        hw4 hw4Var = p5Var.T1;
                        t tVar = new t(p5Var, tL_StarGiftAuctionAcquiredGift, (byte) 3);
                        int i8 = n5.b;
                        tac K = tac.K(n5.class);
                        K.H = tL_StarGiftAuctionAcquiredGift;
                        K.I = hw4Var;
                        K.E = tVar;
                        arrayList5.add(K);
                    }
                    arrayList5.add(tac.D(gl.M(16.0f)));
                    break;
                }
                break;
            case 4:
                ((ArrayList) obj).add(((j9) this.b).S1);
                break;
            case 5:
                final eb ebVar = (eb) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                cb cbVar2 = ebVar.E;
                ArrayList arrayList7 = ebVar.y;
                if (!ebVar.b && arrayList7.isEmpty()) {
                    arrayList6.add(tac.k(ebVar.d));
                }
                SharedPreferences sharedPreferences = ebVar.getContext().getSharedPreferences("webhistory", 0);
                ArrayList arrayList8 = new ArrayList();
                String string = sharedPreferences.getString("queries_json", null);
                if (string != null) {
                    try {
                        arrayList = new ArrayList();
                        JSONArray jSONArray = new JSONArray(string);
                        int i9 = 0;
                        while (i9 < jSONArray.length()) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i9);
                            cbVar = cbVar2;
                            try {
                                db dbVar = new db(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                                dbVar.c = jSONObject.optDouble("rank", 0.0d);
                                arrayList.add(dbVar);
                                i9++;
                                cbVar2 = cbVar;
                            } catch (Exception unused) {
                            }
                        }
                        cbVar = cbVar2;
                        Collections.sort(arrayList, new sa((byte) 0));
                        size = arrayList.size();
                        i4 = 0;
                    } catch (Exception unused2) {
                    }
                    while (i4 < size) {
                        Object obj3 = arrayList.get(i4);
                        i4++;
                        db dbVar2 = (db) obj3;
                        if (arrayList8.size() >= 20) {
                            arrayList7.size();
                            arrayList8.size();
                            if (!arrayList7.isEmpty()) {
                                arrayList6.add(tac.k(ebVar.w));
                            }
                            i5 = 0;
                            while (i5 < arrayList7.size()) {
                                final String str4 = (String) arrayList7.get(i5);
                                boolean z4 = i5 == 0;
                                boolean z5 = i5 == arrayList7.size() - 1;
                                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ua
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b6 = b5;
                                        String str5 = str4;
                                        eb ebVar2 = ebVar;
                                        switch (b6) {
                                            case 0:
                                                us usVar = ebVar2.N;
                                                if (usVar != null) {
                                                    usVar.a(str5);
                                                    break;
                                                }
                                                break;
                                            default:
                                                us usVar2 = ebVar2.N;
                                                if (usVar2 != null) {
                                                    usVar2.a(str5);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                int i10 = wa.b;
                                tac K2 = tac.K(wa.class);
                                K2.A = 1;
                                K2.m = str4;
                                K2.E = onClickListener;
                                K2.r = z4;
                                K2.s = z5;
                                K2.H = Boolean.TRUE;
                                K2.I = ebVar;
                                arrayList6.add(K2);
                                i5++;
                            }
                            if (!arrayList8.isEmpty()) {
                                arrayList6.add(tac.s(sc6.M0(2131742535, null), sc6.M0(2131742539, null), new k1(ebVar, (byte) 5)));
                                int i11 = 0;
                                while (i11 < arrayList8.size()) {
                                    final String str5 = (String) arrayList8.get(i11);
                                    boolean z6 = i11 == 0;
                                    boolean z7 = i11 == arrayList8.size() - 1;
                                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: ua
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b6 = b4;
                                            String str52 = str5;
                                            eb ebVar2 = ebVar;
                                            switch (b6) {
                                                case 0:
                                                    us usVar = ebVar2.N;
                                                    if (usVar != null) {
                                                        usVar.a(str52);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    us usVar2 = ebVar2.N;
                                                    if (usVar2 != null) {
                                                        usVar2.a(str52);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    int i12 = wa.b;
                                    tac K3 = tac.K(wa.class);
                                    K3.A = 0;
                                    K3.m = str5;
                                    K3.E = onClickListener2;
                                    K3.r = z6;
                                    K3.s = z7;
                                    K3.H = Boolean.TRUE;
                                    K3.I = ebVar;
                                    arrayList6.add(K3);
                                    i11++;
                                }
                            }
                            if (cbVar != null) {
                                cb cbVar3 = cbVar;
                                ArrayList arrayList9 = cbVar3.a;
                                if (!arrayList9.isEmpty()) {
                                    arrayList6.add(tac.r(sc6.M0(2131742536, null)));
                                    while (b5 < arrayList9.size()) {
                                        y57 y57Var = (y57) arrayList9.get(b5);
                                        if (!TextUtils.isEmpty(eb.a(y57Var))) {
                                            int i13 = ab.b;
                                            tac K4 = tac.K(ab.class);
                                            K4.A = 3;
                                            K4.r = true;
                                            K4.I = y57Var;
                                            arrayList6.add(K4);
                                        }
                                        b5++;
                                    }
                                    if (!cbVar3.f) {
                                        arrayList6.add(tac.q(arrayList6.size(), 32));
                                        arrayList6.add(tac.q(arrayList6.size(), 32));
                                        arrayList6.add(tac.q(arrayList6.size(), 32));
                                        break;
                                    }
                                }
                            }
                        } else {
                            arrayList8.add(dbVar2.a);
                        }
                    }
                    arrayList7.size();
                    arrayList8.size();
                    if (!arrayList7.isEmpty()) {
                    }
                    i5 = 0;
                    while (i5 < arrayList7.size()) {
                    }
                    if (!arrayList8.isEmpty()) {
                    }
                    if (cbVar != null) {
                    }
                }
                cbVar = cbVar2;
                arrayList7.size();
                arrayList8.size();
                if (!arrayList7.isEmpty()) {
                }
                i5 = 0;
                while (i5 < arrayList7.size()) {
                }
                if (!arrayList8.isEmpty()) {
                }
                if (cbVar != null) {
                }
                break;
            case 6:
                ib ibVar = (ib) this.b;
                ArrayList arrayList10 = (ArrayList) obj;
                boolean z8 = ibVar.W1;
                if (ibVar.T1 != null) {
                    arrayList10.add(tac.C(null));
                    arrayList10.add(tac.u(sc6.M0(2131750959, null)));
                    tac A = tac.A(ibVar.Z0(0), sc6.M0(z8 ? 2131750938 : 2131750936, null), 2);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = ibVar.T1;
                    A.L(tL_channelAdminLogEventsFilter.promote || tL_channelAdminLogEventsFilter.demote || (z8 && (tL_channelAdminLogEventsFilter.kick || tL_channelAdminLogEventsFilter.ban || tL_channelAdminLogEventsFilter.unkick || tL_channelAdminLogEventsFilter.unban)) || tL_channelAdminLogEventsFilter.invite || tL_channelAdminLogEventsFilter.join || tL_channelAdminLogEventsFilter.leave || tL_channelAdminLogEventsFilter.edit_rank);
                    A.f = !ibVar.Y1;
                    A.E = new hb(ibVar, b5, b5);
                    arrayList10.add(A);
                    if (ibVar.Y1) {
                        tac z9 = tac.z(3, sc6.M0(2131750941, null));
                        z9.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = ibVar.T1;
                        z9.L(tL_channelAdminLogEventsFilter2.promote || tL_channelAdminLogEventsFilter2.demote);
                        arrayList10.add(z9);
                        if (z8) {
                            tac z10 = tac.z(4, sc6.M0(2131750944, null));
                            z10.i = 1;
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = ibVar.T1;
                            z10.L(tL_channelAdminLogEventsFilter3.kick || tL_channelAdminLogEventsFilter3.ban || tL_channelAdminLogEventsFilter3.unkick || tL_channelAdminLogEventsFilter3.unban);
                            arrayList10.add(z10);
                        }
                        tac z11 = tac.z(5, sc6.M0(z8 ? 2131750945 : 2131750943, null));
                        z11.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = ibVar.T1;
                        z11.L(tL_channelAdminLogEventsFilter4.invite || tL_channelAdminLogEventsFilter4.join);
                        arrayList10.add(z11);
                        tac z12 = tac.z(6, sc6.M0(z8 ? 2131750949 : 2131750948, null));
                        z12.i = 1;
                        z12.L(ibVar.T1.leave);
                        arrayList10.add(z12);
                        if (z8) {
                            tac z13 = tac.z(7, sc6.M0(2131750947, null));
                            z13.i = 1;
                            z13.L(ibVar.T1.edit_rank);
                            arrayList10.add(z13);
                        }
                    }
                    tac A2 = tac.A(ibVar.Z0(1), sc6.M0(z8 ? 2131750939 : 2131750940, null), 8);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = ibVar.T1;
                    A2.L(tL_channelAdminLogEventsFilter5.info || tL_channelAdminLogEventsFilter5.settings || tL_channelAdminLogEventsFilter5.invites || tL_channelAdminLogEventsFilter5.group_call);
                    A2.f = !ibVar.Z1;
                    A2.E = new hb(ibVar, b4, b5);
                    arrayList10.add(A2);
                    if (ibVar.Z1) {
                        tac z14 = tac.z(9, sc6.M0(z8 ? 2131750952 : 2131750955, null));
                        z14.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = ibVar.T1;
                        z14.L(tL_channelAdminLogEventsFilter6.info || tL_channelAdminLogEventsFilter6.settings);
                        arrayList10.add(z14);
                        tac z15 = tac.z(10, sc6.M0(2131750951, null));
                        z15.i = 1;
                        z15.L(ibVar.T1.invites);
                        arrayList10.add(z15);
                        tac z16 = tac.z(11, sc6.M0(2131750956, null));
                        z16.i = 1;
                        z16.L(ibVar.T1.group_call);
                        arrayList10.add(z16);
                    }
                    tac A3 = tac.A(ibVar.Z0(2), sc6.M0(2131750937, null), 12);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = ibVar.T1;
                    A3.L(tL_channelAdminLogEventsFilter7.delete || tL_channelAdminLogEventsFilter7.edit || tL_channelAdminLogEventsFilter7.pinned);
                    A3.f = !ibVar.a2;
                    A3.E = new hb(ibVar, i6, b5);
                    arrayList10.add(A3);
                    if (ibVar.a2) {
                        tac z17 = tac.z(13, sc6.M0(2131750954, null));
                        z17.i = 1;
                        z17.L(ibVar.T1.delete);
                        arrayList10.add(z17);
                        tac z18 = tac.z(14, sc6.M0(2131750953, null));
                        z18.i = 1;
                        z18.L(ibVar.T1.edit);
                        arrayList10.add(z18);
                        tac z19 = tac.z(15, sc6.M0(2131750942, null));
                        z19.i = 1;
                        z19.L(ibVar.T1.pinned);
                        arrayList10.add(z19);
                    }
                    arrayList10.add(tac.C(null));
                    arrayList10.add(tac.u(sc6.M0(2131750958, null)));
                    tac z20 = tac.z(16, sc6.M0(2131750957, null));
                    ej6 ej6Var = ibVar.V1;
                    int m = ej6Var == null ? 0 : ej6Var.m();
                    ArrayList arrayList11 = ibVar.U1;
                    z20.L(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(z20);
                    if (ibVar.U1 != null) {
                        for (int i14 = 0; i14 < ibVar.U1.size(); i14++) {
                            long n = fg3.n(((TLRPC.ChannelParticipant) ibVar.U1.get(i14)).peer);
                            TLRPC.User X12 = ce7.s1(ibVar.a).X1(Long.valueOf(n));
                            tac tacVar2 = new tac(37);
                            tacVar2.d = (-1) - i14;
                            tacVar2.H = X12;
                            tacVar2.i = 1;
                            ej6 ej6Var2 = ibVar.V1;
                            tacVar2.L(ej6Var2 != null && ej6Var2.d(n));
                            arrayList10.add(tacVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((bc) this.b).C0((ArrayList) obj, (ccc) obj2);
                break;
            case 8:
                ze2 ze2Var = (ze2) this.b;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null) {
                    ze2Var.a(y57.h0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (tL_error == null) {
                        tL_error = new TLRPC.TL_error();
                    }
                    ze2Var.a(null, tL_error);
                    break;
                }
            case 9:
                ic icVar = (ic) this.b;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                ArrayList arrayList12 = icVar.b;
                icVar.f = -1;
                icVar.g = System.currentTimeMillis();
                if (tones instanceof TL_aicompose.TL_tones) {
                    ce7.s1(icVar.a).j4(tones.users, false);
                    arrayList12.clear();
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    arrayList12.addAll(tL_tones.tones);
                    icVar.c = tL_tones.hash;
                    icVar.d();
                    icVar.c();
                    break;
                }
                break;
            case 10:
                ArrayList arrayList13 = (ArrayList) obj;
                arrayList13.add(((ty) this.b).T1);
                arrayList13.add(tac.D(gl.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(tac.j(-1, ((ez) this.b).U1));
                break;
            case 12:
                ((ArrayList) obj).add(tac.j(-1, ((lz) this.b).U1));
                break;
            case 13:
                dc0 dc0Var = (dc0) this.b;
                dc0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                dc0Var.x = false;
                k05 k05Var = dc0Var.h;
                k05Var.a((Bitmap) obj2);
                uk0.c(k05Var, dc0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = dc0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((dd0) this.b).Y((ArrayList) obj, (ccc) obj2);
                break;
            case 15:
                ((vo0) this.b).X((ArrayList) obj);
                break;
            case 16:
                hn hnVar = (hn) this.b;
                String str6 = (String) obj;
                Long l = (Long) obj2;
                StringBuilder sb = new StringBuilder();
                if (l.longValue() > 0) {
                    sb.append("~");
                    sb.append(gl.j0(l.longValue(), false, false));
                }
                if (str6 == null) {
                    upperCase = null;
                } else {
                    if (!str6.isEmpty()) {
                        switch (str6.hashCode()) {
                            case -2008589971:
                                if (str6.equals("application/epub+zip")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1719571662:
                                if (str6.equals("application/vnd.oasis.opendocument.text")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1664118616:
                                if (str6.equals("video/3gpp")) {
                                    c = 2;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1578389996:
                                break;
                            case -1348237359:
                                if (str6.equals("application/x-cdf")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1348236892:
                                if (str6.equals("application/x-csh")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1079884372:
                                if (str6.equals("video/x-msvideo")) {
                                    c = 6;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1073633483:
                                if (str6.equals("application/vnd.openxmlformats-officedocument.presentationml.presentation")) {
                                    c = 7;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1071817359:
                                if (str6.equals("application/vnd.ms-powerpoint")) {
                                    c = '\b';
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1050893613:
                                if (str6.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document")) {
                                    c = '\t';
                                    break;
                                }
                                c = 65535;
                                break;
                            case -1007601745:
                                if (str6.equals("audio/x-midi")) {
                                    c = '\n';
                                    break;
                                }
                                c = 65535;
                                break;
                            case -958424608:
                                if (str6.equals("text/calendar")) {
                                    c = 11;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -816908365:
                                if (str6.equals("application/x-httpd-php")) {
                                    c = '\f';
                                    break;
                                }
                                c = 65535;
                                break;
                            case -648684635:
                                if (str6.equals("audio/3gpp2")) {
                                    c = '\r';
                                    break;
                                }
                                c = 65535;
                                break;
                            case -433129473:
                                if (str6.equals("application/vnd.apple.installer+xml")) {
                                    c = 14;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -366307023:
                                if (str6.equals("application/vnd.ms-excel")) {
                                    c = 15;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -48069494:
                                if (str6.equals("video/3gpp2")) {
                                    c = 16;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -43923783:
                                if (str6.equals("application/gzip")) {
                                    c = 17;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -43491031:
                                if (str6.equals("application/x-sh")) {
                                    c = 18;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 187091926:
                                if (str6.equals("audio/ogg")) {
                                    c = 19;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 817335912:
                                if (str6.equals("text/plain")) {
                                    c = 20;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 859118878:
                                if (str6.equals("application/x-abiword")) {
                                    c = 21;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 886992732:
                                if (str6.equals("application/ld+json")) {
                                    c = 22;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 904647503:
                                if (str6.equals("application/msword")) {
                                    c = 23;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1154306387:
                                if (str6.equals("application/x-bzip")) {
                                    c = 24;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1154455342:
                                if (str6.equals("application/x-gzip")) {
                                    c = 25;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1178484637:
                                if (str6.equals("application/octet-stream")) {
                                    c = 26;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1423759679:
                                if (str6.equals("application/x-bzip2")) {
                                    c = 27;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1436962847:
                                if (str6.equals("application/vnd.oasis.opendocument.presentation")) {
                                    c = 28;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1454024983:
                                if (str6.equals("application/x-7z-compressed")) {
                                    c = 29;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1455492626:
                                if (str6.equals("application/x-freearc")) {
                                    c = 30;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1503095341:
                                if (str6.equals("audio/3gpp")) {
                                    c = 31;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1504831518:
                                if (str6.equals("audio/mpeg")) {
                                    c = ' ';
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1509238306:
                                if (str6.equals("application/vnd.rar")) {
                                    c = '!';
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1578362927:
                                if (str6.equals("image/vnd.microsoft.icon")) {
                                    c = '\"';
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1643664935:
                                if (str6.equals("application/vnd.oasis.opendocument.spreadsheet")) {
                                    c = '#';
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1672200517:
                                if (str6.equals("application/vnd.amazon.ebook")) {
                                    c = '$';
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1993842850:
                                if (str6.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")) {
                                    c = '%';
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2049276534:
                                if (str6.equals("application/java-archive")) {
                                    c = '&';
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2132236175:
                                if (str6.equals("text/javascript")) {
                                    c = '\'';
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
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
                            case '\b':
                                str = "ppt";
                                break;
                            case '\t':
                                str = "docx";
                                break;
                            case '\n':
                                str = "midi";
                                break;
                            case 11:
                                str = "ics";
                                break;
                            case '\f':
                                str = "php";
                                break;
                            case '\r':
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
                            case ep7.S /* 30 */:
                                str = "arc";
                                break;
                            case ' ':
                                str = "mp3";
                                break;
                            case '!':
                                str = "rar";
                                break;
                            case '\"':
                                str = "ico";
                                break;
                            case '#':
                                str = "ods";
                                break;
                            case '$':
                                str = "azw";
                                break;
                            case '%':
                                str = "xlsx";
                                break;
                            case '&':
                                str = "jar";
                                break;
                            case '\'':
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
                    sb.append(sc6.M0(2131753960, null));
                }
                hnVar.setText(sb);
                break;
            case 17:
                ls0 ls0Var = (ls0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(tac.j(-1, ls0Var.V1));
                arrayList14.add(tac.C(gl.T2(sc6.a0(null, null, 2131752953, ls0Var.T1))));
                break;
            case 18:
                zs0 zs0Var = (zs0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = zs0Var.b;
                int size2 = arrayList16.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj4 = arrayList16.get(i15);
                    i15++;
                    int i16 = v1b.b;
                    tac K5 = tac.K(v1b.class);
                    K5.H = (TL_stars.StarsTransaction) obj4;
                    K5.r = true;
                    arrayList15.add(K5);
                }
                if (zs0Var.h) {
                    arrayList15.add(tac.e(-1, sc6.M0(2131745771, null)));
                    break;
                } else if (!zs0Var.f) {
                    for (int i17 = 0; i17 < 3; i17++) {
                        arrayList15.add(tac.q(i17, 7));
                    }
                    break;
                }
                break;
            case 19:
                xw0 xw0Var = (xw0) this.b;
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) obj;
                if (((TLRPC.TL_error) obj2) == null && (d2dVar = xw0Var.x0) != null) {
                    d2dVar.a(tL_webViewResultUrl);
                    xw0Var.s();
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
                Utilities.i.c(new qn1((String) obj, (String[]) this.b, (zec) obj2, b));
                break;
        }
    }
}
