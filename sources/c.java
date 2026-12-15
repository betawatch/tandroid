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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        kjc kjcVar;
        p51 p51Var = (p51) this.b;
        p51Var.M.dismiss();
        p51Var.E = (String) obj;
        p51Var.F = (TLRPC.InputDocument) obj2;
        p51Var.x = false;
        bm.r(p51Var.e);
        p51Var.n.setSticker(p51Var.E);
        p51Var.h0(true);
        za zaVar = p51Var.a;
        if (zaVar == null || (kjcVar = zaVar.h3) == null) {
            return;
        }
        kjcVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        wa1 wa1Var = (wa1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = wa1Var.G.isEmpty();
        ArrayList arrayList2 = wa1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            zhc c = zhc.c(1, R.drawable.menu_call_create, fi6.M0(2131749211, null));
            c.r = true;
            arrayList.add(c);
            if (!wa1Var.getUserConfig().X && !wa1Var.getMessagesController().F3()) {
                zhc c2 = zhc.c(2, R.drawable.menu_add_tab_24, fi6.M0(2131749182, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(zhc.E(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = wa1Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = wa1Var.getMessagesController().M0(l)) != null) {
                    z91 z91Var = new z91(wa1Var, objArr == true ? 1 : 0);
                    int i3 = ua1.b;
                    zhc M = zhc.M(ua1.class);
                    M.H = M0;
                    M.E = z91Var;
                    arrayList.add(M);
                }
            }
            arrayList.add(zhc.E(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            ta1 ta1Var = (ta1) obj4;
            t tVar = new t(wa1Var, ta1Var, (byte) 29);
            int i4 = ra1.b;
            zhc M2 = zhc.M(ra1.class);
            M2.H = ta1Var;
            M2.E = tVar;
            M2.N(wa1Var.g0(ta1Var.c));
            arrayList.add(M2);
        }
        if (wa1Var.F) {
            return;
        }
        arrayList.add(zhc.q(-1, 8));
        arrayList.add(zhc.q(-2, 8));
        arrayList.add(zhc.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        dd1 dd1Var = (dd1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = dd1Var.J;
        RectF rectF = dd1Var.z0;
        xc1 xc1Var = dd1Var.f;
        if (!dd1Var.g()) {
            Paint c = dd1Var.Q.c(1.0f);
            xc1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            vw3 editText = xc1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), ov7.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (dd1Var.H == null) {
            runnable.run();
            return;
        }
        canvas.translate(-xc1Var.getEditText().q0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, dd1Var.H.getWidth(), dd1Var.H.getHeight(), ov7.d4, 31);
        rectF.set(0.0f, 1.0f, dd1Var.H.getWidth(), dd1Var.H.getHeight() - 1);
        dd1Var.h(dd1Var.Q, canvas, rectF, 0.0f, true, (-xc1Var.getX()) - r13.getPaddingLeft(), ((-xc1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(ov7.u2);
        canvas.drawBitmap(dd1Var.H, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((zh1) this.b).E0((ArrayList) obj, (kjc) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        bbb bbbVar;
        vk1 vk1Var = (vk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        vk1Var.R0 = -1;
        TLRPC.Chat M0 = ij7.s1(vk1Var.o0).M0(Long.valueOf(-vk1Var.p0));
        TLRPC.ChatFull N0 = ij7.s1(vk1Var.o0).N0(-vk1Var.p0);
        int i = N0 != null ? N0.stats_dc : -1;
        if (vk1Var.b1) {
            arrayList.add(zhc.g(vk1Var.s0));
            bbb bbbVar2 = vk1Var.l1;
            if (bbbVar2 != null && !bbbVar2.l) {
                arrayList.add(zhc.h(5, i, bbbVar2));
                arrayList.add(zhc.D(-1, null));
            }
            bbb bbbVar3 = vk1Var.m1;
            if (bbbVar3 != null && !bbbVar3.l) {
                arrayList.add(zhc.h(2, i, bbbVar3));
                arrayList.add(zhc.D(-2, null));
            }
        }
        if (vk1Var.c1 && (bbbVar = vk1Var.n1) != null && !bbbVar.l) {
            arrayList.add(zhc.h(2, i, bbbVar));
            arrayList.add(zhc.D(-3, null));
        }
        if (vk1Var.o1) {
            arrayList.add(zhc.b(fi6.M0(2131748096, null)));
            arrayList.add(zhc.w(vk1Var.p1));
            arrayList.add(zhc.w(vk1Var.q1));
            arrayList.add(zhc.w(vk1Var.r1));
            arrayList.add(zhc.D(-4, vk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (vk1Var.b1) {
                arrayList.add(zhc.b(fi6.M0(2131748117, null)));
                arrayList.add(zhc.k(vk1Var.w0));
                arrayList.add(zhc.D(-5, vk1Var.t0));
                int f = ij7.s1(vk1Var.o0).n4.c2.f();
                String M02 = fi6.M0(2131748076, null);
                boolean z = false;
                int i2 = vk1Var.r0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    ip2 ip2Var = new ip2(0, new sc(i2, null, context, false));
                    ip2Var.s = bm.M(1.0f);
                    spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                zhc i3 = zhc.i(1, M02);
                if (vk1Var.r0 >= f && vk1Var.j1) {
                    z = true;
                }
                i3.N(z);
                arrayList.add(i3);
                arrayList.add(zhc.D(-8, fi6.M0(2131748075, null)));
            }
            if (vk1Var.c1) {
                arrayList.add(zhc.b(fi6.M0(2131748084, null)));
                arrayList.add(zhc.j(3, vk1Var.C0));
                arrayList.add(zhc.D(-6, vk1Var.v0));
            }
        }
        if (bf2.V(ij7.s1(vk1Var.o0).M0(Long.valueOf(-vk1Var.p0))) && ij7.s1(vk1Var.o0).n4.L2.f) {
            arrayList.add(bc.i(4, vxb.u0(vxb.dk, vk1Var.n0), fb2.c0(fi6.M0(2131752443, null)), fi6.M0(2131752444, null)));
            arrayList.add(zhc.D(-7, null));
        }
        if (!vk1Var.a1.a()) {
            arrayList.add(zhc.D(-10, null));
        } else {
            vk1Var.R0 = arrayList.size();
            arrayList.add(zhc.n(vk1Var.T0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        pk1 pk1Var = (pk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rk1 rk1Var = pk1Var.f;
        int i = pk1Var.d;
        int i2 = rk1.E;
        ArrayList arrayList2 = i == 0 ? rk1Var.s : rk1Var.r;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = z8b.b;
            zhc M = zhc.M(z8b.class);
            M.H = (TL_stars.StarsTransaction) obj3;
            M.r = true;
            arrayList.add(M);
        }
        if (TextUtils.isEmpty(i == 0 ? rk1Var.w : rk1Var.n)) {
            return;
        }
        arrayList.add(zhc.q(arrayList.size(), 7));
        arrayList.add(zhc.q(arrayList.size(), 7));
        arrayList.add(zhc.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).x0((Canvas) obj, (imc) obj2);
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
        kjc kjcVar;
        String str2;
        CharSequence charSequence;
        hu6 hu6Var;
        l32 l32Var = (l32) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kjc kjcVar2 = (kjc) obj2;
        boolean z2 = l32Var.e0;
        ArrayList arrayList2 = l32Var.b0;
        dj7 dj7Var = l32Var.V;
        ArrayList arrayList3 = l32Var.W;
        HashSet hashSet = l32Var.U;
        ArrayList arrayList4 = l32Var.a0;
        arrayList.add(zhc.G(-100, bm.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(l32Var.P)) {
            kjcVar2.V();
            for (int i = 0; i < l32Var.T.size(); i++) {
                hu6 hu6Var2 = (hu6) l32Var.T.get(i);
                hu6Var2.e.O5(null, true);
                zhc i2 = aoa.i(hu6Var2, new d32(l32Var, b));
                i2.N(hashSet.contains(hu6Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (l32Var.S) {
                arrayList.add(zhc.q(11, 4));
                arrayList.add(zhc.q(12, 4));
                arrayList.add(zhc.q(13, 4));
            }
            kjcVar2.U();
            if (dj7Var != null) {
                ArrayList arrayList5 = dj7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        hu6Var = new hu6();
                        arrayList3.add(hu6Var);
                    } else {
                        hu6Var = (hu6) arrayList3.get(i3);
                    }
                    if (hu6Var.e != arrayList5.get(i3)) {
                        l32Var.x0--;
                        hu6Var.e = (xa7) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (dj7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(zhc.D(-98, null));
                }
                kjcVar2.V();
                arrayList.add(zhc.u(45, fi6.M0(2131753890, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    hu6 hu6Var3 = (hu6) arrayList3.get(i4);
                    zhc i5 = aoa.i(hu6Var3, new d32(l32Var, (byte) 0));
                    i5.N(hashSet.contains(hu6Var3));
                    arrayList.add(i5);
                }
                if (dj7Var.f) {
                    arrayList.add(zhc.q(41, 4));
                    arrayList.add(zhc.q(42, 4));
                    arrayList.add(zhc.q(43, 4));
                }
                if (!dj7Var.f && !dj7Var.e) {
                    zhc c = zhc.c(l32Var.g0, R.drawable.arrow_more, fi6.M0(2131744973, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                kjcVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || l32Var.j0 >= 0 || l32Var.l0)) {
                if (arrayList.size() > size) {
                    arrayList.add(zhc.D(-98, null));
                }
                kjcVar2.V();
                arrayList.add(zhc.u(((l32Var.j0 >= 0 || l32Var.l0) && arrayList4.isEmpty()) ? 25 : 20, fi6.M0(2131753893, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    hu6 hu6Var4 = (hu6) arrayList4.get(i6);
                    hu6Var4.e.O5(l32Var.P, true);
                    zhc i7 = aoa.i(hu6Var4, new d32(l32Var, (byte) 0));
                    i7.N(hashSet.contains(hu6Var4));
                    arrayList.add(i7);
                }
                if (l32Var.j0 >= 0 || l32Var.l0) {
                    arrayList.add(zhc.q(21, 4));
                    arrayList.add(zhc.q(22, 4));
                    arrayList.add(zhc.q(23, 4));
                }
                if (l32Var.o0) {
                    zhc c2 = zhc.c(z2 ? 1 : 0, R.drawable.arrow_more, fi6.M0(2131744973, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                kjcVar2.U();
            }
        } else {
            String lowerCase = l32Var.P.toLowerCase();
            String L3 = bm.L3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < l32Var.T.size()) {
                hu6 hu6Var5 = (hu6) l32Var.T.get(i8);
                String str3 = hu6Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String L32 = bm.L3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || ms9.s(" ", lowerCase, lowerCase2) || L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                        z = true;
                        str = hu6Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            kjcVar = kjcVar2;
                            String L33 = bm.L3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || ms9.s(" ", lowerCase, lowerCase3) || L33.startsWith(L3) || L33.contains(" ".concat(L3));
                        } else {
                            kjcVar = kjcVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(zhc.D(-97, null));
                                } else {
                                    str2 = null;
                                }
                                kjcVar.V();
                                arrayList.add(zhc.u(10, fi6.M0(2131753891, str2)));
                                z6 = true;
                            }
                            hu6Var5.e.O5(l32Var.P, true);
                            zhc i9 = aoa.i(hu6Var5, new d32(l32Var, (byte) 0));
                            i9.N(hashSet.contains(hu6Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        kjcVar2 = kjcVar;
                    }
                }
                z = false;
                str = hu6Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                kjcVar2 = kjcVar;
            }
            kjc kjcVar3 = kjcVar2;
            kjcVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || l32Var.j0 >= 0 || l32Var.l0)) {
                if (arrayList.size() > size) {
                    arrayList.add(zhc.D(-98, null));
                }
                kjcVar3.V();
                arrayList.add(zhc.u(((l32Var.j0 >= 0 || l32Var.l0) && arrayList4.isEmpty()) ? 25 : 20, fi6.M0(2131753893, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    hu6 hu6Var6 = (hu6) arrayList4.get(i10);
                    hu6Var6.e.O5(l32Var.P, true);
                    zhc i11 = aoa.i(hu6Var6, new d32(l32Var, (byte) 0));
                    i11.N(hashSet.contains(hu6Var6));
                    arrayList.add(i11);
                }
                if (l32Var.j0 >= 0 || l32Var.l0) {
                    arrayList.add(zhc.q(21, 4));
                    arrayList.add(zhc.q(22, 4));
                    arrayList.add(zhc.q(23, 4));
                }
                if (l32Var.o0) {
                    zhc c3 = zhc.c(z2 ? 1 : 0, R.drawable.arrow_more, fi6.M0(2131744973, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                kjcVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || l32Var.p0 >= 0 || l32Var.y0)) {
                if (arrayList.size() > size) {
                    arrayList.add(zhc.D(-96, null));
                }
                kjcVar3.V();
                arrayList.add(zhc.u(((l32Var.p0 >= 0 || l32Var.y0) && arrayList2.isEmpty()) ? 35 : 30, fi6.M0(2131753892, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    hu6 hu6Var7 = (hu6) arrayList2.get(i12);
                    hu6Var7.e.O5(l32Var.P, true);
                    zhc i13 = aoa.i(hu6Var7, new d32(l32Var, (byte) 0));
                    i13.N(hashSet.contains(hu6Var7));
                    arrayList.add(i13);
                }
                if (l32Var.p0 >= 0 || l32Var.y0) {
                    arrayList.add(zhc.q(31, 4));
                    arrayList.add(zhc.q(32, 4));
                    arrayList.add(zhc.q(33, 4));
                }
                if (l32Var.s0) {
                    zhc c4 = zhc.c(l32Var.f0, R.drawable.arrow_more, fi6.M0(2131744973, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                kjcVar3.U();
            }
        }
        if (arrayList.size() > size || l32Var.S) {
            charSequence = null;
        } else if (TextUtils.isEmpty(l32Var.P)) {
            charSequence = null;
            arrayList.add(j32.i(fi6.M0(2131747890, null), fi6.M0(2131747891, null)));
        } else {
            charSequence = null;
            arrayList.add(j32.i(bm.V2(fi6.a0(null, null, l32Var.P.length() >= 3 ? 2131747887 : 2131747888, l32Var.P)), fi6.M0(2131747889, null)));
        }
        arrayList.add(zhc.D(-99, charSequence));
    }

    private final void j(Object obj, Object obj2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ((Runnable) obj2).run();
        chatAttachAlertPhotoLayout.setStarsPrice(((Long) obj).longValue());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x02ab, code lost:
    
        if (r1.equals("application/vnd.openxmlformats-officedocument.presentationml.presentation") == false) goto L172;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // jmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        zhc i;
        TL_iv.RichMessage richMessage;
        zhc i2;
        TL_iv.RichMessage richMessage2;
        String substring;
        String str2;
        zhc i3;
        TL_iv.RichMessage richMessage3;
        String substring2;
        String substring3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        z9d z9dVar;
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
                kjc kjcVar = (kjc) obj2;
                boolean[] zArr = b1Var.g2;
                boolean[] zArr2 = b1Var.h2;
                a1 a1Var = b1Var.q2;
                arrayList.add(zhc.E(null));
                arrayList.add(zhc.m(b1Var.o2));
                arrayList.add(zhc.E(null));
                kjcVar.G = true;
                kjcVar.V();
                a1 a1Var2 = b1Var.p2;
                int selectedTab = a1Var2 != null ? a1Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = b1Var.i2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList.add(udc.i(3, fi6.M0(2131754983, null), null, null, null));
                    } else {
                        String F0 = qdc.F0(b1Var.i2, null, zArr2, false);
                        String M0 = fi6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            F0 = qdc.A0(F0);
                        }
                        arrayList.add(udc.i(3, substring2, F0, substring3, null));
                    }
                    arrayList.add(b1Var.d1() ? b1Var.f1(4, b1Var.P1, false) : ydc.i(4, b1Var.O1, b1Var.N2, new b(b1Var, b2), null, null));
                    String F02 = qdc.F0(b1Var.j2, zArr, null, false);
                    String M02 = fi6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        F02 = qdc.A0(F02);
                    }
                    StringBuilder r = go4.r(F02);
                    r.append(b1Var.k2 != null ? o40.l(new StringBuilder(" ("), b1Var.k2, ")") : "");
                    arrayList.add(udc.j(5, str2, r.toString(), substring, new b(b1Var, (byte) 5), b1Var.m2, new b(b1Var, (byte) 6), null));
                    boolean d1 = b1Var.d1();
                    boolean z = b1Var.Q1;
                    if (d1) {
                        if (z || (richMessage3 = b1Var.S1) == null) {
                            richMessage3 = b1Var.P1;
                        }
                        i3 = b1Var.f1(6, richMessage3, z);
                    } else {
                        i3 = ydc.i(z ? 7 : 6, b1Var.R1, false, null, null, !z ? new b(b1Var, b4) : null);
                    }
                    arrayList.add(i3);
                } else if (selectedTab == 1) {
                    arrayList.add(zhc.k(a1Var));
                    if (a1Var.getSelectedTone() instanceof u0) {
                        arrayList.add(zhc.j(10, b1Var.s2));
                        kjcVar.U();
                        arrayList.add(zhc.D(11, null));
                        kjcVar.V();
                    }
                    if ((a1Var.getSelectedTab() >= 0 || b1Var.m2) && (!(a1Var.getSelectedTone() instanceof u0) || TextUtils.equals(b1Var.t2.getText().toString(), b1Var.B2))) {
                        arrayList.add(udc.j(7, fi6.M0(2131754981, null), null, null, null, b1Var.m2, new b(b1Var, (byte) 6), null));
                        boolean d12 = b1Var.d1();
                        boolean z2 = b1Var.T1;
                        if (d12) {
                            if (z2 || (richMessage2 = b1Var.V1) == null) {
                                richMessage2 = b1Var.P1;
                            }
                            i2 = b1Var.f1(8, richMessage2, z2);
                        } else {
                            i2 = ydc.i(z2 ? 7 : 6, b1Var.U1, false, null, null, !z2 ? new b(b1Var, b4) : null);
                        }
                        arrayList.add(i2);
                    } else {
                        arrayList.add(udc.j(5, fi6.M0(2131754984, null), null, null, null, b1Var.m2, new b(b1Var, (byte) 6), null));
                        arrayList.add(b1Var.d1() ? b1Var.f1(6, b1Var.P1, false) : ydc.i(b1Var.T1 ? 7 : 6, b1Var.O1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList.add(udc.i(3, fi6.M0(2131754984, null), null, null, null));
                    arrayList.add(b1Var.d1() ? b1Var.f1(4, b1Var.P1, false) : ydc.i(4, b1Var.O1, b1Var.N2, new b(b1Var, b2), null, null));
                    arrayList.add(udc.i(5, fi6.M0(2131754981, null), null, null, null));
                    boolean d13 = b1Var.d1();
                    boolean z3 = b1Var.W1;
                    if (d13) {
                        if (z3 || (richMessage = b1Var.Y1) == null) {
                            richMessage = b1Var.P1;
                        }
                        i = b1Var.f1(6, richMessage, z3);
                    } else {
                        i = ydc.i(z3 ? 7 : 6, b1Var.X1, false, null, null, !z3 ? new b(b1Var, b4) : null);
                    }
                    arrayList.add(i);
                }
                kjcVar.U();
                if (b1Var.c1()) {
                    arrayList.add(zhc.D(21, null));
                    kjcVar.V();
                    arrayList.add(zhc.j(20, b1Var.O2));
                    kjcVar.U();
                    arrayList.add(zhc.D(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList.add(zhc.E(null));
                    break;
                }
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                kjc kjcVar2 = (kjc) obj2;
                kjcVar2.G = true;
                arrayList2.add(zhc.E(null));
                FrameLayout frameLayout = f0Var.R1;
                zhc zhcVar = new zhc(-4);
                zhcVar.c = frameLayout;
                zhcVar.A = -1;
                zhcVar.e = true;
                arrayList2.add(zhcVar);
                arrayList2.add(zhc.E(null));
                arrayList2.add(zhc.m(f0Var.S1));
                arrayList2.add(zhc.F(bm.M(1.0f)));
                arrayList2.add(zhc.m(f0Var.T1));
                arrayList2.add(zhc.F(bm.M(24.0f)));
                TL_aicompose.AiComposeTone aiComposeTone = f0Var.O1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    TL_aicompose.aiComposeToneExample aicomposetoneexample = f0Var.Z1[f0Var.Y1];
                    kjcVar2.V();
                    arrayList2.add(udc.j(3, fi6.M0(2131754998, null), null, null, null, false, null, new b0(f0Var, b5)));
                    arrayList2.add(ydc.i(4, aicomposetoneexample == null ? f0.U0() : xa7.h0(aicomposetoneexample.from, false), false, null, null, null));
                    arrayList2.add(udc.i(5, fi6.M0(2131755001, null), null, null, null));
                    arrayList2.add(ydc.i(6, aicomposetoneexample == null ? f0.U0() : xa7.h0(aicomposetoneexample.to, false), false, null, null, null));
                    kjcVar2.U();
                    TLRPC.User X1 = tL_aiComposeTone.author_id != 0 ? ij7.s1(f0Var.a).X1(Long.valueOf(tL_aiComposeTone.author_id)) : null;
                    String p = klc.p(X1);
                    int i5 = tL_aiComposeTone.installs_count;
                    if (X1 != null) {
                        arrayList2.add(zhc.E(bm.P2((i5 > 0 ? fi6.G(i5, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? fi6.a0(null, null, 2131754996, klc.r(X1)) : fi6.a0(null, null, 2131754996, o40.j("@", p))), vxb.Rc, f0Var.H0, new ch2(f0Var, tL_aiComposeTone, (byte) 16), false)));
                    } else if (i5 > 0) {
                        arrayList2.add(zhc.E(fi6.G(i5, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList2.add(zhc.F(bm.M(32.0f)));
                break;
            case 2:
                s0 s0Var = (s0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                arrayList3.add(zhc.E(null));
                arrayList3.add(zhc.m(s0Var.O1));
                arrayList3.add(zhc.E(null));
                arrayList3.add(zhc.k(s0Var.R1));
                arrayList3.add(zhc.E(null));
                arrayList3.add(zhc.k(s0Var.S1));
                arrayList3.add(zhc.E(null));
                if (s0Var.a2 != null) {
                    zhc e = zhc.e(1, fi6.M0(2131754995, null));
                    e.s = true;
                    arrayList3.add(e);
                    arrayList3.add(zhc.E(null));
                }
                arrayList3.add(zhc.m(s0Var.T1));
                break;
            case 3:
                p5 p5Var = (p5) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                List<TL_stars.TL_StarGiftAuctionAcquiredGift> list = p5Var.O1;
                if (list != null) {
                    for (TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift : list) {
                        yz4 yz4Var = p5Var.P1;
                        t tVar = new t(p5Var, tL_StarGiftAuctionAcquiredGift, b3);
                        int i6 = n5.b;
                        zhc M = zhc.M(n5.class);
                        M.H = tL_StarGiftAuctionAcquiredGift;
                        M.I = yz4Var;
                        M.E = tVar;
                        arrayList4.add(M);
                    }
                    arrayList4.add(zhc.F(bm.M(16.0f)));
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
                    arrayList5.add(zhc.k(ibVar.d));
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
                    arrayList5.add(zhc.k(ibVar.w));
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
                    zhc M2 = zhc.M(ab.class);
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
                    arrayList5.add(zhc.t(fi6.M0(2131742369, null), fi6.M0(2131742373, null), new k1(ibVar, (byte) 5)));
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
                        zhc M3 = zhc.M(ab.class);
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
                        arrayList5.add(zhc.s(fi6.M0(2131742370, null)));
                        while (b6 < arrayList9.size()) {
                            xa7 xa7Var = (xa7) arrayList9.get(b6);
                            if (!TextUtils.isEmpty(ib.a(xa7Var))) {
                                int i13 = eb.b;
                                zhc M4 = zhc.M(eb.class);
                                M4.A = 3;
                                M4.r = true;
                                M4.I = xa7Var;
                                arrayList5.add(M4);
                            }
                            b6++;
                        }
                        if (!gbVar.f) {
                            arrayList5.add(zhc.q(arrayList5.size(), 32));
                            arrayList5.add(zhc.q(arrayList5.size(), 32));
                            arrayList5.add(zhc.q(arrayList5.size(), 32));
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
                    arrayList10.add(zhc.E(null));
                    arrayList10.add(zhc.v(fi6.M0(2131750961, null)));
                    zhc B = zhc.B(mbVar.T0(0), fi6.M0(z8 ? 2131750940 : 2131750938, null), 2);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.P1;
                    B.N(tL_channelAdminLogEventsFilter.promote || tL_channelAdminLogEventsFilter.demote || (z8 && (tL_channelAdminLogEventsFilter.kick || tL_channelAdminLogEventsFilter.ban || tL_channelAdminLogEventsFilter.unkick || tL_channelAdminLogEventsFilter.unban)) || tL_channelAdminLogEventsFilter.invite || tL_channelAdminLogEventsFilter.join || tL_channelAdminLogEventsFilter.leave || tL_channelAdminLogEventsFilter.edit_rank);
                    B.f = !mbVar.U1;
                    B.E = new lb(mbVar, b6, b6);
                    arrayList10.add(B);
                    if (mbVar.U1) {
                        zhc A = zhc.A(3, fi6.M0(2131750943, null));
                        A.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.P1;
                        A.N(tL_channelAdminLogEventsFilter2.promote || tL_channelAdminLogEventsFilter2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            zhc A2 = zhc.A(4, fi6.M0(2131750946, null));
                            A2.i = 1;
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = mbVar.P1;
                            A2.N(tL_channelAdminLogEventsFilter3.kick || tL_channelAdminLogEventsFilter3.ban || tL_channelAdminLogEventsFilter3.unkick || tL_channelAdminLogEventsFilter3.unban);
                            arrayList10.add(A2);
                        }
                        zhc A3 = zhc.A(5, fi6.M0(z8 ? 2131750947 : 2131750945, null));
                        A3.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = mbVar.P1;
                        A3.N(tL_channelAdminLogEventsFilter4.invite || tL_channelAdminLogEventsFilter4.join);
                        arrayList10.add(A3);
                        zhc A4 = zhc.A(6, fi6.M0(z8 ? 2131750951 : 2131750950, null));
                        A4.i = 1;
                        A4.N(mbVar.P1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            zhc A5 = zhc.A(7, fi6.M0(2131750949, null));
                            A5.i = 1;
                            A5.N(mbVar.P1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    zhc B2 = zhc.B(mbVar.T0(1), fi6.M0(z8 ? 2131750941 : 2131750942, null), 8);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = mbVar.P1;
                    B2.N(tL_channelAdminLogEventsFilter5.info || tL_channelAdminLogEventsFilter5.settings || tL_channelAdminLogEventsFilter5.invites || tL_channelAdminLogEventsFilter5.group_call);
                    B2.f = !mbVar.V1;
                    B2.E = new lb(mbVar, b5, b6);
                    arrayList10.add(B2);
                    if (mbVar.V1) {
                        zhc A6 = zhc.A(9, fi6.M0(z8 ? 2131750954 : 2131750957, null));
                        A6.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = mbVar.P1;
                        A6.N(tL_channelAdminLogEventsFilter6.info || tL_channelAdminLogEventsFilter6.settings);
                        arrayList10.add(A6);
                        zhc A7 = zhc.A(10, fi6.M0(2131750953, null));
                        A7.i = 1;
                        A7.N(mbVar.P1.invites);
                        arrayList10.add(A7);
                        zhc A8 = zhc.A(11, fi6.M0(2131750958, null));
                        A8.i = 1;
                        A8.N(mbVar.P1.group_call);
                        arrayList10.add(A8);
                    }
                    zhc B3 = zhc.B(mbVar.T0(2), fi6.M0(2131750939, null), 12);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = mbVar.P1;
                    B3.N(tL_channelAdminLogEventsFilter7.delete || tL_channelAdminLogEventsFilter7.edit || tL_channelAdminLogEventsFilter7.pinned);
                    B3.f = !mbVar.W1;
                    B3.E = new lb(mbVar, i4, b6);
                    arrayList10.add(B3);
                    if (mbVar.W1) {
                        zhc A9 = zhc.A(13, fi6.M0(2131750956, null));
                        A9.i = 1;
                        A9.N(mbVar.P1.delete);
                        arrayList10.add(A9);
                        zhc A10 = zhc.A(14, fi6.M0(2131750955, null));
                        A10.i = 1;
                        A10.N(mbVar.P1.edit);
                        arrayList10.add(A10);
                        zhc A11 = zhc.A(15, fi6.M0(2131750944, null));
                        A11.i = 1;
                        A11.N(mbVar.P1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(zhc.E(null));
                    arrayList10.add(zhc.v(fi6.M0(2131750960, null)));
                    zhc A12 = zhc.A(16, fi6.M0(2131750959, null));
                    ro6 ro6Var = mbVar.R1;
                    int m = ro6Var == null ? 0 : ro6Var.m();
                    ArrayList arrayList11 = mbVar.Q1;
                    A12.N(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (mbVar.Q1 != null) {
                        for (int i14 = 0; i14 < mbVar.Q1.size(); i14++) {
                            long n = ri3.n(((TLRPC.ChannelParticipant) mbVar.Q1.get(i14)).peer);
                            TLRPC.User X12 = ij7.s1(mbVar.a).X1(Long.valueOf(n));
                            zhc zhcVar2 = new zhc(37);
                            zhcVar2.d = (-1) - i14;
                            zhcVar2.H = X12;
                            zhcVar2.i = 1;
                            ro6 ro6Var2 = mbVar.R1;
                            zhcVar2.N(ro6Var2 != null && ro6Var2.d(n));
                            arrayList10.add(zhcVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((fc) this.b).E0((ArrayList) obj, (kjc) obj2);
                break;
            case 8:
                xg2 xg2Var = (xg2) this.b;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null) {
                    xg2Var.a(xa7.h0(tL_textWithEntities, false), null);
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
                    ij7.s1(ucVar.a).k4(tones.users, false);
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
                arrayList13.add(((e00) this.b).P1);
                arrayList13.add(zhc.F(bm.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(zhc.j(-1, ((p00) this.b).Q1));
                break;
            case 12:
                ((ArrayList) obj).add(zhc.j(-1, ((w00) this.b).Q1));
                break;
            case 13:
                md0 md0Var = (md0) this.b;
                md0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                md0Var.x = false;
                f55 f55Var = md0Var.h;
                f55Var.c((Bitmap) obj2);
                em0.d(f55Var, md0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = md0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((me0) this.b).b0((ArrayList) obj, (kjc) obj2);
                break;
            case 15:
                ((eq0) this.b).a0((ArrayList) obj);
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
                            case ov7.S /* 30 */:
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
                    sb.append(fi6.M0(2131753960, null));
                }
                joVar.setText(sb);
                break;
            case 17:
                ut0 ut0Var = (ut0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(zhc.j(-1, ut0Var.R1));
                arrayList14.add(zhc.E(bm.V2(fi6.a0(null, null, 2131752955, ut0Var.P1))));
                break;
            case 18:
                iu0 iu0Var = (iu0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = iu0Var.b;
                int size2 = arrayList16.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj4 = arrayList16.get(i15);
                    i15++;
                    int i16 = z8b.b;
                    zhc M5 = zhc.M(z8b.class);
                    M5.H = (TL_stars.StarsTransaction) obj4;
                    M5.r = true;
                    arrayList15.add(M5);
                }
                if (iu0Var.h) {
                    arrayList15.add(zhc.e(-1, fi6.M0(2131745691, null)));
                    break;
                } else if (!iu0Var.f) {
                    for (int i17 = 0; i17 < 3; i17++) {
                        arrayList15.add(zhc.q(i17, 7));
                    }
                    break;
                }
                break;
            case 19:
                fy0 fy0Var = (fy0) this.b;
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) obj;
                if (((TLRPC.TL_error) obj2) == null && (z9dVar = fy0Var.x0) != null) {
                    z9dVar.a(tL_webViewResultUrl);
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
                Utilities.i.b(new ip1((String) obj, (String[]) this.b, (jmc) obj2, b));
                break;
        }
    }
}
