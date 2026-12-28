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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        o4f o4fVar;
        x51 x51Var = (x51) this.b;
        x51Var.P.dismiss();
        x51Var.H = (String) obj;
        x51Var.I = (h3c) obj2;
        x51Var.x = false;
        nm.r(x51Var.e);
        x51Var.n.setSticker(x51Var.H);
        x51Var.o0(true);
        xa xaVar = x51Var.a;
        if (xaVar == null || (o4fVar = xaVar.j3) == null) {
            return;
        }
        o4fVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        tub O0;
        za1 za1Var = (za1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = za1Var.J.isEmpty();
        ArrayList arrayList2 = za1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            d3f c = d3f.c(1, R.drawable.menu_call_create, ki6.M0(2131749132, null));
            c.r = true;
            arrayList.add(c);
            if (!za1Var.getUserConfig().a0 && !za1Var.getMessagesController().K3()) {
                d3f c2 = d3f.c(2, R.drawable.menu_add_tab_24, ki6.M0(2131749103, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(d3f.E(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = za1Var.J;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (O0 = za1Var.getMessagesController().O0(l)) != null) {
                    ea1 ea1Var = new ea1(za1Var, objArr == true ? 1 : 0);
                    int i3 = xa1.b;
                    d3f M = d3f.M(xa1.class);
                    M.H = O0;
                    M.E = ea1Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(d3f.E(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            wa1 wa1Var = (wa1) obj4;
            s sVar = new s(za1Var, wa1Var, (byte) 29);
            int i4 = ua1.b;
            d3f M2 = d3f.M(ua1.class);
            M2.H = wa1Var;
            M2.E = sVar;
            M2.N(za1Var.n0(wa1Var.c));
            arrayList.add(M2);
        }
        if (za1Var.I) {
            return;
        }
        arrayList.add(d3f.q(-1, 8));
        arrayList.add(d3f.q(-2, 8));
        arrayList.add(d3f.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        ed1 ed1Var = (ed1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = ed1Var.M;
        RectF rectF = ed1Var.C0;
        zc1 zc1Var = ed1Var.f;
        if (!ed1Var.g()) {
            Paint c = ed1Var.T.c(1.0f);
            zc1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            nx3 editText = zc1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), yv7.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (ed1Var.K == null) {
            runnable.run();
            return;
        }
        canvas.translate(-zc1Var.getEditText().t0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, ed1Var.K.getWidth(), ed1Var.K.getHeight(), yv7.d4, 31);
        rectF.set(0.0f, 1.0f, ed1Var.K.getWidth(), ed1Var.K.getHeight() - 1);
        ed1Var.h(ed1Var.T, canvas, rectF, 0.0f, true, (-zc1Var.getX()) - r13.getPaddingLeft(), ((-zc1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(yv7.u2);
        canvas.drawBitmap(ed1Var.K, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((ai1) this.b).L0((ArrayList) obj, (o4f) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        m9b m9bVar;
        yk1 yk1Var = (yk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        yk1Var.U0 = -1;
        tub O0 = gj7.w1(yk1Var.r0).O0(Long.valueOf(-yk1Var.s0));
        vub P0 = gj7.w1(yk1Var.r0).P0(-yk1Var.s0);
        int i = P0 != null ? P0.stats_dc : -1;
        if (yk1Var.e1) {
            arrayList.add(d3f.g(yk1Var.v0));
            m9b m9bVar2 = yk1Var.o1;
            if (m9bVar2 != null && !m9bVar2.l) {
                arrayList.add(d3f.h(5, i, m9bVar2));
                arrayList.add(d3f.D(-1, null));
            }
            m9b m9bVar3 = yk1Var.p1;
            if (m9bVar3 != null && !m9bVar3.l) {
                arrayList.add(d3f.h(2, i, m9bVar3));
                arrayList.add(d3f.D(-2, null));
            }
        }
        if (yk1Var.f1 && (m9bVar = yk1Var.q1) != null && !m9bVar.l) {
            arrayList.add(d3f.h(2, i, m9bVar));
            arrayList.add(d3f.D(-3, null));
        }
        if (yk1Var.r1) {
            arrayList.add(d3f.b(ki6.M0(2131748019, null)));
            arrayList.add(d3f.w(yk1Var.s1));
            arrayList.add(d3f.w(yk1Var.t1));
            arrayList.add(d3f.w(yk1Var.u1));
            arrayList.add(d3f.D(-4, yk1Var.x0));
        }
        if (O0 != null && O0.creator) {
            if (yk1Var.e1) {
                arrayList.add(d3f.b(ki6.M0(2131748040, null)));
                arrayList.add(d3f.k(yk1Var.z0));
                arrayList.add(d3f.D(-5, yk1Var.w0));
                int f = gj7.w1(yk1Var.r0).r4.j2.f();
                String M0 = ki6.M0(2131747999, null);
                boolean z = false;
                int i2 = yk1Var.u0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    spannableStringBuilder.append((CharSequence) "  L");
                    so2 so2Var = new so2(0, new qd(i2, null, context, false));
                    so2Var.s = nm.M(1.0f);
                    spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M0 = spannableStringBuilder;
                }
                d3f i3 = d3f.i(1, M0);
                if (yk1Var.u0 >= f && yk1Var.m1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(d3f.D(-8, ki6.M0(2131747998, null)));
            }
            if (yk1Var.f1) {
                arrayList.add(d3f.b(ki6.M0(2131748007, null)));
                arrayList.add(d3f.j(3, yk1Var.F0));
                arrayList.add(d3f.D(-6, yk1Var.y0));
            }
        }
        if (pe2.V(gj7.w1(yk1Var.r0).O0(Long.valueOf(-yk1Var.s0))) && gj7.w1(yk1Var.r0).r4.S2.f) {
            arrayList.add(zb.i(4, aje.u0(aje.dk, yk1Var.q0), ab2.j0(ki6.M0(2131752411, null)), ki6.M0(2131752412, null)));
            arrayList.add(d3f.D(-7, null));
        }
        if (!yk1Var.d1.a()) {
            arrayList.add(d3f.D(-10, null));
        } else {
            yk1Var.U0 = arrayList.size();
            arrayList.add(d3f.n(yk1Var.W0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        sk1 sk1Var = (sk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        uk1 uk1Var = sk1Var.f;
        int i = sk1Var.d;
        int i2 = uk1.H;
        ArrayList arrayList2 = i == 0 ? uk1Var.s : uk1Var.r;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = l7b.b;
            d3f M = d3f.M(l7b.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList.add(M);
        }
        if (TextUtils.isEmpty(i == 0 ? uk1Var.w : uk1Var.n)) {
            return;
        }
        arrayList.add(d3f.q(arrayList.size(), 7));
        arrayList.add(d3f.q(arrayList.size(), 7));
        arrayList.add(d3f.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).z0((Canvas) obj, (v7f) obj2);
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
        o4f o4fVar;
        String str2;
        CharSequence charSequence;
        mu6 mu6Var;
        f32 f32Var = (f32) this.b;
        ArrayList arrayList = (ArrayList) obj;
        o4f o4fVar2 = (o4f) obj2;
        boolean z2 = f32Var.h0;
        ArrayList arrayList2 = f32Var.e0;
        bj7 bj7Var = f32Var.b0;
        ArrayList arrayList3 = f32Var.c0;
        HashSet hashSet = f32Var.a0;
        ArrayList arrayList4 = f32Var.d0;
        arrayList.add(d3f.G(-100, nm.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(f32Var.S)) {
            o4fVar2.V();
            for (int i = 0; i < f32Var.W.size(); i++) {
                mu6 mu6Var2 = (mu6) f32Var.W.get(i);
                mu6Var2.e.Z5(null, true);
                d3f i2 = cna.i(mu6Var2, new x22(f32Var, b));
                i2.N(hashSet.contains(mu6Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (f32Var.V) {
                arrayList.add(d3f.q(11, 4));
                arrayList.add(d3f.q(12, 4));
                arrayList.add(d3f.q(13, 4));
            }
            o4fVar2.U();
            if (bj7Var != null) {
                ArrayList arrayList5 = bj7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        mu6Var = new mu6();
                        arrayList3.add(mu6Var);
                    } else {
                        mu6Var = (mu6) arrayList3.get(i3);
                    }
                    if (mu6Var.e != arrayList5.get(i3)) {
                        f32Var.A0--;
                        mu6Var.e = (xa7) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (bj7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(d3f.D(-98, null));
                }
                o4fVar2.V();
                arrayList.add(d3f.u(45, ki6.M0(2131753858, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    mu6 mu6Var3 = (mu6) arrayList3.get(i4);
                    d3f i5 = cna.i(mu6Var3, new x22(f32Var, (byte) 0));
                    i5.N(hashSet.contains(mu6Var3));
                    arrayList.add(i5);
                }
                if (bj7Var.f) {
                    arrayList.add(d3f.q(41, 4));
                    arrayList.add(d3f.q(42, 4));
                    arrayList.add(d3f.q(43, 4));
                }
                if (!bj7Var.f && !bj7Var.e) {
                    d3f c = d3f.c(f32Var.j0, R.drawable.arrow_more, ki6.M0(2131744895, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                o4fVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || f32Var.m0 >= 0 || f32Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(d3f.D(-98, null));
                }
                o4fVar2.V();
                arrayList.add(d3f.u(((f32Var.m0 >= 0 || f32Var.o0) && arrayList4.isEmpty()) ? 25 : 20, ki6.M0(2131753861, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    mu6 mu6Var4 = (mu6) arrayList4.get(i6);
                    mu6Var4.e.Z5(f32Var.S, true);
                    d3f i7 = cna.i(mu6Var4, new x22(f32Var, (byte) 0));
                    i7.N(hashSet.contains(mu6Var4));
                    arrayList.add(i7);
                }
                if (f32Var.m0 >= 0 || f32Var.o0) {
                    arrayList.add(d3f.q(21, 4));
                    arrayList.add(d3f.q(22, 4));
                    arrayList.add(d3f.q(23, 4));
                }
                if (f32Var.r0) {
                    d3f c2 = d3f.c(z2 ? 1 : 0, R.drawable.arrow_more, ki6.M0(2131744895, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                o4fVar2.U();
            }
        } else {
            String lowerCase = f32Var.S.toLowerCase();
            String N3 = nm.N3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < f32Var.W.size()) {
                mu6 mu6Var5 = (mu6) f32Var.W.get(i8);
                String str3 = mu6Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String N32 = nm.N3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || g59.s(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                        z = true;
                        str = mu6Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            o4fVar = o4fVar2;
                            String N33 = nm.N3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || g59.s(" ", lowerCase, lowerCase3) || N33.startsWith(N3) || N33.contains(" ".concat(N3));
                        } else {
                            o4fVar = o4fVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(d3f.D(-97, null));
                                } else {
                                    str2 = null;
                                }
                                o4fVar.V();
                                arrayList.add(d3f.u(10, ki6.M0(2131753859, str2)));
                                z6 = true;
                            }
                            mu6Var5.e.Z5(f32Var.S, true);
                            d3f i9 = cna.i(mu6Var5, new x22(f32Var, (byte) 0));
                            i9.N(hashSet.contains(mu6Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        o4fVar2 = o4fVar;
                    }
                }
                z = false;
                str = mu6Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                o4fVar2 = o4fVar;
            }
            o4f o4fVar3 = o4fVar2;
            o4fVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || f32Var.m0 >= 0 || f32Var.o0)) {
                if (arrayList.size() > size) {
                    arrayList.add(d3f.D(-98, null));
                }
                o4fVar3.V();
                arrayList.add(d3f.u(((f32Var.m0 >= 0 || f32Var.o0) && arrayList4.isEmpty()) ? 25 : 20, ki6.M0(2131753861, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    mu6 mu6Var6 = (mu6) arrayList4.get(i10);
                    mu6Var6.e.Z5(f32Var.S, true);
                    d3f i11 = cna.i(mu6Var6, new x22(f32Var, (byte) 0));
                    i11.N(hashSet.contains(mu6Var6));
                    arrayList.add(i11);
                }
                if (f32Var.m0 >= 0 || f32Var.o0) {
                    arrayList.add(d3f.q(21, 4));
                    arrayList.add(d3f.q(22, 4));
                    arrayList.add(d3f.q(23, 4));
                }
                if (f32Var.r0) {
                    d3f c3 = d3f.c(z2 ? 1 : 0, R.drawable.arrow_more, ki6.M0(2131744895, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                o4fVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || f32Var.s0 >= 0 || f32Var.B0)) {
                if (arrayList.size() > size) {
                    arrayList.add(d3f.D(-96, null));
                }
                o4fVar3.V();
                arrayList.add(d3f.u(((f32Var.s0 >= 0 || f32Var.B0) && arrayList2.isEmpty()) ? 35 : 30, ki6.M0(2131753860, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    mu6 mu6Var7 = (mu6) arrayList2.get(i12);
                    mu6Var7.e.Z5(f32Var.S, true);
                    d3f i13 = cna.i(mu6Var7, new x22(f32Var, (byte) 0));
                    i13.N(hashSet.contains(mu6Var7));
                    arrayList.add(i13);
                }
                if (f32Var.s0 >= 0 || f32Var.B0) {
                    arrayList.add(d3f.q(31, 4));
                    arrayList.add(d3f.q(32, 4));
                    arrayList.add(d3f.q(33, 4));
                }
                if (f32Var.v0) {
                    d3f c4 = d3f.c(f32Var.i0, R.drawable.arrow_more, ki6.M0(2131744895, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                o4fVar3.U();
            }
        }
        if (arrayList.size() > size || f32Var.V) {
            charSequence = null;
        } else if (TextUtils.isEmpty(f32Var.S)) {
            charSequence = null;
            arrayList.add(d32.i(ki6.M0(2131747813, null), ki6.M0(2131747814, null)));
        } else {
            charSequence = null;
            arrayList.add(d32.i(nm.X2(ki6.a0(null, null, f32Var.S.length() >= 3 ? 2131747810 : 2131747811, f32Var.S)), ki6.M0(2131747812, null)));
        }
        arrayList.add(d3f.D(-99, charSequence));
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
    @Override // w7f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        d3f i;
        ylc ylcVar;
        d3f i2;
        ylc ylcVar2;
        String substring;
        String str2;
        d3f i3;
        ylc ylcVar3;
        String substring2;
        String substring3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        zwf zwfVar;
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
                o4f o4fVar = (o4f) obj2;
                boolean[] zArr = a1Var.j2;
                boolean[] zArr2 = a1Var.k2;
                z0 z0Var = a1Var.t2;
                arrayList.add(d3f.E(null));
                arrayList.add(d3f.m(a1Var.r2));
                arrayList.add(d3f.E(null));
                o4fVar.J = true;
                o4fVar.V();
                z0 z0Var2 = a1Var.s2;
                int selectedTab = z0Var2 != null ? z0Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = a1Var.l2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList.add(cze.i(3, ki6.M0(2131754983, null), null, null, null));
                    } else {
                        String G0 = yye.G0(a1Var.l2, null, zArr2);
                        String M0 = ki6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            G0 = yye.B0(G0);
                        }
                        arrayList.add(cze.i(3, substring2, G0, substring3, null));
                    }
                    arrayList.add(a1Var.e1() ? a1Var.g1(4, a1Var.S1, false) : gze.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b2), null, null));
                    String G02 = yye.G0(a1Var.m2, zArr, null);
                    String M02 = ki6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        G02 = yye.B0(G02);
                    }
                    StringBuilder s = rh4.s(G02);
                    s.append(a1Var.n2 != null ? h50.k(new StringBuilder(" ("), a1Var.n2, ")") : "");
                    arrayList.add(cze.j(5, str2, s.toString(), substring, new b(a1Var, (byte) 5), a1Var.p2, new b(a1Var, (byte) 6), null));
                    boolean e1 = a1Var.e1();
                    boolean z = a1Var.T1;
                    if (e1) {
                        if (z || (ylcVar3 = a1Var.V1) == null) {
                            ylcVar3 = a1Var.S1;
                        }
                        i3 = a1Var.g1(6, ylcVar3, z);
                    } else {
                        i3 = gze.i(z ? 7 : 6, a1Var.U1, false, null, null, !z ? new b(a1Var, b4) : null);
                    }
                    arrayList.add(i3);
                } else if (selectedTab == 1) {
                    arrayList.add(d3f.k(z0Var));
                    if (z0Var.getSelectedTone() instanceof t0) {
                        arrayList.add(d3f.j(10, a1Var.v2));
                        o4fVar.U();
                        arrayList.add(d3f.D(11, null));
                        o4fVar.V();
                    }
                    if ((z0Var.getSelectedTab() >= 0 || a1Var.p2) && (!(z0Var.getSelectedTone() instanceof t0) || TextUtils.equals(a1Var.w2.getText().toString(), a1Var.E2))) {
                        arrayList.add(cze.j(7, ki6.M0(2131754981, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        boolean e12 = a1Var.e1();
                        boolean z2 = a1Var.W1;
                        if (e12) {
                            if (z2 || (ylcVar2 = a1Var.Y1) == null) {
                                ylcVar2 = a1Var.S1;
                            }
                            i2 = a1Var.g1(8, ylcVar2, z2);
                        } else {
                            i2 = gze.i(z2 ? 7 : 6, a1Var.X1, false, null, null, !z2 ? new b(a1Var, b4) : null);
                        }
                        arrayList.add(i2);
                    } else {
                        arrayList.add(cze.j(5, ki6.M0(2131754984, null), null, null, null, a1Var.p2, new b(a1Var, (byte) 6), null));
                        arrayList.add(a1Var.e1() ? a1Var.g1(6, a1Var.S1, false) : gze.i(a1Var.W1 ? 7 : 6, a1Var.R1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList.add(cze.i(3, ki6.M0(2131754984, null), null, null, null));
                    arrayList.add(a1Var.e1() ? a1Var.g1(4, a1Var.S1, false) : gze.i(4, a1Var.R1, a1Var.Q2, new b(a1Var, b2), null, null));
                    arrayList.add(cze.i(5, ki6.M0(2131754981, null), null, null, null));
                    boolean e13 = a1Var.e1();
                    boolean z3 = a1Var.Z1;
                    if (e13) {
                        if (z3 || (ylcVar = a1Var.b2) == null) {
                            ylcVar = a1Var.S1;
                        }
                        i = a1Var.g1(6, ylcVar, z3);
                    } else {
                        i = gze.i(z3 ? 7 : 6, a1Var.a2, false, null, null, !z3 ? new b(a1Var, b4) : null);
                    }
                    arrayList.add(i);
                }
                o4fVar.U();
                if (a1Var.d1()) {
                    arrayList.add(d3f.D(21, null));
                    o4fVar.V();
                    arrayList.add(d3f.j(20, a1Var.R2));
                    o4fVar.U();
                    arrayList.add(d3f.D(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList.add(d3f.E(null));
                    break;
                }
                break;
            case 1:
                e0 e0Var = (e0) this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                o4f o4fVar2 = (o4f) obj2;
                o4fVar2.J = true;
                arrayList2.add(d3f.E(null));
                FrameLayout frameLayout = e0Var.U1;
                d3f d3fVar = new d3f(-4);
                d3fVar.c = frameLayout;
                d3fVar.A = -1;
                d3fVar.e = true;
                arrayList2.add(d3fVar);
                arrayList2.add(d3f.E(null));
                arrayList2.add(d3f.m(e0Var.V1));
                arrayList2.add(d3f.F(nm.M(1.0f)));
                arrayList2.add(d3f.m(e0Var.W1));
                arrayList2.add(d3f.F(nm.M(24.0f)));
                lpb lpbVar = e0Var.R1;
                if (lpbVar instanceof npb) {
                    npb npbVar = (npb) lpbVar;
                    mpb mpbVar = e0Var.c2[e0Var.b2];
                    o4fVar2.V();
                    arrayList2.add(cze.j(3, ki6.M0(2131754998, null), null, null, null, false, null, new a0(e0Var, b5)));
                    arrayList2.add(gze.i(4, mpbVar == null ? e0.V0() : xa7.i0(mpbVar.from, false), false, null, null, null));
                    arrayList2.add(cze.i(5, ki6.M0(2131755001, null), null, null, null));
                    arrayList2.add(gze.i(6, mpbVar == null ? e0.V0() : xa7.i0(mpbVar.to, false), false, null, null, null));
                    o4fVar2.U();
                    qzc b22 = npbVar.author_id != 0 ? gj7.w1(e0Var.a).b2(Long.valueOf(npbVar.author_id)) : null;
                    String p = n6f.p(b22);
                    int i5 = npbVar.installs_count;
                    if (b22 != null) {
                        arrayList2.add(d3f.E(nm.R2((i5 > 0 ? ki6.G(i5, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? ki6.a0(null, null, 2131754996, n6f.r(b22)) : ki6.a0(null, null, 2131754996, h50.i("@", p))), aje.Rc, e0Var.K0, new og2(e0Var, npbVar, (byte) 16), false)));
                    } else if (i5 > 0) {
                        arrayList2.add(d3f.E(ki6.G(i5, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList2.add(d3f.F(nm.M(32.0f)));
                break;
            case 2:
                r0 r0Var = (r0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                arrayList3.add(d3f.E(null));
                arrayList3.add(d3f.m(r0Var.R1));
                arrayList3.add(d3f.E(null));
                arrayList3.add(d3f.k(r0Var.U1));
                arrayList3.add(d3f.E(null));
                arrayList3.add(d3f.k(r0Var.V1));
                arrayList3.add(d3f.E(null));
                if (r0Var.d2 != null) {
                    d3f e = d3f.e(1, ki6.M0(2131754995, null));
                    e.s = true;
                    arrayList3.add(e);
                    arrayList3.add(d3f.E(null));
                }
                arrayList3.add(d3f.m(r0Var.W1));
                break;
            case 3:
                o5 o5Var = (o5) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                List<zpc> list = o5Var.R1;
                if (list != null) {
                    for (zpc zpcVar : list) {
                        c15 c15Var = o5Var.S1;
                        s sVar = new s(o5Var, zpcVar, b3);
                        int i6 = m5.b;
                        d3f M = d3f.M(m5.class);
                        M.H = zpcVar;
                        M.I = c15Var;
                        M.E = sVar;
                        arrayList4.add(M);
                    }
                    arrayList4.add(d3f.F(nm.M(16.0f)));
                    break;
                }
                break;
            case 4:
                ((ArrayList) obj).add(((k9) this.b).R1);
                break;
            case 5:
                final gb gbVar = (gb) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                eb ebVar = gbVar.H;
                ArrayList arrayList6 = gbVar.y;
                if (!gbVar.b && arrayList6.isEmpty()) {
                    arrayList5.add(d3f.k(gbVar.d));
                }
                SharedPreferences sharedPreferences = gbVar.getContext().getSharedPreferences("webhistory", 0);
                ArrayList arrayList7 = new ArrayList();
                String string = sharedPreferences.getString("queries_json", null);
                if (string != null) {
                    try {
                        ArrayList arrayList8 = new ArrayList();
                        JSONArray jSONArray = new JSONArray(string);
                        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i7);
                            fb fbVar = new fb(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                            fbVar.c = jSONObject.optDouble("rank", 0.0d);
                            arrayList8.add(fbVar);
                        }
                        Collections.sort(arrayList8, new ua((byte) 0));
                        int size = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj3 = arrayList8.get(i8);
                            i8++;
                            fb fbVar2 = (fb) obj3;
                            if (arrayList7.size() < 20) {
                                arrayList7.add(fbVar2.a);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                arrayList6.size();
                arrayList7.size();
                if (!arrayList6.isEmpty()) {
                    arrayList5.add(d3f.k(gbVar.w));
                }
                int i9 = 0;
                while (i9 < arrayList6.size()) {
                    final String str4 = (String) arrayList6.get(i9);
                    boolean z4 = i9 == 0;
                    boolean z5 = i9 == arrayList6.size() - 1;
                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: wa
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str5 = str4;
                            gb gbVar2 = gbVar;
                            switch (b7) {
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
                    int i10 = ya.b;
                    d3f M2 = d3f.M(ya.class);
                    M2.A = 1;
                    M2.m = str4;
                    M2.E = onClickListener;
                    M2.r = z4;
                    M2.s = z5;
                    M2.H = Boolean.TRUE;
                    M2.I = gbVar;
                    arrayList5.add(M2);
                    i9++;
                }
                if (!arrayList7.isEmpty()) {
                    arrayList5.add(d3f.t(ki6.M0(2131742258, null), ki6.M0(2131742262, null), new j1(gbVar, (byte) 5)));
                    int i11 = 0;
                    while (i11 < arrayList7.size()) {
                        final String str5 = (String) arrayList7.get(i11);
                        boolean z6 = i11 == 0;
                        boolean z7 = i11 == arrayList7.size() - 1;
                        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: wa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                String str52 = str5;
                                gb gbVar2 = gbVar;
                                switch (b7) {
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
                        int i12 = ya.b;
                        d3f M3 = d3f.M(ya.class);
                        M3.A = 0;
                        M3.m = str5;
                        M3.E = onClickListener2;
                        M3.r = z6;
                        M3.s = z7;
                        M3.H = Boolean.TRUE;
                        M3.I = gbVar;
                        arrayList5.add(M3);
                        i11++;
                    }
                }
                if (ebVar != null) {
                    ArrayList arrayList9 = ebVar.a;
                    if (!arrayList9.isEmpty()) {
                        arrayList5.add(d3f.s(ki6.M0(2131742259, null)));
                        while (b6 < arrayList9.size()) {
                            xa7 xa7Var = (xa7) arrayList9.get(b6);
                            if (!TextUtils.isEmpty(gb.a(xa7Var))) {
                                int i13 = cb.b;
                                d3f M4 = d3f.M(cb.class);
                                M4.A = 3;
                                M4.r = true;
                                M4.I = xa7Var;
                                arrayList5.add(M4);
                            }
                            b6++;
                        }
                        if (!ebVar.f) {
                            arrayList5.add(d3f.q(arrayList5.size(), 32));
                            arrayList5.add(d3f.q(arrayList5.size(), 32));
                            arrayList5.add(d3f.q(arrayList5.size(), 32));
                            break;
                        }
                    }
                }
                break;
            case 6:
                kb kbVar = (kb) this.b;
                ArrayList arrayList10 = (ArrayList) obj;
                boolean z8 = kbVar.V1;
                if (kbVar.S1 != null) {
                    arrayList10.add(d3f.E(null));
                    arrayList10.add(d3f.v(ki6.M0(2131750925, null)));
                    d3f B = d3f.B(kbVar.U0(0), ki6.M0(z8 ? 2131750904 : 2131750902, null), 2);
                    hub hubVar = kbVar.S1;
                    B.N(hubVar.promote || hubVar.demote || (z8 && (hubVar.kick || hubVar.ban || hubVar.unkick || hubVar.unban)) || hubVar.invite || hubVar.join || hubVar.leave || hubVar.edit_rank);
                    B.f = !kbVar.X1;
                    B.E = new jb(kbVar, b6, b6);
                    arrayList10.add(B);
                    if (kbVar.X1) {
                        d3f A = d3f.A(3, ki6.M0(2131750907, null));
                        A.i = 1;
                        hub hubVar2 = kbVar.S1;
                        A.N(hubVar2.promote || hubVar2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            d3f A2 = d3f.A(4, ki6.M0(2131750910, null));
                            A2.i = 1;
                            hub hubVar3 = kbVar.S1;
                            A2.N(hubVar3.kick || hubVar3.ban || hubVar3.unkick || hubVar3.unban);
                            arrayList10.add(A2);
                        }
                        d3f A3 = d3f.A(5, ki6.M0(z8 ? 2131750911 : 2131750909, null));
                        A3.i = 1;
                        hub hubVar4 = kbVar.S1;
                        A3.N(hubVar4.invite || hubVar4.join);
                        arrayList10.add(A3);
                        d3f A4 = d3f.A(6, ki6.M0(z8 ? 2131750915 : 2131750914, null));
                        A4.i = 1;
                        A4.N(kbVar.S1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            d3f A5 = d3f.A(7, ki6.M0(2131750913, null));
                            A5.i = 1;
                            A5.N(kbVar.S1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    d3f B2 = d3f.B(kbVar.U0(1), ki6.M0(z8 ? 2131750905 : 2131750906, null), 8);
                    hub hubVar5 = kbVar.S1;
                    B2.N(hubVar5.info || hubVar5.settings || hubVar5.invites || hubVar5.group_call);
                    B2.f = !kbVar.Y1;
                    B2.E = new jb(kbVar, b5, b6);
                    arrayList10.add(B2);
                    if (kbVar.Y1) {
                        d3f A6 = d3f.A(9, ki6.M0(z8 ? 2131750918 : 2131750921, null));
                        A6.i = 1;
                        hub hubVar6 = kbVar.S1;
                        A6.N(hubVar6.info || hubVar6.settings);
                        arrayList10.add(A6);
                        d3f A7 = d3f.A(10, ki6.M0(2131750917, null));
                        A7.i = 1;
                        A7.N(kbVar.S1.invites);
                        arrayList10.add(A7);
                        d3f A8 = d3f.A(11, ki6.M0(2131750922, null));
                        A8.i = 1;
                        A8.N(kbVar.S1.group_call);
                        arrayList10.add(A8);
                    }
                    d3f B3 = d3f.B(kbVar.U0(2), ki6.M0(2131750903, null), 12);
                    hub hubVar7 = kbVar.S1;
                    B3.N(hubVar7.delete || hubVar7.edit || hubVar7.pinned);
                    B3.f = !kbVar.Z1;
                    B3.E = new jb(kbVar, i4, b6);
                    arrayList10.add(B3);
                    if (kbVar.Z1) {
                        d3f A9 = d3f.A(13, ki6.M0(2131750920, null));
                        A9.i = 1;
                        A9.N(kbVar.S1.delete);
                        arrayList10.add(A9);
                        d3f A10 = d3f.A(14, ki6.M0(2131750919, null));
                        A10.i = 1;
                        A10.N(kbVar.S1.edit);
                        arrayList10.add(A10);
                        d3f A11 = d3f.A(15, ki6.M0(2131750908, null));
                        A11.i = 1;
                        A11.N(kbVar.S1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(d3f.E(null));
                    arrayList10.add(d3f.v(ki6.M0(2131750924, null)));
                    d3f A12 = d3f.A(16, ki6.M0(2131750923, null));
                    xo6 xo6Var = kbVar.U1;
                    int m = xo6Var == null ? 0 : xo6Var.m();
                    ArrayList arrayList11 = kbVar.T1;
                    A12.N(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (kbVar.T1 != null) {
                        for (int i14 = 0; i14 < kbVar.T1.size(); i14++) {
                            long n = fj3.n(((TLRPC.ChannelParticipant) kbVar.T1.get(i14)).peer);
                            qzc b23 = gj7.w1(kbVar.a).b2(Long.valueOf(n));
                            d3f d3fVar2 = new d3f(37);
                            d3fVar2.d = (-1) - i14;
                            d3fVar2.H = b23;
                            d3fVar2.i = 1;
                            xo6 xo6Var2 = kbVar.U1;
                            d3fVar2.N(xo6Var2 != null && xo6Var2.d(n));
                            arrayList10.add(d3fVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((dc) this.b).L0((ArrayList) obj, (o4f) obj2);
                break;
            case 8:
                jg2 jg2Var = (jg2) this.b;
                yad yadVar = (yad) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && yadVar != null && (tL_textWithEntities = yadVar.result_text) != null) {
                    jg2Var.a(xa7.i0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (tL_error == null) {
                        tL_error = new TLRPC.TL_error();
                    }
                    jg2Var.a(null, tL_error);
                    break;
                }
            case 9:
                rd rdVar = (rd) this.b;
                f5d f5dVar = (f5d) obj;
                ArrayList arrayList12 = rdVar.b;
                rdVar.f = -1;
                rdVar.g = System.currentTimeMillis();
                if (f5dVar instanceof g5d) {
                    gj7.w1(rdVar.a).q4(f5dVar.users, false);
                    arrayList12.clear();
                    g5d g5dVar = (g5d) f5dVar;
                    arrayList12.addAll(g5dVar.tones);
                    rdVar.c = g5dVar.hash;
                    rdVar.d();
                    rdVar.c();
                    break;
                }
                break;
            case 10:
                ArrayList arrayList13 = (ArrayList) obj;
                arrayList13.add(((t00) this.b).S1);
                arrayList13.add(d3f.F(nm.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(d3f.j(-1, ((e10) this.b).T1));
                break;
            case 12:
                ((ArrayList) obj).add(d3f.j(-1, ((l10) this.b).T1));
                break;
            case 13:
                de0 de0Var = (de0) this.b;
                de0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                de0Var.x = false;
                y65 y65Var = de0Var.h;
                y65Var.b((Bitmap) obj2);
                vm0.d(y65Var, de0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = de0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((cf0) this.b).i0((ArrayList) obj, (o4f) obj2);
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
                            case yv7.S /* 30 */:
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
                    sb.append(ki6.M0(2131753928, null));
                }
                voVar.setText(sb);
                break;
            case 17:
                du0 du0Var = (du0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(d3f.j(-1, du0Var.U1));
                arrayList14.add(d3f.E(nm.X2(ki6.a0(null, null, 2131752923, du0Var.S1))));
                break;
            case 18:
                qu0 qu0Var = (qu0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = qu0Var.b;
                int size2 = arrayList16.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj4 = arrayList16.get(i15);
                    i15++;
                    int i16 = l7b.b;
                    d3f M5 = d3f.M(l7b.class);
                    M5.H = (TL_stars.StarsTransaction) obj4;
                    M5.r = true;
                    arrayList15.add(M5);
                }
                if (qu0Var.h) {
                    arrayList15.add(d3f.e(-1, ki6.M0(2131745613, null)));
                    break;
                } else if (!qu0Var.f) {
                    for (int i17 = 0; i17 < 3; i17++) {
                        arrayList15.add(d3f.q(i17, 7));
                    }
                    break;
                }
                break;
            case 19:
                ny0 ny0Var = (ny0) this.b;
                s2d s2dVar = (s2d) obj;
                if (((TLRPC.TL_error) obj2) == null && (zwfVar = ny0Var.A0) != null) {
                    zwfVar.a(s2dVar);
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
                Utilities.i.b(new up1((String) obj, (String[]) this.b, (w7f) obj2, b));
                break;
        }
    }
}
