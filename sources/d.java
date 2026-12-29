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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        f8f f8fVar;
        y51 y51Var = (y51) this.b;
        y51Var.P.dismiss();
        y51Var.H = (String) obj;
        y51Var.I = (y5c) obj2;
        y51Var.x = false;
        nm.r(y51Var.e);
        y51Var.n.setSticker(y51Var.H);
        y51Var.o0(true);
        xa xaVar = y51Var.a;
        if (xaVar == null || (f8fVar = xaVar.j3) == null) {
            return;
        }
        f8fVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        bxb O0;
        ab1 ab1Var = (ab1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = ab1Var.J.isEmpty();
        ArrayList arrayList2 = ab1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            v6f c = v6f.c(1, R.drawable.menu_call_create, fj6.M0(2131749132, null));
            c.r = true;
            arrayList.add(c);
            if (!ab1Var.getUserConfig().a0 && !ab1Var.getMessagesController().I3()) {
                v6f c2 = v6f.c(2, R.drawable.menu_add_tab_24, fj6.M0(2131749103, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(v6f.E(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = ab1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (O0 = ab1Var.getMessagesController().O0(l)) != null) {
                    fa1 fa1Var = new fa1(ab1Var, objArr == true ? 1 : 0);
                    int i3 = ya1.b;
                    v6f M = v6f.M(ya1.class);
                    M.H = O0;
                    M.E = fa1Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(v6f.E(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            xa1 xa1Var = (xa1) obj4;
            s sVar = new s(ab1Var, xa1Var, (byte) 29);
            int i4 = va1.b;
            v6f M2 = v6f.M(va1.class);
            M2.H = xa1Var;
            M2.E = sVar;
            M2.N(ab1Var.n0(xa1Var.c));
            arrayList.add(M2);
        }
        if (ab1Var.I) {
            return;
        }
        arrayList.add(v6f.q(-1, 8));
        arrayList.add(v6f.q(-2, 8));
        arrayList.add(v6f.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        fd1 fd1Var = (fd1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = fd1Var.M;
        RectF rectF = fd1Var.C0;
        ad1 ad1Var = fd1Var.f;
        if (!fd1Var.g()) {
            Paint c = fd1Var.T.c(1.0f);
            ad1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            ox3 editText = ad1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), ex7.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (fd1Var.K == null) {
            runnable.run();
            return;
        }
        canvas.translate(-ad1Var.getEditText().t0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, fd1Var.K.getWidth(), fd1Var.K.getHeight(), ex7.d4, 31);
        rectF.set(0.0f, 1.0f, fd1Var.K.getWidth(), fd1Var.K.getHeight() - 1);
        fd1Var.h(fd1Var.T, canvas, rectF, 0.0f, true, (-ad1Var.getX()) - r13.getPaddingLeft(), ((-ad1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(ex7.u2);
        canvas.drawBitmap(fd1Var.K, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((bi1) this.b).L0((ArrayList) obj, (f8f) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        fbb fbbVar;
        zk1 zk1Var = (zk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        zk1Var.U0 = -1;
        bxb O0 = mk7.w1(zk1Var.r0).O0(Long.valueOf(-zk1Var.s0));
        dxb P0 = mk7.w1(zk1Var.r0).P0(-zk1Var.s0);
        int i = P0 != null ? P0.stats_dc : -1;
        if (zk1Var.e1) {
            arrayList.add(v6f.g(zk1Var.v0));
            fbb fbbVar2 = zk1Var.o1;
            if (fbbVar2 != null && !fbbVar2.l) {
                arrayList.add(v6f.h(5, i, fbbVar2));
                arrayList.add(v6f.D(-1, null));
            }
            fbb fbbVar3 = zk1Var.p1;
            if (fbbVar3 != null && !fbbVar3.l) {
                arrayList.add(v6f.h(2, i, fbbVar3));
                arrayList.add(v6f.D(-2, null));
            }
        }
        if (zk1Var.f1 && (fbbVar = zk1Var.q1) != null && !fbbVar.l) {
            arrayList.add(v6f.h(2, i, fbbVar));
            arrayList.add(v6f.D(-3, null));
        }
        if (zk1Var.r1) {
            arrayList.add(v6f.b(fj6.M0(2131747986, null)));
            arrayList.add(v6f.w(zk1Var.s1));
            arrayList.add(v6f.w(zk1Var.t1));
            arrayList.add(v6f.w(zk1Var.u1));
            arrayList.add(v6f.D(-4, zk1Var.x0));
        }
        if (O0 != null && O0.creator) {
            if (zk1Var.e1) {
                arrayList.add(v6f.b(fj6.M0(2131748007, null)));
                arrayList.add(v6f.k(zk1Var.z0));
                arrayList.add(v6f.D(-5, zk1Var.w0));
                int f = mk7.w1(zk1Var.r0).r4.l2.f();
                String M0 = fj6.M0(2131747966, null);
                boolean z = false;
                int i2 = zk1Var.u0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    to2 to2Var = new to2(0, new qd(i2, null, context, false));
                    to2Var.s = nm.M(1.0f);
                    spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                v6f i3 = v6f.i(1, M0);
                if (zk1Var.u0 >= f && zk1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(v6f.D(-8, fj6.M0(2131747965, null)));
            }
            if (zk1Var.f1) {
                arrayList.add(v6f.b(fj6.M0(2131747974, null)));
                arrayList.add(v6f.j(3, zk1Var.F0));
                arrayList.add(v6f.D(-6, zk1Var.y0));
            }
        }
        if (qe2.V(mk7.w1(zk1Var.r0).O0(Long.valueOf(-zk1Var.s0))) && mk7.w1(zk1Var.r0).r4.U2.f) {
            arrayList.add(zb.i(4, yle.u0(yle.dk, zk1Var.q0), bb2.j0(fj6.M0(2131752411, null)), fj6.M0(2131752412, null)));
            arrayList.add(v6f.D(-7, null));
        }
        if (!zk1Var.d1.a()) {
            arrayList.add(v6f.D(-10, null));
        } else {
            zk1Var.U0 = arrayList.size();
            arrayList.add(v6f.n(zk1Var.W0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        tk1 tk1Var = (tk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        vk1 vk1Var = tk1Var.f;
        int i = tk1Var.d;
        int i2 = vk1.H;
        ArrayList arrayList2 = i == 0 ? vk1Var.s : vk1Var.r;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = e9b.b;
            v6f M = v6f.M(e9b.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList.add(M);
        }
        if (TextUtils.isEmpty(i == 0 ? vk1Var.w : vk1Var.n)) {
            return;
        }
        arrayList.add(v6f.q(arrayList.size(), 7));
        arrayList.add(v6f.q(arrayList.size(), 7));
        arrayList.add(v6f.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).z0((Canvas) obj, (mbf) obj2);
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
        f8f f8fVar;
        String str2;
        CharSequence charSequence;
        sv6 sv6Var;
        g32 g32Var = (g32) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f8f f8fVar2 = (f8f) obj2;
        boolean z2 = g32Var.h0;
        ArrayList arrayList2 = g32Var.e0;
        hk7 hk7Var = g32Var.b0;
        ArrayList arrayList3 = g32Var.c0;
        HashSet hashSet = g32Var.a0;
        ArrayList arrayList4 = g32Var.d0;
        arrayList.add(v6f.G(-100, nm.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(g32Var.S)) {
            f8fVar2.V();
            for (int i = 0; i < g32Var.W.size(); i++) {
                sv6 sv6Var2 = (sv6) g32Var.W.get(i);
                sv6Var2.e.a6(null, true);
                v6f i2 = xoa.i(sv6Var2, new y22(g32Var, b));
                i2.N(hashSet.contains(sv6Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (g32Var.V) {
                arrayList.add(v6f.q(11, 4));
                arrayList.add(v6f.q(12, 4));
                arrayList.add(v6f.q(13, 4));
            }
            f8fVar2.U();
            if (hk7Var != null) {
                ArrayList arrayList5 = hk7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        sv6Var = new sv6();
                        arrayList3.add(sv6Var);
                    } else {
                        sv6Var = (sv6) arrayList3.get(i3);
                    }
                    if (sv6Var.e != arrayList5.get(i3)) {
                        g32Var.A0--;
                        sv6Var.e = (dc7) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (hk7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(v6f.D(-98, null));
                }
                f8fVar2.V();
                arrayList.add(v6f.u(45, fj6.M0(2131753858, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    sv6 sv6Var3 = (sv6) arrayList3.get(i4);
                    v6f i5 = xoa.i(sv6Var3, new y22(g32Var, (byte) 0));
                    i5.N(hashSet.contains(sv6Var3));
                    arrayList.add(i5);
                }
                if (hk7Var.f) {
                    arrayList.add(v6f.q(41, 4));
                    arrayList.add(v6f.q(42, 4));
                    arrayList.add(v6f.q(43, 4));
                }
                if (!hk7Var.f && !hk7Var.e) {
                    v6f c = v6f.c(g32Var.j0, R.drawable.arrow_more, fj6.M0(2131744862, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                f8fVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || g32Var.m0 >= 0 || g32Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(v6f.D(-98, null));
                }
                f8fVar2.V();
                arrayList.add(v6f.u(((g32Var.m0 >= 0 || g32Var.o0) && arrayList4.isEmpty()) ? 25 : 20, fj6.M0(2131753861, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    sv6 sv6Var4 = (sv6) arrayList4.get(i6);
                    sv6Var4.e.a6(g32Var.S, true);
                    v6f i7 = xoa.i(sv6Var4, new y22(g32Var, (byte) 0));
                    i7.N(hashSet.contains(sv6Var4));
                    arrayList.add(i7);
                }
                if (g32Var.m0 >= 0 || g32Var.o0) {
                    arrayList.add(v6f.q(21, 4));
                    arrayList.add(v6f.q(22, 4));
                    arrayList.add(v6f.q(23, 4));
                }
                if (g32Var.r0) {
                    v6f c2 = v6f.c(z2 ? 1 : 0, R.drawable.arrow_more, fj6.M0(2131744862, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                f8fVar2.U();
            }
        } else {
            String lowerCase = g32Var.S.toLowerCase();
            String N3 = nm.N3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < g32Var.W.size()) {
                sv6 sv6Var5 = (sv6) g32Var.W.get(i8);
                String str3 = sv6Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String N32 = nm.N3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || y69.s(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                        z = true;
                        str = sv6Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            f8fVar = f8fVar2;
                            String N33 = nm.N3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || y69.s(" ", lowerCase, lowerCase3) || N33.startsWith(N3) || N33.contains(" ".concat(N3));
                        } else {
                            f8fVar = f8fVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(v6f.D(-97, null));
                                } else {
                                    str2 = null;
                                }
                                f8fVar.V();
                                arrayList.add(v6f.u(10, fj6.M0(2131753859, str2)));
                                z6 = true;
                            }
                            sv6Var5.e.a6(g32Var.S, true);
                            v6f i9 = xoa.i(sv6Var5, new y22(g32Var, (byte) 0));
                            i9.N(hashSet.contains(sv6Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        f8fVar2 = f8fVar;
                    }
                }
                z = false;
                str = sv6Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                f8fVar2 = f8fVar;
            }
            f8f f8fVar3 = f8fVar2;
            f8fVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || g32Var.m0 >= 0 || g32Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(v6f.D(-98, null));
                }
                f8fVar3.V();
                arrayList.add(v6f.u(((g32Var.m0 >= 0 || g32Var.o0) && arrayList4.isEmpty()) ? 25 : 20, fj6.M0(2131753861, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    sv6 sv6Var6 = (sv6) arrayList4.get(i10);
                    sv6Var6.e.a6(g32Var.S, true);
                    v6f i11 = xoa.i(sv6Var6, new y22(g32Var, (byte) 0));
                    i11.N(hashSet.contains(sv6Var6));
                    arrayList.add(i11);
                }
                if (g32Var.m0 >= 0 || g32Var.o0) {
                    arrayList.add(v6f.q(21, 4));
                    arrayList.add(v6f.q(22, 4));
                    arrayList.add(v6f.q(23, 4));
                }
                if (g32Var.r0) {
                    v6f c3 = v6f.c(z2 ? 1 : 0, R.drawable.arrow_more, fj6.M0(2131744862, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                f8fVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || g32Var.s0 >= 0 || g32Var.B0)) {
                if (arrayList.size() > size) {
                    arrayList.add(v6f.D(-96, null));
                }
                f8fVar3.V();
                arrayList.add(v6f.u(((g32Var.s0 >= 0 || g32Var.B0) && arrayList2.isEmpty()) ? 35 : 30, fj6.M0(2131753860, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    sv6 sv6Var7 = (sv6) arrayList2.get(i12);
                    sv6Var7.e.a6(g32Var.S, true);
                    v6f i13 = xoa.i(sv6Var7, new y22(g32Var, (byte) 0));
                    i13.N(hashSet.contains(sv6Var7));
                    arrayList.add(i13);
                }
                if (g32Var.s0 >= 0 || g32Var.B0) {
                    arrayList.add(v6f.q(31, 4));
                    arrayList.add(v6f.q(32, 4));
                    arrayList.add(v6f.q(33, 4));
                }
                if (g32Var.v0) {
                    v6f c4 = v6f.c(g32Var.i0, R.drawable.arrow_more, fj6.M0(2131744862, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                f8fVar3.U();
            }
        }
        if (arrayList.size() > size || g32Var.V) {
            charSequence = null;
        } else if (TextUtils.isEmpty(g32Var.S)) {
            charSequence = null;
            arrayList.add(e32.i(fj6.M0(2131747780, null), fj6.M0(2131747781, null)));
        } else {
            charSequence = null;
            arrayList.add(e32.i(nm.X2(fj6.a0(null, null, g32Var.S.length() >= 3 ? 2131747777 : 2131747778, g32Var.S)), fj6.M0(2131747779, null)));
        }
        arrayList.add(v6f.D(-99, charSequence));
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
    @Override // nbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        v6f i;
        qoc qocVar;
        v6f i2;
        qoc qocVar2;
        String substring;
        String str2;
        v6f i3;
        qoc qocVar3;
        String substring2;
        String substring3;
        ArrayList arrayList;
        int i4;
        int size;
        int i5;
        int i6;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        t0g t0gVar;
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
                f8f f8fVar = (f8f) obj2;
                boolean[] zArr = a1Var.j2;
                boolean[] zArr2 = a1Var.k2;
                z0 z0Var = a1Var.t2;
                arrayList2.add(v6f.E(null));
                arrayList2.add(v6f.m(a1Var.r2));
                arrayList2.add(v6f.E(null));
                f8fVar.J = true;
                f8fVar.V();
                z0 z0Var2 = a1Var.s2;
                int selectedTab = z0Var2 != null ? z0Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = a1Var.l2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList2.add(l2f.i(3, fj6.M0(2131754983, null), null, null, null));
                    } else {
                        String H0 = h2f.H0(a1Var.l2, null, zArr2);
                        String M0 = fj6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            H0 = h2f.B0(H0);
                        }
                        arrayList2.add(l2f.i(3, substring2, H0, substring3, null));
                    }
                    arrayList2.add(a1Var.e1() ? a1Var.g1(4, a1Var.S1, false) : p2f.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b), null, null));
                    String H02 = h2f.H0(a1Var.m2, zArr, null);
                    String M02 = fj6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        H02 = h2f.B0(H02);
                    }
                    StringBuilder s = sh4.s(H02);
                    s.append(a1Var.n2 != null ? h50.k(new StringBuilder(" ("), a1Var.n2, ")") : "");
                    arrayList2.add(l2f.j(5, str2, s.toString(), substring, new b(a1Var, (byte) 5), a1Var.p2, new b(a1Var, (byte) 6), null));
                    boolean e1 = a1Var.e1();
                    boolean z = a1Var.T1;
                    if (e1) {
                        if (z || (qocVar3 = a1Var.V1) == null) {
                            qocVar3 = a1Var.S1;
                        }
                        i3 = a1Var.g1(6, qocVar3, z);
                    } else {
                        i3 = p2f.i(z ? 7 : 6, a1Var.U1, false, null, null, !z ? new b(a1Var, b3) : null);
                    }
                    arrayList2.add(i3);
                } else if (selectedTab == 1) {
                    arrayList2.add(v6f.k(z0Var));
                    if (z0Var.getSelectedTone() instanceof t0) {
                        arrayList2.add(v6f.j(10, a1Var.v2));
                        f8fVar.U();
                        arrayList2.add(v6f.D(11, null));
                        f8fVar.V();
                    }
                    if ((z0Var.getSelectedTab() >= 0 || a1Var.p2) && (!(z0Var.getSelectedTone() instanceof t0) || TextUtils.equals(a1Var.w2.getText().toString(), a1Var.E2))) {
                        arrayList2.add(l2f.j(7, fj6.M0(2131754981, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        boolean e12 = a1Var.e1();
                        boolean z2 = a1Var.W1;
                        if (e12) {
                            if (z2 || (qocVar2 = a1Var.Y1) == null) {
                                qocVar2 = a1Var.S1;
                            }
                            i2 = a1Var.g1(8, qocVar2, z2);
                        } else {
                            i2 = p2f.i(z2 ? 7 : 6, a1Var.X1, false, null, null, !z2 ? new b(a1Var, b3) : null);
                        }
                        arrayList2.add(i2);
                    } else {
                        arrayList2.add(l2f.j(5, fj6.M0(2131754984, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        arrayList2.add(a1Var.e1() ? a1Var.g1(6, a1Var.S1, false) : p2f.i(a1Var.W1 ? 7 : 6, a1Var.R1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList2.add(l2f.i(3, fj6.M0(2131754984, null), null, null, null));
                    arrayList2.add(a1Var.e1() ? a1Var.g1(4, a1Var.S1, false) : p2f.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b), null, null));
                    arrayList2.add(l2f.i(5, fj6.M0(2131754981, null), null, null, null));
                    boolean e13 = a1Var.e1();
                    boolean z3 = a1Var.Z1;
                    if (e13) {
                        if (z3 || (qocVar = a1Var.b2) == null) {
                            qocVar = a1Var.S1;
                        }
                        i = a1Var.g1(6, qocVar, z3);
                    } else {
                        i = p2f.i(z3 ? 7 : 6, a1Var.a2, false, null, null, !z3 ? new b(a1Var, b3) : null);
                    }
                    arrayList2.add(i);
                }
                f8fVar.U();
                if (a1Var.d1()) {
                    arrayList2.add(v6f.D(21, null));
                    f8fVar.V();
                    arrayList2.add(v6f.j(20, a1Var.R2));
                    f8fVar.U();
                    arrayList2.add(v6f.D(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList2.add(v6f.E(null));
                    break;
                }
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                f8f f8fVar2 = (f8f) obj2;
                f8fVar2.J = true;
                arrayList3.add(v6f.E(null));
                FrameLayout frameLayout = e0Var.U1;
                v6f v6fVar = new v6f(-4);
                v6fVar.c = frameLayout;
                v6fVar.A = -1;
                v6fVar.e = true;
                arrayList3.add(v6fVar);
                arrayList3.add(v6f.E(null));
                arrayList3.add(v6f.m(e0Var.V1));
                arrayList3.add(v6f.F(nm.M(1.0f)));
                arrayList3.add(v6f.m(e0Var.W1));
                arrayList3.add(v6f.F(nm.M(24.0f)));
                srb srbVar = e0Var.R1;
                if (srbVar instanceof urb) {
                    urb urbVar = (urb) srbVar;
                    trb trbVar = e0Var.c2[e0Var.b2];
                    f8fVar2.V();
                    arrayList3.add(l2f.j(3, fj6.M0(2131754998, null), null, null, null, false, null, new a0(e0Var, (byte) 1)));
                    arrayList3.add(p2f.i(4, trbVar == null ? e0.V0() : dc7.i0(trbVar.from, false), false, null, null, null));
                    arrayList3.add(l2f.i(5, fj6.M0(2131755001, null), null, null, null));
                    arrayList3.add(p2f.i(6, trbVar == null ? e0.V0() : dc7.i0(trbVar.to, false), false, null, null, null));
                    f8fVar2.U();
                    k2d b22 = urbVar.author_id != 0 ? mk7.w1(e0Var.a).b2(Long.valueOf(urbVar.author_id)) : null;
                    String p = faf.p(b22);
                    int i9 = urbVar.installs_count;
                    if (b22 != null) {
                        arrayList3.add(v6f.E(nm.R2((i9 > 0 ? fj6.G(i9, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? fj6.a0(null, null, 2131754996, faf.r(b22)) : fj6.a0(null, null, 2131754996, h50.i("@", p))), yle.Rc, e0Var.K0, new pg2(e0Var, urbVar, (byte) 16), false)));
                    } else if (i9 > 0) {
                        arrayList3.add(v6f.E(fj6.G(i9, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList3.add(v6f.F(nm.M(32.0f)));
                break;
            case 2:
                r0 r0Var = (r0) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                arrayList4.add(v6f.E(null));
                arrayList4.add(v6f.m(r0Var.R1));
                arrayList4.add(v6f.E(null));
                arrayList4.add(v6f.k(r0Var.U1));
                arrayList4.add(v6f.E(null));
                arrayList4.add(v6f.k(r0Var.V1));
                arrayList4.add(v6f.E(null));
                if (r0Var.d2 != null) {
                    v6f e = v6f.e(1, fj6.M0(2131754995, null));
                    e.s = true;
                    arrayList4.add(e);
                    arrayList4.add(v6f.E(null));
                }
                arrayList4.add(v6f.m(r0Var.W1));
                break;
            case 3:
                o5 o5Var = (o5) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                List<rsc> list = o5Var.R1;
                if (list != null) {
                    for (rsc rscVar : list) {
                        d15 d15Var = o5Var.S1;
                        s sVar = new s(o5Var, rscVar, b2);
                        int i10 = m5.b;
                        v6f M = v6f.M(m5.class);
                        M.H = rscVar;
                        M.I = d15Var;
                        M.E = sVar;
                        arrayList5.add(M);
                    }
                    arrayList5.add(v6f.F(nm.M(16.0f)));
                    break;
                }
                break;
            case 4:
                ((ArrayList) obj).add(((k9) this.b).R1);
                break;
            case 5:
                final gb gbVar = (gb) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                eb ebVar = gbVar.H;
                ArrayList arrayList7 = gbVar.y;
                if (!gbVar.b && arrayList7.isEmpty()) {
                    arrayList6.add(v6f.k(gbVar.d));
                }
                SharedPreferences sharedPreferences = gbVar.getContext().getSharedPreferences("webhistory", 0);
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
                                fb fbVar = new fb(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                                fbVar.c = jSONObject.optDouble("rank", 0.0d);
                                arrayList.add(fbVar);
                                i11++;
                                i8 = i4;
                            } catch (Exception unused) {
                            }
                        }
                        i4 = i8;
                        Collections.sort(arrayList, new ua((byte) 0));
                        size = arrayList.size();
                        i5 = 0;
                    } catch (Exception unused2) {
                    }
                    while (i5 < size) {
                        Object obj3 = arrayList.get(i5);
                        i5++;
                        fb fbVar2 = (fb) obj3;
                        if (arrayList8.size() >= 20) {
                            arrayList7.size();
                            arrayList8.size();
                            if (!arrayList7.isEmpty()) {
                                arrayList6.add(v6f.k(gbVar.w));
                            }
                            i6 = 0;
                            while (i6 < arrayList7.size()) {
                                final String str4 = (String) arrayList7.get(i6);
                                boolean z4 = i6 == 0 ? i4 : 0;
                                boolean z5 = i6 == arrayList7.size() + (-1) ? i4 : 0;
                                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: wa
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b5 = b4;
                                        String str5 = str4;
                                        gb gbVar2 = gbVar;
                                        switch (b5) {
                                            case 0:
                                                gu guVar = gbVar2.Q;
                                                if (guVar != null) {
                                                    guVar.a(str5);
                                                    break;
                                                }
                                                break;
                                            default:
                                                gu guVar2 = gbVar2.Q;
                                                if (guVar2 != null) {
                                                    guVar2.a(str5);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                int i12 = ya.b;
                                v6f M2 = v6f.M(ya.class);
                                M2.A = i4;
                                M2.m = str4;
                                M2.E = onClickListener;
                                M2.r = z4;
                                M2.s = z5;
                                M2.H = Boolean.TRUE;
                                M2.I = gbVar;
                                arrayList6.add(M2);
                                i6++;
                                i4 = 1;
                            }
                            if (!arrayList8.isEmpty()) {
                                arrayList6.add(v6f.t(fj6.M0(2131742223, null), fj6.M0(2131742227, null), new j1(gbVar, (byte) 5)));
                                int i13 = 0;
                                while (i13 < arrayList8.size()) {
                                    final String str5 = (String) arrayList8.get(i13);
                                    boolean z6 = i13 == 0;
                                    final byte b5 = 1;
                                    boolean z7 = i13 == arrayList8.size() - 1;
                                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: wa
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b52 = b5;
                                            String str52 = str5;
                                            gb gbVar2 = gbVar;
                                            switch (b52) {
                                                case 0:
                                                    gu guVar = gbVar2.Q;
                                                    if (guVar != null) {
                                                        guVar.a(str52);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    gu guVar2 = gbVar2.Q;
                                                    if (guVar2 != null) {
                                                        guVar2.a(str52);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    int i14 = ya.b;
                                    v6f M3 = v6f.M(ya.class);
                                    M3.A = 0;
                                    M3.m = str5;
                                    M3.E = onClickListener2;
                                    M3.r = z6;
                                    M3.s = z7;
                                    M3.H = Boolean.TRUE;
                                    M3.I = gbVar;
                                    arrayList6.add(M3);
                                    i13++;
                                }
                            }
                            if (ebVar != null) {
                                ArrayList arrayList9 = ebVar.a;
                                if (!arrayList9.isEmpty()) {
                                    arrayList6.add(v6f.s(fj6.M0(2131742224, null)));
                                    while (b4 < arrayList9.size()) {
                                        dc7 dc7Var = (dc7) arrayList9.get(b4);
                                        if (!TextUtils.isEmpty(gb.a(dc7Var))) {
                                            int i15 = cb.b;
                                            v6f M4 = v6f.M(cb.class);
                                            M4.A = 3;
                                            M4.r = true;
                                            M4.I = dc7Var;
                                            arrayList6.add(M4);
                                        }
                                        b4++;
                                    }
                                    if (!ebVar.f) {
                                        arrayList6.add(v6f.q(arrayList6.size(), 32));
                                        arrayList6.add(v6f.q(arrayList6.size(), 32));
                                        arrayList6.add(v6f.q(arrayList6.size(), 32));
                                        break;
                                    }
                                }
                            }
                        } else {
                            arrayList8.add(fbVar2.a);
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
                    if (ebVar != null) {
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
                if (ebVar != null) {
                }
                break;
            case 6:
                kb kbVar = (kb) this.b;
                ArrayList arrayList10 = (ArrayList) obj;
                boolean z8 = kbVar.V1;
                if (kbVar.S1 != null) {
                    arrayList10.add(v6f.E(null));
                    arrayList10.add(v6f.v(fj6.M0(2131750925, null)));
                    v6f B = v6f.B(kbVar.U0(0), fj6.M0(z8 ? 2131750904 : 2131750902, null), 2);
                    pwb pwbVar = kbVar.S1;
                    B.N(pwbVar.promote || pwbVar.demote || (z8 && (pwbVar.kick || pwbVar.ban || pwbVar.unkick || pwbVar.unban)) || pwbVar.invite || pwbVar.join || pwbVar.leave || pwbVar.edit_rank);
                    B.f = !kbVar.X1;
                    B.E = new jb(kbVar, b4, b4);
                    arrayList10.add(B);
                    if (kbVar.X1) {
                        v6f A = v6f.A(3, fj6.M0(2131750907, null));
                        A.i = 1;
                        pwb pwbVar2 = kbVar.S1;
                        A.N(pwbVar2.promote || pwbVar2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            v6f A2 = v6f.A(4, fj6.M0(2131750910, null));
                            A2.i = 1;
                            pwb pwbVar3 = kbVar.S1;
                            A2.N(pwbVar3.kick || pwbVar3.ban || pwbVar3.unkick || pwbVar3.unban);
                            arrayList10.add(A2);
                        }
                        v6f A3 = v6f.A(5, fj6.M0(z8 ? 2131750911 : 2131750909, null));
                        A3.i = 1;
                        pwb pwbVar4 = kbVar.S1;
                        A3.N(pwbVar4.invite || pwbVar4.join);
                        arrayList10.add(A3);
                        v6f A4 = v6f.A(6, fj6.M0(z8 ? 2131750915 : 2131750914, null));
                        A4.i = 1;
                        A4.N(kbVar.S1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            v6f A5 = v6f.A(7, fj6.M0(2131750913, null));
                            A5.i = 1;
                            A5.N(kbVar.S1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    v6f B2 = v6f.B(kbVar.U0(1), fj6.M0(z8 ? 2131750905 : 2131750906, null), 8);
                    pwb pwbVar5 = kbVar.S1;
                    B2.N(pwbVar5.info || pwbVar5.settings || pwbVar5.invites || pwbVar5.group_call);
                    B2.f = !kbVar.Y1;
                    B2.E = new jb(kbVar, i8, b4);
                    arrayList10.add(B2);
                    if (kbVar.Y1) {
                        v6f A6 = v6f.A(9, fj6.M0(z8 ? 2131750918 : 2131750921, null));
                        A6.i = 1;
                        pwb pwbVar6 = kbVar.S1;
                        A6.N(pwbVar6.info || pwbVar6.settings);
                        arrayList10.add(A6);
                        v6f A7 = v6f.A(10, fj6.M0(2131750917, null));
                        A7.i = 1;
                        A7.N(kbVar.S1.invites);
                        arrayList10.add(A7);
                        v6f A8 = v6f.A(11, fj6.M0(2131750922, null));
                        A8.i = 1;
                        A8.N(kbVar.S1.group_call);
                        arrayList10.add(A8);
                    }
                    v6f B3 = v6f.B(kbVar.U0(2), fj6.M0(2131750903, null), 12);
                    pwb pwbVar7 = kbVar.S1;
                    B3.N(pwbVar7.delete || pwbVar7.edit || pwbVar7.pinned);
                    B3.f = !kbVar.Z1;
                    B3.E = new jb(kbVar, i7, b4);
                    arrayList10.add(B3);
                    if (kbVar.Z1) {
                        v6f A9 = v6f.A(13, fj6.M0(2131750920, null));
                        A9.i = 1;
                        A9.N(kbVar.S1.delete);
                        arrayList10.add(A9);
                        v6f A10 = v6f.A(14, fj6.M0(2131750919, null));
                        A10.i = 1;
                        A10.N(kbVar.S1.edit);
                        arrayList10.add(A10);
                        v6f A11 = v6f.A(15, fj6.M0(2131750908, null));
                        A11.i = 1;
                        A11.N(kbVar.S1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(v6f.E(null));
                    arrayList10.add(v6f.v(fj6.M0(2131750924, null)));
                    v6f A12 = v6f.A(16, fj6.M0(2131750923, null));
                    sp6 sp6Var = kbVar.U1;
                    int m = sp6Var == null ? 0 : sp6Var.m();
                    ArrayList arrayList11 = kbVar.T1;
                    A12.N(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (kbVar.T1 != null) {
                        for (int i16 = 0; i16 < kbVar.T1.size(); i16++) {
                            long n = gj3.n(((TLRPC.ChannelParticipant) kbVar.T1.get(i16)).peer);
                            k2d b23 = mk7.w1(kbVar.a).b2(Long.valueOf(n));
                            v6f v6fVar2 = new v6f(37);
                            v6fVar2.d = (-1) - i16;
                            v6fVar2.H = b23;
                            v6fVar2.i = 1;
                            sp6 sp6Var2 = kbVar.U1;
                            v6fVar2.N(sp6Var2 != null && sp6Var2.d(n));
                            arrayList10.add(v6fVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((dc) this.b).L0((ArrayList) obj, (f8f) obj2);
                break;
            case 8:
                kg2 kg2Var = (kg2) this.b;
                sdd sddVar = (sdd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && sddVar != null && (tL_textWithEntities = sddVar.result_text) != null) {
                    kg2Var.a(dc7.i0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (tL_error == null) {
                        tL_error = new TLRPC.TL_error();
                    }
                    kg2Var.a(null, tL_error);
                    break;
                }
            case 9:
                rd rdVar = (rd) this.b;
                z7d z7dVar = (z7d) obj;
                ArrayList arrayList12 = rdVar.b;
                rdVar.f = -1;
                rdVar.g = System.currentTimeMillis();
                if (z7dVar instanceof a8d) {
                    mk7.w1(rdVar.a).o4(z7dVar.users, false);
                    arrayList12.clear();
                    a8d a8dVar = (a8d) z7dVar;
                    arrayList12.addAll(a8dVar.tones);
                    rdVar.c = a8dVar.hash;
                    rdVar.d();
                    rdVar.c();
                    break;
                }
                break;
            case 10:
                ArrayList arrayList13 = (ArrayList) obj;
                arrayList13.add(((t00) this.b).S1);
                arrayList13.add(v6f.F(nm.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(v6f.j(-1, ((e10) this.b).T1));
                break;
            case 12:
                ((ArrayList) obj).add(v6f.j(-1, ((l10) this.b).T1));
                break;
            case 13:
                de0 de0Var = (de0) this.b;
                de0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                de0Var.x = false;
                z65 z65Var = de0Var.h;
                z65Var.b((Bitmap) obj2);
                vm0.d(z65Var, de0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = de0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((cf0) this.b).i0((ArrayList) obj, (f8f) obj2);
                break;
            case 15:
                ((rq0) this.b).h0((ArrayList) obj);
                break;
            case 16:
                vo voVar = (vo) this.b;
                String str6 = (String) obj;
                Long l = (Long) obj2;
                StringBuilder sb = new StringBuilder();
                if (l.longValue() > 0) {
                    sb.append("~");
                    sb.append(nm.j0(l.longValue(), false, false));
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
                            case ex7.S /* 30 */:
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
                    sb.append(fj6.M0(2131753928, null));
                }
                voVar.setText(sb);
                break;
            case 17:
                du0 du0Var = (du0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(v6f.j(-1, du0Var.U1));
                arrayList14.add(v6f.E(nm.X2(fj6.a0(null, null, 2131752923, du0Var.S1))));
                break;
            case 18:
                qu0 qu0Var = (qu0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = qu0Var.b;
                int size2 = arrayList16.size();
                int i17 = 0;
                while (i17 < size2) {
                    Object obj4 = arrayList16.get(i17);
                    i17++;
                    int i18 = e9b.b;
                    v6f M5 = v6f.M(e9b.class);
                    M5.H = (TL_stars.StarsTransaction) obj4;
                    M5.r = true;
                    arrayList15.add(M5);
                }
                if (qu0Var.h) {
                    arrayList15.add(v6f.e(-1, fj6.M0(2131745580, null)));
                    break;
                } else if (!qu0Var.f) {
                    for (int i19 = 0; i19 < 3; i19++) {
                        arrayList15.add(v6f.q(i19, 7));
                    }
                    break;
                }
                break;
            case 19:
                ny0 ny0Var = (ny0) this.b;
                m5d m5dVar = (m5d) obj;
                if (((TLRPC.TL_error) obj2) == null && (t0gVar = ny0Var.A0) != null) {
                    t0gVar.a(m5dVar);
                    ny0Var.s();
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
                Utilities.i.b(new ip1((String) obj, (String[]) this.b, (nbf) obj2));
                break;
        }
    }
}
