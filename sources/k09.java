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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k09 implements o79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k09(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        z89 N;
        e4f e4fVar = (e4f) this.b;
        int i2 = e4fVar.L;
        HashSet hashSet = e4fVar.x;
        if (view instanceof xe5) {
            xe5 xe5Var = (xe5) view;
            jlb jlbVar = (jlb) xe5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(jlbVar.id));
            long j = jlbVar.id;
            byte b = 0;
            byte b2 = 1;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                xe5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                xe5Var.c(true, true);
            }
            if (hashSet.isEmpty() && e4fVar.w != -1 && e4fVar.n.getVisibility() == 0) {
                e4fVar.w = -1;
                e4fVar.n.animate().setListener(null).cancel();
                e4fVar.n.animate().translationY(i2).setDuration(200L).setListener(new b4f(e4fVar, b)).start();
                a89 a89Var = e4fVar.s.getVisibility() == 0 ? e4fVar.b : e4fVar.a;
                a89Var.j1(false);
                int M0 = ((h66) a89Var.getLayoutManager()).M0();
                if ((M0 == a89Var.getAdapter().b() - 1 || (M0 == a89Var.getAdapter().b() - 2 && a89Var == e4fVar.a)) && (N = a89Var.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == e4fVar.d.c - 2) {
                        bottom += pm.M(12.0f);
                    }
                    if (a89Var.getMeasuredHeight() - bottom <= i2) {
                        a89Var.setTranslationY(-(a89Var.getMeasuredHeight() - bottom));
                        a89Var.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                e4fVar.a.setPadding(0, 0, 0, 0);
                e4fVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && e4fVar.n.getVisibility() == 8 && e4fVar.w != 1) {
                e4fVar.w = 1;
                e4fVar.n.setVisibility(0);
                e4fVar.n.setTranslationY(i2);
                e4fVar.n.animate().setListener(null).cancel();
                e4fVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new b4f(e4fVar, b2)).start();
                e4fVar.a.setPadding(0, 0, 0, i2 - pm.M(12.0f));
                e4fVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                e4fVar.c.setText(md6.a0("LeaveChats", null, 2131748635, md6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (hashSet.isEmpty()) {
                return;
            }
            a89 a89Var2 = e4fVar.s.getVisibility() == 0 ? e4fVar.b : e4fVar.a;
            int height = a89Var2.getHeight() - view.getBottom();
            if (height < i2) {
                a89Var2.C0(0, i2 - height, null);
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
    /* JADX WARN: Type inference failed for: r14v2, types: [int] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r8v25, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r9v16, types: [int[]] */
    @Override // o79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, View view) {
        dsb dsbVar;
        f19 f19Var;
        t49 t49Var;
        zef G;
        zef G2;
        zef G3;
        zef G4;
        j0b[] j0bVarArr;
        uzc uzcVar;
        rcb rcbVar;
        int intValue;
        int intValue2;
        int i2;
        nia niaVar;
        CharSequence m;
        pn[] pnVarArr;
        ArrayList arrayList;
        vzc vzcVar;
        byte b = 6;
        byte b2 = 5;
        byte b3 = 4;
        int i3 = 3;
        byte b4 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                mq6 mq6Var = (mq6) this.b;
                if (!(view instanceof n09) || (dsbVar = ((n09) view).e) == null) {
                    return;
                }
                long j = dsbVar.id;
                if (j != 0) {
                    h19 h19Var = (h19) mq6Var.b;
                    if (h19Var.d != null) {
                        if (!h19Var.getUserConfig().p() && ((f19Var = h19Var.h) == null || !f19Var.L.contains(Long.valueOf(j)))) {
                            v19 v19Var = h19Var.d;
                            v19Var.getClass();
                            v19Var.d1(0, md6.M0(2131746006, null), md6.M0(2131746004, null));
                            v19Var.i0();
                            return;
                        }
                        v19 v19Var2 = h19Var.d;
                        v19Var2.getClass();
                        String str = "c:" + j;
                        HashMap hashMap = v19Var2.N;
                        if (!hashMap.containsKey(str)) {
                            en l = en.l(v19Var2.b, 2, dsbVar);
                            l.b(v19Var2);
                            hashMap.put(str, l);
                        }
                        if (!str.startsWith("c:")) {
                            str = str.replace("️", "");
                        }
                        ArrayList arrayList2 = v19Var2.M;
                        int indexOf = arrayList2.indexOf(str);
                        if (indexOf >= 0) {
                            arrayList2.remove(indexOf);
                        } else {
                            if (arrayList2.size() >= 6) {
                                arrayList2.remove(0);
                            }
                            arrayList2.add(str);
                        }
                        v19Var2.c();
                        v19Var2.i0();
                        f19 f19Var2 = h19Var.h;
                        if (f19Var2 != null) {
                            ArrayList a = f19Var2.a();
                            a.remove(Long.valueOf(j));
                            a.add(0, Long.valueOf(j));
                            while (a.size() > 21) {
                                vd4.w(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            while (b4 < a.size()) {
                                if (b4 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(b4));
                                b4++;
                            }
                            rd7.w1(f19Var2.a).d4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            f19Var2.N = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                w49 w49Var = (w49) this.b;
                ArrayList arrayList3 = w49Var.n;
                int d = w49Var.f.d(i);
                if (d == 0) {
                    v49 v49Var = w49Var.I;
                    if (v49Var != null) {
                        v49Var.g(n57.G1(((lfc) arrayList3.get(i)).peer_id), (lfc) arrayList3.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (t49Var = w49Var.K) == null) {
                    return;
                }
                t49Var.d(w49Var.M);
                return;
            case 2:
                o59 o59Var = (o59) this.b;
                n59 n59Var = o59Var.k0;
                if (n59Var == null || !(view instanceof m59)) {
                    return;
                }
                n59Var.R(o59Var, ((m59) view).e, false, false);
                return;
            case 3:
                ((r59) this.b).m0(view);
                return;
            case 4:
                ((re9) this.b).j0(i, view);
                return;
            case 5:
                cp9 cp9Var = (cp9) this.b;
                if (i == 1) {
                    cp9Var.g0(2131745514, new CharSequence[]{"480p", "360p"}, new bl9((byte) 3));
                    return;
                }
                if (i == 2) {
                    cp9Var.g0(2131745524, new CharSequence[]{md6.M0(2131745523, null), md6.M0(2131745521, null), md6.M0(2131745522, null)}, new bl9(b3));
                    return;
                }
                if (i == 3) {
                    cp9Var.g0(2131745517, new CharSequence[]{"30 FPS", "60 FPS"}, new bl9(b2));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        zn0 zn0Var = oqg.f;
                        boolean z = !zn0Var.a();
                        synchronized (zn0Var) {
                            zn0Var.b = z;
                            zn0Var.a = true;
                            dba.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((n40) cp9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = cp9.d;
                    if (i4 >= 3) {
                        cp9Var.g0(2131745525, charSequenceArr, new bl9(b));
                        return;
                    } else {
                        charSequenceArr[i4] = cp9.e0(iArr[i4]);
                        i4++;
                    }
                }
            case 6:
                m1a m1aVar = (m1a) this.b;
                zef G5 = m1aVar.c2.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof w8d) || (obj instanceof jlb)) {
                        ((ww8) view).u(true, true);
                        m1aVar.U1 = (TLObject) G5.H;
                        m1aVar.V0(true);
                        m1aVar.c2.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                s1a s1aVar = (s1a) this.b;
                e61 e61Var = s1aVar.W1;
                HashSet hashSet = s1aVar.T1;
                jgf jgfVar = s1aVar.a2;
                if (jgfVar == null || (G = jgfVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof btc) {
                    btc btcVar = (btc) obj2;
                    int i5 = btcVar.msg_id;
                    long j2 = i5 == 0 ? btcVar.saved_id : i5;
                    if (hashSet.contains(Long.valueOf(j2))) {
                        hashSet.remove(Long.valueOf(j2));
                        ((b05) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j2));
                        ((b05) view).c(true, true);
                        G.e = true;
                    }
                    e61Var.setEnabled(hashSet.size() > 0);
                    e61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 8:
                ((v1a) this.b).V0(i, view);
                return;
            case 9:
                ((SessionsActivity) this.b).t0(i);
                return;
            case 10:
                sh5 sh5Var = (sh5) view;
                lda ldaVar = ((ida) this.b).O;
                z1d z1dVar = (z1d) ut6.e0(ldaVar.a).m1.get(i);
                yrb yrbVar = new yrb();
                ylc ylcVar = z1dVar.peer;
                long j3 = ylcVar.user_id;
                if (j3 != 0) {
                    r7 = j3;
                } else {
                    long j4 = ylcVar.channel_id;
                    if (j4 == 0) {
                        j4 = ylcVar.chat_id;
                        break;
                    }
                    r7 = -j4;
                }
                if (sh5Var.I) {
                    ldaVar.O0(r7, sh5Var);
                    return;
                }
                yrbVar.id = r7;
                ldaVar.K0(null, yrbVar);
                boolean z2 = ldaVar.O1.h(r7) >= 0;
                if (sh5Var.x) {
                    sh5Var.w.a(z2, true);
                    return;
                }
                return;
            case 11:
                wha whaVar = (wha) this.b;
                int i6 = i - 1;
                if (i6 < 0 || i6 >= df6.g()) {
                    return;
                }
                whaVar.q1.a(wha.z0(i6));
                whaVar.dismiss();
                return;
            case 12:
                dpa dpaVar = (dpa) this.b;
                zef G6 = dpaVar.R1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof w8d) {
                    rd7.w1(dpaVar.a).L3(dpaVar.i1, (w8d) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 13:
                ((oxa) this.b).U0(i);
                return;
            case 14:
                zwa zwaVar = (zwa) this.b;
                jgf jgfVar2 = zwaVar.V1;
                if (jgfVar2 == null || (G2 = jgfVar2.G(i - 1)) == null) {
                    return;
                }
                jgf jgfVar3 = zwaVar.V1;
                if (G2.d == -1) {
                    zwaVar.W1 = !zwaVar.W1;
                    jgfVar3.O(true);
                    zwaVar.m1.C0(0, pm.M(200.0f), q33.g);
                    return;
                }
                if (G2.J(axa.class) && (G2.H instanceof dyc)) {
                    Context X = pm.X(zwaVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.N1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j5 = zwaVar.T1.id;
                        nva v = nva.v(zwaVar.a, false);
                        dyc dycVar = (dyc) G2.H;
                        rw4 rw4Var = new rw4((Object) zwaVar, (Object) G2, j5, (byte) 6);
                        int i7 = v.a;
                        if (!rd7.w1(i7).n5()) {
                            e R = LaunchActivity.R();
                            if (R == null || R.getContext() == null) {
                                nva.d0(context, null);
                                return;
                            } else {
                                nva.d0(R.getContext(), R.getResourceProvider());
                                return;
                            }
                        }
                        if (!i21.b() && vj0.h().j()) {
                            x5c x5cVar = new x5c();
                            x5cVar.stars = dycVar.stars;
                            x5cVar.currency = dycVar.currency;
                            x5cVar.amount = dycVar.amount;
                            x5cVar.user_id = rd7.w1(i7).s1(j5);
                            k5 k5Var = new k5();
                            k5Var.b = "inapp";
                            k5Var.a = dycVar.store_product;
                            vj0.h().o(Arrays.asList(k5Var.a()), new ti(v, rw4Var, x5cVar, dycVar, context));
                            return;
                        }
                        x5c x5cVar2 = new x5c();
                        x5cVar2.stars = dycVar.stars;
                        x5cVar2.amount = dycVar.amount;
                        x5cVar2.currency = dycVar.currency;
                        x5cVar2.user_id = rd7.w1(i7).s1(j5);
                        b1c b1cVar = new b1c();
                        b1cVar.purpose = x5cVar2;
                        whe wheVar = new whe();
                        JSONObject u = xx0.u(nva.F(), false);
                        if (u != null) {
                            vpb vpbVar = new vpb();
                            wheVar.theme_params = vpbVar;
                            vpbVar.data = u.toString();
                        }
                        wheVar.invoice = b1cVar;
                        ConnectionsManager.getInstance(i7).sendRequest(wheVar, new k58((Object) v, (Object) rw4Var, (Object) b1cVar, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                dxa dxaVar = (dxa) this.b;
                jgf jgfVar4 = dxaVar.Y1;
                if (jgfVar4 == null || (G3 = jgfVar4.G(i - 1)) == null) {
                    return;
                }
                jgf jgfVar5 = dxaVar.Y1;
                if (G3.d == -1) {
                    dxaVar.Z1 = !dxaVar.Z1;
                    jgfVar5.O(true);
                    return;
                } else {
                    if (G3.J(axa.class) && (G3.H instanceof myc)) {
                        Activity X2 = pm.X(dxaVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.N1;
                        }
                        if (X2 != null) {
                            nva.v(dxaVar.a, false).d(X2, (myc) G3.H, new pa7(dxaVar, G3, (byte) 16), dxaVar.W1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                exa exaVar = (exa) this.b;
                jgf jgfVar6 = exaVar.S1;
                if (jgfVar6 == null || (G4 = jgfVar6.G(i - 1)) == null) {
                    return;
                }
                jgf jgfVar7 = exaVar.S1;
                if (G4.d == -1) {
                    exaVar.T1 = !exaVar.T1;
                    jgfVar7.O(true);
                    exaVar.m1.C0(0, pm.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(axa.class) && (G4.H instanceof myc)) {
                        Activity X3 = pm.X(exaVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.N1;
                        }
                        if (X3 != null) {
                            nva.v(exaVar.a, false).d(X3, (myc) G4.H, new pa7(exaVar, G4, (byte) 17), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 17:
                tza tzaVar = (tza) this.b;
                ArrayList arrayList4 = tzaVar.R;
                ArrayList arrayList5 = tzaVar.S;
                bza bzaVar = tzaVar.a0;
                int i8 = bzaVar.M;
                if (i >= i8 && i <= bzaVar.N) {
                    rza rzaVar = (rza) tzaVar.C0.get(i - i8);
                    o77 o77Var = new o77(tzaVar.b, rzaVar.b, true);
                    o77Var.i0 = rzaVar;
                    tzaVar.presentFragment(o77Var);
                    return;
                }
                int i9 = bzaVar.Y;
                if (i >= i9 && i <= bzaVar.Z) {
                    ((nza) tzaVar.U.get(i - i9)).b(tzaVar);
                    return;
                }
                int i10 = bzaVar.V;
                if (i >= i10 && i <= bzaVar.W) {
                    ((nza) arrayList5.get(i - i10)).b(tzaVar);
                    return;
                }
                int i11 = bzaVar.b0;
                if (i >= i11 && i <= bzaVar.c0) {
                    ((nza) tzaVar.T.get(i - i11)).b(tzaVar);
                    return;
                }
                if (i == bzaVar.d0) {
                    int size = arrayList4.size() - arrayList5.size();
                    int i12 = tzaVar.a0.d0;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    bza bzaVar2 = tzaVar.a0;
                    if (bzaVar2 != null) {
                        bzaVar2.E();
                        tzaVar.W.setItemAnimator(tzaVar.b0);
                        tzaVar.a0.p(i12 + 1, size);
                        tzaVar.a0.s(i12);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                l0b l0bVar = (l0b) this.b;
                if (i < 1 || (j0bVarArr = l0bVar.j3) == null) {
                    return;
                }
                j0b j0bVar = j0bVarArr[i - 1];
                int M = pm.M(64.0f);
                if (l0bVar.getMeasuredWidth() - view.getRight() < M) {
                    l0bVar.C0(M - (l0bVar.getMeasuredWidth() - view.getRight()), 0, q33.h);
                } else if (view.getLeft() < M) {
                    l0bVar.C0(-(M - view.getLeft()), 0, q33.h);
                }
                xjf xjfVar = l0bVar.y3;
                if (xjfVar != null) {
                    xjfVar.a(j0bVar);
                    return;
                }
                return;
            case 19:
                i2b i2bVar = (i2b) this.b;
                if (view instanceof c2b) {
                    jpd jpdVar = i2bVar.L1;
                    e eVar = i2bVar.E1;
                    ave aveVar = i2bVar.K0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof ku1)) {
                            hbi.a(jpdVar, eVar, aveVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, aveVar, context2);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        b50.t(null, 2131744245, arrayList6, R.drawable.menu_sticker_add, arrayList8);
                        arrayList7.add(0);
                        arrayList6.add(md6.M0(2131744252, null));
                        arrayList8.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList7.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        aj ajVar = new aj(o8Var, arrayList7, jpdVar, eVar, aveVar);
                        int i13 = 0;
                        while (i13 < arrayList6.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList8.get(i13)).intValue(), (CharSequence) arrayList6.get(i13), false, aveVar);
                            c.setTag(Integer.valueOf(i13));
                            c.setOnClickListener(ajVar);
                            i13++;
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
                if (i2bVar.K1) {
                    return;
                }
                if (i2bVar.P1 != null) {
                    vzc vzcVar2 = (vzc) i2bVar.m1.f.get(i);
                    if (vzcVar2 != null) {
                        i2bVar.dismiss();
                        k5c k5cVar = new k5c();
                        uzc uzcVar2 = vzcVar2.set;
                        k5cVar.access_hash = uzcVar2.access_hash;
                        k5cVar.id = uzcVar2.id;
                        new i2b(i2bVar.G1, i2bVar.E1, k5cVar, null, null, i2bVar.K0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList9 = i2bVar.R1;
                if (arrayList9 != null) {
                    if (i < 0 || i >= arrayList9.size()) {
                        return;
                    }
                    o6a o6aVar = (o6a) i2bVar.R1.get(i);
                    i2bVar.N1 = o6aVar;
                    if (o6aVar.c) {
                        TextView textView = i2bVar.z1;
                        textView.setText(lw3.m(o6aVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        i2bVar.y1.l(vo5.g(i2bVar.N1.a), null, null, null, null, i2bVar.N1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i2bVar.v1.getLayoutParams();
                        layoutParams.topMargin = i2bVar.X1;
                        i2bVar.v1.setLayoutParams(layoutParams);
                        i2bVar.v1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(i2bVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                jpd jpdVar2 = i2bVar.L1;
                if (jpdVar2 == null || i < 0 || i >= jpdVar2.documents.size()) {
                    return;
                }
                i2bVar.M1 = i2bVar.L1.documents.get(i);
                int i14 = 0;
                while (true) {
                    if (i14 < i2bVar.M1.attributes.size()) {
                        esb esbVar = i2bVar.M1.attributes.get(i14);
                        if (esbVar instanceof msb) {
                            String str2 = esbVar.alt;
                            if (str2 != null && str2.length() > 0) {
                                TextView textView2 = i2bVar.z1;
                                textView2.setText(lw3.m(esbVar.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i14++;
                        }
                    }
                }
                TextView textView3 = i2bVar.z1;
                String str3 = (String) ut6.e0(i2bVar.a).g0.f(i2bVar.M1.id);
                if (str3 == null) {
                    str3 = "";
                }
                textView3.setText(lw3.m(str3, i2bVar.z1.getPaint().getFontMetricsInt(), false, null, 0));
                jpd jpdVar3 = i2bVar.L1;
                if ((jpdVar3 == null || (uzcVar = jpdVar3.set) == null || !uzcVar.emojis) && !aw2.e().n(view)) {
                    i2bVar.y1.getImageReceiver().Z(vo5.b(i2bVar.M1), null, vo5.c(sc4.y(i2bVar.M1.thumbs, 90, false, null, false), i2bVar.M1), null, "webp", i2bVar.L1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) i2bVar.v1.getLayoutParams();
                    layoutParams2.topMargin = i2bVar.X1;
                    i2bVar.v1.setLayoutParams(layoutParams2);
                    i2bVar.v1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(i2bVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 20:
                tcb tcbVar = (tcb) this.b;
                String str4 = ((scb) view).a;
                if (!tcbVar.s || (rcbVar = tcbVar.c) == null || !(rcbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (tcbVar.c0 != null) {
                    intValue = ((Spanned) tcbVar.c.getFieldText()).getSpanStart(tcbVar.c0);
                    intValue2 = ((Spanned) tcbVar.c.getFieldText()).getSpanEnd(tcbVar.c0);
                } else {
                    Integer num = tcbVar.e0;
                    if (num == null || tcbVar.f0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = tcbVar.f0.intValue();
                    tcbVar.f0 = null;
                    tcbVar.e0 = null;
                }
                Editable editText = tcbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (tcbVar.c0 != null) {
                    if (tcbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) tcbVar.c.getFieldText()).removeSpan(tcbVar.c0);
                    }
                    tcbVar.c0 = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i15 = intValue2 - length;
                while (i15 >= 0) {
                    int i16 = i15 + length;
                    if (obj4.substring(i15, i16).equals(substring)) {
                        ?? fontMetricsInt = tcbVar.c.getEditField() != null ? tcbVar.c.getEditField().getPaint().getFontMetricsInt() : r12;
                        if (fontMetricsInt == 0) {
                            Paint paint = new Paint();
                            paint.setTextSize(pm.M(18.0f));
                            fontMetricsInt = paint.getFontMetricsInt();
                        }
                        if (str4 == null || !str4.startsWith("animated_")) {
                            m = lw3.m(str4, fontMetricsInt, true, r12, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str4.substring(9));
                                dsb e = en.e(tcbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(n57.V(e));
                                spannableString.setSpan(e == null ? new pn(parseLong, (Paint.FontMetricsInt) fontMetricsInt) : new pn(e, (Paint.FontMetricsInt) fontMetricsInt), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((pnVarArr = (pn[]) editText.getSpans(i15, i16, pn.class)) != null && pnVarArr.length > 0)) {
                            i2 = 3;
                            tcbVar.performHapticFeedback(i2, 1);
                            lw3.a(str4);
                            tcbVar.s = false;
                            tcbVar.w = true;
                            tcbVar.M = (byte) 0;
                            niaVar = tcbVar.d;
                            if (niaVar != null) {
                                niaVar.invalidate();
                                return;
                            }
                            return;
                        }
                        iw3[] iw3VarArr = (iw3[]) editText.getSpans(i15, i16, iw3.class);
                        if (iw3VarArr != null) {
                            for (iw3 iw3Var : iw3VarArr) {
                                editText.removeSpan(iw3Var);
                            }
                        }
                        editText.replace(i15, i16, "");
                        editText.insert(i15, m);
                        i15 -= length;
                        i3 = 3;
                        r12 = null;
                    } else {
                        i2 = i3;
                        tcbVar.performHapticFeedback(i2, 1);
                        lw3.a(str4);
                        tcbVar.s = false;
                        tcbVar.w = true;
                        tcbVar.M = (byte) 0;
                        niaVar = tcbVar.d;
                        if (niaVar != null) {
                        }
                    }
                }
                i2 = i3;
                tcbVar.performHapticFeedback(i2, 1);
                lw3.a(str4);
                tcbVar.s = false;
                tcbVar.w = true;
                tcbVar.M = (byte) 0;
                niaVar = tcbVar.d;
                if (niaVar != null) {
                }
                break;
            case 21:
                ((epe) this.b).M0(i);
                return;
            case 22:
                jgf jgfVar8 = ((dpe) this.b).W1;
                if (jgfVar8 != null) {
                    jgfVar8.G(i - 1);
                    return;
                }
                return;
            case 23:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i17 = ThemeEditorView.EditorAlert.F1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    d89 adapter = editorAlert.l1.getAdapter();
                    d0 d0Var = editorAlert.q1;
                    if (adapter == d0Var) {
                        int i18 = i - 1;
                        ArrayList arrayList10 = d0Var.d;
                        themeEditorView.e = (i18 < 0 || i18 >= arrayList10.size()) ? null : (ArrayList) arrayList10.get(i18);
                    } else {
                        e0 e0Var = editorAlert.r1;
                        int i19 = i - 1;
                        if (i19 < 0) {
                            e0Var.getClass();
                        } else if (i19 < e0Var.e.size()) {
                            arrayList = (ArrayList) e0Var.e.get(i19);
                            themeEditorView.e = arrayList;
                        }
                        arrayList = null;
                        themeEditorView.e = arrayList;
                    }
                    themeEditorView.f = i;
                    for (int i20 = 0; i20 < themeEditorView.e.size(); i20++) {
                        hwe hweVar = (hwe) themeEditorView.e.get(i20);
                        int i21 = hweVar.e;
                        if (i21 == eve.ye) {
                            ll2 ll2Var = themeEditorView.m;
                            ny0 j6 = qm8.j((Activity) ll2Var.c, false, 1, null);
                            j6.R = md6.M0(2131752046, null);
                            j6.S = true;
                            CharSequence[] charSequenceArr2 = {md6.M0(2131752036, null), md6.M0(2131745179, null), md6.M0(2131745186, null), md6.M0(2131751523, null)};
                            m40 m40Var = new m40(ll2Var, b2);
                            j6.O = charSequenceArr2;
                            j6.P = null;
                            j6.N = m40Var;
                            j6.show();
                            return;
                        }
                        int v0 = eve.v0(hweVar.i, i21, false);
                        hweVar.h = v0;
                        if (i20 == 0) {
                            editorAlert.k1.c(v0);
                        }
                    }
                    editorAlert.B0(true);
                    return;
                }
                return;
            case 24:
                oxe oxeVar = (oxe) this.b;
                boolean z3 = oxeVar.b1 != null;
                oxeVar.m1(i);
                if (z3 == (oxeVar.b1 == null)) {
                    oxeVar.V0();
                    oxeVar.z1();
                }
                oxeVar.B1();
                oxeVar.O0[1].a(oxeVar.b1 != null, true);
                oxeVar.U0.n1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = pm.M(52.0f);
                int i22 = left - M2;
                tve tveVar = oxeVar.U0;
                if (i22 < 0) {
                    tveVar.C0(i22, 0, null);
                    return;
                }
                int i23 = right + M2;
                if (i23 > tveVar.getMeasuredWidth()) {
                    tve tveVar2 = oxeVar.U0;
                    tveVar2.C0(i23 - tveVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 25:
                a(i, view);
                return;
            case 26:
                ((n6f) this.b).Q0(view);
                return;
            case 27:
                n6f n6fVar = ((k6f) this.b).z0;
                long j7 = n6fVar.a;
                if (view instanceof d5f) {
                    dp4.m(n6fVar, j7, ((d5f) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof l6f) {
                        l6f l6fVar = (l6f) view;
                        dp4.m(n6fVar, j7, l6fVar.Q, l6fVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 28:
                d7f d7fVar = (d7f) this.b;
                ArrayList arrayList11 = d7fVar.a0;
                if (i < 0 || i >= arrayList11.size()) {
                    return;
                }
                a7f a7fVar = (a7f) arrayList11.get(i);
                long j8 = a7fVar.a;
                if (j8 != 0) {
                    d7fVar.b0 = d7fVar.b0 != j8 ? j8 : 0L;
                } else {
                    d7fVar.c0 = a7fVar.b.equals(d7fVar.c0) ? null : a7fVar.b;
                }
                pm.e0(d7fVar.V, new s6f(b4));
                d7fVar.l(false);
                d7fVar.n();
                return;
            default:
                ddf ddfVar = (ddf) this.b;
                d89 adapter2 = ddfVar.n.getAdapter();
                k2b k2bVar = ddfVar.w;
                if (adapter2 == k2bVar) {
                    vzcVar = (vzc) k2bVar.O.get(i);
                } else {
                    cdf cdfVar = ddfVar.s;
                    vzcVar = i < cdfVar.x ? (vzc) cdfVar.f.get(i) : null;
                }
                if (vzcVar != null) {
                    ddfVar.b(vzcVar.set, null);
                    return;
                }
                return;
        }
    }
}
