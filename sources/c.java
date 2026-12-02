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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        qec qecVar;
        s41 s41Var = (s41) this.b;
        s41Var.M.dismiss();
        s41Var.E = (String) obj;
        s41Var.F = (TLRPC.InputDocument) obj2;
        s41Var.x = false;
        gl.r(s41Var.e);
        s41Var.n.setSticker(s41Var.E);
        s41Var.g0(true);
        va vaVar = s41Var.a;
        if (vaVar == null || (qecVar = vaVar.g3) == null) {
            return;
        }
        qecVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        w91 w91Var = (w91) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = w91Var.G.isEmpty();
        ArrayList arrayList2 = w91Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            hdc c = hdc.c(1, R.drawable.menu_call_create, ue6.M0(2131749236, null));
            c.r = true;
            arrayList.add(c);
            if (!w91Var.getUserConfig().X && !w91Var.getMessagesController().E3()) {
                hdc c2 = hdc.c(2, R.drawable.menu_add_tab_24, ue6.M0(2131749207, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(hdc.D(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = w91Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = w91Var.getMessagesController().M0(l)) != null) {
                    y81 y81Var = new y81(w91Var, objArr == true ? 1 : 0);
                    int i3 = u91.b;
                    hdc L = hdc.L(u91.class);
                    L.H = M0;
                    L.E = y81Var;
                    arrayList.add(L);
                }
            }
            arrayList.add(hdc.D(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            t91 t91Var = (t91) obj4;
            t tVar = new t(w91Var, t91Var, (byte) 29);
            int i4 = r91.b;
            hdc L2 = hdc.L(r91.class);
            L2.H = t91Var;
            L2.E = tVar;
            L2.M(w91Var.f0(t91Var.c));
            arrayList.add(L2);
        }
        if (w91Var.F) {
            return;
        }
        arrayList.add(hdc.q(-1, 8));
        arrayList.add(hdc.q(-2, 8));
        arrayList.add(hdc.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        dc1 dc1Var = (dc1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = dc1Var.J;
        RectF rectF = dc1Var.z0;
        xb1 xb1Var = dc1Var.f;
        if (!dc1Var.g()) {
            Paint c = dc1Var.Q.c(1.0f);
            xb1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            fv3 editText = xb1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), or7.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (dc1Var.H == null) {
            runnable.run();
            return;
        }
        canvas.translate(-xb1Var.getEditText().q0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, dc1Var.H.getWidth(), dc1Var.H.getHeight(), or7.d4, 31);
        rectF.set(0.0f, 1.0f, dc1Var.H.getWidth(), dc1Var.H.getHeight() - 1);
        dc1Var.h(dc1Var.Q, canvas, rectF, 0.0f, true, (-xb1Var.getX()) - r13.getPaddingLeft(), ((-xb1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(or7.u2);
        canvas.drawBitmap(dc1Var.H, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((bh1) this.b).D0((ArrayList) obj, (qec) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        i6b i6bVar;
        wj1 wj1Var = (wj1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wj1Var.R0 = -1;
        TLRPC.Chat M0 = fg7.s1(wj1Var.o0).M0(Long.valueOf(-wj1Var.p0));
        TLRPC.ChatFull N0 = fg7.s1(wj1Var.o0).N0(-wj1Var.p0);
        int i = N0 != null ? N0.stats_dc : -1;
        if (wj1Var.b1) {
            arrayList.add(hdc.g(wj1Var.s0));
            i6b i6bVar2 = wj1Var.l1;
            if (i6bVar2 != null && !i6bVar2.l) {
                arrayList.add(hdc.h(5, i, i6bVar2));
                arrayList.add(hdc.C(-1, null));
            }
            i6b i6bVar3 = wj1Var.m1;
            if (i6bVar3 != null && !i6bVar3.l) {
                arrayList.add(hdc.h(2, i, i6bVar3));
                arrayList.add(hdc.C(-2, null));
            }
        }
        if (wj1Var.c1 && (i6bVar = wj1Var.n1) != null && !i6bVar.l) {
            arrayList.add(hdc.h(2, i, i6bVar));
            arrayList.add(hdc.C(-3, null));
        }
        if (wj1Var.o1) {
            arrayList.add(hdc.b(ue6.M0(2131748128, null)));
            arrayList.add(hdc.w(wj1Var.p1));
            arrayList.add(hdc.w(wj1Var.q1));
            arrayList.add(hdc.w(wj1Var.r1));
            arrayList.add(hdc.C(-4, wj1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (wj1Var.b1) {
                arrayList.add(hdc.b(ue6.M0(2131748149, null)));
                arrayList.add(hdc.k(wj1Var.w0));
                arrayList.add(hdc.C(-5, wj1Var.t0));
                int f = fg7.s1(wj1Var.o0).l4.c2.f();
                String M02 = ue6.M0(2131748108, null);
                boolean z = false;
                int i2 = wj1Var.r0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    zn2 zn2Var = new zn2(0, new gc(i2, null, context, false));
                    zn2Var.s = gl.M(1.0f);
                    spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                hdc i3 = hdc.i(1, M02);
                if (wj1Var.r0 >= f && wj1Var.j1) {
                    z = true;
                }
                i3.M(z);
                arrayList.add(i3);
                arrayList.add(hdc.C(-8, ue6.M0(2131748107, null)));
            }
            if (wj1Var.c1) {
                arrayList.add(hdc.b(ue6.M0(2131748116, null)));
                arrayList.add(hdc.j(3, wj1Var.C0));
                arrayList.add(hdc.C(-6, wj1Var.v0));
            }
        }
        if (ae2.V(fg7.s1(wj1Var.o0).M0(Long.valueOf(-wj1Var.p0))) && fg7.s1(wj1Var.o0).l4.L2.f) {
            arrayList.add(xb.i(4, etb.v0(etb.lk, wj1Var.n0), ha2.b0(ue6.M0(2131752441, null)), ue6.M0(2131752442, null)));
            arrayList.add(hdc.C(-7, null));
        }
        if (!wj1Var.a1.a()) {
            arrayList.add(hdc.C(-10, null));
        } else {
            wj1Var.R0 = arrayList.size();
            arrayList.add(hdc.n(wj1Var.T0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        qj1 qj1Var = (qj1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        sj1 sj1Var = qj1Var.f;
        int i = qj1Var.d;
        int i2 = sj1.y;
        ArrayList arrayList2 = i == 0 ? sj1Var.r : sj1Var.n;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = g4b.b;
            hdc L = hdc.L(g4b.class);
            L.H = (TL_stars.StarsTransaction) obj3;
            L.r = true;
            arrayList.add(L);
        }
        if (TextUtils.isEmpty(i == 0 ? sj1Var.s : sj1Var.h)) {
            return;
        }
        arrayList.add(hdc.q(arrayList.size(), 7));
        arrayList.add(hdc.q(arrayList.size(), 7));
        arrayList.add(hdc.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).y0((Canvas) obj, (nhc) obj2);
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
        qec qecVar;
        String str2;
        CharSequence charSequence;
        ir6 ir6Var;
        t22 t22Var = (t22) this.b;
        ArrayList arrayList = (ArrayList) obj;
        qec qecVar2 = (qec) obj2;
        boolean z2 = t22Var.e0;
        ArrayList arrayList2 = t22Var.b0;
        ag7 ag7Var = t22Var.V;
        ArrayList arrayList3 = t22Var.W;
        HashSet hashSet = t22Var.U;
        ArrayList arrayList4 = t22Var.a0;
        arrayList.add(hdc.F(-100, gl.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(t22Var.P)) {
            qecVar2.V();
            for (int i = 0; i < t22Var.T.size(); i++) {
                ir6 ir6Var2 = (ir6) t22Var.T.get(i);
                ir6Var2.e.J5(null, true);
                hdc i2 = tja.i(ir6Var2, new l22(t22Var, b));
                i2.M(hashSet.contains(ir6Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (t22Var.S) {
                arrayList.add(hdc.q(11, 4));
                arrayList.add(hdc.q(12, 4));
                arrayList.add(hdc.q(13, 4));
            }
            qecVar2.U();
            if (ag7Var != null) {
                ArrayList arrayList5 = ag7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        ir6Var = new ir6();
                        arrayList3.add(ir6Var);
                    } else {
                        ir6Var = (ir6) arrayList3.get(i3);
                    }
                    if (ir6Var.e != arrayList5.get(i3)) {
                        t22Var.x0--;
                        ir6Var.e = (z77) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (ag7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(hdc.C(-98, null));
                }
                qecVar2.V();
                arrayList.add(hdc.u(45, ue6.M0(2131753889, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    ir6 ir6Var3 = (ir6) arrayList3.get(i4);
                    hdc i5 = tja.i(ir6Var3, new l22(t22Var, (byte) 0));
                    i5.M(hashSet.contains(ir6Var3));
                    arrayList.add(i5);
                }
                if (ag7Var.f) {
                    arrayList.add(hdc.q(41, 4));
                    arrayList.add(hdc.q(42, 4));
                    arrayList.add(hdc.q(43, 4));
                }
                if (!ag7Var.f && !ag7Var.e) {
                    hdc c = hdc.c(t22Var.g0, R.drawable.arrow_more, ue6.M0(2131745054, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                qecVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || t22Var.j0 >= 0 || t22Var.l0)) {
                if (arrayList.size() > size) {
                    arrayList.add(hdc.C(-98, null));
                }
                qecVar2.V();
                arrayList.add(hdc.u(((t22Var.j0 >= 0 || t22Var.l0) && arrayList4.isEmpty()) ? 25 : 20, ue6.M0(2131753892, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    ir6 ir6Var4 = (ir6) arrayList4.get(i6);
                    ir6Var4.e.J5(t22Var.P, true);
                    hdc i7 = tja.i(ir6Var4, new l22(t22Var, (byte) 0));
                    i7.M(hashSet.contains(ir6Var4));
                    arrayList.add(i7);
                }
                if (t22Var.j0 >= 0 || t22Var.l0) {
                    arrayList.add(hdc.q(21, 4));
                    arrayList.add(hdc.q(22, 4));
                    arrayList.add(hdc.q(23, 4));
                }
                if (t22Var.o0) {
                    hdc c2 = hdc.c(z2 ? 1 : 0, R.drawable.arrow_more, ue6.M0(2131745054, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                qecVar2.U();
            }
        } else {
            String lowerCase = t22Var.P.toLowerCase();
            String J3 = gl.J3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < t22Var.T.size()) {
                ir6 ir6Var5 = (ir6) t22Var.T.get(i8);
                String str3 = ir6Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String J32 = gl.J3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || nm9.s(" ", lowerCase, lowerCase2) || J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                        z = true;
                        str = ir6Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            qecVar = qecVar2;
                            String J33 = gl.J3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || nm9.s(" ", lowerCase, lowerCase3) || J33.startsWith(J3) || J33.contains(" ".concat(J3));
                        } else {
                            qecVar = qecVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(hdc.C(-97, null));
                                } else {
                                    str2 = null;
                                }
                                qecVar.V();
                                arrayList.add(hdc.u(10, ue6.M0(2131753890, str2)));
                                z6 = true;
                            }
                            ir6Var5.e.J5(t22Var.P, true);
                            hdc i9 = tja.i(ir6Var5, new l22(t22Var, (byte) 0));
                            i9.M(hashSet.contains(ir6Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        qecVar2 = qecVar;
                    }
                }
                z = false;
                str = ir6Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                qecVar2 = qecVar;
            }
            qec qecVar3 = qecVar2;
            qecVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || t22Var.j0 >= 0 || t22Var.l0)) {
                if (arrayList.size() > size) {
                    arrayList.add(hdc.C(-98, null));
                }
                qecVar3.V();
                arrayList.add(hdc.u(((t22Var.j0 >= 0 || t22Var.l0) && arrayList4.isEmpty()) ? 25 : 20, ue6.M0(2131753892, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    ir6 ir6Var6 = (ir6) arrayList4.get(i10);
                    ir6Var6.e.J5(t22Var.P, true);
                    hdc i11 = tja.i(ir6Var6, new l22(t22Var, (byte) 0));
                    i11.M(hashSet.contains(ir6Var6));
                    arrayList.add(i11);
                }
                if (t22Var.j0 >= 0 || t22Var.l0) {
                    arrayList.add(hdc.q(21, 4));
                    arrayList.add(hdc.q(22, 4));
                    arrayList.add(hdc.q(23, 4));
                }
                if (t22Var.o0) {
                    hdc c3 = hdc.c(z2 ? 1 : 0, R.drawable.arrow_more, ue6.M0(2131745054, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                qecVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || t22Var.p0 >= 0 || t22Var.y0)) {
                if (arrayList.size() > size) {
                    arrayList.add(hdc.C(-96, null));
                }
                qecVar3.V();
                arrayList.add(hdc.u(((t22Var.p0 >= 0 || t22Var.y0) && arrayList2.isEmpty()) ? 35 : 30, ue6.M0(2131753891, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    ir6 ir6Var7 = (ir6) arrayList2.get(i12);
                    ir6Var7.e.J5(t22Var.P, true);
                    hdc i13 = tja.i(ir6Var7, new l22(t22Var, (byte) 0));
                    i13.M(hashSet.contains(ir6Var7));
                    arrayList.add(i13);
                }
                if (t22Var.p0 >= 0 || t22Var.y0) {
                    arrayList.add(hdc.q(31, 4));
                    arrayList.add(hdc.q(32, 4));
                    arrayList.add(hdc.q(33, 4));
                }
                if (t22Var.s0) {
                    hdc c4 = hdc.c(t22Var.f0, R.drawable.arrow_more, ue6.M0(2131745054, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                qecVar3.U();
            }
        }
        if (arrayList.size() > size || t22Var.S) {
            charSequence = null;
        } else if (TextUtils.isEmpty(t22Var.P)) {
            charSequence = null;
            arrayList.add(r22.i(ue6.M0(2131747962, null), ue6.M0(2131747963, null)));
        } else {
            charSequence = null;
            arrayList.add(r22.i(gl.T2(ue6.a0(null, null, t22Var.P.length() >= 3 ? 2131747959 : 2131747960, t22Var.P)), ue6.M0(2131747961, null)));
        }
        arrayList.add(hdc.C(-99, charSequence));
    }

    private final void j(Object obj, Object obj2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ((Runnable) obj2).run();
        chatAttachAlertPhotoLayout.setStarsPrice(((Long) obj).longValue());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x02ab, code lost:
    
        if (r1.equals("application/vnd.openxmlformats-officedocument.presentationml.presentation") == false) goto L172;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // ohc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        hdc i;
        TL_iv.RichMessage richMessage;
        hdc i2;
        TL_iv.RichMessage richMessage2;
        String substring;
        String str2;
        hdc i3;
        TL_iv.RichMessage richMessage3;
        String substring2;
        String substring3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        z4d z4dVar;
        int i4 = 2;
        str = "";
        byte b = 15;
        byte b2 = 4;
        byte b3 = 3;
        byte b4 = 7;
        final byte b5 = 1;
        final byte b6 = 0;
        switch (this.a) {
            case 0:
                b1 b1Var = (b1) this.b;
                ArrayList arrayList = (ArrayList) obj;
                qec qecVar = (qec) obj2;
                boolean[] zArr = b1Var.g2;
                boolean[] zArr2 = b1Var.h2;
                a1 a1Var = b1Var.q2;
                arrayList.add(hdc.D(null));
                arrayList.add(hdc.m(b1Var.o2));
                arrayList.add(hdc.D(null));
                qecVar.G = true;
                qecVar.V();
                a1 a1Var2 = b1Var.p2;
                int selectedTab = a1Var2 != null ? a1Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = b1Var.i2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList.add(a9c.i(3, ue6.M0(2131754983, null), null, null, null));
                    } else {
                        String E0 = w8c.E0(b1Var.i2, null, zArr2);
                        String M0 = ue6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            E0 = w8c.z0(E0);
                        }
                        arrayList.add(a9c.i(3, substring2, E0, substring3, null));
                    }
                    arrayList.add(b1Var.d1() ? b1Var.f1(4, b1Var.P1, false) : e9c.i(4, b1Var.O1, b1Var.N2, new b(b1Var, b2), null, null));
                    String E02 = w8c.E0(b1Var.j2, zArr, null);
                    String M02 = ue6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        E02 = w8c.z0(E02);
                    }
                    StringBuilder s = nf4.s(E02);
                    s.append(b1Var.k2 != null ? m00.k(new StringBuilder(" ("), b1Var.k2, ")") : "");
                    arrayList.add(a9c.j(5, str2, s.toString(), substring, new b(b1Var, (byte) 5), b1Var.m2, new b(b1Var, (byte) 6), null));
                    boolean d1 = b1Var.d1();
                    boolean z = b1Var.Q1;
                    if (d1) {
                        if (z || (richMessage3 = b1Var.S1) == null) {
                            richMessage3 = b1Var.P1;
                        }
                        i3 = b1Var.f1(6, richMessage3, z);
                    } else {
                        i3 = e9c.i(z ? 7 : 6, b1Var.R1, false, null, null, !z ? new b(b1Var, b4) : null);
                    }
                    arrayList.add(i3);
                } else if (selectedTab == 1) {
                    arrayList.add(hdc.k(a1Var));
                    if (a1Var.getSelectedTone() instanceof u0) {
                        arrayList.add(hdc.j(10, b1Var.s2));
                        qecVar.U();
                        arrayList.add(hdc.C(11, null));
                        qecVar.V();
                    }
                    if ((a1Var.getSelectedTab() >= 0 || b1Var.m2) && (!(a1Var.getSelectedTone() instanceof u0) || TextUtils.equals(b1Var.t2.getText().toString(), b1Var.B2))) {
                        arrayList.add(a9c.j(7, ue6.M0(2131754981, null), null, null, null, b1Var.m2, new b(b1Var, (byte) 6), null));
                        boolean d12 = b1Var.d1();
                        boolean z2 = b1Var.T1;
                        if (d12) {
                            if (z2 || (richMessage2 = b1Var.V1) == null) {
                                richMessage2 = b1Var.P1;
                            }
                            i2 = b1Var.f1(8, richMessage2, z2);
                        } else {
                            i2 = e9c.i(z2 ? 7 : 6, b1Var.U1, false, null, null, !z2 ? new b(b1Var, b4) : null);
                        }
                        arrayList.add(i2);
                    } else {
                        arrayList.add(a9c.j(5, ue6.M0(2131754984, null), null, null, null, b1Var.m2, new b(b1Var, (byte) 6), null));
                        arrayList.add(b1Var.d1() ? b1Var.f1(6, b1Var.P1, false) : e9c.i(b1Var.T1 ? 7 : 6, b1Var.O1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList.add(a9c.i(3, ue6.M0(2131754984, null), null, null, null));
                    arrayList.add(b1Var.d1() ? b1Var.f1(4, b1Var.P1, false) : e9c.i(4, b1Var.O1, b1Var.N2, new b(b1Var, b2), null, null));
                    arrayList.add(a9c.i(5, ue6.M0(2131754981, null), null, null, null));
                    boolean d13 = b1Var.d1();
                    boolean z3 = b1Var.W1;
                    if (d13) {
                        if (z3 || (richMessage = b1Var.Y1) == null) {
                            richMessage = b1Var.P1;
                        }
                        i = b1Var.f1(6, richMessage, z3);
                    } else {
                        i = e9c.i(z3 ? 7 : 6, b1Var.X1, false, null, null, !z3 ? new b(b1Var, b4) : null);
                    }
                    arrayList.add(i);
                }
                qecVar.U();
                if (b1Var.c1()) {
                    arrayList.add(hdc.C(21, null));
                    qecVar.V();
                    arrayList.add(hdc.j(20, b1Var.O2));
                    qecVar.U();
                    arrayList.add(hdc.C(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList.add(hdc.D(null));
                    break;
                }
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                qec qecVar2 = (qec) obj2;
                qecVar2.G = true;
                arrayList2.add(hdc.D(null));
                FrameLayout frameLayout = f0Var.R1;
                hdc hdcVar = new hdc(-4);
                hdcVar.c = frameLayout;
                hdcVar.A = -1;
                hdcVar.e = true;
                arrayList2.add(hdcVar);
                arrayList2.add(hdc.D(null));
                arrayList2.add(hdc.m(f0Var.S1));
                arrayList2.add(hdc.E(gl.M(1.0f)));
                arrayList2.add(hdc.m(f0Var.T1));
                arrayList2.add(hdc.E(gl.M(24.0f)));
                TL_aicompose.AiComposeTone aiComposeTone = f0Var.O1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    TL_aicompose.aiComposeToneExample aicomposetoneexample = f0Var.Z1[f0Var.Y1];
                    qecVar2.V();
                    arrayList2.add(a9c.j(3, ue6.M0(2131754998, null), null, null, null, false, null, new b0(f0Var, b5)));
                    arrayList2.add(e9c.i(4, aicomposetoneexample == null ? f0.U0() : z77.h0(aicomposetoneexample.from, false), false, null, null, null));
                    arrayList2.add(a9c.i(5, ue6.M0(2131755001, null), null, null, null));
                    arrayList2.add(e9c.i(6, aicomposetoneexample == null ? f0.U0() : z77.h0(aicomposetoneexample.to, false), false, null, null, null));
                    qecVar2.U();
                    TLRPC.User X1 = tL_aiComposeTone.author_id != 0 ? fg7.s1(f0Var.a).X1(Long.valueOf(tL_aiComposeTone.author_id)) : null;
                    String p = rgc.p(X1);
                    int i5 = tL_aiComposeTone.installs_count;
                    if (X1 != null) {
                        arrayList2.add(hdc.D(gl.N2((i5 > 0 ? ue6.G(i5, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? ue6.a0(null, null, 2131754996, rgc.r(X1)) : ue6.a0(null, null, 2131754996, m00.i("@", p))), etb.Xc, f0Var.H0, new yf2(f0Var, tL_aiComposeTone, (byte) 16), false)));
                    } else if (i5 > 0) {
                        arrayList2.add(hdc.D(ue6.G(i5, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList2.add(hdc.E(gl.M(32.0f)));
                break;
            case 2:
                s0 s0Var = (s0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                arrayList3.add(hdc.D(null));
                arrayList3.add(hdc.m(s0Var.O1));
                arrayList3.add(hdc.D(null));
                arrayList3.add(hdc.k(s0Var.R1));
                arrayList3.add(hdc.D(null));
                arrayList3.add(hdc.k(s0Var.S1));
                arrayList3.add(hdc.D(null));
                if (s0Var.a2 != null) {
                    hdc e = hdc.e(1, ue6.M0(2131754995, null));
                    e.s = true;
                    arrayList3.add(e);
                    arrayList3.add(hdc.D(null));
                }
                arrayList3.add(hdc.m(s0Var.T1));
                break;
            case 3:
                p5 p5Var = (p5) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                List<TL_stars.TL_StarGiftAuctionAcquiredGift> list = p5Var.O1;
                if (list != null) {
                    for (TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift : list) {
                        yx4 yx4Var = p5Var.P1;
                        t tVar = new t(p5Var, tL_StarGiftAuctionAcquiredGift, b3);
                        int i6 = n5.b;
                        hdc L = hdc.L(n5.class);
                        L.H = tL_StarGiftAuctionAcquiredGift;
                        L.I = yx4Var;
                        L.E = tVar;
                        arrayList4.add(L);
                    }
                    arrayList4.add(hdc.E(gl.M(16.0f)));
                    break;
                }
                break;
            case 4:
                ((ArrayList) obj).add(((j9) this.b).O1);
                break;
            case 5:
                final eb ebVar = (eb) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                cb cbVar = ebVar.E;
                ArrayList arrayList6 = ebVar.y;
                if (!ebVar.b && arrayList6.isEmpty()) {
                    arrayList5.add(hdc.k(ebVar.d));
                }
                SharedPreferences sharedPreferences = ebVar.getContext().getSharedPreferences("webhistory", 0);
                ArrayList arrayList7 = new ArrayList();
                String string = sharedPreferences.getString("queries_json", null);
                if (string != null) {
                    try {
                        ArrayList arrayList8 = new ArrayList();
                        JSONArray jSONArray = new JSONArray(string);
                        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i7);
                            db dbVar = new db(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                            dbVar.c = jSONObject.optDouble("rank", 0.0d);
                            arrayList8.add(dbVar);
                        }
                        Collections.sort(arrayList8, new sa((byte) 0));
                        int size = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj3 = arrayList8.get(i8);
                            i8++;
                            db dbVar2 = (db) obj3;
                            if (arrayList7.size() < 20) {
                                arrayList7.add(dbVar2.a);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                arrayList6.size();
                arrayList7.size();
                if (!arrayList6.isEmpty()) {
                    arrayList5.add(hdc.k(ebVar.w));
                }
                int i9 = 0;
                while (i9 < arrayList6.size()) {
                    final String str4 = (String) arrayList6.get(i9);
                    boolean z4 = i9 == 0;
                    boolean z5 = i9 == arrayList6.size() - 1;
                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: ua
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str5 = str4;
                            eb ebVar2 = ebVar;
                            switch (b7) {
                                case 0:
                                    ts tsVar = ebVar2.N;
                                    if (tsVar != null) {
                                        tsVar.a(str5);
                                        break;
                                    }
                                    break;
                                default:
                                    ts tsVar2 = ebVar2.N;
                                    if (tsVar2 != null) {
                                        tsVar2.a(str5);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    int i10 = wa.b;
                    hdc L2 = hdc.L(wa.class);
                    L2.A = 1;
                    L2.m = str4;
                    L2.E = onClickListener;
                    L2.r = z4;
                    L2.s = z5;
                    L2.H = Boolean.TRUE;
                    L2.I = ebVar;
                    arrayList5.add(L2);
                    i9++;
                }
                if (!arrayList7.isEmpty()) {
                    arrayList5.add(hdc.t(ue6.M0(2131742457, null), ue6.M0(2131742461, null), new k1(ebVar, (byte) 5)));
                    int i11 = 0;
                    while (i11 < arrayList7.size()) {
                        final String str5 = (String) arrayList7.get(i11);
                        boolean z6 = i11 == 0;
                        boolean z7 = i11 == arrayList7.size() - 1;
                        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: ua
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                String str52 = str5;
                                eb ebVar2 = ebVar;
                                switch (b7) {
                                    case 0:
                                        ts tsVar = ebVar2.N;
                                        if (tsVar != null) {
                                            tsVar.a(str52);
                                            break;
                                        }
                                        break;
                                    default:
                                        ts tsVar2 = ebVar2.N;
                                        if (tsVar2 != null) {
                                            tsVar2.a(str52);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        int i12 = wa.b;
                        hdc L3 = hdc.L(wa.class);
                        L3.A = 0;
                        L3.m = str5;
                        L3.E = onClickListener2;
                        L3.r = z6;
                        L3.s = z7;
                        L3.H = Boolean.TRUE;
                        L3.I = ebVar;
                        arrayList5.add(L3);
                        i11++;
                    }
                }
                if (cbVar != null) {
                    ArrayList arrayList9 = cbVar.a;
                    if (!arrayList9.isEmpty()) {
                        arrayList5.add(hdc.s(ue6.M0(2131742458, null)));
                        while (b6 < arrayList9.size()) {
                            z77 z77Var = (z77) arrayList9.get(b6);
                            if (!TextUtils.isEmpty(eb.a(z77Var))) {
                                int i13 = ab.b;
                                hdc L4 = hdc.L(ab.class);
                                L4.A = 3;
                                L4.r = true;
                                L4.I = z77Var;
                                arrayList5.add(L4);
                            }
                            b6++;
                        }
                        if (!cbVar.f) {
                            arrayList5.add(hdc.q(arrayList5.size(), 32));
                            arrayList5.add(hdc.q(arrayList5.size(), 32));
                            arrayList5.add(hdc.q(arrayList5.size(), 32));
                            break;
                        }
                    }
                }
                break;
            case 6:
                ib ibVar = (ib) this.b;
                ArrayList arrayList10 = (ArrayList) obj;
                boolean z8 = ibVar.S1;
                if (ibVar.P1 != null) {
                    arrayList10.add(hdc.D(null));
                    arrayList10.add(hdc.v(ue6.M0(2131750959, null)));
                    hdc B = hdc.B(ibVar.T0(0), ue6.M0(z8 ? 2131750938 : 2131750936, null), 2);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = ibVar.P1;
                    B.M(tL_channelAdminLogEventsFilter.promote || tL_channelAdminLogEventsFilter.demote || (z8 && (tL_channelAdminLogEventsFilter.kick || tL_channelAdminLogEventsFilter.ban || tL_channelAdminLogEventsFilter.unkick || tL_channelAdminLogEventsFilter.unban)) || tL_channelAdminLogEventsFilter.invite || tL_channelAdminLogEventsFilter.join || tL_channelAdminLogEventsFilter.leave || tL_channelAdminLogEventsFilter.edit_rank);
                    B.f = !ibVar.U1;
                    B.E = new hb(ibVar, b6, b6);
                    arrayList10.add(B);
                    if (ibVar.U1) {
                        hdc A = hdc.A(3, ue6.M0(2131750941, null));
                        A.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = ibVar.P1;
                        A.M(tL_channelAdminLogEventsFilter2.promote || tL_channelAdminLogEventsFilter2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            hdc A2 = hdc.A(4, ue6.M0(2131750944, null));
                            A2.i = 1;
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = ibVar.P1;
                            A2.M(tL_channelAdminLogEventsFilter3.kick || tL_channelAdminLogEventsFilter3.ban || tL_channelAdminLogEventsFilter3.unkick || tL_channelAdminLogEventsFilter3.unban);
                            arrayList10.add(A2);
                        }
                        hdc A3 = hdc.A(5, ue6.M0(z8 ? 2131750945 : 2131750943, null));
                        A3.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = ibVar.P1;
                        A3.M(tL_channelAdminLogEventsFilter4.invite || tL_channelAdminLogEventsFilter4.join);
                        arrayList10.add(A3);
                        hdc A4 = hdc.A(6, ue6.M0(z8 ? 2131750949 : 2131750948, null));
                        A4.i = 1;
                        A4.M(ibVar.P1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            hdc A5 = hdc.A(7, ue6.M0(2131750947, null));
                            A5.i = 1;
                            A5.M(ibVar.P1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    hdc B2 = hdc.B(ibVar.T0(1), ue6.M0(z8 ? 2131750939 : 2131750940, null), 8);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = ibVar.P1;
                    B2.M(tL_channelAdminLogEventsFilter5.info || tL_channelAdminLogEventsFilter5.settings || tL_channelAdminLogEventsFilter5.invites || tL_channelAdminLogEventsFilter5.group_call);
                    B2.f = !ibVar.V1;
                    B2.E = new hb(ibVar, b5, b6);
                    arrayList10.add(B2);
                    if (ibVar.V1) {
                        hdc A6 = hdc.A(9, ue6.M0(z8 ? 2131750952 : 2131750955, null));
                        A6.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = ibVar.P1;
                        A6.M(tL_channelAdminLogEventsFilter6.info || tL_channelAdminLogEventsFilter6.settings);
                        arrayList10.add(A6);
                        hdc A7 = hdc.A(10, ue6.M0(2131750951, null));
                        A7.i = 1;
                        A7.M(ibVar.P1.invites);
                        arrayList10.add(A7);
                        hdc A8 = hdc.A(11, ue6.M0(2131750956, null));
                        A8.i = 1;
                        A8.M(ibVar.P1.group_call);
                        arrayList10.add(A8);
                    }
                    hdc B3 = hdc.B(ibVar.T0(2), ue6.M0(2131750937, null), 12);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = ibVar.P1;
                    B3.M(tL_channelAdminLogEventsFilter7.delete || tL_channelAdminLogEventsFilter7.edit || tL_channelAdminLogEventsFilter7.pinned);
                    B3.f = !ibVar.W1;
                    B3.E = new hb(ibVar, i4, b6);
                    arrayList10.add(B3);
                    if (ibVar.W1) {
                        hdc A9 = hdc.A(13, ue6.M0(2131750954, null));
                        A9.i = 1;
                        A9.M(ibVar.P1.delete);
                        arrayList10.add(A9);
                        hdc A10 = hdc.A(14, ue6.M0(2131750953, null));
                        A10.i = 1;
                        A10.M(ibVar.P1.edit);
                        arrayList10.add(A10);
                        hdc A11 = hdc.A(15, ue6.M0(2131750942, null));
                        A11.i = 1;
                        A11.M(ibVar.P1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(hdc.D(null));
                    arrayList10.add(hdc.v(ue6.M0(2131750958, null)));
                    hdc A12 = hdc.A(16, ue6.M0(2131750957, null));
                    fl6 fl6Var = ibVar.R1;
                    int m = fl6Var == null ? 0 : fl6Var.m();
                    ArrayList arrayList11 = ibVar.Q1;
                    A12.M(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (ibVar.Q1 != null) {
                        for (int i14 = 0; i14 < ibVar.Q1.size(); i14++) {
                            long n = bh3.n(((TLRPC.ChannelParticipant) ibVar.Q1.get(i14)).peer);
                            TLRPC.User X12 = fg7.s1(ibVar.a).X1(Long.valueOf(n));
                            hdc hdcVar2 = new hdc(37);
                            hdcVar2.d = (-1) - i14;
                            hdcVar2.H = X12;
                            hdcVar2.i = 1;
                            fl6 fl6Var2 = ibVar.R1;
                            hdcVar2.M(fl6Var2 != null && fl6Var2.d(n));
                            arrayList10.add(hdcVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((bc) this.b).D0((ArrayList) obj, (qec) obj2);
                break;
            case 8:
                tf2 tf2Var = (tf2) this.b;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null) {
                    tf2Var.a(z77.h0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (tL_error == null) {
                        tL_error = new TLRPC.TL_error();
                    }
                    tf2Var.a(null, tL_error);
                    break;
                }
            case 9:
                ic icVar = (ic) this.b;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                ArrayList arrayList12 = icVar.b;
                icVar.f = -1;
                icVar.g = System.currentTimeMillis();
                if (tones instanceof TL_aicompose.TL_tones) {
                    fg7.s1(icVar.a).j4(tones.users, false);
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
                arrayList13.add(((fz) this.b).P1);
                arrayList13.add(hdc.E(gl.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(hdc.j(-1, ((qz) this.b).Q1));
                break;
            case 12:
                ((ArrayList) obj).add(hdc.j(-1, ((yz) this.b).Q1));
                break;
            case 13:
                nc0 nc0Var = (nc0) this.b;
                nc0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                nc0Var.x = false;
                c25 c25Var = nc0Var.h;
                c25Var.a((Bitmap) obj2);
                fl0.d(c25Var, nc0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = nc0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((nd0) this.b).a0((ArrayList) obj, (qec) obj2);
                break;
            case 15:
                ((gp0) this.b).Z((ArrayList) obj);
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
                            case or7.S /* 30 */:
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
                    sb.append(ue6.M0(2131753960, null));
                }
                hnVar.setText(sb);
                break;
            case 17:
                xs0 xs0Var = (xs0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(hdc.j(-1, xs0Var.R1));
                arrayList14.add(hdc.D(gl.T2(ue6.a0(null, null, 2131752953, xs0Var.P1))));
                break;
            case 18:
                lt0 lt0Var = (lt0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = lt0Var.b;
                int size2 = arrayList16.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj4 = arrayList16.get(i15);
                    i15++;
                    int i16 = g4b.b;
                    hdc L5 = hdc.L(g4b.class);
                    L5.H = (TL_stars.StarsTransaction) obj4;
                    L5.r = true;
                    arrayList15.add(L5);
                }
                if (lt0Var.h) {
                    arrayList15.add(hdc.e(-1, ue6.M0(2131745766, null)));
                    break;
                } else if (!lt0Var.f) {
                    for (int i17 = 0; i17 < 3; i17++) {
                        arrayList15.add(hdc.q(i17, 7));
                    }
                    break;
                }
                break;
            case 19:
                ix0 ix0Var = (ix0) this.b;
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) obj;
                if (((TLRPC.TL_error) obj2) == null && (z4dVar = ix0Var.x0) != null) {
                    z4dVar.a(tL_webViewResultUrl);
                    ix0Var.s();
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
                Utilities.i.c(new co1((String) obj, (String[]) this.b, (ohc) obj2, b));
                break;
        }
    }
}
