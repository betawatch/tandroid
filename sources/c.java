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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        ncc nccVar;
        g51 g51Var = (g51) this.b;
        g51Var.M.dismiss();
        g51Var.E = (String) obj;
        g51Var.F = (TLRPC.InputDocument) obj2;
        g51Var.x = false;
        hm.r(g51Var.e);
        g51Var.n.setSticker(g51Var.E);
        g51Var.g0(true);
        wa waVar = g51Var.a;
        if (waVar == null || (nccVar = waVar.g3) == null) {
            return;
        }
        nccVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        TLRPC.Chat N0;
        ka1 ka1Var = (ka1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = ka1Var.G.isEmpty();
        ArrayList arrayList2 = ka1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            ebc c = ebc.c(1, R.drawable.menu_call_create, nd6.M0(2131749212, null));
            c.r = true;
            arrayList.add(c);
            if (!ka1Var.getUserConfig().X && !ka1Var.getMessagesController().F3()) {
                ebc c2 = ebc.c(2, R.drawable.menu_add_tab_24, nd6.M0(2131749183, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(ebc.C(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = ka1Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (N0 = ka1Var.getMessagesController().N0(l)) != null) {
                    n91 n91Var = new n91(ka1Var, objArr == true ? 1 : 0);
                    int i3 = ia1.b;
                    ebc K = ebc.K(ia1.class);
                    K.H = N0;
                    K.E = n91Var;
                    arrayList.add(K);
                }
            }
            arrayList.add(ebc.C(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            ha1 ha1Var = (ha1) obj4;
            t tVar = new t(ka1Var, ha1Var, (byte) 29);
            int i4 = fa1.b;
            ebc K2 = ebc.K(fa1.class);
            K2.H = ha1Var;
            K2.E = tVar;
            K2.L(ka1Var.f0(ha1Var.c));
            arrayList.add(K2);
        }
        if (ka1Var.F) {
            return;
        }
        arrayList.add(ebc.q(-1, 8));
        arrayList.add(ebc.q(-2, 8));
        arrayList.add(ebc.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        rc1 rc1Var = (rc1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = rc1Var.J;
        RectF rectF = rc1Var.z0;
        lc1 lc1Var = rc1Var.f;
        if (!rc1Var.g()) {
            Paint c = rc1Var.Q.c(1.0f);
            lc1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            gv3 editText = lc1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), op7.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (rc1Var.H == null) {
            runnable.run();
            return;
        }
        canvas.translate(-lc1Var.getEditText().q0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, rc1Var.H.getWidth(), rc1Var.H.getHeight(), op7.d4, 31);
        rectF.set(0.0f, 1.0f, rc1Var.H.getWidth(), rc1Var.H.getHeight() - 1);
        rc1Var.h(rc1Var.Q, canvas, rectF, 0.0f, true, (-lc1Var.getX()) - r13.getPaddingLeft(), ((-lc1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(op7.u2);
        canvas.drawBitmap(rc1Var.H, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((nh1) this.b).D0((ArrayList) obj, (ncc) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        c4b c4bVar;
        jk1 jk1Var = (jk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jk1Var.R0 = -1;
        TLRPC.Chat N0 = ye7.t1(jk1Var.o0).N0(Long.valueOf(-jk1Var.p0));
        TLRPC.ChatFull O0 = ye7.t1(jk1Var.o0).O0(-jk1Var.p0);
        int i = O0 != null ? O0.stats_dc : -1;
        if (jk1Var.b1) {
            arrayList.add(ebc.g(jk1Var.s0));
            c4b c4bVar2 = jk1Var.l1;
            if (c4bVar2 != null && !c4bVar2.l) {
                arrayList.add(ebc.h(5, i, c4bVar2));
                arrayList.add(ebc.B(-1, null));
            }
            c4b c4bVar3 = jk1Var.m1;
            if (c4bVar3 != null && !c4bVar3.l) {
                arrayList.add(ebc.h(2, i, c4bVar3));
                arrayList.add(ebc.B(-2, null));
            }
        }
        if (jk1Var.c1 && (c4bVar = jk1Var.n1) != null && !c4bVar.l) {
            arrayList.add(ebc.h(2, i, c4bVar));
            arrayList.add(ebc.B(-3, null));
        }
        if (jk1Var.o1) {
            arrayList.add(ebc.b(nd6.M0(2131748107, null)));
            arrayList.add(ebc.v(jk1Var.p1));
            arrayList.add(ebc.v(jk1Var.q1));
            arrayList.add(ebc.v(jk1Var.r1));
            arrayList.add(ebc.B(-4, jk1Var.u0));
        }
        if (N0 != null && N0.creator) {
            if (jk1Var.b1) {
                arrayList.add(ebc.b(nd6.M0(2131748128, null)));
                arrayList.add(ebc.k(jk1Var.w0));
                arrayList.add(ebc.B(-5, jk1Var.t0));
                int f = ye7.t1(jk1Var.o0).m4.b2.f();
                String M0 = nd6.M0(2131748087, null);
                boolean z = false;
                int i2 = jk1Var.r0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    do2 do2Var = new do2(0, new id(i2, null, context, false));
                    do2Var.s = hm.L(1.0f);
                    spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                ebc i3 = ebc.i(1, M0);
                if (jk1Var.r0 >= f && jk1Var.j1) {
                    z = true;
                }
                i3.L(z);
                arrayList.add(i3);
                arrayList.add(ebc.B(-8, nd6.M0(2131748086, null)));
            }
            if (jk1Var.c1) {
                arrayList.add(ebc.b(nd6.M0(2131748095, null)));
                arrayList.add(ebc.j(3, jk1Var.C0));
                arrayList.add(ebc.B(-6, jk1Var.v0));
            }
        }
        if (de2.V(ye7.t1(jk1Var.o0).N0(Long.valueOf(-jk1Var.p0))) && ye7.t1(jk1Var.o0).m4.K2.f) {
            arrayList.add(yb.i(4, brb.v0(brb.lk, jk1Var.n0), ja2.b0(nd6.M0(2131752417, null)), nd6.M0(2131752418, null)));
            arrayList.add(ebc.B(-7, null));
        }
        if (!jk1Var.a1.a()) {
            arrayList.add(ebc.B(-10, null));
        } else {
            jk1Var.R0 = arrayList.size();
            arrayList.add(ebc.n(jk1Var.T0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        dk1 dk1Var = (dk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        fk1 fk1Var = dk1Var.f;
        int i = dk1Var.d;
        int i2 = fk1.y;
        ArrayList arrayList2 = i == 0 ? fk1Var.r : fk1Var.n;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = b2b.b;
            ebc K = ebc.K(b2b.class);
            K.H = (TL_stars.StarsTransaction) obj3;
            K.r = true;
            arrayList.add(K);
        }
        if (TextUtils.isEmpty(i == 0 ? fk1Var.s : fk1Var.h)) {
            return;
        }
        arrayList.add(ebc.q(arrayList.size(), 7));
        arrayList.add(ebc.q(arrayList.size(), 7));
        arrayList.add(ebc.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).y0((Canvas) obj, (jfc) obj2);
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
        ncc nccVar;
        String str2;
        CharSequence charSequence;
        cq6 cq6Var;
        y22 y22Var = (y22) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar2 = (ncc) obj2;
        boolean z2 = y22Var.Q;
        ArrayList arrayList2 = y22Var.N;
        te7 te7Var = y22Var.K;
        ArrayList arrayList3 = y22Var.L;
        HashSet hashSet = y22Var.J;
        ArrayList arrayList4 = y22Var.M;
        arrayList.add(ebc.E(-100, hm.L(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(y22Var.E)) {
            nccVar2.V();
            for (int i = 0; i < y22Var.I.size(); i++) {
                cq6 cq6Var2 = (cq6) y22Var.I.get(i);
                cq6Var2.e.J5(null, true);
                ebc i2 = oha.i(cq6Var2, new q22(y22Var, b));
                i2.L(hashSet.contains(cq6Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (y22Var.H) {
                arrayList.add(ebc.q(11, 4));
                arrayList.add(ebc.q(12, 4));
                arrayList.add(ebc.q(13, 4));
            }
            nccVar2.U();
            if (te7Var != null) {
                ArrayList arrayList5 = te7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        cq6Var = new cq6();
                        arrayList3.add(cq6Var);
                    } else {
                        cq6Var = (cq6) arrayList3.get(i3);
                    }
                    if (cq6Var.e != arrayList5.get(i3)) {
                        y22Var.m0--;
                        cq6Var.e = (s67) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (te7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(ebc.B(-98, null));
                }
                nccVar2.V();
                arrayList.add(ebc.t(45, nd6.M0(2131753865, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    cq6 cq6Var3 = (cq6) arrayList3.get(i4);
                    ebc i5 = oha.i(cq6Var3, new q22(y22Var, (byte) 0));
                    i5.L(hashSet.contains(cq6Var3));
                    arrayList.add(i5);
                }
                if (te7Var.f) {
                    arrayList.add(ebc.q(41, 4));
                    arrayList.add(ebc.q(42, 4));
                    arrayList.add(ebc.q(43, 4));
                }
                if (!te7Var.f && !te7Var.e) {
                    ebc c = ebc.c(y22Var.S, R.drawable.arrow_more, nd6.M0(2131745035, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                nccVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || y22Var.V >= 0 || y22Var.a0)) {
                if (arrayList.size() > size) {
                    arrayList.add(ebc.B(-98, null));
                }
                nccVar2.V();
                arrayList.add(ebc.t(((y22Var.V >= 0 || y22Var.a0) && arrayList4.isEmpty()) ? 25 : 20, nd6.M0(2131753868, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    cq6 cq6Var4 = (cq6) arrayList4.get(i6);
                    cq6Var4.e.J5(y22Var.E, true);
                    ebc i7 = oha.i(cq6Var4, new q22(y22Var, (byte) 0));
                    i7.L(hashSet.contains(cq6Var4));
                    arrayList.add(i7);
                }
                if (y22Var.V >= 0 || y22Var.a0) {
                    arrayList.add(ebc.q(21, 4));
                    arrayList.add(ebc.q(22, 4));
                    arrayList.add(ebc.q(23, 4));
                }
                if (y22Var.d0) {
                    ebc c2 = ebc.c(z2 ? 1 : 0, R.drawable.arrow_more, nd6.M0(2131745035, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                nccVar2.U();
            }
        } else {
            String lowerCase = y22Var.E.toLowerCase();
            String I3 = hm.I3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < y22Var.I.size()) {
                cq6 cq6Var5 = (cq6) y22Var.I.get(i8);
                String str3 = cq6Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String I32 = hm.I3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || mk9.t(" ", lowerCase, lowerCase2) || I32.startsWith(I3) || I32.contains(" ".concat(I3))) {
                        z = true;
                        str = cq6Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            nccVar = nccVar2;
                            String I33 = hm.I3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || mk9.t(" ", lowerCase, lowerCase3) || I33.startsWith(I3) || I33.contains(" ".concat(I3));
                        } else {
                            nccVar = nccVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(ebc.B(-97, null));
                                } else {
                                    str2 = null;
                                }
                                nccVar.V();
                                arrayList.add(ebc.t(10, nd6.M0(2131753866, str2)));
                                z6 = true;
                            }
                            cq6Var5.e.J5(y22Var.E, true);
                            ebc i9 = oha.i(cq6Var5, new q22(y22Var, (byte) 0));
                            i9.L(hashSet.contains(cq6Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        nccVar2 = nccVar;
                    }
                }
                z = false;
                str = cq6Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                nccVar2 = nccVar;
            }
            ncc nccVar3 = nccVar2;
            nccVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || y22Var.V >= 0 || y22Var.a0)) {
                if (arrayList.size() > size) {
                    arrayList.add(ebc.B(-98, null));
                }
                nccVar3.V();
                arrayList.add(ebc.t(((y22Var.V >= 0 || y22Var.a0) && arrayList4.isEmpty()) ? 25 : 20, nd6.M0(2131753868, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    cq6 cq6Var6 = (cq6) arrayList4.get(i10);
                    cq6Var6.e.J5(y22Var.E, true);
                    ebc i11 = oha.i(cq6Var6, new q22(y22Var, (byte) 0));
                    i11.L(hashSet.contains(cq6Var6));
                    arrayList.add(i11);
                }
                if (y22Var.V >= 0 || y22Var.a0) {
                    arrayList.add(ebc.q(21, 4));
                    arrayList.add(ebc.q(22, 4));
                    arrayList.add(ebc.q(23, 4));
                }
                if (y22Var.d0) {
                    ebc c3 = ebc.c(z2 ? 1 : 0, R.drawable.arrow_more, nd6.M0(2131745035, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                nccVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || y22Var.e0 >= 0 || y22Var.n0)) {
                if (arrayList.size() > size) {
                    arrayList.add(ebc.B(-96, null));
                }
                nccVar3.V();
                arrayList.add(ebc.t(((y22Var.e0 >= 0 || y22Var.n0) && arrayList2.isEmpty()) ? 35 : 30, nd6.M0(2131753867, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    cq6 cq6Var7 = (cq6) arrayList2.get(i12);
                    cq6Var7.e.J5(y22Var.E, true);
                    ebc i13 = oha.i(cq6Var7, new q22(y22Var, (byte) 0));
                    i13.L(hashSet.contains(cq6Var7));
                    arrayList.add(i13);
                }
                if (y22Var.e0 >= 0 || y22Var.n0) {
                    arrayList.add(ebc.q(31, 4));
                    arrayList.add(ebc.q(32, 4));
                    arrayList.add(ebc.q(33, 4));
                }
                if (y22Var.h0) {
                    ebc c4 = ebc.c(y22Var.R, R.drawable.arrow_more, nd6.M0(2131745035, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                nccVar3.U();
            }
        }
        if (arrayList.size() > size || y22Var.H) {
            charSequence = null;
        } else if (TextUtils.isEmpty(y22Var.E)) {
            charSequence = null;
            arrayList.add(w22.i(nd6.M0(2131747943, null), nd6.M0(2131747944, null)));
        } else {
            charSequence = null;
            arrayList.add(w22.i(hm.S2(nd6.a0(null, null, y22Var.E.length() >= 3 ? 2131747940 : 2131747941, y22Var.E)), nd6.M0(2131747942, null)));
        }
        arrayList.add(ebc.B(-99, charSequence));
    }

    private final void j(Object obj, Object obj2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.x1;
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
    @Override // kfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        ebc i;
        TL_iv.RichMessage richMessage;
        ebc i2;
        TL_iv.RichMessage richMessage2;
        String substring;
        String str2;
        ebc i3;
        TL_iv.RichMessage richMessage3;
        String substring2;
        String substring3;
        ArrayList arrayList;
        db dbVar;
        int size;
        int i4;
        int i5;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        n2d n2dVar;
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
                ncc nccVar = (ncc) obj2;
                boolean[] zArr = b1Var.k2;
                boolean[] zArr2 = b1Var.l2;
                a1 a1Var = b1Var.u2;
                arrayList2.add(ebc.C(null));
                arrayList2.add(ebc.m(b1Var.s2));
                arrayList2.add(ebc.C(null));
                nccVar.G = true;
                nccVar.V();
                a1 a1Var2 = b1Var.t2;
                int selectedTab = a1Var2 != null ? a1Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = b1Var.m2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList2.add(w6c.i(3, nd6.M0(2131754983, null), null, null, null));
                    } else {
                        String K0 = s6c.K0(b1Var.m2, null, zArr2);
                        String M0 = nd6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            K0 = s6c.F0(K0);
                        }
                        arrayList2.add(w6c.i(3, substring2, K0, substring3, null));
                    }
                    arrayList2.add(b1Var.j1() ? b1Var.l1(4, b1Var.T1, false) : a7c.i(4, b1Var.S1, b1Var.R2, new b(b1Var, b2), null, null));
                    String K02 = s6c.K0(b1Var.n2, zArr, null);
                    String M02 = nd6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        K02 = s6c.F0(K02);
                    }
                    StringBuilder r = te4.r(K02);
                    r.append(b1Var.o2 != null ? b10.k(new StringBuilder(" ("), b1Var.o2, ")") : "");
                    arrayList2.add(w6c.j(5, str2, r.toString(), substring, new b(b1Var, (byte) 5), b1Var.q2, new b(b1Var, (byte) 6), null));
                    boolean j1 = b1Var.j1();
                    boolean z = b1Var.U1;
                    if (j1) {
                        if (z || (richMessage3 = b1Var.W1) == null) {
                            richMessage3 = b1Var.T1;
                        }
                        i3 = b1Var.l1(6, richMessage3, z);
                    } else {
                        i3 = a7c.i(z ? 7 : 6, b1Var.V1, false, null, null, !z ? new b(b1Var, b3) : null);
                    }
                    arrayList2.add(i3);
                } else if (selectedTab == 1) {
                    arrayList2.add(ebc.k(a1Var));
                    if (a1Var.getSelectedTone() instanceof u0) {
                        arrayList2.add(ebc.j(10, b1Var.w2));
                        nccVar.U();
                        arrayList2.add(ebc.B(11, null));
                        nccVar.V();
                    }
                    if ((a1Var.getSelectedTab() >= 0 || b1Var.q2) && (!(a1Var.getSelectedTone() instanceof u0) || TextUtils.equals(b1Var.x2.getText().toString(), b1Var.F2))) {
                        arrayList2.add(w6c.j(7, nd6.M0(2131754981, null), null, null, null, b1Var.q2, new b(b1Var, (byte) 6), null));
                        boolean j12 = b1Var.j1();
                        boolean z2 = b1Var.X1;
                        if (j12) {
                            if (z2 || (richMessage2 = b1Var.Z1) == null) {
                                richMessage2 = b1Var.T1;
                            }
                            i2 = b1Var.l1(8, richMessage2, z2);
                        } else {
                            i2 = a7c.i(z2 ? 7 : 6, b1Var.Y1, false, null, null, !z2 ? new b(b1Var, b3) : null);
                        }
                        arrayList2.add(i2);
                    } else {
                        arrayList2.add(w6c.j(5, nd6.M0(2131754984, null), null, null, null, b1Var.q2, new b(b1Var, (byte) 6), null));
                        arrayList2.add(b1Var.j1() ? b1Var.l1(6, b1Var.T1, false) : a7c.i(b1Var.X1 ? 7 : 6, b1Var.S1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList2.add(w6c.i(3, nd6.M0(2131754984, null), null, null, null));
                    arrayList2.add(b1Var.j1() ? b1Var.l1(4, b1Var.T1, false) : a7c.i(4, b1Var.S1, b1Var.R2, new b(b1Var, b2), null, null));
                    arrayList2.add(w6c.i(5, nd6.M0(2131754981, null), null, null, null));
                    boolean j13 = b1Var.j1();
                    boolean z3 = b1Var.a2;
                    if (j13) {
                        if (z3 || (richMessage = b1Var.c2) == null) {
                            richMessage = b1Var.T1;
                        }
                        i = b1Var.l1(6, richMessage, z3);
                    } else {
                        i = a7c.i(z3 ? 7 : 6, b1Var.b2, false, null, null, !z3 ? new b(b1Var, b3) : null);
                    }
                    arrayList2.add(i);
                }
                nccVar.U();
                if (b1Var.i1()) {
                    arrayList2.add(ebc.B(21, null));
                    nccVar.V();
                    arrayList2.add(ebc.j(20, b1Var.S2));
                    nccVar.U();
                    arrayList2.add(ebc.B(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList2.add(ebc.C(null));
                    break;
                }
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                ncc nccVar2 = (ncc) obj2;
                nccVar2.G = true;
                arrayList3.add(ebc.C(null));
                FrameLayout frameLayout = f0Var.V1;
                ebc ebcVar = new ebc(-4);
                ebcVar.c = frameLayout;
                ebcVar.A = -1;
                ebcVar.e = true;
                arrayList3.add(ebcVar);
                arrayList3.add(ebc.C(null));
                arrayList3.add(ebc.m(f0Var.W1));
                arrayList3.add(ebc.D(hm.L(1.0f)));
                arrayList3.add(ebc.m(f0Var.X1));
                arrayList3.add(ebc.D(hm.L(24.0f)));
                TL_aicompose.AiComposeTone aiComposeTone = f0Var.S1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    TL_aicompose.aiComposeToneExample aicomposetoneexample = f0Var.d2[f0Var.c2];
                    nccVar2.V();
                    arrayList3.add(w6c.j(3, nd6.M0(2131754998, null), null, null, null, false, null, new b0(f0Var, b4)));
                    arrayList3.add(a7c.i(4, aicomposetoneexample == null ? f0.a1() : s67.h0(aicomposetoneexample.from, false), false, null, null, null));
                    arrayList3.add(w6c.i(5, nd6.M0(2131755001, null), null, null, null));
                    arrayList3.add(a7c.i(6, aicomposetoneexample == null ? f0.a1() : s67.h0(aicomposetoneexample.to, false), false, null, null, null));
                    nccVar2.U();
                    TLRPC.User Y1 = tL_aiComposeTone.author_id != 0 ? ye7.t1(f0Var.a).Y1(Long.valueOf(tL_aiComposeTone.author_id)) : null;
                    String p = nec.p(Y1);
                    int i7 = tL_aiComposeTone.installs_count;
                    if (Y1 != null) {
                        arrayList3.add(ebc.C(hm.M2((i7 > 0 ? nd6.G(i7, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? nd6.a0(null, null, 2131754996, nec.r(Y1)) : nd6.a0(null, null, 2131754996, b10.i("@", p))), brb.Xc, f0Var.J0, new bg2(f0Var, tL_aiComposeTone, (byte) 16), false)));
                    } else if (i7 > 0) {
                        arrayList3.add(ebc.C(nd6.G(i7, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList3.add(ebc.D(hm.L(32.0f)));
                break;
            case 2:
                s0 s0Var = (s0) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                arrayList4.add(ebc.C(null));
                arrayList4.add(ebc.m(s0Var.S1));
                arrayList4.add(ebc.C(null));
                arrayList4.add(ebc.k(s0Var.V1));
                arrayList4.add(ebc.C(null));
                arrayList4.add(ebc.k(s0Var.W1));
                arrayList4.add(ebc.C(null));
                if (s0Var.e2 != null) {
                    ebc e = ebc.e(1, nd6.M0(2131754995, null));
                    e.s = true;
                    arrayList4.add(e);
                    arrayList4.add(ebc.C(null));
                }
                arrayList4.add(ebc.m(s0Var.X1));
                break;
            case 3:
                p5 p5Var = (p5) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                List<TL_stars.TL_StarGiftAuctionAcquiredGift> list = p5Var.S1;
                if (list != null) {
                    for (TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift : list) {
                        cx4 cx4Var = p5Var.T1;
                        t tVar = new t(p5Var, tL_StarGiftAuctionAcquiredGift, (byte) 3);
                        int i8 = n5.b;
                        ebc K = ebc.K(n5.class);
                        K.H = tL_StarGiftAuctionAcquiredGift;
                        K.I = cx4Var;
                        K.E = tVar;
                        arrayList5.add(K);
                    }
                    arrayList5.add(ebc.D(hm.L(16.0f)));
                    break;
                }
                break;
            case 4:
                ((ArrayList) obj).add(((j9) this.b).S1);
                break;
            case 5:
                final fb fbVar = (fb) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                db dbVar2 = fbVar.E;
                ArrayList arrayList7 = fbVar.y;
                if (!fbVar.b && arrayList7.isEmpty()) {
                    arrayList6.add(ebc.k(fbVar.d));
                }
                SharedPreferences sharedPreferences = fbVar.getContext().getSharedPreferences("webhistory", 0);
                ArrayList arrayList8 = new ArrayList();
                String string = sharedPreferences.getString("queries_json", null);
                if (string != null) {
                    try {
                        arrayList = new ArrayList();
                        JSONArray jSONArray = new JSONArray(string);
                        int i9 = 0;
                        while (i9 < jSONArray.length()) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i9);
                            dbVar = dbVar2;
                            try {
                                eb ebVar = new eb(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                                ebVar.c = jSONObject.optDouble("rank", 0.0d);
                                arrayList.add(ebVar);
                                i9++;
                                dbVar2 = dbVar;
                            } catch (Exception unused) {
                            }
                        }
                        dbVar = dbVar2;
                        Collections.sort(arrayList, new ta((byte) 0));
                        size = arrayList.size();
                        i4 = 0;
                    } catch (Exception unused2) {
                    }
                    while (i4 < size) {
                        Object obj3 = arrayList.get(i4);
                        i4++;
                        eb ebVar2 = (eb) obj3;
                        if (arrayList8.size() >= 20) {
                            arrayList7.size();
                            arrayList8.size();
                            if (!arrayList7.isEmpty()) {
                                arrayList6.add(ebc.k(fbVar.w));
                            }
                            i5 = 0;
                            while (i5 < arrayList7.size()) {
                                final String str4 = (String) arrayList7.get(i5);
                                boolean z4 = i5 == 0;
                                boolean z5 = i5 == arrayList7.size() - 1;
                                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: va
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b6 = b5;
                                        String str5 = str4;
                                        fb fbVar2 = fbVar;
                                        switch (b6) {
                                            case 0:
                                                vt vtVar = fbVar2.N;
                                                if (vtVar != null) {
                                                    vtVar.a(str5);
                                                    break;
                                                }
                                                break;
                                            default:
                                                vt vtVar2 = fbVar2.N;
                                                if (vtVar2 != null) {
                                                    vtVar2.a(str5);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                int i10 = xa.b;
                                ebc K2 = ebc.K(xa.class);
                                K2.A = 1;
                                K2.m = str4;
                                K2.E = onClickListener;
                                K2.r = z4;
                                K2.s = z5;
                                K2.H = Boolean.TRUE;
                                K2.I = fbVar;
                                arrayList6.add(K2);
                                i5++;
                            }
                            if (!arrayList8.isEmpty()) {
                                arrayList6.add(ebc.s(nd6.M0(2131742511, null), nd6.M0(2131742515, null), new k1(fbVar, (byte) 5)));
                                int i11 = 0;
                                while (i11 < arrayList8.size()) {
                                    final String str5 = (String) arrayList8.get(i11);
                                    boolean z6 = i11 == 0;
                                    boolean z7 = i11 == arrayList8.size() - 1;
                                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: va
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b6 = b4;
                                            String str52 = str5;
                                            fb fbVar2 = fbVar;
                                            switch (b6) {
                                                case 0:
                                                    vt vtVar = fbVar2.N;
                                                    if (vtVar != null) {
                                                        vtVar.a(str52);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    vt vtVar2 = fbVar2.N;
                                                    if (vtVar2 != null) {
                                                        vtVar2.a(str52);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    int i12 = xa.b;
                                    ebc K3 = ebc.K(xa.class);
                                    K3.A = 0;
                                    K3.m = str5;
                                    K3.E = onClickListener2;
                                    K3.r = z6;
                                    K3.s = z7;
                                    K3.H = Boolean.TRUE;
                                    K3.I = fbVar;
                                    arrayList6.add(K3);
                                    i11++;
                                }
                            }
                            if (dbVar != null) {
                                db dbVar3 = dbVar;
                                ArrayList arrayList9 = dbVar3.a;
                                if (!arrayList9.isEmpty()) {
                                    arrayList6.add(ebc.r(nd6.M0(2131742512, null)));
                                    while (b5 < arrayList9.size()) {
                                        s67 s67Var = (s67) arrayList9.get(b5);
                                        if (!TextUtils.isEmpty(fb.a(s67Var))) {
                                            int i13 = bb.b;
                                            ebc K4 = ebc.K(bb.class);
                                            K4.A = 3;
                                            K4.r = true;
                                            K4.I = s67Var;
                                            arrayList6.add(K4);
                                        }
                                        b5++;
                                    }
                                    if (!dbVar3.f) {
                                        arrayList6.add(ebc.q(arrayList6.size(), 32));
                                        arrayList6.add(ebc.q(arrayList6.size(), 32));
                                        arrayList6.add(ebc.q(arrayList6.size(), 32));
                                        break;
                                    }
                                }
                            }
                        } else {
                            arrayList8.add(ebVar2.a);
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
                    if (dbVar != null) {
                    }
                }
                dbVar = dbVar2;
                arrayList7.size();
                arrayList8.size();
                if (!arrayList7.isEmpty()) {
                }
                i5 = 0;
                while (i5 < arrayList7.size()) {
                }
                if (!arrayList8.isEmpty()) {
                }
                if (dbVar != null) {
                }
                break;
            case 6:
                jb jbVar = (jb) this.b;
                ArrayList arrayList10 = (ArrayList) obj;
                boolean z8 = jbVar.W1;
                if (jbVar.T1 != null) {
                    arrayList10.add(ebc.C(null));
                    arrayList10.add(ebc.u(nd6.M0(2131750935, null)));
                    ebc A = ebc.A(jbVar.Z0(0), nd6.M0(z8 ? 2131750914 : 2131750912, null), 2);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = jbVar.T1;
                    A.L(tL_channelAdminLogEventsFilter.promote || tL_channelAdminLogEventsFilter.demote || (z8 && (tL_channelAdminLogEventsFilter.kick || tL_channelAdminLogEventsFilter.ban || tL_channelAdminLogEventsFilter.unkick || tL_channelAdminLogEventsFilter.unban)) || tL_channelAdminLogEventsFilter.invite || tL_channelAdminLogEventsFilter.join || tL_channelAdminLogEventsFilter.leave || tL_channelAdminLogEventsFilter.edit_rank);
                    A.f = !jbVar.Y1;
                    A.E = new ib(jbVar, b5, b5);
                    arrayList10.add(A);
                    if (jbVar.Y1) {
                        ebc z9 = ebc.z(3, nd6.M0(2131750917, null));
                        z9.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = jbVar.T1;
                        z9.L(tL_channelAdminLogEventsFilter2.promote || tL_channelAdminLogEventsFilter2.demote);
                        arrayList10.add(z9);
                        if (z8) {
                            ebc z10 = ebc.z(4, nd6.M0(2131750920, null));
                            z10.i = 1;
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = jbVar.T1;
                            z10.L(tL_channelAdminLogEventsFilter3.kick || tL_channelAdminLogEventsFilter3.ban || tL_channelAdminLogEventsFilter3.unkick || tL_channelAdminLogEventsFilter3.unban);
                            arrayList10.add(z10);
                        }
                        ebc z11 = ebc.z(5, nd6.M0(z8 ? 2131750921 : 2131750919, null));
                        z11.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = jbVar.T1;
                        z11.L(tL_channelAdminLogEventsFilter4.invite || tL_channelAdminLogEventsFilter4.join);
                        arrayList10.add(z11);
                        ebc z12 = ebc.z(6, nd6.M0(z8 ? 2131750925 : 2131750924, null));
                        z12.i = 1;
                        z12.L(jbVar.T1.leave);
                        arrayList10.add(z12);
                        if (z8) {
                            ebc z13 = ebc.z(7, nd6.M0(2131750923, null));
                            z13.i = 1;
                            z13.L(jbVar.T1.edit_rank);
                            arrayList10.add(z13);
                        }
                    }
                    ebc A2 = ebc.A(jbVar.Z0(1), nd6.M0(z8 ? 2131750915 : 2131750916, null), 8);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = jbVar.T1;
                    A2.L(tL_channelAdminLogEventsFilter5.info || tL_channelAdminLogEventsFilter5.settings || tL_channelAdminLogEventsFilter5.invites || tL_channelAdminLogEventsFilter5.group_call);
                    A2.f = !jbVar.Z1;
                    A2.E = new ib(jbVar, b4, b5);
                    arrayList10.add(A2);
                    if (jbVar.Z1) {
                        ebc z14 = ebc.z(9, nd6.M0(z8 ? 2131750928 : 2131750931, null));
                        z14.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = jbVar.T1;
                        z14.L(tL_channelAdminLogEventsFilter6.info || tL_channelAdminLogEventsFilter6.settings);
                        arrayList10.add(z14);
                        ebc z15 = ebc.z(10, nd6.M0(2131750927, null));
                        z15.i = 1;
                        z15.L(jbVar.T1.invites);
                        arrayList10.add(z15);
                        ebc z16 = ebc.z(11, nd6.M0(2131750932, null));
                        z16.i = 1;
                        z16.L(jbVar.T1.group_call);
                        arrayList10.add(z16);
                    }
                    ebc A3 = ebc.A(jbVar.Z0(2), nd6.M0(2131750913, null), 12);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = jbVar.T1;
                    A3.L(tL_channelAdminLogEventsFilter7.delete || tL_channelAdminLogEventsFilter7.edit || tL_channelAdminLogEventsFilter7.pinned);
                    A3.f = !jbVar.a2;
                    A3.E = new ib(jbVar, i6, b5);
                    arrayList10.add(A3);
                    if (jbVar.a2) {
                        ebc z17 = ebc.z(13, nd6.M0(2131750930, null));
                        z17.i = 1;
                        z17.L(jbVar.T1.delete);
                        arrayList10.add(z17);
                        ebc z18 = ebc.z(14, nd6.M0(2131750929, null));
                        z18.i = 1;
                        z18.L(jbVar.T1.edit);
                        arrayList10.add(z18);
                        ebc z19 = ebc.z(15, nd6.M0(2131750918, null));
                        z19.i = 1;
                        z19.L(jbVar.T1.pinned);
                        arrayList10.add(z19);
                    }
                    arrayList10.add(ebc.C(null));
                    arrayList10.add(ebc.u(nd6.M0(2131750934, null)));
                    ebc z20 = ebc.z(16, nd6.M0(2131750933, null));
                    zj6 zj6Var = jbVar.V1;
                    int m = zj6Var == null ? 0 : zj6Var.m();
                    ArrayList arrayList11 = jbVar.U1;
                    z20.L(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(z20);
                    if (jbVar.U1 != null) {
                        for (int i14 = 0; i14 < jbVar.U1.size(); i14++) {
                            long n = fh3.n(((TLRPC.ChannelParticipant) jbVar.U1.get(i14)).peer);
                            TLRPC.User Y12 = ye7.t1(jbVar.a).Y1(Long.valueOf(n));
                            ebc ebcVar2 = new ebc(37);
                            ebcVar2.d = (-1) - i14;
                            ebcVar2.H = Y12;
                            ebcVar2.i = 1;
                            zj6 zj6Var2 = jbVar.V1;
                            ebcVar2.L(zj6Var2 != null && zj6Var2.d(n));
                            arrayList10.add(ebcVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((cc) this.b).D0((ArrayList) obj, (ncc) obj2);
                break;
            case 8:
                wf2 wf2Var = (wf2) this.b;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null) {
                    wf2Var.a(s67.h0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (tL_error == null) {
                        tL_error = new TLRPC.TL_error();
                    }
                    wf2Var.a(null, tL_error);
                    break;
                }
            case 9:
                jd jdVar = (jd) this.b;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                ArrayList arrayList12 = jdVar.b;
                jdVar.f = -1;
                jdVar.g = System.currentTimeMillis();
                if (tones instanceof TL_aicompose.TL_tones) {
                    ye7.t1(jdVar.a).k4(tones.users, false);
                    arrayList12.clear();
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    arrayList12.addAll(tL_tones.tones);
                    jdVar.c = tL_tones.hash;
                    jdVar.d();
                    jdVar.c();
                    break;
                }
                break;
            case 10:
                ArrayList arrayList13 = (ArrayList) obj;
                arrayList13.add(((tz) this.b).T1);
                arrayList13.add(ebc.D(hm.L(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(ebc.j(-1, ((e00) this.b).U1));
                break;
            case 12:
                ((ArrayList) obj).add(ebc.j(-1, ((m00) this.b).U1));
                break;
            case 13:
                dd0 dd0Var = (dd0) this.b;
                dd0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                dd0Var.x = false;
                g15 g15Var = dd0Var.h;
                g15Var.a((Bitmap) obj2);
                ul0.c(g15Var, dd0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = dd0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((de0) this.b).a0((ArrayList) obj, (ncc) obj2);
                break;
            case 15:
                ((vp0) this.b).Z((ArrayList) obj);
                break;
            case 16:
                jo joVar = (jo) this.b;
                String str6 = (String) obj;
                Long l = (Long) obj2;
                StringBuilder sb = new StringBuilder();
                if (l.longValue() > 0) {
                    sb.append("~");
                    sb.append(hm.i0(l.longValue(), false, false));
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
                            case op7.S /* 30 */:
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
                    sb.append(nd6.M0(2131753936, null));
                }
                joVar.setText(sb);
                break;
            case 17:
                mt0 mt0Var = (mt0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(ebc.j(-1, mt0Var.V1));
                arrayList14.add(ebc.C(hm.S2(nd6.a0(null, null, 2131752929, mt0Var.T1))));
                break;
            case 18:
                zt0 zt0Var = (zt0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = zt0Var.b;
                int size2 = arrayList16.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj4 = arrayList16.get(i15);
                    i15++;
                    int i16 = b2b.b;
                    ebc K5 = ebc.K(b2b.class);
                    K5.H = (TL_stars.StarsTransaction) obj4;
                    K5.r = true;
                    arrayList15.add(K5);
                }
                if (zt0Var.h) {
                    arrayList15.add(ebc.e(-1, nd6.M0(2131745747, null)));
                    break;
                } else if (!zt0Var.f) {
                    for (int i17 = 0; i17 < 3; i17++) {
                        arrayList15.add(ebc.q(i17, 7));
                    }
                    break;
                }
                break;
            case 19:
                wx0 wx0Var = (wx0) this.b;
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) obj;
                if (((TLRPC.TL_error) obj2) == null && (n2dVar = wx0Var.x0) != null) {
                    n2dVar.a(tL_webViewResultUrl);
                    wx0Var.s();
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
                Utilities.i.c(new oo1((String) obj, (String[]) this.b, (kfc) obj2, b));
                break;
        }
    }
}
