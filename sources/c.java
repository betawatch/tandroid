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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        ahc ahcVar;
        f51 f51Var = (f51) this.b;
        f51Var.M.dismiss();
        f51Var.E = (String) obj;
        f51Var.F = (TLRPC.InputDocument) obj2;
        f51Var.x = false;
        pl.r(f51Var.e);
        f51Var.n.setSticker(f51Var.E);
        f51Var.g0(true);
        wa waVar = f51Var.a;
        if (waVar == null || (ahcVar = waVar.g3) == null) {
            return;
        }
        ahcVar.O(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c(Object obj, Object obj2) {
        TLRPC.Chat M0;
        ja1 ja1Var = (ja1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        boolean isEmpty = ja1Var.G.isEmpty();
        ArrayList arrayList2 = ja1Var.x;
        boolean isEmpty2 = arrayList2.isEmpty();
        if (!isEmpty || !isEmpty2) {
            rfc c = rfc.c(1, R.drawable.menu_call_create, ag6.M0(2131749236, null));
            c.r = true;
            arrayList.add(c);
            if (!ja1Var.getUserConfig().X && !ja1Var.getMessagesController().F3()) {
                rfc c2 = rfc.c(2, R.drawable.menu_add_tab_24, ag6.M0(2131749207, null));
                c2.r = true;
                arrayList.add(c2);
            }
            arrayList.add(rfc.D(null));
        }
        int i = 0;
        Object[] objArr = 0;
        if (!isEmpty) {
            ArrayList arrayList3 = ja1Var.G;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                Long l = (Long) obj3;
                if (l != null && (M0 = ja1Var.getMessagesController().M0(l)) != null) {
                    l91 l91Var = new l91(ja1Var, objArr == true ? 1 : 0);
                    int i3 = ha1.b;
                    rfc L = rfc.L(ha1.class);
                    L.H = M0;
                    L.E = l91Var;
                    arrayList.add(L);
                }
            }
            arrayList.add(rfc.D(null));
        }
        if (isEmpty2) {
            return;
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            ga1 ga1Var = (ga1) obj4;
            t tVar = new t(ja1Var, ga1Var, (byte) 29);
            int i4 = ea1.b;
            rfc L2 = rfc.L(ea1.class);
            L2.H = ga1Var;
            L2.E = tVar;
            L2.M(ja1Var.f0(ga1Var.c));
            arrayList.add(L2);
        }
        if (ja1Var.F) {
            return;
        }
        arrayList.add(rfc.q(-1, 8));
        arrayList.add(rfc.q(-2, 8));
        arrayList.add(rfc.q(-3, 8));
    }

    private final void d(Object obj, Object obj2) {
        qc1 qc1Var = (qc1) this.b;
        Canvas canvas = (Canvas) obj;
        Runnable runnable = (Runnable) obj2;
        Paint paint = qc1Var.J;
        RectF rectF = qc1Var.z0;
        kc1 kc1Var = qc1Var.f;
        if (!qc1Var.g()) {
            Paint c = qc1Var.Q.c(1.0f);
            kc1Var.getEditText().setHintColor(c != null ? -1 : -2130706433);
            if (c == null) {
                runnable.run();
                return;
            }
            bw3 editText = kc1Var.getEditText();
            canvas.saveLayerAlpha(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), rt7.d4, 31);
            runnable.run();
            canvas.drawRect(0.0f, 0.0f, editText.getWidth(), editText.getHeight(), c);
            canvas.restore();
            return;
        }
        if (qc1Var.H == null) {
            runnable.run();
            return;
        }
        canvas.translate(-kc1Var.getEditText().q0, 0.0f);
        canvas.saveLayerAlpha(0.0f, 0.0f, qc1Var.H.getWidth(), qc1Var.H.getHeight(), rt7.d4, 31);
        rectF.set(0.0f, 1.0f, qc1Var.H.getWidth(), qc1Var.H.getHeight() - 1);
        qc1Var.h(qc1Var.Q, canvas, rectF, 0.0f, true, (-kc1Var.getX()) - r13.getPaddingLeft(), ((-kc1Var.getY()) - r13.getPaddingTop()) - r13.getExtendedPaddingTop(), true);
        canvas.save();
        paint.setAlpha(rt7.u2);
        canvas.drawBitmap(qc1Var.H, 0.0f, 0.0f, paint);
        canvas.restore();
        canvas.restore();
    }

    private final void e(Object obj, Object obj2) {
        ((oh1) this.b).D0((ArrayList) obj, (ahc) obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Object obj, Object obj2) {
        o8b o8bVar;
        jk1 jk1Var = (jk1) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jk1Var.R0 = -1;
        TLRPC.Chat M0 = kh7.s1(jk1Var.o0).M0(Long.valueOf(-jk1Var.p0));
        TLRPC.ChatFull N0 = kh7.s1(jk1Var.o0).N0(-jk1Var.p0);
        int i = N0 != null ? N0.stats_dc : -1;
        if (jk1Var.b1) {
            arrayList.add(rfc.g(jk1Var.s0));
            o8b o8bVar2 = jk1Var.l1;
            if (o8bVar2 != null && !o8bVar2.l) {
                arrayList.add(rfc.h(5, i, o8bVar2));
                arrayList.add(rfc.C(-1, null));
            }
            o8b o8bVar3 = jk1Var.m1;
            if (o8bVar3 != null && !o8bVar3.l) {
                arrayList.add(rfc.h(2, i, o8bVar3));
                arrayList.add(rfc.C(-2, null));
            }
        }
        if (jk1Var.c1 && (o8bVar = jk1Var.n1) != null && !o8bVar.l) {
            arrayList.add(rfc.h(2, i, o8bVar));
            arrayList.add(rfc.C(-3, null));
        }
        if (jk1Var.o1) {
            arrayList.add(rfc.b(ag6.M0(2131748128, null)));
            arrayList.add(rfc.w(jk1Var.p1));
            arrayList.add(rfc.w(jk1Var.q1));
            arrayList.add(rfc.w(jk1Var.r1));
            arrayList.add(rfc.C(-4, jk1Var.u0));
        }
        if (M0 != null && M0.creator) {
            if (jk1Var.b1) {
                arrayList.add(rfc.b(ag6.M0(2131748149, null)));
                arrayList.add(rfc.k(jk1Var.w0));
                arrayList.add(rfc.C(-5, jk1Var.t0));
                int f = kh7.s1(jk1Var.o0).n4.e2.f();
                String M02 = ag6.M0(2131748108, null);
                boolean z = false;
                int i2 = jk1Var.r0 < f ? f : 0;
                if (i2 > 0) {
                    Context context = a.b;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M02);
                    spannableStringBuilder.append((CharSequence) "  L");
                    no2 no2Var = new no2(0, new pc(i2, null, context, false));
                    no2Var.s = pl.M(1.0f);
                    spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    M02 = spannableStringBuilder;
                }
                rfc i3 = rfc.i(1, M02);
                if (jk1Var.r0 >= f && jk1Var.j1) {
                    z = true;
                }
                i3.M(z);
                arrayList.add(i3);
                arrayList.add(rfc.C(-8, ag6.M0(2131748107, null)));
            }
            if (jk1Var.c1) {
                arrayList.add(rfc.b(ag6.M0(2131748116, null)));
                arrayList.add(rfc.j(3, jk1Var.C0));
                arrayList.add(rfc.C(-6, jk1Var.v0));
            }
        }
        if (ne2.V(kh7.s1(jk1Var.o0).M0(Long.valueOf(-jk1Var.p0))) && kh7.s1(jk1Var.o0).n4.N2.f) {
            arrayList.add(yb.i(4, lvb.v0(lvb.lk, jk1Var.n0), ua2.b0(ag6.M0(2131752441, null)), ag6.M0(2131752442, null)));
            arrayList.add(rfc.C(-7, null));
        }
        if (!jk1Var.a1.a()) {
            arrayList.add(rfc.C(-10, null));
        } else {
            jk1Var.R0 = arrayList.size();
            arrayList.add(rfc.n(jk1Var.T0, -2));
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
            int i4 = l6b.b;
            rfc L = rfc.L(l6b.class);
            L.H = (TL_stars.StarsTransaction) obj3;
            L.r = true;
            arrayList.add(L);
        }
        if (TextUtils.isEmpty(i == 0 ? fk1Var.s : fk1Var.h)) {
            return;
        }
        arrayList.add(rfc.q(arrayList.size(), 7));
        arrayList.add(rfc.q(arrayList.size(), 7));
        arrayList.add(rfc.q(arrayList.size(), 7));
    }

    private final void h(Object obj, Object obj2) {
        ((ChatActivityEnterView) this.b).x0((Canvas) obj, (xjc) obj2);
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
        ahc ahcVar;
        String str2;
        CharSequence charSequence;
        ns6 ns6Var;
        g32 g32Var = (g32) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar2 = (ahc) obj2;
        boolean z2 = g32Var.e0;
        ArrayList arrayList2 = g32Var.b0;
        fh7 fh7Var = g32Var.V;
        ArrayList arrayList3 = g32Var.W;
        HashSet hashSet = g32Var.U;
        ArrayList arrayList4 = g32Var.a0;
        arrayList.add(rfc.F(-100, pl.M(1.0f)));
        int size = arrayList.size();
        byte b = 0;
        boolean z3 = true;
        if (TextUtils.isEmpty(g32Var.P)) {
            ahcVar2.V();
            for (int i = 0; i < g32Var.T.size(); i++) {
                ns6 ns6Var2 = (ns6) g32Var.T.get(i);
                ns6Var2.e.L5(null, true);
                rfc i2 = pla.i(ns6Var2, new y22(g32Var, b));
                i2.M(hashSet.contains(ns6Var2));
                i2.d = -1;
                arrayList.add(i2);
            }
            if (g32Var.S) {
                arrayList.add(rfc.q(11, 4));
                arrayList.add(rfc.q(12, 4));
                arrayList.add(rfc.q(13, 4));
            }
            ahcVar2.U();
            if (fh7Var != null) {
                ArrayList arrayList5 = fh7Var.c;
                int size2 = arrayList5.size();
                if (size2 < arrayList3.size()) {
                    arrayList3.subList(size2, arrayList3.size()).clear();
                }
                int i3 = 0;
                while (i3 < size2) {
                    boolean z4 = z3;
                    if (i3 >= arrayList3.size()) {
                        ns6Var = new ns6();
                        arrayList3.add(ns6Var);
                    } else {
                        ns6Var = (ns6) arrayList3.get(i3);
                    }
                    if (ns6Var.e != arrayList5.get(i3)) {
                        g32Var.x0--;
                        ns6Var.e = (e97) arrayList5.get(i3);
                    }
                    i3++;
                    z3 = z4;
                }
            }
            boolean z5 = z3;
            if (fh7Var != null && arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList.size() > size) {
                    arrayList.add(rfc.C(-98, null));
                }
                ahcVar2.V();
                arrayList.add(rfc.u(45, ag6.M0(2131753889, null)));
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    ns6 ns6Var3 = (ns6) arrayList3.get(i4);
                    rfc i5 = pla.i(ns6Var3, new y22(g32Var, (byte) 0));
                    i5.M(hashSet.contains(ns6Var3));
                    arrayList.add(i5);
                }
                if (fh7Var.f) {
                    arrayList.add(rfc.q(41, 4));
                    arrayList.add(rfc.q(42, 4));
                    arrayList.add(rfc.q(43, 4));
                }
                if (!fh7Var.f && !fh7Var.e) {
                    rfc c = rfc.c(g32Var.g0, R.drawable.arrow_more, ag6.M0(2131745011, null));
                    c.r = z5;
                    arrayList.add(c);
                }
                ahcVar2.U();
            }
            if (arrayList4 != null && (!arrayList4.isEmpty() || g32Var.j0 >= 0 || g32Var.l0)) {
                if (arrayList.size() > size) {
                    arrayList.add(rfc.C(-98, null));
                }
                ahcVar2.V();
                arrayList.add(rfc.u(((g32Var.j0 >= 0 || g32Var.l0) && arrayList4.isEmpty()) ? 25 : 20, ag6.M0(2131753892, null)));
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    ns6 ns6Var4 = (ns6) arrayList4.get(i6);
                    ns6Var4.e.L5(g32Var.P, true);
                    rfc i7 = pla.i(ns6Var4, new y22(g32Var, (byte) 0));
                    i7.M(hashSet.contains(ns6Var4));
                    arrayList.add(i7);
                }
                if (g32Var.j0 >= 0 || g32Var.l0) {
                    arrayList.add(rfc.q(21, 4));
                    arrayList.add(rfc.q(22, 4));
                    arrayList.add(rfc.q(23, 4));
                }
                if (g32Var.o0) {
                    rfc c2 = rfc.c(z2 ? 1 : 0, R.drawable.arrow_more, ag6.M0(2131745011, null));
                    c2.r = true;
                    arrayList.add(c2);
                }
                ahcVar2.U();
            }
        } else {
            String lowerCase = g32Var.P.toLowerCase();
            String K3 = pl.K3(lowerCase);
            boolean z6 = false;
            int i8 = 0;
            while (i8 < g32Var.T.size()) {
                ns6 ns6Var5 = (ns6) g32Var.T.get(i8);
                String str3 = ns6Var5.a;
                if (str3 != null) {
                    String lowerCase2 = str3.toLowerCase();
                    String K32 = pl.K3(lowerCase2);
                    if (lowerCase2.startsWith(lowerCase) || io9.s(" ", lowerCase, lowerCase2) || K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
                        z = true;
                        str = ns6Var5.b;
                        if (str == null) {
                            String lowerCase3 = str.toLowerCase();
                            ahcVar = ahcVar2;
                            String K33 = pl.K3(lowerCase3);
                            z = z || lowerCase3.startsWith(lowerCase) || io9.s(" ", lowerCase, lowerCase3) || K33.startsWith(K3) || K33.contains(" ".concat(K3));
                        } else {
                            ahcVar = ahcVar2;
                        }
                        if (z) {
                            if (!z6) {
                                if (arrayList.size() > size) {
                                    str2 = null;
                                    arrayList.add(rfc.C(-97, null));
                                } else {
                                    str2 = null;
                                }
                                ahcVar.V();
                                arrayList.add(rfc.u(10, ag6.M0(2131753890, str2)));
                                z6 = true;
                            }
                            ns6Var5.e.L5(g32Var.P, true);
                            rfc i9 = pla.i(ns6Var5, new y22(g32Var, (byte) 0));
                            i9.M(hashSet.contains(ns6Var5));
                            i9.d = 10;
                            arrayList.add(i9);
                        }
                        i8++;
                        ahcVar2 = ahcVar;
                    }
                }
                z = false;
                str = ns6Var5.b;
                if (str == null) {
                }
                if (z) {
                }
                i8++;
                ahcVar2 = ahcVar;
            }
            ahc ahcVar3 = ahcVar2;
            ahcVar3.U();
            if (arrayList4 != null && (!arrayList4.isEmpty() || g32Var.j0 >= 0 || g32Var.l0)) {
                if (arrayList.size() > size) {
                    arrayList.add(rfc.C(-98, null));
                }
                ahcVar3.V();
                arrayList.add(rfc.u(((g32Var.j0 >= 0 || g32Var.l0) && arrayList4.isEmpty()) ? 25 : 20, ag6.M0(2131753892, null)));
                for (int i10 = 0; i10 < arrayList4.size(); i10++) {
                    ns6 ns6Var6 = (ns6) arrayList4.get(i10);
                    ns6Var6.e.L5(g32Var.P, true);
                    rfc i11 = pla.i(ns6Var6, new y22(g32Var, (byte) 0));
                    i11.M(hashSet.contains(ns6Var6));
                    arrayList.add(i11);
                }
                if (g32Var.j0 >= 0 || g32Var.l0) {
                    arrayList.add(rfc.q(21, 4));
                    arrayList.add(rfc.q(22, 4));
                    arrayList.add(rfc.q(23, 4));
                }
                if (g32Var.o0) {
                    rfc c3 = rfc.c(z2 ? 1 : 0, R.drawable.arrow_more, ag6.M0(2131745011, null));
                    c3.r = true;
                    arrayList.add(c3);
                }
                ahcVar3.U();
            }
            if (arrayList2 != null && (!arrayList2.isEmpty() || g32Var.p0 >= 0 || g32Var.y0)) {
                if (arrayList.size() > size) {
                    arrayList.add(rfc.C(-96, null));
                }
                ahcVar3.V();
                arrayList.add(rfc.u(((g32Var.p0 >= 0 || g32Var.y0) && arrayList2.isEmpty()) ? 35 : 30, ag6.M0(2131753891, null)));
                int size3 = arrayList2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    ns6 ns6Var7 = (ns6) arrayList2.get(i12);
                    ns6Var7.e.L5(g32Var.P, true);
                    rfc i13 = pla.i(ns6Var7, new y22(g32Var, (byte) 0));
                    i13.M(hashSet.contains(ns6Var7));
                    arrayList.add(i13);
                }
                if (g32Var.p0 >= 0 || g32Var.y0) {
                    arrayList.add(rfc.q(31, 4));
                    arrayList.add(rfc.q(32, 4));
                    arrayList.add(rfc.q(33, 4));
                }
                if (g32Var.s0) {
                    rfc c4 = rfc.c(g32Var.f0, R.drawable.arrow_more, ag6.M0(2131745011, null));
                    c4.r = true;
                    arrayList.add(c4);
                }
                ahcVar3.U();
            }
        }
        if (arrayList.size() > size || g32Var.S) {
            charSequence = null;
        } else if (TextUtils.isEmpty(g32Var.P)) {
            charSequence = null;
            arrayList.add(e32.i(ag6.M0(2131747922, null), ag6.M0(2131747923, null)));
        } else {
            charSequence = null;
            arrayList.add(e32.i(pl.U2(ag6.a0(null, null, g32Var.P.length() >= 3 ? 2131747919 : 2131747920, g32Var.P)), ag6.M0(2131747921, null)));
        }
        arrayList.add(rfc.C(-99, charSequence));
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
    @Override // yjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        rfc i;
        TL_iv.RichMessage richMessage;
        rfc i2;
        TL_iv.RichMessage richMessage2;
        String substring;
        String str2;
        rfc i3;
        TL_iv.RichMessage richMessage3;
        String substring2;
        String substring3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String upperCase;
        m7d m7dVar;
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
                ahc ahcVar = (ahc) obj2;
                boolean[] zArr = b1Var.g2;
                boolean[] zArr2 = b1Var.h2;
                a1 a1Var = b1Var.q2;
                arrayList.add(rfc.D(null));
                arrayList.add(rfc.m(b1Var.o2));
                arrayList.add(rfc.D(null));
                ahcVar.G = true;
                ahcVar.V();
                a1 a1Var2 = b1Var.p2;
                int selectedTab = a1Var2 != null ? a1Var2.getSelectedTab() : 0;
                if (selectedTab == 0) {
                    String str3 = b1Var.i2;
                    if (str3 == null || str3.equalsIgnoreCase("und")) {
                        arrayList.add(hbc.i(3, ag6.M0(2131754983, null), null, null, null));
                    } else {
                        String F0 = dbc.F0(b1Var.i2, null, zArr2);
                        String M0 = ag6.M0((zArr2 == null || !zArr2[0]) ? 2131754990 : 2131754991, null);
                        int indexOf = M0.indexOf("%s");
                        if (indexOf < 0) {
                            substring3 = "";
                            substring2 = substring3;
                        } else {
                            substring2 = M0.substring(0, indexOf);
                            substring3 = M0.substring(indexOf + 2);
                        }
                        if (TextUtils.isEmpty(substring2)) {
                            F0 = dbc.A0(F0);
                        }
                        arrayList.add(hbc.i(3, substring2, F0, substring3, null));
                    }
                    arrayList.add(b1Var.d1() ? b1Var.f1(4, b1Var.P1, false) : lbc.i(4, b1Var.O1, b1Var.N2, new b(b1Var, b2), null, null));
                    String F02 = dbc.F0(b1Var.j2, zArr, null);
                    String M02 = ag6.M0((zArr == null || !zArr[0]) ? 2131754957 : 2131754958, null);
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
                        F02 = dbc.A0(F02);
                    }
                    StringBuilder s = tg4.s(F02);
                    s.append(b1Var.k2 != null ? a10.k(new StringBuilder(" ("), b1Var.k2, ")") : "");
                    arrayList.add(hbc.j(5, str2, s.toString(), substring, new b(b1Var, (byte) 5), b1Var.m2, new b(b1Var, (byte) 6), null));
                    boolean d1 = b1Var.d1();
                    boolean z = b1Var.Q1;
                    if (d1) {
                        if (z || (richMessage3 = b1Var.S1) == null) {
                            richMessage3 = b1Var.P1;
                        }
                        i3 = b1Var.f1(6, richMessage3, z);
                    } else {
                        i3 = lbc.i(z ? 7 : 6, b1Var.R1, false, null, null, !z ? new b(b1Var, b4) : null);
                    }
                    arrayList.add(i3);
                } else if (selectedTab == 1) {
                    arrayList.add(rfc.k(a1Var));
                    if (a1Var.getSelectedTone() instanceof u0) {
                        arrayList.add(rfc.j(10, b1Var.s2));
                        ahcVar.U();
                        arrayList.add(rfc.C(11, null));
                        ahcVar.V();
                    }
                    if ((a1Var.getSelectedTab() >= 0 || b1Var.m2) && (!(a1Var.getSelectedTone() instanceof u0) || TextUtils.equals(b1Var.t2.getText().toString(), b1Var.B2))) {
                        arrayList.add(hbc.j(7, ag6.M0(2131754981, null), null, null, null, b1Var.m2, new b(b1Var, (byte) 6), null));
                        boolean d12 = b1Var.d1();
                        boolean z2 = b1Var.T1;
                        if (d12) {
                            if (z2 || (richMessage2 = b1Var.V1) == null) {
                                richMessage2 = b1Var.P1;
                            }
                            i2 = b1Var.f1(8, richMessage2, z2);
                        } else {
                            i2 = lbc.i(z2 ? 7 : 6, b1Var.U1, false, null, null, !z2 ? new b(b1Var, b4) : null);
                        }
                        arrayList.add(i2);
                    } else {
                        arrayList.add(hbc.j(5, ag6.M0(2131754984, null), null, null, null, b1Var.m2, new b(b1Var, (byte) 6), null));
                        arrayList.add(b1Var.d1() ? b1Var.f1(6, b1Var.P1, false) : lbc.i(b1Var.T1 ? 7 : 6, b1Var.O1, false, null, null, null));
                    }
                } else if (selectedTab == 2) {
                    arrayList.add(hbc.i(3, ag6.M0(2131754984, null), null, null, null));
                    arrayList.add(b1Var.d1() ? b1Var.f1(4, b1Var.P1, false) : lbc.i(4, b1Var.O1, b1Var.N2, new b(b1Var, b2), null, null));
                    arrayList.add(hbc.i(5, ag6.M0(2131754981, null), null, null, null));
                    boolean d13 = b1Var.d1();
                    boolean z3 = b1Var.W1;
                    if (d13) {
                        if (z3 || (richMessage = b1Var.Y1) == null) {
                            richMessage = b1Var.P1;
                        }
                        i = b1Var.f1(6, richMessage, z3);
                    } else {
                        i = lbc.i(z3 ? 7 : 6, b1Var.X1, false, null, null, !z3 ? new b(b1Var, b4) : null);
                    }
                    arrayList.add(i);
                }
                ahcVar.U();
                if (b1Var.c1()) {
                    arrayList.add(rfc.C(21, null));
                    ahcVar.V();
                    arrayList.add(rfc.j(20, b1Var.O2));
                    ahcVar.U();
                    arrayList.add(rfc.C(22, "Every message you send in this chat will be rewritten with these settings."));
                    break;
                } else {
                    arrayList.add(rfc.D(null));
                    break;
                }
                break;
            case 1:
                f0 f0Var = (f0) this.b;
                ArrayList arrayList2 = (ArrayList) obj;
                ahc ahcVar2 = (ahc) obj2;
                ahcVar2.G = true;
                arrayList2.add(rfc.D(null));
                FrameLayout frameLayout = f0Var.R1;
                rfc rfcVar = new rfc(-4);
                rfcVar.c = frameLayout;
                rfcVar.A = -1;
                rfcVar.e = true;
                arrayList2.add(rfcVar);
                arrayList2.add(rfc.D(null));
                arrayList2.add(rfc.m(f0Var.S1));
                arrayList2.add(rfc.E(pl.M(1.0f)));
                arrayList2.add(rfc.m(f0Var.T1));
                arrayList2.add(rfc.E(pl.M(24.0f)));
                TL_aicompose.AiComposeTone aiComposeTone = f0Var.O1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                    TL_aicompose.aiComposeToneExample aicomposetoneexample = f0Var.Z1[f0Var.Y1];
                    ahcVar2.V();
                    arrayList2.add(hbc.j(3, ag6.M0(2131754998, null), null, null, null, false, null, new b0(f0Var, b5)));
                    arrayList2.add(lbc.i(4, aicomposetoneexample == null ? f0.U0() : e97.h0(aicomposetoneexample.from, false), false, null, null, null));
                    arrayList2.add(hbc.i(5, ag6.M0(2131755001, null), null, null, null));
                    arrayList2.add(lbc.i(6, aicomposetoneexample == null ? f0.U0() : e97.h0(aicomposetoneexample.to, false), false, null, null, null));
                    ahcVar2.U();
                    TLRPC.User X1 = tL_aiComposeTone.author_id != 0 ? kh7.s1(f0Var.a).X1(Long.valueOf(tL_aiComposeTone.author_id)) : null;
                    String p = bjc.p(X1);
                    int i5 = tL_aiComposeTone.installs_count;
                    if (X1 != null) {
                        arrayList2.add(rfc.D(pl.O2((i5 > 0 ? ag6.G(i5, "AIEditorUsedBy", new Object[0]).concat(" ") : "").concat(TextUtils.isEmpty(p) ? ag6.a0(null, null, 2131754996, bjc.r(X1)) : ag6.a0(null, null, 2131754996, a10.i("@", p))), lvb.Xc, f0Var.H0, new lg2(f0Var, tL_aiComposeTone, (byte) 16), false)));
                    } else if (i5 > 0) {
                        arrayList2.add(rfc.D(ag6.G(i5, "AIEditorUsedBy", new Object[0])));
                    }
                }
                arrayList2.add(rfc.E(pl.M(32.0f)));
                break;
            case 2:
                s0 s0Var = (s0) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                arrayList3.add(rfc.D(null));
                arrayList3.add(rfc.m(s0Var.O1));
                arrayList3.add(rfc.D(null));
                arrayList3.add(rfc.k(s0Var.R1));
                arrayList3.add(rfc.D(null));
                arrayList3.add(rfc.k(s0Var.S1));
                arrayList3.add(rfc.D(null));
                if (s0Var.a2 != null) {
                    rfc e = rfc.e(1, ag6.M0(2131754995, null));
                    e.s = true;
                    arrayList3.add(e);
                    arrayList3.add(rfc.D(null));
                }
                arrayList3.add(rfc.m(s0Var.T1));
                break;
            case 3:
                p5 p5Var = (p5) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                List<TL_stars.TL_StarGiftAuctionAcquiredGift> list = p5Var.O1;
                if (list != null) {
                    for (TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift : list) {
                        cz4 cz4Var = p5Var.P1;
                        t tVar = new t(p5Var, tL_StarGiftAuctionAcquiredGift, b3);
                        int i6 = n5.b;
                        rfc L = rfc.L(n5.class);
                        L.H = tL_StarGiftAuctionAcquiredGift;
                        L.I = cz4Var;
                        L.E = tVar;
                        arrayList4.add(L);
                    }
                    arrayList4.add(rfc.E(pl.M(16.0f)));
                    break;
                }
                break;
            case 4:
                ((ArrayList) obj).add(((k9) this.b).O1);
                break;
            case 5:
                final fb fbVar = (fb) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                db dbVar = fbVar.E;
                ArrayList arrayList6 = fbVar.y;
                if (!fbVar.b && arrayList6.isEmpty()) {
                    arrayList5.add(rfc.k(fbVar.d));
                }
                SharedPreferences sharedPreferences = fbVar.getContext().getSharedPreferences("webhistory", 0);
                ArrayList arrayList7 = new ArrayList();
                String string = sharedPreferences.getString("queries_json", null);
                if (string != null) {
                    try {
                        ArrayList arrayList8 = new ArrayList();
                        JSONArray jSONArray = new JSONArray(string);
                        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i7);
                            eb ebVar = new eb(jSONObject.optString("name"), jSONObject.optLong("usage", System.currentTimeMillis()));
                            ebVar.c = jSONObject.optDouble("rank", 0.0d);
                            arrayList8.add(ebVar);
                        }
                        Collections.sort(arrayList8, new ta((byte) 0));
                        int size = arrayList8.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj3 = arrayList8.get(i8);
                            i8++;
                            eb ebVar2 = (eb) obj3;
                            if (arrayList7.size() < 20) {
                                arrayList7.add(ebVar2.a);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                arrayList6.size();
                arrayList7.size();
                if (!arrayList6.isEmpty()) {
                    arrayList5.add(rfc.k(fbVar.w));
                }
                int i9 = 0;
                while (i9 < arrayList6.size()) {
                    final String str4 = (String) arrayList6.get(i9);
                    boolean z4 = i9 == 0;
                    boolean z5 = i9 == arrayList6.size() - 1;
                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: va
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str5 = str4;
                            fb fbVar2 = fbVar;
                            switch (b7) {
                                case 0:
                                    ht htVar = fbVar2.N;
                                    if (htVar != null) {
                                        htVar.a(str5);
                                        break;
                                    }
                                    break;
                                default:
                                    ht htVar2 = fbVar2.N;
                                    if (htVar2 != null) {
                                        htVar2.a(str5);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    int i10 = xa.b;
                    rfc L2 = rfc.L(xa.class);
                    L2.A = 1;
                    L2.m = str4;
                    L2.E = onClickListener;
                    L2.r = z4;
                    L2.s = z5;
                    L2.H = Boolean.TRUE;
                    L2.I = fbVar;
                    arrayList5.add(L2);
                    i9++;
                }
                if (!arrayList7.isEmpty()) {
                    arrayList5.add(rfc.t(ag6.M0(2131742411, null), ag6.M0(2131742415, null), new k1(fbVar, (byte) 5)));
                    int i11 = 0;
                    while (i11 < arrayList7.size()) {
                        final String str5 = (String) arrayList7.get(i11);
                        boolean z6 = i11 == 0;
                        boolean z7 = i11 == arrayList7.size() - 1;
                        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: va
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                String str52 = str5;
                                fb fbVar2 = fbVar;
                                switch (b7) {
                                    case 0:
                                        ht htVar = fbVar2.N;
                                        if (htVar != null) {
                                            htVar.a(str52);
                                            break;
                                        }
                                        break;
                                    default:
                                        ht htVar2 = fbVar2.N;
                                        if (htVar2 != null) {
                                            htVar2.a(str52);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        int i12 = xa.b;
                        rfc L3 = rfc.L(xa.class);
                        L3.A = 0;
                        L3.m = str5;
                        L3.E = onClickListener2;
                        L3.r = z6;
                        L3.s = z7;
                        L3.H = Boolean.TRUE;
                        L3.I = fbVar;
                        arrayList5.add(L3);
                        i11++;
                    }
                }
                if (dbVar != null) {
                    ArrayList arrayList9 = dbVar.a;
                    if (!arrayList9.isEmpty()) {
                        arrayList5.add(rfc.s(ag6.M0(2131742412, null)));
                        while (b6 < arrayList9.size()) {
                            e97 e97Var = (e97) arrayList9.get(b6);
                            if (!TextUtils.isEmpty(fb.a(e97Var))) {
                                int i13 = bb.b;
                                rfc L4 = rfc.L(bb.class);
                                L4.A = 3;
                                L4.r = true;
                                L4.I = e97Var;
                                arrayList5.add(L4);
                            }
                            b6++;
                        }
                        if (!dbVar.f) {
                            arrayList5.add(rfc.q(arrayList5.size(), 32));
                            arrayList5.add(rfc.q(arrayList5.size(), 32));
                            arrayList5.add(rfc.q(arrayList5.size(), 32));
                            break;
                        }
                    }
                }
                break;
            case 6:
                jb jbVar = (jb) this.b;
                ArrayList arrayList10 = (ArrayList) obj;
                boolean z8 = jbVar.S1;
                if (jbVar.P1 != null) {
                    arrayList10.add(rfc.D(null));
                    arrayList10.add(rfc.v(ag6.M0(2131750959, null)));
                    rfc B = rfc.B(jbVar.T0(0), ag6.M0(z8 ? 2131750938 : 2131750936, null), 2);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = jbVar.P1;
                    B.M(tL_channelAdminLogEventsFilter.promote || tL_channelAdminLogEventsFilter.demote || (z8 && (tL_channelAdminLogEventsFilter.kick || tL_channelAdminLogEventsFilter.ban || tL_channelAdminLogEventsFilter.unkick || tL_channelAdminLogEventsFilter.unban)) || tL_channelAdminLogEventsFilter.invite || tL_channelAdminLogEventsFilter.join || tL_channelAdminLogEventsFilter.leave || tL_channelAdminLogEventsFilter.edit_rank);
                    B.f = !jbVar.U1;
                    B.E = new ib(jbVar, b6, b6);
                    arrayList10.add(B);
                    if (jbVar.U1) {
                        rfc A = rfc.A(3, ag6.M0(2131750941, null));
                        A.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = jbVar.P1;
                        A.M(tL_channelAdminLogEventsFilter2.promote || tL_channelAdminLogEventsFilter2.demote);
                        arrayList10.add(A);
                        if (z8) {
                            rfc A2 = rfc.A(4, ag6.M0(2131750944, null));
                            A2.i = 1;
                            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter3 = jbVar.P1;
                            A2.M(tL_channelAdminLogEventsFilter3.kick || tL_channelAdminLogEventsFilter3.ban || tL_channelAdminLogEventsFilter3.unkick || tL_channelAdminLogEventsFilter3.unban);
                            arrayList10.add(A2);
                        }
                        rfc A3 = rfc.A(5, ag6.M0(z8 ? 2131750945 : 2131750943, null));
                        A3.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter4 = jbVar.P1;
                        A3.M(tL_channelAdminLogEventsFilter4.invite || tL_channelAdminLogEventsFilter4.join);
                        arrayList10.add(A3);
                        rfc A4 = rfc.A(6, ag6.M0(z8 ? 2131750949 : 2131750948, null));
                        A4.i = 1;
                        A4.M(jbVar.P1.leave);
                        arrayList10.add(A4);
                        if (z8) {
                            rfc A5 = rfc.A(7, ag6.M0(2131750947, null));
                            A5.i = 1;
                            A5.M(jbVar.P1.edit_rank);
                            arrayList10.add(A5);
                        }
                    }
                    rfc B2 = rfc.B(jbVar.T0(1), ag6.M0(z8 ? 2131750939 : 2131750940, null), 8);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter5 = jbVar.P1;
                    B2.M(tL_channelAdminLogEventsFilter5.info || tL_channelAdminLogEventsFilter5.settings || tL_channelAdminLogEventsFilter5.invites || tL_channelAdminLogEventsFilter5.group_call);
                    B2.f = !jbVar.V1;
                    B2.E = new ib(jbVar, b5, b6);
                    arrayList10.add(B2);
                    if (jbVar.V1) {
                        rfc A6 = rfc.A(9, ag6.M0(z8 ? 2131750952 : 2131750955, null));
                        A6.i = 1;
                        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter6 = jbVar.P1;
                        A6.M(tL_channelAdminLogEventsFilter6.info || tL_channelAdminLogEventsFilter6.settings);
                        arrayList10.add(A6);
                        rfc A7 = rfc.A(10, ag6.M0(2131750951, null));
                        A7.i = 1;
                        A7.M(jbVar.P1.invites);
                        arrayList10.add(A7);
                        rfc A8 = rfc.A(11, ag6.M0(2131750956, null));
                        A8.i = 1;
                        A8.M(jbVar.P1.group_call);
                        arrayList10.add(A8);
                    }
                    rfc B3 = rfc.B(jbVar.T0(2), ag6.M0(2131750937, null), 12);
                    TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter7 = jbVar.P1;
                    B3.M(tL_channelAdminLogEventsFilter7.delete || tL_channelAdminLogEventsFilter7.edit || tL_channelAdminLogEventsFilter7.pinned);
                    B3.f = !jbVar.W1;
                    B3.E = new ib(jbVar, i4, b6);
                    arrayList10.add(B3);
                    if (jbVar.W1) {
                        rfc A9 = rfc.A(13, ag6.M0(2131750954, null));
                        A9.i = 1;
                        A9.M(jbVar.P1.delete);
                        arrayList10.add(A9);
                        rfc A10 = rfc.A(14, ag6.M0(2131750953, null));
                        A10.i = 1;
                        A10.M(jbVar.P1.edit);
                        arrayList10.add(A10);
                        rfc A11 = rfc.A(15, ag6.M0(2131750942, null));
                        A11.i = 1;
                        A11.M(jbVar.P1.pinned);
                        arrayList10.add(A11);
                    }
                    arrayList10.add(rfc.D(null));
                    arrayList10.add(rfc.v(ag6.M0(2131750958, null)));
                    rfc A12 = rfc.A(16, ag6.M0(2131750957, null));
                    lm6 lm6Var = jbVar.R1;
                    int m = lm6Var == null ? 0 : lm6Var.m();
                    ArrayList arrayList11 = jbVar.Q1;
                    A12.M(m >= (arrayList11 == null ? 0 : arrayList11.size()));
                    arrayList10.add(A12);
                    if (jbVar.Q1 != null) {
                        for (int i14 = 0; i14 < jbVar.Q1.size(); i14++) {
                            long n = uh3.n(((TLRPC.ChannelParticipant) jbVar.Q1.get(i14)).peer);
                            TLRPC.User X12 = kh7.s1(jbVar.a).X1(Long.valueOf(n));
                            rfc rfcVar2 = new rfc(37);
                            rfcVar2.d = (-1) - i14;
                            rfcVar2.H = X12;
                            rfcVar2.i = 1;
                            lm6 lm6Var2 = jbVar.R1;
                            rfcVar2.M(lm6Var2 != null && lm6Var2.d(n));
                            arrayList10.add(rfcVar2);
                        }
                        break;
                    }
                }
                break;
            case 7:
                ((cc) this.b).D0((ArrayList) obj, (ahc) obj2);
                break;
            case 8:
                gg2 gg2Var = (gg2) this.b;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null && tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null) {
                    gg2Var.a(e97.h0(tL_textWithEntities, false), null);
                    break;
                } else {
                    if (tL_error == null) {
                        tL_error = new TLRPC.TL_error();
                    }
                    gg2Var.a(null, tL_error);
                    break;
                }
            case 9:
                rc rcVar = (rc) this.b;
                TL_aicompose.Tones tones = (TL_aicompose.Tones) obj;
                ArrayList arrayList12 = rcVar.b;
                rcVar.f = -1;
                rcVar.g = System.currentTimeMillis();
                if (tones instanceof TL_aicompose.TL_tones) {
                    kh7.s1(rcVar.a).k4(tones.users, false);
                    arrayList12.clear();
                    TL_aicompose.TL_tones tL_tones = (TL_aicompose.TL_tones) tones;
                    arrayList12.addAll(tL_tones.tones);
                    rcVar.c = tL_tones.hash;
                    rcVar.d();
                    rcVar.c();
                    break;
                }
                break;
            case 10:
                ArrayList arrayList13 = (ArrayList) obj;
                arrayList13.add(((tz) this.b).P1);
                arrayList13.add(rfc.E(pl.M(16.0f)));
                break;
            case 11:
                ((ArrayList) obj).add(rfc.j(-1, ((e00) this.b).Q1));
                break;
            case 12:
                ((ArrayList) obj).add(rfc.j(-1, ((m00) this.b).Q1));
                break;
            case 13:
                bd0 bd0Var = (bd0) this.b;
                bd0Var.w.setBackground(new BitmapDrawable((Bitmap) obj));
                bd0Var.x = false;
                g35 g35Var = bd0Var.h;
                g35Var.a((Bitmap) obj2);
                sl0.d(g35Var, bd0Var);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = bd0Var.d;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
                    break;
                }
                break;
            case 14:
                ((be0) this.b).a0((ArrayList) obj, (ahc) obj2);
                break;
            case 15:
                ((tp0) this.b).Z((ArrayList) obj);
                break;
            case 16:
                vn vnVar = (vn) this.b;
                String str6 = (String) obj;
                Long l = (Long) obj2;
                StringBuilder sb = new StringBuilder();
                if (l.longValue() > 0) {
                    sb.append("~");
                    sb.append(pl.j0(l.longValue(), false, false));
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
                            case rt7.S /* 30 */:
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
                    sb.append(ag6.M0(2131753960, null));
                }
                vnVar.setText(sb);
                break;
            case 17:
                kt0 kt0Var = (kt0) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                arrayList14.add(rfc.j(-1, kt0Var.R1));
                arrayList14.add(rfc.D(pl.U2(ag6.a0(null, null, 2131752953, kt0Var.P1))));
                break;
            case 18:
                yt0 yt0Var = (yt0) this.b;
                ArrayList arrayList15 = (ArrayList) obj;
                ArrayList arrayList16 = yt0Var.b;
                int size2 = arrayList16.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj4 = arrayList16.get(i15);
                    i15++;
                    int i16 = l6b.b;
                    rfc L5 = rfc.L(l6b.class);
                    L5.H = (TL_stars.StarsTransaction) obj4;
                    L5.r = true;
                    arrayList15.add(L5);
                }
                if (yt0Var.h) {
                    arrayList15.add(rfc.e(-1, ag6.M0(2131745723, null)));
                    break;
                } else if (!yt0Var.f) {
                    for (int i17 = 0; i17 < 3; i17++) {
                        arrayList15.add(rfc.q(i17, 7));
                    }
                    break;
                }
                break;
            case 19:
                vx0 vx0Var = (vx0) this.b;
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) obj;
                if (((TLRPC.TL_error) obj2) == null && (m7dVar = vx0Var.x0) != null) {
                    m7dVar.a(tL_webViewResultUrl);
                    vx0Var.s();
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
                Utilities.i.b(new no1((String) obj, (String[]) this.b, (yjc) obj2, b));
                break;
        }
    }
}
