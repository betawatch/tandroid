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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i79 implements ye9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        kg9 N;
        dse dseVar = (dse) this.b;
        int i2 = dseVar.L;
        HashSet hashSet = dseVar.x;
        if (view instanceof qj5) {
            qj5 qj5Var = (qj5) view;
            tub tubVar = (tub) qj5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(tubVar.id));
            long j = tubVar.id;
            byte b = 0;
            byte b2 = 1;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                qj5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                qj5Var.c(true, true);
            }
            if (hashSet.isEmpty() && dseVar.w != -1 && dseVar.n.getVisibility() == 0) {
                dseVar.w = -1;
                dseVar.n.animate().setListener(null).cancel();
                dseVar.n.animate().translationY(i2).setDuration(200L).setListener(new ase(dseVar, b)).start();
                kf9 kf9Var = dseVar.s.getVisibility() == 0 ? dseVar.b : dseVar.a;
                kf9Var.j1(false);
                int M0 = ((tb6) kf9Var.getLayoutManager()).M0();
                if ((M0 == kf9Var.getAdapter().b() - 1 || (M0 == kf9Var.getAdapter().b() - 2 && kf9Var == dseVar.a)) && (N = kf9Var.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == dseVar.d.c - 2) {
                        bottom += nm.M(12.0f);
                    }
                    if (kf9Var.getMeasuredHeight() - bottom <= i2) {
                        kf9Var.setTranslationY(-(kf9Var.getMeasuredHeight() - bottom));
                        kf9Var.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                dseVar.a.setPadding(0, 0, 0, 0);
                dseVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && dseVar.n.getVisibility() == 8 && dseVar.w != 1) {
                dseVar.w = 1;
                dseVar.n.setVisibility(0);
                dseVar.n.setTranslationY(i2);
                dseVar.n.animate().setListener(null).cancel();
                dseVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new ase(dseVar, b2)).start();
                dseVar.a.setPadding(0, 0, 0, i2 - nm.M(12.0f));
                dseVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                dseVar.c.setText(ki6.a0("LeaveChats", null, 2131748638, ki6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (hashSet.isEmpty()) {
                return;
            }
            kf9 kf9Var2 = dseVar.s.getVisibility() == 0 ? dseVar.b : dseVar.a;
            int height = kf9Var2.getHeight() - view.getBottom();
            if (height < i2) {
                kf9Var2.C0(0, i2 - height, null);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:130|(3:132|(1:134)|135)|136|(2:138|(5:140|(1:142)(1:184)|(1:144)|(1:183)(5:148|149|150|(1:152)(1:180)|153)|(5:160|161|162|163|(2:165|166)(1:167))(3:170|(3:172|(2:175|173)|176)(1:178)|177))(6:185|186|161|162|163|(0)(0)))|187|186|161|162|163|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0945, code lost:
    
        if (r4 != 0) goto L360;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r8v32, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r9v13, types: [int[]] */
    @Override // ye9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, View view) {
        TLRPC.Document document;
        g89 g89Var;
        ac9 ac9Var;
        d3f G;
        d3f G2;
        d3f G3;
        d3f G4;
        qab[] qabVarArr;
        TLRPC.StickerSet stickerSet;
        cnb cnbVar;
        int intValue;
        int intValue2;
        int i2;
        j1b j1bVar;
        CharSequence charSequence;
        nn[] nnVarArr;
        ArrayList arrayList;
        rrc rrcVar;
        byte b = 21;
        byte b2 = 5;
        int i3 = 3;
        int i4 = 0;
        switch (this.a) {
            case 0:
                f89 f89Var = (f89) this.b;
                if (!(view instanceof m79) || (document = ((m79) view).e) == null) {
                    return;
                }
                long j = document.id;
                if (j != 0) {
                    i89 i89Var = f89Var.a;
                    if (i89Var.d != null) {
                        if (!i89Var.getUserConfig().p() && ((g89Var = i89Var.h) == null || !g89Var.L.contains(Long.valueOf(j)))) {
                            w89 w89Var = i89Var.d;
                            w89Var.getClass();
                            w89Var.d1(0, ki6.M0(2131746039, null), ki6.M0(2131746037, null));
                            w89Var.i0();
                            return;
                        }
                        w89 w89Var2 = i89Var.d;
                        w89Var2.getClass();
                        String str = "c:" + j;
                        HashMap hashMap = w89Var2.N;
                        if (!hashMap.containsKey(str)) {
                            cn l = cn.l(w89Var2.b, 2, document);
                            l.b(w89Var2);
                            hashMap.put(str, l);
                        }
                        if (!str.startsWith("c:")) {
                            str = str.replace("️", "");
                        }
                        ArrayList arrayList2 = w89Var2.M;
                        int indexOf = arrayList2.indexOf(str);
                        if (indexOf >= 0) {
                            arrayList2.remove(indexOf);
                        } else {
                            if (arrayList2.size() >= 6) {
                                arrayList2.remove(0);
                            }
                            arrayList2.add(str);
                        }
                        w89Var2.c();
                        w89Var2.i0();
                        g89 g89Var2 = i89Var.h;
                        if (g89Var2 != null) {
                            ArrayList a = g89Var2.a();
                            a.remove(Long.valueOf(j));
                            a.add(0, Long.valueOf(j));
                            while (a.size() > 21) {
                                rh4.v(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i5 = 0; i5 < a.size(); i5++) {
                                if (i5 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i5));
                            }
                            gj7.w1(g89Var2.a).d4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            g89Var2.N = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                dc9 dc9Var = (dc9) this.b;
                ArrayList arrayList3 = dc9Var.n;
                int d = dc9Var.f.d(i);
                if (d == 0) {
                    cc9 cc9Var = dc9Var.I;
                    if (cc9Var != null) {
                        cc9Var.e(xa7.G1(((kfc) arrayList3.get(i)).peer_id), (kfc) arrayList3.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (ac9Var = dc9Var.K) == null) {
                    return;
                }
                ac9Var.d(dc9Var.M);
                return;
            case 2:
                vc9 vc9Var = (vc9) this.b;
                uc9 uc9Var = vc9Var.k0;
                if (uc9Var == null || !(view instanceof tc9)) {
                    return;
                }
                uc9Var.B(vc9Var, ((tc9) view).e, false, false);
                return;
            case 3:
                ((zc9) this.b).o0(view);
                return;
            case 4:
                ((gm9) this.b).l0(i, view);
                return;
            case 5:
                px9 px9Var = (px9) this.b;
                if (i == 1) {
                    px9Var.i0(2131745547, new CharSequence[]{"480p", "360p"}, new dm9((byte) 4));
                    return;
                }
                if (i == 2) {
                    px9Var.i0(2131745557, new CharSequence[]{ki6.M0(2131745556, null), ki6.M0(2131745554, null), ki6.M0(2131745555, null)}, new dm9((byte) 5));
                    return;
                }
                if (i == 3) {
                    px9Var.i0(2131745550, new CharSequence[]{"30 FPS", "60 FPS"}, new dm9((byte) 6));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        io0 io0Var = kfg.f;
                        boolean z = !io0Var.a();
                        synchronized (io0Var) {
                            io0Var.b = z;
                            io0Var.a = true;
                            fka.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((t40) px9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = px9.d;
                    if (i4 >= 3) {
                        px9Var.i0(2131745558, charSequenceArr, new dm9((byte) 7));
                        return;
                    } else {
                        charSequenceArr[i4] = px9.h0(iArr[i4]);
                        i4++;
                    }
                }
            case 6:
                daa daaVar = (daa) this.b;
                d3f G5 = daaVar.c2.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof qzc) || (obj instanceof tub)) {
                        ((t39) view).v(true, true);
                        daaVar.U1 = (TLObject) G5.H;
                        daaVar.V0(true);
                        daaVar.c2.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                iaa iaaVar = (iaa) this.b;
                v61 v61Var = iaaVar.W1;
                HashSet hashSet = iaaVar.T1;
                o4f o4fVar = iaaVar.a2;
                if (o4fVar == null || (G = o4fVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof dmc) {
                    dmc dmcVar = (dmc) obj2;
                    int i6 = dmcVar.msg_id;
                    long j2 = i6 == 0 ? dmcVar.saved_id : i6;
                    if (hashSet.contains(Long.valueOf(j2))) {
                        hashSet.remove(Long.valueOf(j2));
                        ((p45) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j2));
                        ((p45) view).c(true, true);
                        G.e = true;
                    }
                    v61Var.setEnabled(hashSet.size() > 0);
                    v61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 8:
                ((laa) this.b).V0(i, view);
                return;
            case 9:
                ((SessionsActivity) this.b).t0(i);
                return;
            case 10:
                sm5 sm5Var = (sm5) view;
                rma rmaVar = ((oma) this.b).O;
                tsc tscVar = (tsc) sy6.e0(rmaVar.a).m1.get(i);
                iyb iybVar = new iyb();
                cic cicVar = tscVar.peer;
                long j3 = cicVar.user_id;
                if (j3 != 0) {
                    r8 = j3;
                } else {
                    long j4 = cicVar.channel_id;
                    if (j4 == 0) {
                        j4 = cicVar.chat_id;
                        break;
                    }
                    r8 = -j4;
                }
                if (sm5Var.I) {
                    rmaVar.O0(r8, sm5Var);
                    return;
                }
                iybVar.id = r8;
                rmaVar.K0(null, iybVar);
                boolean z2 = rmaVar.O1.h(r8) >= 0;
                if (sm5Var.x) {
                    sm5Var.w.a(z2, true);
                    return;
                }
                return;
            case 11:
                rra rraVar = (rra) this.b;
                int i7 = i - 1;
                if (i7 < 0 || i7 >= ek6.g()) {
                    return;
                }
                rraVar.q1.a(rra.z0(i7));
                rraVar.dismiss();
                return;
            case 12:
                wya wyaVar = (wya) this.b;
                d3f G6 = wyaVar.R1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof qzc) {
                    gj7.w1(wyaVar.a).N3(wyaVar.i1, (qzc) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 13:
                ((s7b) this.b).U0(i);
                return;
            case 14:
                d7b d7bVar = (d7b) this.b;
                o4f o4fVar2 = d7bVar.V1;
                if (o4fVar2 == null || (G2 = o4fVar2.G(i - 1)) == null) {
                    return;
                }
                o4f o4fVar3 = d7bVar.V1;
                if (G2.d == -1) {
                    d7bVar.W1 = !d7bVar.W1;
                    o4fVar3.O(true);
                    d7bVar.m1.C0(0, nm.M(200.0f), h63.g);
                    return;
                }
                if (G2.J(e7b.class) && (G2.H instanceof lqc)) {
                    Context X = nm.X(d7bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.N1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j5 = d7bVar.T1.id;
                        o5b v = o5b.v(d7bVar.a, false);
                        lqc lqcVar = (lqc) G2.H;
                        a15 a15Var = new a15((Object) d7bVar, (Object) G2, j5, (byte) 6);
                        int i8 = v.a;
                        if (!gj7.w1(i8).p5()) {
                            e R = LaunchActivity.R();
                            if (R == null || R.getContext() == null) {
                                o5b.d0(context, null);
                                return;
                            } else {
                                o5b.d0(R.getContext(), R.getResourceProvider());
                                return;
                            }
                        }
                        if (!y21.b() && ck0.h().j()) {
                            s8c s8cVar = new s8c();
                            s8cVar.stars = lqcVar.stars;
                            s8cVar.currency = lqcVar.currency;
                            s8cVar.amount = lqcVar.amount;
                            s8cVar.user_id = gj7.w1(i8).s1(j5);
                            q75 q75Var = new q75();
                            q75Var.b = "inapp";
                            q75Var.a = lqcVar.store_product;
                            ck0.h().o(Arrays.asList(q75Var.a()), new qi(v, a15Var, s8cVar, lqcVar, context));
                            return;
                        }
                        s8c s8cVar2 = new s8c();
                        s8cVar2.stars = lqcVar.stars;
                        s8cVar2.amount = lqcVar.amount;
                        s8cVar2.currency = lqcVar.currency;
                        s8cVar2.user_id = gj7.w1(i8).s1(j5);
                        z4c z4cVar = new z4c();
                        z4cVar.purpose = s8cVar2;
                        q5e q5eVar = new q5e();
                        JSONObject u = ny0.u(o5b.F(), false);
                        if (u != null) {
                            vxb vxbVar = new vxb();
                            q5eVar.theme_params = vxbVar;
                            vxbVar.data = u.toString();
                        }
                        q5eVar.invoice = z4cVar;
                        ConnectionsManager.getInstance(i8).sendRequest(q5eVar, new zv8(v, a15Var, z4cVar, b));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                h7b h7bVar = (h7b) this.b;
                o4f o4fVar4 = h7bVar.Y1;
                if (o4fVar4 == null || (G3 = o4fVar4.G(i - 1)) == null) {
                    return;
                }
                o4f o4fVar5 = h7bVar.Y1;
                if (G3.d == -1) {
                    h7bVar.Z1 = !h7bVar.Z1;
                    o4fVar5.O(true);
                    return;
                } else {
                    if (G3.J(e7b.class) && (G3.H instanceof uqc)) {
                        Activity X2 = nm.X(h7bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.N1;
                        }
                        if (X2 != null) {
                            o5b.v(h7bVar.a, false).d(X2, (uqc) G3.H, new yf7(h7bVar, G3, (byte) 16), h7bVar.W1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                i7b i7bVar = (i7b) this.b;
                o4f o4fVar6 = i7bVar.S1;
                if (o4fVar6 == null || (G4 = o4fVar6.G(i - 1)) == null) {
                    return;
                }
                o4f o4fVar7 = i7bVar.S1;
                if (G4.d == -1) {
                    i7bVar.T1 = !i7bVar.T1;
                    o4fVar7.O(true);
                    i7bVar.m1.C0(0, nm.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(e7b.class) && (G4.H instanceof uqc)) {
                        Activity X3 = nm.X(i7bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.N1;
                        }
                        if (X3 != null) {
                            o5b.v(i7bVar.a, false).d(X3, (uqc) G4.H, new yf7(i7bVar, G4, (byte) 17), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 17:
                z9b z9bVar = (z9b) this.b;
                ArrayList arrayList4 = z9bVar.R;
                ArrayList arrayList5 = z9bVar.S;
                f9b f9bVar = z9bVar.a0;
                int i9 = f9bVar.M;
                if (i >= i9 && i <= f9bVar.N) {
                    x9b x9bVar = (x9b) z9bVar.C0.get(i - i9);
                    dd7 dd7Var = new dd7(z9bVar.b, x9bVar.b, true);
                    dd7Var.i0 = x9bVar;
                    z9bVar.presentFragment(dd7Var);
                    return;
                }
                int i10 = f9bVar.Y;
                if (i >= i10 && i <= f9bVar.Z) {
                    ((t9b) z9bVar.U.get(i - i10)).b(z9bVar);
                    return;
                }
                int i11 = f9bVar.V;
                if (i >= i11 && i <= f9bVar.W) {
                    ((t9b) arrayList5.get(i - i11)).b(z9bVar);
                    return;
                }
                int i12 = f9bVar.b0;
                if (i >= i12 && i <= f9bVar.c0) {
                    ((t9b) z9bVar.T.get(i - i12)).b(z9bVar);
                    return;
                }
                if (i == f9bVar.d0) {
                    int size = arrayList4.size() - arrayList5.size();
                    int i13 = z9bVar.a0.d0;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    f9b f9bVar2 = z9bVar.a0;
                    if (f9bVar2 != null) {
                        f9bVar2.E();
                        z9bVar.W.setItemAnimator(z9bVar.b0);
                        z9bVar.a0.p(i13 + 1, size);
                        z9bVar.a0.s(i13);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                tab tabVar = (tab) this.b;
                if (i < 1 || (qabVarArr = tabVar.j3) == null) {
                    return;
                }
                qab qabVar = qabVarArr[i - 1];
                int M = nm.M(64.0f);
                if (tabVar.getMeasuredWidth() - view.getRight() < M) {
                    tabVar.C0(M - (tabVar.getMeasuredWidth() - view.getRight()), 0, h63.h);
                } else if (view.getLeft() < M) {
                    tabVar.C0(-(M - view.getLeft()), 0, h63.h);
                }
                d8f d8fVar = tabVar.y3;
                if (d8fVar != null) {
                    d8fVar.a(qabVar);
                    return;
                }
                return;
            case 19:
                tcb tcbVar = (tcb) this.b;
                if (view instanceof ncb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = tcbVar.L1;
                    e eVar = tcbVar.E1;
                    wie wieVar = tcbVar.K0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof yv1)) {
                            xcb.a(tL_messages_stickerSet, eVar, wieVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, wieVar, context2);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        h50.t(null, 2131744315, arrayList6, R.drawable.menu_sticker_add, arrayList8);
                        arrayList7.add(0);
                        arrayList6.add(ki6.M0(2131744322, null));
                        arrayList8.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList7.add(1);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        yi yiVar = new yi(m8Var, arrayList7, tL_messages_stickerSet, eVar, wieVar);
                        int i14 = 0;
                        while (i14 < arrayList6.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList8.get(i14)).intValue(), (CharSequence) arrayList6.get(i14), false, wieVar);
                            c.setTag(Integer.valueOf(i14));
                            c.setOnClickListener(yiVar);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        m8Var.c = (short) 100;
                        m8Var.g = true;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                        m8Var.setInputMethodMode(2);
                        m8Var.getContentView().setFocusableInTouchMode(true);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        m8Var.showAtLocation(view, 0, ((view.getMeasuredWidth() / 2) + iArr2[0]) - (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() / 2), ((view.getMeasuredHeight() / 2) + iArr2[1]) - (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() / 2));
                        m8Var.b();
                        return;
                    }
                    return;
                }
                if (tcbVar.K1) {
                    return;
                }
                if (tcbVar.P1 != null) {
                    rrc rrcVar2 = (rrc) tcbVar.m1.f.get(i);
                    if (rrcVar2 != null) {
                        tcbVar.dismiss();
                        f8c f8cVar = new f8c();
                        TLRPC.StickerSet stickerSet2 = rrcVar2.set;
                        f8cVar.access_hash = stickerSet2.access_hash;
                        f8cVar.id = stickerSet2.id;
                        new tcb(tcbVar.G1, tcbVar.E1, f8cVar, null, null, tcbVar.K0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList9 = tcbVar.R1;
                if (arrayList9 != null) {
                    if (i < 0 || i >= arrayList9.size()) {
                        return;
                    }
                    ofa ofaVar = (ofa) tcbVar.R1.get(i);
                    tcbVar.N1 = ofaVar;
                    if (ofaVar.c) {
                        TextView textView = tcbVar.z1;
                        textView.setText(nz3.m(ofaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        tcbVar.y1.l(yt5.g(tcbVar.N1.a), null, null, null, null, tcbVar.N1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tcbVar.v1.getLayoutParams();
                        layoutParams.topMargin = tcbVar.X1;
                        tcbVar.v1.setLayoutParams(layoutParams);
                        tcbVar.v1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(tcbVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tcbVar.L1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                tcbVar.M1 = tcbVar.L1.documents.get(i);
                int i15 = 0;
                while (true) {
                    if (i15 < tcbVar.M1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = tcbVar.M1.attributes.get(i15);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str2 = documentAttribute.alt;
                            if (str2 != null && str2.length() > 0) {
                                TextView textView2 = tcbVar.z1;
                                textView2.setText(nz3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i15++;
                        }
                    }
                }
                TextView textView3 = tcbVar.z1;
                String str3 = (String) sy6.e0(tcbVar.a).g0.f(tcbVar.M1.id);
                if (str3 == null) {
                    str3 = "";
                }
                textView3.setText(nz3.m(str3, tcbVar.z1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = tcbVar.L1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !my2.e().n(view)) {
                    tcbVar.y1.getImageReceiver().Z(yt5.b(tcbVar.M1), null, yt5.c(og4.y(tcbVar.M1.thumbs, 90, false, null, false), tcbVar.M1), null, "webp", tcbVar.L1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) tcbVar.v1.getLayoutParams();
                    layoutParams2.topMargin = tcbVar.X1;
                    tcbVar.v1.setLayoutParams(layoutParams2);
                    tcbVar.v1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(tcbVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 20:
                enb enbVar = (enb) this.b;
                String str4 = ((dnb) view).a;
                if (!enbVar.s || (cnbVar = enbVar.c) == null || !(cnbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (enbVar.c0 != null) {
                    intValue = ((Spanned) enbVar.c.getFieldText()).getSpanStart(enbVar.c0);
                    intValue2 = ((Spanned) enbVar.c.getFieldText()).getSpanEnd(enbVar.c0);
                } else {
                    Integer num = enbVar.e0;
                    if (num == null || enbVar.f0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = enbVar.f0.intValue();
                    enbVar.f0 = null;
                    enbVar.e0 = null;
                }
                Editable editText = enbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (enbVar.c0 != null) {
                    if (enbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) enbVar.c.getFieldText()).removeSpan(enbVar.c0);
                    }
                    enbVar.c0 = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i16 = intValue2 - length;
                while (i16 >= 0) {
                    int i17 = i16 + length;
                    if (obj4.substring(i16, i17).equals(substring)) {
                        ?? fontMetricsInt = enbVar.c.getEditField() != null ? enbVar.c.getEditField().getPaint().getFontMetricsInt() : r13;
                        if (fontMetricsInt == 0) {
                            Paint paint = new Paint();
                            paint.setTextSize(nm.M(18.0f));
                            fontMetricsInt = paint.getFontMetricsInt();
                        }
                        if (str4 == null || !str4.startsWith("animated_")) {
                            charSequence = nz3.m(str4, fontMetricsInt, true, r13, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str4.substring(9));
                                TLRPC.Document e = cn.e(enbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(xa7.V(e));
                                spannableString.setSpan(e == null ? new nn(parseLong, (Paint.FontMetricsInt) fontMetricsInt) : new nn(e, (Paint.FontMetricsInt) fontMetricsInt), 0, spannableString.length(), 33);
                                charSequence = spannableString;
                            } catch (Exception unused) {
                                charSequence = null;
                            }
                        }
                        if (charSequence == null || ((nnVarArr = (nn[]) editText.getSpans(i16, i17, nn.class)) != null && nnVarArr.length > 0)) {
                            i2 = 3;
                            enbVar.performHapticFeedback(i2, 1);
                            nz3.a(str4);
                            enbVar.s = false;
                            enbVar.w = true;
                            enbVar.M = (byte) 0;
                            j1bVar = enbVar.d;
                            if (j1bVar != null) {
                                j1bVar.invalidate();
                                return;
                            }
                            return;
                        }
                        kz3[] kz3VarArr = (kz3[]) editText.getSpans(i16, i17, kz3.class);
                        if (kz3VarArr != null) {
                            for (kz3 kz3Var : kz3VarArr) {
                                editText.removeSpan(kz3Var);
                            }
                        }
                        editText.replace(i16, i17, "");
                        editText.insert(i16, charSequence);
                        i16 -= length;
                        i3 = 3;
                        r13 = null;
                    } else {
                        i2 = i3;
                        enbVar.performHapticFeedback(i2, 1);
                        nz3.a(str4);
                        enbVar.s = false;
                        enbVar.w = true;
                        enbVar.M = (byte) 0;
                        j1bVar = enbVar.d;
                        if (j1bVar != null) {
                        }
                    }
                }
                i2 = i3;
                enbVar.performHapticFeedback(i2, 1);
                nz3.a(str4);
                enbVar.s = false;
                enbVar.w = true;
                enbVar.M = (byte) 0;
                j1bVar = enbVar.d;
                if (j1bVar != null) {
                }
                break;
            case 21:
                ((ade) this.b).M0(i);
                return;
            case 22:
                o4f o4fVar8 = ((zce) this.b).W1;
                if (o4fVar8 != null) {
                    o4fVar8.G(i - 1);
                    return;
                }
                return;
            case 23:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i18 = ThemeEditorView.EditorAlert.F1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    of9 adapter = editorAlert.l1.getAdapter();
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
                        eke ekeVar = (eke) themeEditorView.e.get(i21);
                        int i22 = ekeVar.e;
                        if (i22 == aje.ye) {
                            un2 un2Var = themeEditorView.m;
                            dz0 j6 = vs8.j((Activity) un2Var.c, false, 1, null);
                            j6.R = ki6.M0(2131752046, null);
                            j6.S = true;
                            CharSequence[] charSequenceArr2 = {ki6.M0(2131752036, null), ki6.M0(2131745212, null), ki6.M0(2131745219, null), ki6.M0(2131751523, null)};
                            s40 s40Var = new s40(un2Var, b2);
                            j6.O = charSequenceArr2;
                            j6.P = null;
                            j6.N = s40Var;
                            j6.show();
                            return;
                        }
                        int v0 = aje.v0(ekeVar.i, i22, false);
                        ekeVar.h = v0;
                        if (i21 == 0) {
                            editorAlert.k1.c(v0);
                        }
                    }
                    editorAlert.B0(true);
                    return;
                }
                return;
            case 24:
                ple pleVar = (ple) this.b;
                boolean z3 = pleVar.b1 != null;
                pleVar.m1(i);
                if (z3 == (pleVar.b1 == null)) {
                    pleVar.V0();
                    pleVar.y1();
                }
                pleVar.A1();
                pleVar.O0[1].a(pleVar.b1 != null, true);
                pleVar.U0.n1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = nm.M(52.0f);
                int i23 = left - M2;
                qje qjeVar = pleVar.U0;
                if (i23 < 0) {
                    qjeVar.C0(i23, 0, null);
                    return;
                }
                int i24 = right + M2;
                if (i24 > qjeVar.getMeasuredWidth()) {
                    qje qjeVar2 = pleVar.U0;
                    qjeVar2.C0(i24 - qjeVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 25:
                a(i, view);
                return;
            case 26:
                ((uue) this.b).Q0(view);
                return;
            case 27:
                uue uueVar = ((que) this.b).z0;
                long j7 = uueVar.a;
                if (view instanceof cte) {
                    kt4.m(uueVar, j7, ((cte) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof rue) {
                        rue rueVar = (rue) view;
                        kt4.m(uueVar, j7, rueVar.Q, rueVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 28:
                nve nveVar = (nve) this.b;
                ArrayList arrayList11 = nveVar.a0;
                if (i < 0 || i >= arrayList11.size()) {
                    return;
                }
                kve kveVar = (kve) arrayList11.get(i);
                long j8 = kveVar.a;
                if (j8 != 0) {
                    nveVar.b0 = nveVar.b0 != j8 ? j8 : 0L;
                } else {
                    nveVar.c0 = kveVar.b.equals(nveVar.c0) ? null : kveVar.b;
                }
                nm.e0(nveVar.V, new x3f((byte) 1));
                nveVar.l(false);
                nveVar.n();
                return;
            default:
                g1f g1fVar = (g1f) this.b;
                of9 adapter2 = g1fVar.n.getAdapter();
                zcb zcbVar = g1fVar.w;
                if (adapter2 == zcbVar) {
                    rrcVar = (rrc) zcbVar.O.get(i);
                } else {
                    f1f f1fVar = g1fVar.s;
                    rrcVar = i < f1fVar.x ? (rrc) f1fVar.f.get(i) : null;
                }
                if (rrcVar != null) {
                    g1fVar.b(rrcVar.set, null);
                    return;
                }
                return;
        }
    }
}
