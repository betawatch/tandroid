// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t39 implements fb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        rc9 N;
        a4f a4fVar = (a4f) this.b;
        int i2 = a4fVar.L;
        HashSet hashSet = a4fVar.x;
        if (view instanceof tg5) {
            tg5 tg5Var = (tg5) view;
            iqb iqbVar = (iqb) tg5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(iqbVar.id));
            long j = iqbVar.id;
            byte b = 0;
            byte b2 = 1;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                tg5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                tg5Var.c(true, true);
            }
            if (hashSet.isEmpty() && a4fVar.w != -1 && a4fVar.n.getVisibility() == 0) {
                a4fVar.w = -1;
                a4fVar.n.animate().setListener(null).cancel();
                a4fVar.n.animate().translationY(i2).setDuration(200L).setListener(new x3f(a4fVar, b)).start();
                rb9 rb9Var = a4fVar.s.getVisibility() == 0 ? a4fVar.b : a4fVar.a;
                rb9Var.j1(false);
                int M0 = ((l86) rb9Var.getLayoutManager()).M0();
                if ((M0 == rb9Var.getAdapter().b() - 1 || (M0 == rb9Var.getAdapter().b() - 2 && rb9Var == a4fVar.a)) && (N = rb9Var.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == a4fVar.d.c - 2) {
                        bottom += pm.M(12.0f);
                    }
                    if (rb9Var.getMeasuredHeight() - bottom <= i2) {
                        rb9Var.setTranslationY(-(rb9Var.getMeasuredHeight() - bottom));
                        rb9Var.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                a4fVar.a.setPadding(0, 0, 0, 0);
                a4fVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && a4fVar.n.getVisibility() == 8 && a4fVar.w != 1) {
                a4fVar.w = 1;
                a4fVar.n.setVisibility(0);
                a4fVar.n.setTranslationY(i2);
                a4fVar.n.animate().setListener(null).cancel();
                a4fVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new x3f(a4fVar, b2)).start();
                a4fVar.a.setPadding(0, 0, 0, i2 - pm.M(12.0f));
                a4fVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                a4fVar.c.setText(rf6.a0("LeaveChats", null, 2131748635, rf6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (hashSet.isEmpty()) {
                return;
            }
            rb9 rb9Var2 = a4fVar.s.getVisibility() == 0 ? a4fVar.b : a4fVar.a;
            int height = rb9Var2.getHeight() - view.getBottom();
            if (height < i2) {
                rb9Var2.C0(0, i2 - height, null);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:130|(3:132|(1:134)|135)|136|(2:138|(5:140|(1:142)(1:184)|(1:144)|(1:183)(5:148|149|150|(1:152)(1:180)|153)|(5:160|161|162|163|(2:165|166)(1:167))(3:170|(3:172|(2:175|173)|176)(1:178)|177))(6:185|186|161|162|163|(0)(0)))|187|186|161|162|163|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0937, code lost:
    
        if (r4 != 0) goto L360;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r8v25, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r9v16, types: [int[]] */
    @Override // fb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, View view) {
        TLRPC.Document document;
        r49 r49Var;
        h89 h89Var;
        aff G;
        aff G2;
        aff G3;
        aff G4;
        j5b[] j5bVarArr;
        rzc rzcVar;
        zhb zhbVar;
        int intValue;
        int intValue2;
        int i2;
        kna knaVar;
        CharSequence m;
        pn[] pnVarArr;
        ArrayList arrayList;
        szc szcVar;
        byte b = 5;
        int i3 = 3;
        int i4 = 0;
        switch (this.a) {
            case 0:
                q49 q49Var = (q49) this.b;
                if (!(view instanceof x39) || (document = ((x39) view).e) == null) {
                    return;
                }
                long j = document.id;
                if (j != 0) {
                    t49 t49Var = q49Var.a;
                    if (t49Var.d != null) {
                        if (!t49Var.getUserConfig().p() && ((r49Var = t49Var.h) == null || !r49Var.L.contains(Long.valueOf(j)))) {
                            h59 h59Var = t49Var.d;
                            h59Var.getClass();
                            h59Var.d1(0, rf6.M0(2131746006, null), rf6.M0(2131746004, null));
                            h59Var.i0();
                            return;
                        }
                        h59 h59Var2 = t49Var.d;
                        h59Var2.getClass();
                        String str = "c:" + j;
                        HashMap hashMap = h59Var2.N;
                        if (!hashMap.containsKey(str)) {
                            en l = en.l(h59Var2.b, 2, document);
                            l.b(h59Var2);
                            hashMap.put(str, l);
                        }
                        if (!str.startsWith("c:")) {
                            str = str.replace("️", "");
                        }
                        ArrayList arrayList2 = h59Var2.M;
                        int indexOf = arrayList2.indexOf(str);
                        if (indexOf >= 0) {
                            arrayList2.remove(indexOf);
                        } else {
                            if (arrayList2.size() >= 6) {
                                arrayList2.remove(0);
                            }
                            arrayList2.add(str);
                        }
                        h59Var2.c();
                        h59Var2.i0();
                        r49 r49Var2 = t49Var.h;
                        if (r49Var2 != null) {
                            ArrayList a = r49Var2.a();
                            a.remove(Long.valueOf(j));
                            a.add(0, Long.valueOf(j));
                            while (a.size() > 21) {
                                of4.w(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i5 = 0; i5 < a.size(); i5++) {
                                if (i5 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i5));
                            }
                            gg7.w1(r49Var2.a).d4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            r49Var2.N = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                k89 k89Var = (k89) this.b;
                ArrayList arrayList3 = k89Var.n;
                int d = k89Var.f.d(i);
                if (d == 0) {
                    j89 j89Var = k89Var.I;
                    if (j89Var != null) {
                        j89Var.c(z77.G1(((rgc) arrayList3.get(i)).peer_id), (rgc) arrayList3.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (h89Var = k89Var.K) == null) {
                    return;
                }
                h89Var.d(k89Var.M);
                return;
            case 2:
                c99 c99Var = (c99) this.b;
                b99 b99Var = c99Var.k0;
                if (b99Var == null || !(view instanceof a99)) {
                    return;
                }
                b99Var.o0(c99Var, ((a99) view).e, false, false);
                return;
            case 3:
                ((g99) this.b).n0(view);
                return;
            case 4:
                ((mi9) this.b).k0(i, view);
                return;
            case 5:
                lt9 lt9Var = (lt9) this.b;
                if (i == 1) {
                    lt9Var.f0(2131745514, new CharSequence[]{"480p", "360p"}, new gp9((byte) 3));
                    return;
                }
                if (i == 2) {
                    lt9Var.f0(2131745524, new CharSequence[]{rf6.M0(2131745523, null), rf6.M0(2131745521, null), rf6.M0(2131745522, null)}, new gp9((byte) 4));
                    return;
                }
                if (i == 3) {
                    lt9Var.f0(2131745517, new CharSequence[]{"30 FPS", "60 FPS"}, new gp9((byte) 5));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        co0 co0Var = vqg.f;
                        boolean z = !co0Var.a();
                        synchronized (co0Var) {
                            co0Var.b = z;
                            co0Var.a = true;
                            pfa.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((o40) lt9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = lt9.d;
                    if (i4 >= 3) {
                        lt9Var.f0(2131745525, charSequenceArr, new gp9((byte) 6));
                        return;
                    } else {
                        charSequenceArr[i4] = lt9.e0(iArr[i4]);
                        i4++;
                    }
                }
            case 6:
                y5a y5aVar = (y5a) this.b;
                aff G5 = y5aVar.c2.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof s8d) || (obj instanceof iqb)) {
                        ((f09) view).u(true, true);
                        y5aVar.U1 = (TLObject) G5.H;
                        y5aVar.V0(true);
                        y5aVar.c2.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                d6a d6aVar = (d6a) this.b;
                k61 k61Var = d6aVar.W1;
                HashSet hashSet = d6aVar.T1;
                kgf kgfVar = d6aVar.a2;
                if (kgfVar == null || (G = kgfVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof etc) {
                    etc etcVar = (etc) obj2;
                    int i6 = etcVar.msg_id;
                    long j2 = i6 == 0 ? etcVar.saved_id : i6;
                    if (hashSet.contains(Long.valueOf(j2))) {
                        hashSet.remove(Long.valueOf(j2));
                        ((x15) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j2));
                        ((x15) view).c(true, true);
                        G.e = true;
                    }
                    k61Var.setEnabled(hashSet.size() > 0);
                    k61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 8:
                ((g6a) this.b).V0(i, view);
                return;
            case 9:
                ((SessionsActivity) this.b).s0(i);
                return;
            case 10:
                qj5 qj5Var = (qj5) view;
                bia biaVar = ((yha) this.b).O;
                v1d v1dVar = (v1d) cw6.e0(biaVar.a).m1.get(i);
                evb evbVar = new evb();
                bnc bncVar = v1dVar.peer;
                long j3 = bncVar.user_id;
                if (j3 != 0) {
                    r7 = j3;
                } else {
                    long j4 = bncVar.channel_id;
                    if (j4 == 0) {
                        j4 = bncVar.chat_id;
                        break;
                    }
                    r7 = -j4;
                }
                if (qj5Var.I) {
                    biaVar.O0(r7, qj5Var);
                    return;
                }
                evbVar.id = r7;
                biaVar.K0(null, evbVar);
                boolean z2 = biaVar.O1.h(r7) >= 0;
                if (qj5Var.x) {
                    qj5Var.w.a(z2, true);
                    return;
                }
                return;
            case 11:
                sma smaVar = (sma) this.b;
                int i7 = i - 1;
                if (i7 < 0 || i7 >= ih6.g()) {
                    return;
                }
                smaVar.q1.b(sma.y0(i7));
                smaVar.dismiss();
                return;
            case 12:
                zta ztaVar = (zta) this.b;
                aff G6 = ztaVar.R1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof s8d) {
                    gg7.w1(ztaVar.a).L3(ztaVar.i1, (s8d) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 13:
                ((n2b) this.b).U0(i);
                return;
            case 14:
                y1b y1bVar = (y1b) this.b;
                kgf kgfVar2 = y1bVar.V1;
                if (kgfVar2 == null || (G2 = kgfVar2.G(i - 1)) == null) {
                    return;
                }
                kgf kgfVar3 = y1bVar.V1;
                if (G2.d == -1) {
                    y1bVar.W1 = !y1bVar.W1;
                    kgfVar3.O(true);
                    y1bVar.m1.C0(0, pm.M(200.0f), t43.g);
                    return;
                }
                if (G2.J(z1b.class) && (G2.H instanceof ayc)) {
                    Context X = pm.X(y1bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.N1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j5 = y1bVar.T1.id;
                        l0b v = l0b.v(y1bVar.a, false);
                        ayc aycVar = (ayc) G2.H;
                        ly4 ly4Var = new ly4((Object) y1bVar, (Object) G2, j5, (byte) 6);
                        int i8 = v.a;
                        if (!gg7.w1(i8).n5()) {
                            e R = LaunchActivity.R();
                            if (R == null || R.getContext() == null) {
                                l0b.d0(context, null);
                                return;
                            } else {
                                l0b.d0(R.getContext(), R.getResourceProvider());
                                return;
                            }
                        }
                        if (!n21.b() && wj0.h().j()) {
                            n7c n7cVar = new n7c();
                            n7cVar.stars = aycVar.stars;
                            n7cVar.currency = aycVar.currency;
                            n7cVar.amount = aycVar.amount;
                            n7cVar.user_id = gg7.w1(i8).s1(j5);
                            k5 k5Var = new k5();
                            k5Var.b = "inapp";
                            k5Var.a = aycVar.store_product;
                            wj0.h().o(Arrays.asList(k5Var.a()), new si(v, ly4Var, n7cVar, aycVar, context));
                            return;
                        }
                        n7c n7cVar2 = new n7c();
                        n7cVar2.stars = aycVar.stars;
                        n7cVar2.amount = aycVar.amount;
                        n7cVar2.currency = aycVar.currency;
                        n7cVar2.user_id = gg7.w1(i8).s1(j5);
                        u2c u2cVar = new u2c();
                        u2cVar.purpose = n7cVar2;
                        ohe oheVar = new ohe();
                        JSONObject u = cy0.u(l0b.F(), false);
                        if (u != null) {
                            nub nubVar = new nub();
                            oheVar.theme_params = nubVar;
                            nubVar.data = u.toString();
                        }
                        oheVar.invoice = u2cVar;
                        ConnectionsManager.getInstance(i8).sendRequest(oheVar, new z78((Object) v, (Object) ly4Var, (Object) u2cVar, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                c2b c2bVar = (c2b) this.b;
                kgf kgfVar4 = c2bVar.Y1;
                if (kgfVar4 == null || (G3 = kgfVar4.G(i - 1)) == null) {
                    return;
                }
                kgf kgfVar5 = c2bVar.Y1;
                if (G3.d == -1) {
                    c2bVar.Z1 = !c2bVar.Z1;
                    kgfVar5.O(true);
                    return;
                } else {
                    if (G3.J(z1b.class) && (G3.H instanceof jyc)) {
                        Activity X2 = pm.X(c2bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.N1;
                        }
                        if (X2 != null) {
                            l0b.v(c2bVar.a, false).d(X2, (jyc) G3.H, new cd7(c2bVar, G3, (byte) 16), c2bVar.W1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                d2b d2bVar = (d2b) this.b;
                kgf kgfVar6 = d2bVar.S1;
                if (kgfVar6 == null || (G4 = kgfVar6.G(i - 1)) == null) {
                    return;
                }
                kgf kgfVar7 = d2bVar.S1;
                if (G4.d == -1) {
                    d2bVar.T1 = !d2bVar.T1;
                    kgfVar7.O(true);
                    d2bVar.m1.C0(0, pm.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(z1b.class) && (G4.H instanceof jyc)) {
                        Activity X3 = pm.X(d2bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.N1;
                        }
                        if (X3 != null) {
                            l0b.v(d2bVar.a, false).d(X3, (jyc) G4.H, new cd7(d2bVar, G4, (byte) 17), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 17:
                t4b t4bVar = (t4b) this.b;
                ArrayList arrayList4 = t4bVar.R;
                ArrayList arrayList5 = t4bVar.S;
                a4b a4bVar = t4bVar.a0;
                int i9 = a4bVar.M;
                if (i >= i9 && i <= a4bVar.N) {
                    r4b r4bVar = (r4b) t4bVar.C0.get(i - i9);
                    da7 da7Var = new da7(t4bVar.b, r4bVar.b, true);
                    da7Var.i0 = r4bVar;
                    t4bVar.presentFragment(da7Var);
                    return;
                }
                int i10 = a4bVar.Y;
                if (i >= i10 && i <= a4bVar.Z) {
                    ((n4b) t4bVar.U.get(i - i10)).b(t4bVar);
                    return;
                }
                int i11 = a4bVar.V;
                if (i >= i11 && i <= a4bVar.W) {
                    ((n4b) arrayList5.get(i - i11)).b(t4bVar);
                    return;
                }
                int i12 = a4bVar.b0;
                if (i >= i12 && i <= a4bVar.c0) {
                    ((n4b) t4bVar.T.get(i - i12)).b(t4bVar);
                    return;
                }
                if (i == a4bVar.d0) {
                    int size = arrayList4.size() - arrayList5.size();
                    int i13 = t4bVar.a0.d0;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    a4b a4bVar2 = t4bVar.a0;
                    if (a4bVar2 != null) {
                        a4bVar2.E();
                        t4bVar.W.setItemAnimator(t4bVar.b0);
                        t4bVar.a0.p(i13 + 1, size);
                        t4bVar.a0.s(i13);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                l5b l5bVar = (l5b) this.b;
                if (i < 1 || (j5bVarArr = l5bVar.j3) == null) {
                    return;
                }
                j5b j5bVar = j5bVarArr[i - 1];
                int M = pm.M(64.0f);
                if (l5bVar.getMeasuredWidth() - view.getRight() < M) {
                    l5bVar.C0(M - (l5bVar.getMeasuredWidth() - view.getRight()), 0, t43.h);
                } else if (view.getLeft() < M) {
                    l5bVar.C0(-(M - view.getLeft()), 0, t43.h);
                }
                yjf yjfVar = l5bVar.y3;
                if (yjfVar != null) {
                    yjfVar.a(j5bVar);
                    return;
                }
                return;
            case 19:
                l7b l7bVar = (l7b) this.b;
                if (view instanceof f7b) {
                    dpd dpdVar = l7bVar.L1;
                    e eVar = l7bVar.E1;
                    wue wueVar = l7bVar.K0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof wu1)) {
                            n7b.a(dpdVar, eVar, wueVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, wueVar, context2);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        c50.t(null, 2131744280, arrayList6, R.drawable.menu_sticker_add, arrayList8);
                        arrayList7.add(0);
                        arrayList6.add(rf6.M0(2131744287, null));
                        arrayList8.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList7.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        bj bjVar = new bj(o8Var, arrayList7, dpdVar, eVar, wueVar);
                        int i14 = 0;
                        while (i14 < arrayList6.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList8.get(i14)).intValue(), (CharSequence) arrayList6.get(i14), false, wueVar);
                            c.setTag(Integer.valueOf(i14));
                            c.setOnClickListener(bjVar);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        o8Var.c = (short) 100;
                        o8Var.g = true;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                        o8Var.setInputMethodMode(2);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        o8Var.showAtLocation(view, 0, ((view.getMeasuredWidth() / 2) + iArr2[0]) - (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() / 2), ((view.getMeasuredHeight() / 2) + iArr2[1]) - (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() / 2));
                        o8Var.b();
                        return;
                    }
                    return;
                }
                if (l7bVar.K1) {
                    return;
                }
                if (l7bVar.P1 != null) {
                    szc szcVar2 = (szc) l7bVar.m1.f.get(i);
                    if (szcVar2 != null) {
                        l7bVar.dismiss();
                        a7c a7cVar = new a7c();
                        rzc rzcVar2 = szcVar2.set;
                        a7cVar.access_hash = rzcVar2.access_hash;
                        a7cVar.id = rzcVar2.id;
                        new l7b(l7bVar.G1, l7bVar.E1, a7cVar, null, null, l7bVar.K0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList9 = l7bVar.R1;
                if (arrayList9 != null) {
                    if (i < 0 || i >= arrayList9.size()) {
                        return;
                    }
                    bba bbaVar = (bba) l7bVar.R1.get(i);
                    l7bVar.N1 = bbaVar;
                    if (bbaVar.c) {
                        TextView textView = l7bVar.z1;
                        textView.setText(wx3.m(bbaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        l7bVar.y1.l(tq5.g(l7bVar.N1.a), null, null, null, null, l7bVar.N1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) l7bVar.v1.getLayoutParams();
                        layoutParams.topMargin = l7bVar.X1;
                        l7bVar.v1.setLayoutParams(layoutParams);
                        l7bVar.v1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(l7bVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                dpd dpdVar2 = l7bVar.L1;
                if (dpdVar2 == null || i < 0 || i >= dpdVar2.documents.size()) {
                    return;
                }
                l7bVar.M1 = l7bVar.L1.documents.get(i);
                int i15 = 0;
                while (true) {
                    if (i15 < l7bVar.M1.attributes.size()) {
                        jvb jvbVar = l7bVar.M1.attributes.get(i15);
                        if (jvbVar instanceof pvb) {
                            String str2 = jvbVar.alt;
                            if (str2 != null && str2.length() > 0) {
                                TextView textView2 = l7bVar.z1;
                                textView2.setText(wx3.m(jvbVar.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i15++;
                        }
                    }
                }
                TextView textView3 = l7bVar.z1;
                String str3 = (String) cw6.e0(l7bVar.a).g0.f(l7bVar.M1.id);
                if (str3 == null) {
                    str3 = "";
                }
                textView3.setText(wx3.m(str3, l7bVar.z1.getPaint().getFontMetricsInt(), false, null, 0));
                dpd dpdVar3 = l7bVar.L1;
                if ((dpdVar3 == null || (rzcVar = dpdVar3.set) == null || !rzcVar.emojis) && !zw2.e().n(view)) {
                    l7bVar.y1.getImageReceiver().Z(tq5.c(l7bVar.M1), null, tq5.d(le4.y(l7bVar.M1.thumbs, 90, false, null, false), l7bVar.M1), null, "webp", l7bVar.L1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) l7bVar.v1.getLayoutParams();
                    layoutParams2.topMargin = l7bVar.X1;
                    l7bVar.v1.setLayoutParams(layoutParams2);
                    l7bVar.v1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(l7bVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 20:
                bib bibVar = (bib) this.b;
                String str4 = ((aib) view).a;
                if (!bibVar.s || (zhbVar = bibVar.c) == null || !(zhbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (bibVar.c0 != null) {
                    intValue = ((Spanned) bibVar.c.getFieldText()).getSpanStart(bibVar.c0);
                    intValue2 = ((Spanned) bibVar.c.getFieldText()).getSpanEnd(bibVar.c0);
                } else {
                    Integer num = bibVar.e0;
                    if (num == null || bibVar.f0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = bibVar.f0.intValue();
                    bibVar.f0 = null;
                    bibVar.e0 = null;
                }
                Editable editText = bibVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (bibVar.c0 != null) {
                    if (bibVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) bibVar.c.getFieldText()).removeSpan(bibVar.c0);
                    }
                    bibVar.c0 = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i16 = intValue2 - length;
                while (i16 >= 0) {
                    int i17 = i16 + length;
                    if (obj4.substring(i16, i17).equals(substring)) {
                        ?? fontMetricsInt = bibVar.c.getEditField() != null ? bibVar.c.getEditField().getPaint().getFontMetricsInt() : r12;
                        if (fontMetricsInt == 0) {
                            Paint paint = new Paint();
                            paint.setTextSize(pm.M(18.0f));
                            fontMetricsInt = paint.getFontMetricsInt();
                        }
                        if (str4 == null || !str4.startsWith("animated_")) {
                            m = wx3.m(str4, fontMetricsInt, true, r12, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str4.substring(9));
                                TLRPC.Document e = en.e(bibVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(z77.V(e));
                                spannableString.setSpan(e == null ? new pn(parseLong, (Paint.FontMetricsInt) fontMetricsInt) : new pn(e, (Paint.FontMetricsInt) fontMetricsInt), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((pnVarArr = (pn[]) editText.getSpans(i16, i17, pn.class)) != null && pnVarArr.length > 0)) {
                            i2 = 3;
                            bibVar.performHapticFeedback(i2, 1);
                            wx3.a(str4);
                            bibVar.s = false;
                            bibVar.w = true;
                            bibVar.M = (byte) 0;
                            knaVar = bibVar.d;
                            if (knaVar != null) {
                                knaVar.invalidate();
                                return;
                            }
                            return;
                        }
                        tx3[] tx3VarArr = (tx3[]) editText.getSpans(i16, i17, tx3.class);
                        if (tx3VarArr != null) {
                            for (tx3 tx3Var : tx3VarArr) {
                                editText.removeSpan(tx3Var);
                            }
                        }
                        editText.replace(i16, i17, "");
                        editText.insert(i16, m);
                        i16 -= length;
                        i3 = 3;
                        r12 = null;
                    } else {
                        i2 = i3;
                        bibVar.performHapticFeedback(i2, 1);
                        wx3.a(str4);
                        bibVar.s = false;
                        bibVar.w = true;
                        bibVar.M = (byte) 0;
                        knaVar = bibVar.d;
                        if (knaVar != null) {
                        }
                    }
                }
                i2 = i3;
                bibVar.performHapticFeedback(i2, 1);
                wx3.a(str4);
                bibVar.s = false;
                bibVar.w = true;
                bibVar.M = (byte) 0;
                knaVar = bibVar.d;
                if (knaVar != null) {
                }
                break;
            case 21:
                ((zoe) this.b).M0(i);
                return;
            case 22:
                kgf kgfVar8 = ((yoe) this.b).W1;
                if (kgfVar8 != null) {
                    kgfVar8.G(i - 1);
                    return;
                }
                return;
            case 23:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i18 = ThemeEditorView.EditorAlert.F1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    vb9 adapter = editorAlert.l1.getAdapter();
                    d0 d0Var = editorAlert.q1;
                    if (adapter == d0Var) {
                        int i19 = i - 1;
                        ArrayList arrayList10 = d0Var.d;
                        themeEditorView.e = (i19 < 0 || i19 >= arrayList10.size()) ? null : (ArrayList) arrayList10.get(i19);
                    } else {
                        e0 e0Var = editorAlert.r1;
                        int i20 = i - 1;
                        if (i20 < 0) {
                            e0Var.getClass();
                        } else if (i20 < e0Var.e.size()) {
                            arrayList = (ArrayList) e0Var.e.get(i20);
                            themeEditorView.e = arrayList;
                        }
                        arrayList = null;
                        themeEditorView.e = arrayList;
                    }
                    themeEditorView.f = i;
                    for (int i21 = 0; i21 < themeEditorView.e.size(); i21++) {
                        dwe dweVar = (dwe) themeEditorView.e.get(i21);
                        int i22 = dweVar.e;
                        if (i22 == ave.ye) {
                            hm2 hm2Var = themeEditorView.m;
                            sy0 j6 = qp8.j((Activity) hm2Var.c, false, 1, null);
                            j6.R = rf6.M0(2131752046, null);
                            j6.S = true;
                            CharSequence[] charSequenceArr2 = {rf6.M0(2131752036, null), rf6.M0(2131745179, null), rf6.M0(2131745186, null), rf6.M0(2131751523, null)};
                            n40 n40Var = new n40(hm2Var, b);
                            j6.O = charSequenceArr2;
                            j6.P = null;
                            j6.N = n40Var;
                            j6.show();
                            return;
                        }
                        int v0 = ave.v0(dweVar.i, i22, false);
                        dweVar.h = v0;
                        if (i21 == 0) {
                            editorAlert.k1.c(v0);
                        }
                    }
                    editorAlert.A0(true);
                    return;
                }
                return;
            case 24:
                kxe kxeVar = (kxe) this.b;
                boolean z3 = kxeVar.b1 != null;
                kxeVar.m1(i);
                if (z3 == (kxeVar.b1 == null)) {
                    kxeVar.V0();
                    kxeVar.z1();
                }
                kxeVar.B1();
                kxeVar.O0[1].a(kxeVar.b1 != null, true);
                kxeVar.U0.n1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = pm.M(52.0f);
                int i23 = left - M2;
                pve pveVar = kxeVar.U0;
                if (i23 < 0) {
                    pveVar.C0(i23, 0, null);
                    return;
                }
                int i24 = right + M2;
                if (i24 > pveVar.getMeasuredWidth()) {
                    pve pveVar2 = kxeVar.U0;
                    pveVar2.C0(i24 - pveVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 25:
                a(i, view);
                return;
            case 26:
                ((l6f) this.b).Q0(view);
                return;
            case 27:
                l6f l6fVar = ((i6f) this.b).z0;
                long j7 = l6fVar.a;
                if (view instanceof b5f) {
                    xq4.m(l6fVar, j7, ((b5f) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof j6f) {
                        j6f j6fVar = (j6f) view;
                        xq4.m(l6fVar, j7, j6fVar.Q, j6fVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 28:
                b7f b7fVar = (b7f) this.b;
                ArrayList arrayList11 = b7fVar.a0;
                if (i < 0 || i >= arrayList11.size()) {
                    return;
                }
                y6f y6fVar = (y6f) arrayList11.get(i);
                long j8 = y6fVar.a;
                if (j8 != 0) {
                    b7fVar.b0 = b7fVar.b0 != j8 ? j8 : 0L;
                } else {
                    b7fVar.c0 = y6fVar.b.equals(b7fVar.c0) ? null : y6fVar.b;
                }
                pm.e0(b7fVar.V, new q6f((byte) 0));
                b7fVar.l(false);
                b7fVar.n();
                return;
            default:
                edf edfVar = (edf) this.b;
                vb9 adapter2 = edfVar.n.getAdapter();
                p7b p7bVar = edfVar.w;
                if (adapter2 == p7bVar) {
                    szcVar = (szc) p7bVar.O.get(i);
                } else {
                    ddf ddfVar = edfVar.s;
                    szcVar = i < ddfVar.x ? (szc) ddfVar.f.get(i) : null;
                }
                if (szcVar != null) {
                    edfVar.b(szcVar.set, null);
                    return;
                }
                return;
        }
    }
}
