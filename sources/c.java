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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        hhc hhcVar;
        k51 k51Var = (k51) this.b;
        k51Var.M.dismiss();
        k51Var.E = (String) obj;
        k51Var.F = (TLRPC.InputDocument) obj2;
        k51Var.x = false;
        ul.r(k51Var.e);
        k51Var.n.setSticker(k51Var.E);
        k51Var.g0(true);
        ya yaVar = k51Var.a;
        if (yaVar == null || (hhcVar = yaVar.h3) == null) {
            return;
        }
        hhcVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        oa1 oa1Var = (oa1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = oa1Var.G.isEmpty();
        ArrayList arrayList2 = oa1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            yfc c = yfc.c(1, R.drawable.menu_call_create, fg6.M0(2131749237, null));
            c.r = true;
            arrayList.add(c);
            if (!oa1Var.getUserConfig().X && !oa1Var.getMessagesController().F3()) {
                yfc c2 = yfc.c(2, R.drawable.menu_add_tab_24, fg6.M0(2131749208, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(yfc.D(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = oa1Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = oa1Var.getMessagesController().M0(l)) != null) {
                    q91 q91Var = new q91(oa1Var, objArr == true ? 1 : 0);
                    int i3 = ma1.b;
                    yfc L = yfc.L(ma1.class);
                    L.H = M0;
                    L.E = q91Var;
                    arrayList.add(L);
                }
            }
            arrayList.add(yfc.D(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            la1 la1Var = (la1) obj4;
            t tVar = new t(oa1Var, la1Var, (byte) 29);
            int i4 = ja1.b;
            yfc L2 = yfc.L(ja1.class);
            L2.H = la1Var;
            L2.E = tVar;
            L2.M(oa1Var.f0(la1Var.c));
            arrayList.add(L2);
        }
        if (oa1Var.F) {
            return;
        }
        arrayList.add(yfc.q(-1, 8));
        arrayList.add(yfc.q(-2, 8));
        arrayList.add(yfc.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        vc1 vc1Var = (vc1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = vc1Var.J;
        RectF rectF = vc1Var.z0;
        pc1 pc1Var = vc1Var.f;
        if (!vc1Var.g()) {
            Paint c = vc1Var.Q.c(1.0f);
            pc1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            fw3 editText = pc1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), yt7.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (vc1Var.H == null) {
            runnable.run();
            return;
        }
        canvas.translate(-pc1Var.getEditText().q0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, vc1Var.H.getWidth(), vc1Var.H.getHeight(), yt7.d4, 31);
        rectF.set(0.0f, 1.0f, vc1Var.H.getWidth(), vc1Var.H.getHeight() - 1);
        vc1Var.h(vc1Var.Q, canvas, rectF, 0.0f, true, (-pc1Var.getX()) - r13.getPaddingLeft(), ((-pc1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(yt7.u2);
        canvas.drawBitmap(vc1Var.H, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((uh1) this.b).D0((ArrayList) obj, (hhc) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        x8b x8bVar;
        pk1 pk1Var = (pk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        pk1Var.R0 = -1;
        TLRPC.Chat M0 = qh7.s1(pk1Var.o0).M0(Long.valueOf(-pk1Var.p0));
        TLRPC.ChatFull N0 = qh7.s1(pk1Var.o0).N0(-pk1Var.p0);
        int i = N0 != null ? N0.stats_dc : -1;
        if (pk1Var.b1) {
            arrayList.add(yfc.g(pk1Var.s0));
            x8b x8bVar2 = pk1Var.l1;
            if (x8bVar2 != null && !x8bVar2.l) {
                arrayList.add(yfc.h(5, i, x8bVar2));
                arrayList.add(yfc.C(-1, null));
            }
            x8b x8bVar3 = pk1Var.m1;
            if (x8bVar3 != null && !x8bVar3.l) {
                arrayList.add(yfc.h(2, i, x8bVar3));
                arrayList.add(yfc.C(-2, null));
            }
        }
        if (pk1Var.c1 && (x8bVar = pk1Var.n1) != null && !x8bVar.l) {
            arrayList.add(yfc.h(2, i, x8bVar));
            arrayList.add(yfc.C(-3, null));
        }
        if (pk1Var.o1) {
            arrayList.add(yfc.b(fg6.M0(2131748129, null)));
            arrayList.add(yfc.w(pk1Var.p1));
            arrayList.add(yfc.w(pk1Var.q1));
            arrayList.add(yfc.w(pk1Var.r1));
            arrayList.add(yfc.C(-4, pk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (pk1Var.b1) {
                arrayList.add(yfc.b(fg6.M0(2131748150, null)));
                arrayList.add(yfc.k(pk1Var.w0));
                arrayList.add(yfc.C(-5, pk1Var.t0));
                int f = qh7.s1(pk1Var.o0).n4.e2.f();
                String M02 = fg6.M0(2131748109, null);
                boolean z = false;
                int i2 = pk1Var.r0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    ro2 ro2Var = new ro2(0, new rc(i2, null, context, false));
                    ro2Var.s = ul.M(1.0f);
                    spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                yfc i3 = yfc.i(1, M02);
                if (pk1Var.r0 >= f && pk1Var.j1) {
                    z = true;
                }
                i3.M(z);
                arrayList.add(i3);
                arrayList.add(yfc.C(-8, fg6.M0(2131748108, null)));
            }
            if (pk1Var.c1) {
                arrayList.add(yfc.b(fg6.M0(2131748117, null)));
                arrayList.add(yfc.j(3, pk1Var.C0));
                arrayList.add(yfc.C(-6, pk1Var.v0));
            }
        }
        if (se2.V(qh7.s1(pk1Var.o0).M0(Long.valueOf(-pk1Var.p0))) && qh7.s1(pk1Var.o0).n4.N2.f) {
            arrayList.add(ac.i(4, svb.w0(svb.jk, pk1Var.n0), za2.b0(fg6.M0(2131752442, null)), fg6.M0(2131752443, null)));
            arrayList.add(yfc.C(-7, null));
        }
        if (!pk1Var.a1.a()) {
            arrayList.add(yfc.C(-10, null));
        } else {
            pk1Var.R0 = arrayList.size();
            arrayList.add(yfc.n(pk1Var.T0, -2));
        }
    }

    private final void g(Object obj, Object obj2) {
        jk1 jk1Var = (jk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lk1 lk1Var = jk1Var.f;
        int i = jk1Var.d;
        int i2 = lk1.y;
        ArrayList arrayList2 = i == 0 ? lk1Var.r : lk1Var.n;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            int i4 = u6b.b;
            yfc L = yfc.L(u6b.class);
            L.H = (TL_stars.StarsTransaction) obj3;
            L.r = true;
            arrayList.add(L);
        }
        if (TextUtils.isEmpty(i == 0 ? lk1Var.s : lk1Var.h)) {
            return;
        }
        arrayList.add(yfc.q(arrayList.size(), 7));
        arrayList.add(yfc.q(arrayList.size(), 7));
        arrayList.add(yfc.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).x0((Canvas) obj, (ekc) obj2);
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
        hhc hhcVar;
        String str2;
        CharSequence charSequence;
        ts6 ts6Var;
        l32 l32Var = (l32) this.b;
        ArrayList arrayList = (ArrayList) obj;
        hhc hhcVar2 = (hhc) obj2;
        boolean z2 = l32Var.e0;
        ArrayList arrayList2 = l32Var.b0;
        lh7 lh7Var = l32Var.V;
        ArrayList arrayList3 = l32Var.W;
        HashSet hashSet = l32Var.U;
        ArrayList arrayList4 = l32Var.a0;
        arrayList.add(yfc.F(-100, ul.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(l32Var.P)) {
            hhcVar2.V();
            for (int i = 0; i < l32Var.T.size(); i++) {
                ts6 ts6Var2 = (ts6) l32Var.T.get(i);
                ts6Var2.e.L5(null, true);
                yfc i2 = bma.i(ts6Var2, new d32(l32Var, b));
                i2.M(hashSet.contains(ts6Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (l32Var.S) {
                arrayList.add(yfc.q(11, 4));
                arrayList.add(yfc.q(12, 4));
                arrayList.add(yfc.q(13, 4));
            }
            hhcVar2.U();
            if (lh7Var != null) {
                ArrayList arrayList5 = lh7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        ts6Var = new ts6();
                        arrayList3.add(ts6Var);
                    } else {
                        ts6Var = (ts6) arrayList3.get(i3);
                    }
                    if (ts6Var.e != arrayList5.get(i3)) {
                        l32Var.x0--;
                        ts6Var.e = (k97) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (lh7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(yfc.C(-98, null));
                }
                hhcVar2.V();
                arrayList.add(yfc.u(45, fg6.M0(2131753889, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    ts6 ts6Var3 = (ts6) arrayList3.get(i4);
                    yfc i5 = bma.i(ts6Var3, new d32(l32Var, (byte) 0));
                    i5.M(hashSet.contains(ts6Var3));
                    arrayList.add(i5);
                }
                if (lh7Var.f) {
                    arrayList.add(yfc.q(41, 4));
                    arrayList.add(yfc.q(42, 4));
                    arrayList.add(yfc.q(43, 4));
                }
                if (!lh7Var.f && !lh7Var.e) {
                    yfc c = yfc.c(l32Var.g0, R.drawable.arrow_more, fg6.M0(2131745012, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                hhcVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || l32Var.j0 >= 0 || l32Var.l0)) {
                if (arrayList.size() > size) {
                    arrayList.add(yfc.C(-98, null));
                }
                hhcVar2.V();
                arrayList.add(yfc.u(((l32Var.j0 >= 0 || l32Var.l0) && arrayList4.isEmpty()) ? 25 : 20, fg6.M0(2131753892, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    ts6 ts6Var4 = (ts6) arrayList4.get(i6);
                    ts6Var4.e.L5(l32Var.P, true);
                    yfc i7 = bma.i(ts6Var4, new d32(l32Var, (byte) 0));
                    i7.M(hashSet.contains(ts6Var4));
                    arrayList.add(i7);
                }
                if (l32Var.j0 >= 0 || l32Var.l0) {
                    arrayList.add(yfc.q(21, 4));
                    arrayList.add(yfc.q(22, 4));
                    arrayList.add(yfc.q(23, 4));
                }
                if (l32Var.o0) {
                    yfc c2 = yfc.c(z2 ? 1 : 0, R.drawable.arrow_more, fg6.M0(2131745012, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                hhcVar2.U();
            }
        } else {
            String lowerCase = l32Var.P.toLowerCase();
            String K3 = ul.K3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < l32Var.T.size()) {
                ts6 ts6Var5 = (ts6) l32Var.T.get(i8);
                String str3 = ts6Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String K32 = ul.K3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || to9.t(" ", lowerCase, lowerCase2) || K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
                        z = true;
                        str = ts6Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            hhcVar = hhcVar2;
                            String K33 = ul.K3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || to9.t(" ", lowerCase, lowerCase3) || K33.startsWith(K3) || K33.contains(" ".concat(K3));
                        } else {
                            hhcVar = hhcVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(yfc.C(-97, null));
                                } else {
                                    str2 = null;
                                }
                                hhcVar.V();
                                arrayList.add(yfc.u(10, fg6.M0(2131753890, str2)));
                                z6 = true;
                            }
                            ts6Var5.e.L5(l32Var.P, true);
                            yfc i9 = bma.i(ts6Var5, new d32(l32Var, (byte) 0));
                            i9.M(hashSet.contains(ts6Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        hhcVar2 = hhcVar;
                    }
                }
                z = false;
                str = ts6Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                hhcVar2 = hhcVar;
            }
            hhc hhcVar3 = hhcVar2;
            hhcVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || l32Var.j0 >= 0 || l32Var.l0)) {
                if (arrayList.size() > size) {
                    arrayList.add(yfc.C(-98, null));
                }
                hhcVar3.V();
                arrayList.add(yfc.u(((l32Var.j0 >= 0 || l32Var.l0) && arrayList4.isEmpty()) ? 25 : 20, fg6.M0(2131753892, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    ts6 ts6Var6 = (ts6) arrayList4.get(i10);
                    ts6Var6.e.L5(l32Var.P, true);
                    yfc i11 = bma.i(ts6Var6, new d32(l32Var, (byte) 0));
                    i11.M(hashSet.contains(ts6Var6));
                    arrayList.add(i11);
                }
                if (l32Var.j0 >= 0 || l32Var.l0) {
                    arrayList.add(yfc.q(21, 4));
                    arrayList.add(yfc.q(22, 4));
                    arrayList.add(yfc.q(23, 4));
                }
                if (l32Var.o0) {
                    yfc c3 = yfc.c(z2 ? 1 : 0, R.drawable.arrow_more, fg6.M0(2131745012, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                hhcVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || l32Var.p0 >= 0 || l32Var.y0)) {
                if (arrayList.size() > size) {
                    arrayList.add(yfc.C(-96, null));
                }
                hhcVar3.V();
                arrayList.add(yfc.u(((l32Var.p0 >= 0 || l32Var.y0) && arrayList2.isEmpty()) ? 35 : 30, fg6.M0(2131753891, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    ts6 ts6Var7 = (ts6) arrayList2.get(i12);
                    ts6Var7.e.L5(l32Var.P, true);
                    yfc i13 = bma.i(ts6Var7, new d32(l32Var, (byte) 0));
                    i13.M(hashSet.contains(ts6Var7));
                    arrayList.add(i13);
                }
                if (l32Var.p0 >= 0 || l32Var.y0) {
                    arrayList.add(yfc.q(31, 4));
                    arrayList.add(yfc.q(32, 4));
                    arrayList.add(yfc.q(33, 4));
                }
                if (l32Var.s0) {
                    yfc c4 = yfc.c(l32Var.f0, R.drawable.arrow_more, fg6.M0(2131745012, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                hhcVar3.U();
            }
        }
        if (arrayList.size() > size || l32Var.S) {
            charSequence = null;
        } else if (TextUtils.isEmpty(l32Var.P)) {
            charSequence = null;
            arrayList.add(j32.i(fg6.M0(2131747923, null), fg6.M0(2131747924, null)));
        } else {
            charSequence = null;
            arrayList.add(j32.i(ul.U2(fg6.a0(null, null, l32Var.P.length() >= 3 ? 2131747920 : 2131747921, l32Var.P)), fg6.M0(2131747922, null)));
        }
        arrayList.add(yfc.C(-99, charSequence));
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
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        yfc i;
        TL_iv.RichMessage richMessage;
        yfc i2;
        TL_iv.RichMessage richMessage2;
        String substring;
        String str2;
        yfc i3;
        TL_iv.RichMessage richMessage3;
        String substring2;
        String substring3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        t7d t7dVar;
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
                hhc hhcVar = (hhc) obj2;
                boolean[] zArr = b1Var.g2;
                boolean[] zArr2 = b1Var.h2;
                a1 a1Var = b1Var.q2;
                arrayList.add(yfc.D(null));
                arrayList.add(yfc.m(b1Var.o2));
                arrayList.add(yfc.D(null));
                hhcVar.G = true;
                hhcVar.V();
                a1 a1Var2 = b1Var.p2;
                int selectedTab = a1Var2 != null ? a1Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = b1Var.i2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList.add(nbc.i(3, fg6.M0(2131754983, null), null, null, null));
                    } else {
                        String F0 = jbc.F0(b1Var.i2, null, zArr2, false);
                        String M0 = fg6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            F0 = jbc.A0(F0);
                        }
                        arrayList.add(nbc.i(3, substring2, F0, substring3, null));
                    }
                    arrayList.add(b1Var.d1() ? b1Var.f1(4, b1Var.P1, false) : rbc.i(4, b1Var.O1, b1Var.N2, new b(b1Var, b2), null, null));
                    String F02 = jbc.F0(b1Var.j2, zArr, null, false);
                    String M02 = fg6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        F02 = jbc.A0(F02);
                    }
                    StringBuilder r = xg4.r(F02);
                    r.append(b1Var.k2 != null ? f10.k(new StringBuilder(" ("), b1Var.k2, ")") : "");
                    arrayList.add(nbc.j(5, str2, r.toString(), substring, new b(b1Var, (byte) 5), b1Var.m2, new b(b1Var, (byte) 6), null));
                    boolean d1 = b1Var.d1();
                    boolean z = b1Var.Q1;
                    if (d1) {
                        if (z || (richMessage3 = b1Var.S1) == null) {
                            richMessage3 = b1Var.P1;
                        }
                        i3 = b1Var.f1(6, richMessage3, z);
                    } else {
                        i3 = rbc.i(z ? 7 : 6, b1Var.R1, false, null, null, !z ? new b(b1Var, b4) : null);
                    }
                    arrayList.add(i3);
                } else if (selectedTab == 1) {
                    arrayList.add(yfc.k(a1Var));
                    if (a1Var.getSelectedTone() instanceof u0) {
                        arrayList.add(yfc.j(10, b1Var.s2));
                        hhcVar.U();
                        arrayList.add(yfc.C(11, null));
                        hhcVar.V();
                    }
                    if ((a1Var.getSelectedTab() >= 0 || b1Var.m2) && (!(a1Var.getSelectedTone() instanceof u0) || TextUtils.equals(b1Var.t2.getText().toString(), b1Var.B2))) {
                        arrayList.add(nbc.j(7, fg6.M0(2131754981, null), null, null, null, b1Var.m2, new b(b1Var, (byte) 6), null));
                        boolean d12 = b1Var.d1();
                        boolean z2 = b1Var.T1;
                        if (d12) {
                            if (z2 || (richMessage2 = b1Var.V1) == null) {
                                richMessage2 = b1Var.P1;
                            }
                            i2 = b1Var.f1(8, richMessage2, z2);
                        } else {
                            i2 = rbc.i(z2 ? 7 : 6, b1Var.U1, false, null, null, !z2 ? new b(b1Var, b4) : null);
                        }
                        arrayList.add(i2);
                    } else {
                        arrayList.add(nbc.j(5, fg6.M0(2131754984, null), null, null, null, b1Var.m2, new b(b1Var, (byte) 6), null));
                        arrayList.add(b1Var.d1() ? b1Var.f1(6, b1Var.P1, false) : rbc.i(b1Var.T1 ? 7 : 6, b1Var.O1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList.add(nbc.i(3, fg6.M0(2131754984, null), null, null, null));
                    arrayList.add(b1Var.d1() ? b1Var.f1(4, b1Var.P1, false) : rbc.i(4, b1Var.O1, b1Var.N2, new b(b1Var, b2), null, null));
                    arrayList.add(nbc.i(5, fg6.M0(2131754981, null), null, null, null));
                    boolean d13 = b1Var.d1();
                    boolean z3 = b1Var.W1;
                    if (d13) {
                        if (z3 || (richMessage = b1Var.Y1) == null) {
                            richMessage = b1Var.P1;
                        }
                        i = b1Var.f1(6, richMessage, z3);
                    } else {
                        i = rbc.i(z3 ? 7 : 6, b1Var.X1, false, null, null, !z3 ? new b(b1Var, b4) : null);
                    }
                    arrayList.add(i);
                }
                hhcVar.U();
                if (b1Var.c1()) {
                    arrayList.add(yfc.C(21, null));
                    hhcVar.V();
                    arrayList.add(yfc.j(20, b1Var.O2));
                    hhcVar.U();
                    arrayList.add(yfc.C(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList.add(yfc.D(null));
                    break;
                }
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                hhc hhcVar2 = (hhc) obj2;
                hhcVar2.G = true;
                arrayList2.add(yfc.D(null));
                FrameLayout frameLayout = f0Var.R1;
                yfc yfcVar = new yfc(-4);
                yfcVar.c = frameLayout;
                yfcVar.A = -1;
                yfcVar.e = true;
                arrayList2.add(yfcVar);
                arrayList2.add(yfc.D(null));
                arrayList2.add(yfc.m(f0Var.S1));
                arrayList2.add(yfc.E(ul.M(1.0f)));
                arrayList2.add(yfc.m(f0Var.T1));
                arrayList2.add(yfc.E(ul.M(24.0f)));
                TL_aicompose.AiComposeTone aiComposeTone = f0Var.O1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    TL_aicompose.aiComposeToneExample aicomposetoneexample = f0Var.Z1[f0Var.Y1];
                    hhcVar2.V();
                    arrayList2.add(nbc.j(3, fg6.M0(2131754998, null), null, null, null, false, null, new b0(f0Var, b5)));
                    arrayList2.add(rbc.i(4, aicomposetoneexample == null ? f0.U0() : k97.h0(aicomposetoneexample.from, false), false, null, null, null));
                    arrayList2.add(nbc.i(5, fg6.M0(2131755001, null), null, null, null));
                    arrayList2.add(rbc.i(6, aicomposetoneexample == null ? f0.U0() : k97.h0(aicomposetoneexample.to, false), false, null, null, null));
                    hhcVar2.U();
                    TLRPC.User X1 = tL_aiComposeTone.author_id != 0 ? qh7.s1(f0Var.a).X1(Long.valueOf(tL_aiComposeTone.author_id)) : null;
                    String p = ijc.p(X1);
                    int i5 = tL_aiComposeTone.installs_count;
                    if (X1 != null) {
                        arrayList2.add(yfc.D(ul.O2((i5 > 0 ? fg6.G(i5, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? fg6.a0(null, null, 2131754996, ijc.r(X1)) : fg6.a0(null, null, 2131754996, f10.i("@", p))), svb.Xc, f0Var.H0, new qg2(f0Var, tL_aiComposeTone, (byte) 16), false)));
                    } else if (i5 > 0) {
                        arrayList2.add(yfc.D(fg6.G(i5, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList2.add(yfc.E(ul.M(32.0f)));
                break;
            case 2:
                s0 s0Var = (s0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                arrayList3.add(yfc.D(null));
                arrayList3.add(yfc.m(s0Var.O1));
                arrayList3.add(yfc.D(null));
                arrayList3.add(yfc.k(s0Var.R1));
                arrayList3.add(yfc.D(null));
                arrayList3.add(yfc.k(s0Var.S1));
                arrayList3.add(yfc.D(null));
                if (s0Var.a2 != null) {
                    yfc e = yfc.e(1, fg6.M0(2131754995, null));
                    e.s = true;
                    arrayList3.add(e);
                    arrayList3.add(yfc.D(null));
                }
                arrayList3.add(yfc.m(s0Var.T1));
                break;
            case 3:
                p5 p5Var = (p5) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                List<TL_stars.TL_StarGiftAuctionAcquiredGift> list = p5Var.O1;
                if (list != null) {
                    for (TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift : list) {
                        iz4 iz4Var = p5Var.P1;
                        t tVar = new t(p5Var, tL_StarGiftAuctionAcquiredGift, b3);
                        int i6 = n5.b;
                        yfc L = yfc.L(n5.class);
                        L.H = tL_StarGiftAuctionAcquiredGift;
                        L.I = iz4Var;
                        L.E = tVar;
                        arrayList4.add(L);
                    }
                    arrayList4.add(yfc.E(ul.M(16.0f)));
                    break;
                }
                break;
            case 4:
                ((ArrayList) obj).add(((l9) this.b).O1);
                break;
            case 5:
                final hb hbVar = (hb) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                fb fbVar = hbVar.E;
                ArrayList arrayList6 = hbVar.y;
                if (!hbVar.b && arrayList6.isEmpty()) {
                    arrayList5.add(yfc.k(hbVar.d));
                }
                SharedPreferences sharedPreferences = hbVar.getContext().getSharedPreferences("webhistory", 0);
                ArrayList arrayList7 = new ArrayList();
                String string = sharedPreferences.getString("queries_json", null);
                if (string != null) {
                    try {
                        ArrayList arrayList8 = new ArrayList();
                        JSONArray jSONArray = new JSONArray(string);
                        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i7);
                            gb gbVar = new gb(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                            gbVar.c = jSONObject.optDouble("rank", 0.0d);
                            arrayList8.add(gbVar);
                        }
                        Collections.sort(arrayList8, new va((byte) 0));
                        int size = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj3 = arrayList8.get(i8);
                            i8++;
                            gb gbVar2 = (gb) obj3;
                            if (arrayList7.size() < 20) {
                                arrayList7.add(gbVar2.a);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                arrayList6.size();
                arrayList7.size();
                if (!arrayList6.isEmpty()) {
                    arrayList5.add(yfc.k(hbVar.w));
                }
                int i9 = 0;
                while (i9 < arrayList6.size()) {
                    final String str4 = (String) arrayList6.get(i9);
                    boolean z4 = i9 == 0;
                    boolean z5 = i9 == arrayList6.size() - 1;
                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: xa
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str5 = str4;
                            hb hbVar2 = hbVar;
                            switch (b7) {
                                case 0:
                                    nt ntVar = hbVar2.N;
                                    if (ntVar != null) {
                                        ntVar.a(str5);
                                        break;
                                    }
                                    break;
                                default:
                                    nt ntVar2 = hbVar2.N;
                                    if (ntVar2 != null) {
                                        ntVar2.a(str5);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    int i10 = za.b;
                    yfc L2 = yfc.L(za.class);
                    L2.A = 1;
                    L2.m = str4;
                    L2.E = onClickListener;
                    L2.r = z4;
                    L2.s = z5;
                    L2.H = Boolean.TRUE;
                    L2.I = hbVar;
                    arrayList5.add(L2);
                    i9++;
                }
                if (!arrayList7.isEmpty()) {
                    arrayList5.add(yfc.t(fg6.M0(2131742412, null), fg6.M0(2131742416, null), new k1(hbVar, (byte) 5)));
                    int i11 = 0;
                    while (i11 < arrayList7.size()) {
                        final String str5 = (String) arrayList7.get(i11);
                        boolean z6 = i11 == 0;
                        boolean z7 = i11 == arrayList7.size() - 1;
                        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: xa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                String str52 = str5;
                                hb hbVar2 = hbVar;
                                switch (b7) {
                                    case 0:
                                        nt ntVar = hbVar2.N;
                                        if (ntVar != null) {
                                            ntVar.a(str52);
                                            break;
                                        }
                                        break;
                                    default:
                                        nt ntVar2 = hbVar2.N;
                                        if (ntVar2 != null) {
                                            ntVar2.a(str52);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        int i12 = za.b;
                        yfc L3 = yfc.L(za.class);
                        L3.A = 0;
                        L3.m = str5;
                        L3.E = onClickListener2;
                        L3.r = z6;
                        L3.s = z7;
                        L3.H = Boolean.TRUE;
                        L3.I = hbVar;
                        arrayList5.add(L3);
                        i11++;
                    }
                }
                if (fbVar != null) {
                    ArrayList arrayList9 = fbVar.a;
                    if (!arrayList9.isEmpty()) {
                        arrayList5.add(yfc.s(fg6.M0(2131742413, null)));
                        while (b6 < arrayList9.size()) {
                            k97 k97Var = (k97) arrayList9.get(b6);
                            if (!TextUtils.isEmpty(hb.a(k97Var))) {
                                int i13 = db.b;
                                yfc L4 = yfc.L(db.class);
                                L4.A = 3;
                                L4.r = true;
                                L4.I = k97Var;
                                arrayList5.add(L4);
                            }
                            b6++;
                        }
                        if (!fbVar.f) {
                            arrayList5.add(yfc.q(arrayList5.size(), 32));
                            arrayList5.add(yfc.q(arrayList5.size(), 32));
                            arrayList5.add(yfc.q(arrayList5.size(), 32));
                            break;
                        }
                    }
                }
                break;
            case 6:
                lb lbVar = (lb) this.b;
                ArrayList arrayList10 = (ArrayList) obj;
                boolean z8 = lbVar.S1;
                if (lbVar.P1 != null) {
                    arrayList10.add(yfc.D(null));
                    arrayList10.add(yfc.v(fg6.M0(2131750960, null)));
                    yfc B = yfc.B(lbVar.T0(0), fg6.M0(z8 ? 2131750939 : 2131750937, null), 2);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = lbVar.P1;
                    B.M(tL_channelAdminLogEventsFilter.promote || tL_channelAdminLogEventsFilter.demote || (z8 && (tL_channelAdminLogEventsFilter.kick || tL_channelAdminLogEventsFilter.ban || tL_channelAdminLogEventsFilter.unkick || tL_channelAdminLogEventsFilter.unban)) || tL_channelAdminLogEventsFilter.invite || tL_channelAdminLogEventsFilter.join || tL_channelAdminLogEventsFilter.leave || tL_channelAdminLogEventsFilter.edit_rank);
                    B.f = !lbVar.U1;
                    B.E = new kb(lbVar, b6, b6);
                    arrayList10.add(B);
                    if (lbVar.U1) {
                        yfc A = yfc.A(3, fg6.M0(2131750942, null));
                        A.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = lbVar.P1;
                        A.M(tL_channelAdminLogEventsFilter2.promote || tL_channelAdminLogEventsFilter2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            yfc A2 = yfc.A(4, fg6.M0(2131750945, null));
                            A2.i = 1;
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = lbVar.P1;
                            A2.M(tL_channelAdminLogEventsFilter3.kick || tL_channelAdminLogEventsFilter3.ban || tL_channelAdminLogEventsFilter3.unkick || tL_channelAdminLogEventsFilter3.unban);
                            arrayList10.add(A2);
                        }
                        yfc A3 = yfc.A(5, fg6.M0(z8 ? 2131750946 : 2131750944, null));
                        A3.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = lbVar.P1;
                        A3.M(tL_channelAdminLogEventsFilter4.invite || tL_channelAdminLogEventsFilter4.join);
                        arrayList10.add(A3);
                        yfc A4 = yfc.A(6, fg6.M0(z8 ? 2131750950 : 2131750949, null));
                        A4.i = 1;
                        A4.M(lbVar.P1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            yfc A5 = yfc.A(7, fg6.M0(2131750948, null));
                            A5.i = 1;
                            A5.M(lbVar.P1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    yfc B2 = yfc.B(lbVar.T0(1), fg6.M0(z8 ? 2131750940 : 2131750941, null), 8);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = lbVar.P1;
                    B2.M(tL_channelAdminLogEventsFilter5.info || tL_channelAdminLogEventsFilter5.settings || tL_channelAdminLogEventsFilter5.invites || tL_channelAdminLogEventsFilter5.group_call);
                    B2.f = !lbVar.V1;
                    B2.E = new kb(lbVar, b5, b6);
                    arrayList10.add(B2);
                    if (lbVar.V1) {
                        yfc A6 = yfc.A(9, fg6.M0(z8 ? 2131750953 : 2131750956, null));
                        A6.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = lbVar.P1;
                        A6.M(tL_channelAdminLogEventsFilter6.info || tL_channelAdminLogEventsFilter6.settings);
                        arrayList10.add(A6);
                        yfc A7 = yfc.A(10, fg6.M0(2131750952, null));
                        A7.i = 1;
                        A7.M(lbVar.P1.invites);
                        arrayList10.add(A7);
                        yfc A8 = yfc.A(11, fg6.M0(2131750957, null));
                        A8.i = 1;
                        A8.M(lbVar.P1.group_call);
                        arrayList10.add(A8);
                    }
                    yfc B3 = yfc.B(lbVar.T0(2), fg6.M0(2131750938, null), 12);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = lbVar.P1;
                    B3.M(tL_channelAdminLogEventsFilter7.delete || tL_channelAdminLogEventsFilter7.edit || tL_channelAdminLogEventsFilter7.pinned);
                    B3.f = !lbVar.W1;
                    B3.E = new kb(lbVar, i4, b6);
                    arrayList10.add(B3);
                    if (lbVar.W1) {
                        yfc A9 = yfc.A(13, fg6.M0(2131750955, null));
                        A9.i = 1;
                        A9.M(lbVar.P1.delete);
                        arrayList10.add(A9);
                        yfc A10 = yfc.A(14, fg6.M0(2131750954, null));
                        A10.i = 1;
                        A10.M(lbVar.P1.edit);
                        arrayList10.add(A10);
                        yfc A11 = yfc.A(15, fg6.M0(2131750943, null));
                        A11.i = 1;
                        A11.M(lbVar.P1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(yfc.D(null));
                    arrayList10.add(yfc.v(fg6.M0(2131750959, null)));
                    yfc A12 = yfc.A(16, fg6.M0(2131750958, null));
                    qm6 qm6Var = lbVar.R1;
                    int m = qm6Var == null ? 0 : qm6Var.m();
                    ArrayList arrayList11 = lbVar.Q1;
                    A12.M(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (lbVar.Q1 != null) {
                        for (int i14 = 0; i14 < lbVar.Q1.size(); i14++) {
                            long n = ai3.n(((TLRPC.ChannelParticipant) lbVar.Q1.get(i14)).peer);
                            TLRPC.User X12 = qh7.s1(lbVar.a).X1(Long.valueOf(n));
                            yfc yfcVar2 = new yfc(37);
                            yfcVar2.d = (-1) - i14;
                            yfcVar2.H = X12;
                            yfcVar2.i = 1;
                            qm6 qm6Var2 = lbVar.R1;
                            yfcVar2.M(qm6Var2 != null && qm6Var2.d(n));
                            arrayList10.add(yfcVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((ec) this.b).D0((ArrayList) obj, (hhc) obj2);
                break;
            case 8:
                lg2 lg2Var = (lg2) this.b;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null) {
                    lg2Var.a(k97.h0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (tL_error == null) {
                        tL_error = new TLRPC.TL_error();
                    }
                    lg2Var.a(null, tL_error);
                    break;
                }
            case 9:
                tc tcVar = (tc) this.b;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                ArrayList arrayList12 = tcVar.b;
                tcVar.f = -1;
                tcVar.g = System.currentTimeMillis();
                if (tones instanceof TL_aicompose.TL_tones) {
                    qh7.s1(tcVar.a).k4(tones.users, false);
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
                arrayList13.add(((yz) this.b).P1);
                arrayList13.add(yfc.E(ul.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(yfc.j(-1, ((j00) this.b).Q1));
                break;
            case 12:
                ((ArrayList) obj).add(yfc.j(-1, ((r00) this.b).Q1));
                break;
            case 13:
                gd0 gd0Var = (gd0) this.b;
                gd0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                gd0Var.x = false;
                m35 m35Var = gd0Var.h;
                m35Var.b((Bitmap) obj2);
                yl0.d(m35Var, gd0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = gd0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((ge0) this.b).a0((ArrayList) obj, (hhc) obj2);
                break;
            case 15:
                ((yp0) this.b).Z((ArrayList) obj);
                break;
            case 16:
                ao aoVar = (ao) this.b;
                String str6 = (String) obj;
                Long l = (Long) obj2;
                StringBuilder sb = new StringBuilder();
                if (l.longValue() > 0) {
                    sb.append("~");
                    sb.append(ul.j0(l.longValue(), false, false));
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
                            case yt7.S /* 30 */:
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
                    sb.append(fg6.M0(2131753960, null));
                }
                aoVar.setText(sb);
                break;
            case 17:
                pt0 pt0Var = (pt0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(yfc.j(-1, pt0Var.R1));
                arrayList14.add(yfc.D(ul.U2(fg6.a0(null, null, 2131752954, pt0Var.P1))));
                break;
            case 18:
                du0 du0Var = (du0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = du0Var.b;
                int size2 = arrayList16.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj4 = arrayList16.get(i15);
                    i15++;
                    int i16 = u6b.b;
                    yfc L5 = yfc.L(u6b.class);
                    L5.H = (TL_stars.StarsTransaction) obj4;
                    L5.r = true;
                    arrayList15.add(L5);
                }
                if (du0Var.h) {
                    arrayList15.add(yfc.e(-1, fg6.M0(2131745724, null)));
                    break;
                } else if (!du0Var.f) {
                    for (int i17 = 0; i17 < 3; i17++) {
                        arrayList15.add(yfc.q(i17, 7));
                    }
                    break;
                }
                break;
            case 19:
                ay0 ay0Var = (ay0) this.b;
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) obj;
                if (((TLRPC.TL_error) obj2) == null && (t7dVar = ay0Var.x0) != null) {
                    t7dVar.a(tL_webViewResultUrl);
                    ay0Var.s();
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
                Utilities.i.b(new to1((String) obj, (String[]) this.b, (fkc) obj2, b));
                break;
        }
    }
}
