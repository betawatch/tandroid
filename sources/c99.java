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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c99 implements qg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c99(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        ci9 N;
        eve eveVar = (eve) this.b;
        int i2 = eveVar.L;
        HashSet hashSet = eveVar.x;
        if (view instanceof sj5) {
            sj5 sj5Var = (sj5) view;
            bxb bxbVar = (bxb) sj5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(bxbVar.id));
            long j = bxbVar.id;
            byte b = 0;
            byte b2 = 1;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                sj5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                sj5Var.c(true, true);
            }
            if (hashSet.isEmpty() && eveVar.w != -1 && eveVar.n.getVisibility() == 0) {
                eveVar.w = -1;
                eveVar.n.animate().setListener(null).cancel();
                eveVar.n.animate().translationY(i2).setDuration(200L).setListener(new bve(eveVar, b)).start();
                ch9 ch9Var = eveVar.s.getVisibility() == 0 ? eveVar.b : eveVar.a;
                ch9Var.j1(false);
                int M0 = ((xb6) ch9Var.getLayoutManager()).M0();
                if ((M0 == ch9Var.getAdapter().b() - 1 || (M0 == ch9Var.getAdapter().b() - 2 && ch9Var == eveVar.a)) && (N = ch9Var.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == eveVar.d.c - 2) {
                        bottom += nm.M(12.0f);
                    }
                    if (ch9Var.getMeasuredHeight() - bottom <= i2) {
                        ch9Var.setTranslationY(-(ch9Var.getMeasuredHeight() - bottom));
                        ch9Var.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                eveVar.a.setPadding(0, 0, 0, 0);
                eveVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && eveVar.n.getVisibility() == 8 && eveVar.w != 1) {
                eveVar.w = 1;
                eveVar.n.setVisibility(0);
                eveVar.n.setTranslationY(i2);
                eveVar.n.animate().setListener(null).cancel();
                eveVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new bve(eveVar, b2)).start();
                eveVar.a.setPadding(0, 0, 0, i2 - nm.M(12.0f));
                eveVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                eveVar.c.setText(fj6.a0("LeaveChats", null, 2131748635, fj6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (hashSet.isEmpty()) {
                return;
            }
            ch9 ch9Var2 = eveVar.s.getVisibility() == 0 ? eveVar.b : eveVar.a;
            int height = ch9Var2.getHeight() - view.getBottom();
            if (height < i2) {
                ch9Var2.C0(0, i2 - height, null);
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
    @Override // qg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, View view) {
        TLRPC.Document document;
        z99 z99Var;
        sd9 sd9Var;
        v6f G;
        v6f G2;
        v6f G3;
        v6f G4;
        jcb[] jcbVarArr;
        TLRPC.StickerSet stickerSet;
        kpb kpbVar;
        int intValue;
        int intValue2;
        int i2;
        c3b c3bVar;
        CharSequence m;
        nn[] nnVarArr;
        ArrayList arrayList;
        juc jucVar;
        byte b = 5;
        int i3 = 3;
        int i4 = 0;
        switch (this.a) {
            case 0:
                y99 y99Var = (y99) this.b;
                if (!(view instanceof g99) || (document = ((g99) view).e) == null) {
                    return;
                }
                long j = document.id;
                if (j != 0) {
                    ba9 ba9Var = y99Var.a;
                    if (ba9Var.d != null) {
                        if (!ba9Var.getUserConfig().p() && ((z99Var = ba9Var.h) == null || !z99Var.L.contains(Long.valueOf(j)))) {
                            pa9 pa9Var = ba9Var.d;
                            pa9Var.getClass();
                            pa9Var.d1(0, fj6.M0(2131746006, null), fj6.M0(2131746004, null));
                            pa9Var.i0();
                            return;
                        }
                        pa9 pa9Var2 = ba9Var.d;
                        pa9Var2.getClass();
                        String str = "c:" + j;
                        HashMap hashMap = pa9Var2.N;
                        if (!hashMap.containsKey(str)) {
                            cn l = cn.l(pa9Var2.b, 2, document);
                            l.b(pa9Var2);
                            hashMap.put(str, l);
                        }
                        if (!str.startsWith("c:")) {
                            str = str.replace("️", "");
                        }
                        ArrayList arrayList2 = pa9Var2.M;
                        int indexOf = arrayList2.indexOf(str);
                        if (indexOf >= 0) {
                            arrayList2.remove(indexOf);
                        } else {
                            if (arrayList2.size() >= 6) {
                                arrayList2.remove(0);
                            }
                            arrayList2.add(str);
                        }
                        pa9Var2.c();
                        pa9Var2.i0();
                        z99 z99Var2 = ba9Var.h;
                        if (z99Var2 != null) {
                            ArrayList a = z99Var2.a();
                            a.remove(Long.valueOf(j));
                            a.add(0, Long.valueOf(j));
                            while (a.size() > 21) {
                                sh4.v(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i5 = 0; i5 < a.size(); i5++) {
                                if (i5 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i5));
                            }
                            mk7.w1(z99Var2.a).d4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            z99Var2.N = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vd9 vd9Var = (vd9) this.b;
                ArrayList arrayList3 = vd9Var.n;
                int d = vd9Var.f.d(i);
                if (d == 0) {
                    ud9 ud9Var = vd9Var.I;
                    if (ud9Var != null) {
                        ud9Var.e(dc7.G1(((cic) arrayList3.get(i)).peer_id), (cic) arrayList3.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (sd9Var = vd9Var.K) == null) {
                    return;
                }
                sd9Var.d(vd9Var.M);
                return;
            case 2:
                ne9 ne9Var = (ne9) this.b;
                me9 me9Var = ne9Var.k0;
                if (me9Var == null || !(view instanceof le9)) {
                    return;
                }
                me9Var.B(ne9Var, ((le9) view).e, false, false);
                return;
            case 3:
                ((re9) this.b).o0(view);
                return;
            case 4:
                ((zn9) this.b).l0(i, view);
                return;
            case 5:
                jz9 jz9Var = (jz9) this.b;
                if (i == 1) {
                    jz9Var.i0(2131745514, new CharSequence[]{"480p", "360p"}, new yu9((byte) 3));
                    return;
                }
                if (i == 2) {
                    jz9Var.i0(2131745524, new CharSequence[]{fj6.M0(2131745523, null), fj6.M0(2131745521, null), fj6.M0(2131745522, null)}, new yu9((byte) 4));
                    return;
                }
                if (i == 3) {
                    jz9Var.i0(2131745517, new CharSequence[]{"30 FPS", "60 FPS"}, new yu9((byte) 5));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        io0 io0Var = djg.f;
                        boolean z = !io0Var.a();
                        synchronized (io0Var) {
                            io0Var.b = z;
                            io0Var.a = true;
                            ama.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((t40) jz9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = jz9.d;
                    if (i4 >= 3) {
                        jz9Var.i0(2131745525, charSequenceArr, new yu9((byte) 6));
                        return;
                    } else {
                        charSequenceArr[i4] = jz9.h0(iArr[i4]);
                        i4++;
                    }
                }
            case 6:
                yba ybaVar = (yba) this.b;
                v6f G5 = ybaVar.c2.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof k2d) || (obj instanceof bxb)) {
                        ((l59) view).v(true, true);
                        ybaVar.U1 = (TLObject) G5.H;
                        ybaVar.V0(true);
                        ybaVar.c2.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                dca dcaVar = (dca) this.b;
                w61 w61Var = dcaVar.W1;
                HashSet hashSet = dcaVar.T1;
                f8f f8fVar = dcaVar.a2;
                if (f8fVar == null || (G = f8fVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof voc) {
                    voc vocVar = (voc) obj2;
                    int i6 = vocVar.msg_id;
                    long j2 = i6 == 0 ? vocVar.saved_id : i6;
                    if (hashSet.contains(Long.valueOf(j2))) {
                        hashSet.remove(Long.valueOf(j2));
                        ((q45) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j2));
                        ((q45) view).c(true, true);
                        G.e = true;
                    }
                    w61Var.setEnabled(hashSet.size() > 0);
                    w61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 8:
                ((gca) this.b).V0(i, view);
                return;
            case 9:
                ((SessionsActivity) this.b).t0(i);
                return;
            case 10:
                um5 um5Var = (um5) view;
                noa noaVar = ((koa) this.b).O;
                mvc mvcVar = (mvc) zz6.e0(noaVar.a).m1.get(i);
                q0c q0cVar = new q0c();
                ukc ukcVar = mvcVar.peer;
                long j3 = ukcVar.user_id;
                if (j3 != 0) {
                    r7 = j3;
                } else {
                    long j4 = ukcVar.channel_id;
                    if (j4 == 0) {
                        j4 = ukcVar.chat_id;
                        break;
                    }
                    r7 = -j4;
                }
                if (um5Var.I) {
                    noaVar.O0(r7, um5Var);
                    return;
                }
                q0cVar.id = r7;
                noaVar.K0(null, q0cVar);
                boolean z2 = noaVar.O1.h(r7) >= 0;
                if (um5Var.x) {
                    um5Var.w.a(z2, true);
                    return;
                }
                return;
            case 11:
                kta ktaVar = (kta) this.b;
                int i7 = i - 1;
                if (i7 < 0 || i7 >= zk6.g()) {
                    return;
                }
                ktaVar.q1.a(kta.z0(i7));
                ktaVar.dismiss();
                return;
            case 12:
                r0b r0bVar = (r0b) this.b;
                v6f G6 = r0bVar.R1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof k2d) {
                    mk7.w1(r0bVar.a).L3(r0bVar.i1, (k2d) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 13:
                ((l9b) this.b).U0(i);
                return;
            case 14:
                w8b w8bVar = (w8b) this.b;
                f8f f8fVar2 = w8bVar.V1;
                if (f8fVar2 == null || (G2 = f8fVar2.G(i - 1)) == null) {
                    return;
                }
                f8f f8fVar3 = w8bVar.V1;
                if (G2.d == -1) {
                    w8bVar.W1 = !w8bVar.W1;
                    f8fVar3.O(true);
                    w8bVar.m1.C0(0, nm.M(200.0f), i63.g);
                    return;
                }
                if (G2.J(x8b.class) && (G2.H instanceof dtc)) {
                    Context X = nm.X(w8bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.N1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j5 = w8bVar.T1.id;
                        h7b v = h7b.v(w8bVar.a, false);
                        dtc dtcVar = (dtc) G2.H;
                        b15 b15Var = new b15((Object) w8bVar, (Object) G2, j5, (byte) 6);
                        int i8 = v.a;
                        if (!mk7.w1(i8).n5()) {
                            e R = LaunchActivity.R();
                            if (R == null || R.getContext() == null) {
                                h7b.d0(context, null);
                                return;
                            } else {
                                h7b.d0(R.getContext(), R.getResourceProvider());
                                return;
                            }
                        }
                        if (!z21.b() && ck0.h().j()) {
                            jbc jbcVar = new jbc();
                            jbcVar.stars = dtcVar.stars;
                            jbcVar.currency = dtcVar.currency;
                            jbcVar.amount = dtcVar.amount;
                            jbcVar.user_id = mk7.w1(i8).s1(j5);
                            r75 r75Var = new r75();
                            r75Var.b = "inapp";
                            r75Var.a = dtcVar.store_product;
                            ck0.h().o(Arrays.asList(r75Var.a()), new qi(v, b15Var, jbcVar, dtcVar, context));
                            return;
                        }
                        jbc jbcVar2 = new jbc();
                        jbcVar2.stars = dtcVar.stars;
                        jbcVar2.amount = dtcVar.amount;
                        jbcVar2.currency = dtcVar.currency;
                        jbcVar2.user_id = mk7.w1(i8).s1(j5);
                        q7c q7cVar = new q7c();
                        q7cVar.purpose = jbcVar2;
                        n8e n8eVar = new n8e();
                        JSONObject u = ny0.u(h7b.F(), false);
                        if (u != null) {
                            d0c d0cVar = new d0c();
                            n8eVar.theme_params = d0cVar;
                            d0cVar.data = u.toString();
                        }
                        n8eVar.invoice = q7cVar;
                        ConnectionsManager.getInstance(i8).sendRequest(n8eVar, new pc8((Object) v, (Object) b15Var, (Object) q7cVar, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                a9b a9bVar = (a9b) this.b;
                f8f f8fVar4 = a9bVar.Y1;
                if (f8fVar4 == null || (G3 = f8fVar4.G(i - 1)) == null) {
                    return;
                }
                f8f f8fVar5 = a9bVar.Y1;
                if (G3.d == -1) {
                    a9bVar.Z1 = !a9bVar.Z1;
                    f8fVar5.O(true);
                    return;
                } else {
                    if (G3.J(x8b.class) && (G3.H instanceof mtc)) {
                        Activity X2 = nm.X(a9bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.N1;
                        }
                        if (X2 != null) {
                            h7b.v(a9bVar.a, false).d(X2, (mtc) G3.H, new fh7(a9bVar, G3, (byte) 16), a9bVar.W1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                b9b b9bVar = (b9b) this.b;
                f8f f8fVar6 = b9bVar.S1;
                if (f8fVar6 == null || (G4 = f8fVar6.G(i - 1)) == null) {
                    return;
                }
                f8f f8fVar7 = b9bVar.S1;
                if (G4.d == -1) {
                    b9bVar.T1 = !b9bVar.T1;
                    f8fVar7.O(true);
                    b9bVar.m1.C0(0, nm.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(x8b.class) && (G4.H instanceof mtc)) {
                        Activity X3 = nm.X(b9bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.N1;
                        }
                        if (X3 != null) {
                            h7b.v(b9bVar.a, false).d(X3, (mtc) G4.H, new fh7(b9bVar, G4, (byte) 17), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 17:
                sbb sbbVar = (sbb) this.b;
                ArrayList arrayList4 = sbbVar.R;
                ArrayList arrayList5 = sbbVar.S;
                yab yabVar = sbbVar.a0;
                int i9 = yabVar.M;
                if (i >= i9 && i <= yabVar.N) {
                    qbb qbbVar = (qbb) sbbVar.C0.get(i - i9);
                    je7 je7Var = new je7(sbbVar.b, qbbVar.b, true);
                    je7Var.i0 = qbbVar;
                    sbbVar.presentFragment(je7Var);
                    return;
                }
                int i10 = yabVar.Y;
                if (i >= i10 && i <= yabVar.Z) {
                    ((mbb) sbbVar.U.get(i - i10)).b(sbbVar);
                    return;
                }
                int i11 = yabVar.V;
                if (i >= i11 && i <= yabVar.W) {
                    ((mbb) arrayList5.get(i - i11)).b(sbbVar);
                    return;
                }
                int i12 = yabVar.b0;
                if (i >= i12 && i <= yabVar.c0) {
                    ((mbb) sbbVar.T.get(i - i12)).b(sbbVar);
                    return;
                }
                if (i == yabVar.d0) {
                    int size = arrayList4.size() - arrayList5.size();
                    int i13 = sbbVar.a0.d0;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    yab yabVar2 = sbbVar.a0;
                    if (yabVar2 != null) {
                        yabVar2.E();
                        sbbVar.W.setItemAnimator(sbbVar.b0);
                        sbbVar.a0.p(i13 + 1, size);
                        sbbVar.a0.s(i13);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                mcb mcbVar = (mcb) this.b;
                if (i < 1 || (jcbVarArr = mcbVar.j3) == null) {
                    return;
                }
                jcb jcbVar = jcbVarArr[i - 1];
                int M = nm.M(64.0f);
                if (mcbVar.getMeasuredWidth() - view.getRight() < M) {
                    mcbVar.C0(M - (mcbVar.getMeasuredWidth() - view.getRight()), 0, i63.h);
                } else if (view.getLeft() < M) {
                    mcbVar.C0(-(M - view.getLeft()), 0, i63.h);
                }
                ubf ubfVar = mcbVar.y3;
                if (ubfVar != null) {
                    ubfVar.a(jcbVar);
                    return;
                }
                return;
            case 19:
                meb mebVar = (meb) this.b;
                if (view instanceof geb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.L1;
                    e eVar = mebVar.E1;
                    ule uleVar = mebVar.K0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof yv1)) {
                            qeb.a(tL_messages_stickerSet, eVar, uleVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, uleVar, context2);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        h50.t(null, 2131744282, arrayList6, R.drawable.menu_sticker_add, arrayList8);
                        arrayList7.add(0);
                        arrayList6.add(fj6.M0(2131744289, null));
                        arrayList8.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList7.add(1);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        yi yiVar = new yi(m8Var, arrayList7, tL_messages_stickerSet, eVar, uleVar);
                        int i14 = 0;
                        while (i14 < arrayList6.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList8.get(i14)).intValue(), (CharSequence) arrayList6.get(i14), false, uleVar);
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
                if (mebVar.K1) {
                    return;
                }
                if (mebVar.P1 != null) {
                    juc jucVar2 = (juc) mebVar.m1.f.get(i);
                    if (jucVar2 != null) {
                        mebVar.dismiss();
                        wac wacVar = new wac();
                        TLRPC.StickerSet stickerSet2 = jucVar2.set;
                        wacVar.access_hash = stickerSet2.access_hash;
                        wacVar.id = stickerSet2.id;
                        new meb(mebVar.G1, mebVar.E1, wacVar, null, null, mebVar.K0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList9 = mebVar.R1;
                if (arrayList9 != null) {
                    if (i < 0 || i >= arrayList9.size()) {
                        return;
                    }
                    hha hhaVar = (hha) mebVar.R1.get(i);
                    mebVar.N1 = hhaVar;
                    if (hhaVar.c) {
                        TextView textView = mebVar.z1;
                        textView.setText(oz3.m(hhaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        mebVar.y1.l(au5.g(mebVar.N1.a), null, null, null, null, mebVar.N1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mebVar.v1.getLayoutParams();
                        layoutParams.topMargin = mebVar.X1;
                        mebVar.v1.setLayoutParams(layoutParams);
                        mebVar.v1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(mebVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mebVar.L1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                mebVar.M1 = mebVar.L1.documents.get(i);
                int i15 = 0;
                while (true) {
                    if (i15 < mebVar.M1.attributes.size()) {
                        u0c u0cVar = mebVar.M1.attributes.get(i15);
                        if (u0cVar instanceof a1c) {
                            String str2 = u0cVar.alt;
                            if (str2 != null && str2.length() > 0) {
                                TextView textView2 = mebVar.z1;
                                textView2.setText(oz3.m(u0cVar.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i15++;
                        }
                    }
                }
                TextView textView3 = mebVar.z1;
                String str3 = (String) zz6.e0(mebVar.a).g0.f(mebVar.M1.id);
                if (str3 == null) {
                    str3 = "";
                }
                textView3.setText(oz3.m(str3, mebVar.z1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = mebVar.L1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !oy2.e().n(view)) {
                    mebVar.y1.getImageReceiver().Z(au5.b(mebVar.M1), null, au5.c(pg4.y(mebVar.M1.thumbs, 90, false, null, false), mebVar.M1), null, "webp", mebVar.L1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) mebVar.v1.getLayoutParams();
                    layoutParams2.topMargin = mebVar.X1;
                    mebVar.v1.setLayoutParams(layoutParams2);
                    mebVar.v1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(mebVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 20:
                mpb mpbVar = (mpb) this.b;
                String str4 = ((lpb) view).a;
                if (!mpbVar.s || (kpbVar = mpbVar.c) == null || !(kpbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (mpbVar.c0 != null) {
                    intValue = ((Spanned) mpbVar.c.getFieldText()).getSpanStart(mpbVar.c0);
                    intValue2 = ((Spanned) mpbVar.c.getFieldText()).getSpanEnd(mpbVar.c0);
                } else {
                    Integer num = mpbVar.e0;
                    if (num == null || mpbVar.f0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = mpbVar.f0.intValue();
                    mpbVar.f0 = null;
                    mpbVar.e0 = null;
                }
                Editable editText = mpbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (mpbVar.c0 != null) {
                    if (mpbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) mpbVar.c.getFieldText()).removeSpan(mpbVar.c0);
                    }
                    mpbVar.c0 = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i16 = intValue2 - length;
                while (i16 >= 0) {
                    int i17 = i16 + length;
                    if (obj4.substring(i16, i17).equals(substring)) {
                        ?? fontMetricsInt = mpbVar.c.getEditField() != null ? mpbVar.c.getEditField().getPaint().getFontMetricsInt() : r12;
                        if (fontMetricsInt == 0) {
                            Paint paint = new Paint();
                            paint.setTextSize(nm.M(18.0f));
                            fontMetricsInt = paint.getFontMetricsInt();
                        }
                        if (str4 == null || !str4.startsWith("animated_")) {
                            m = oz3.m(str4, fontMetricsInt, true, r12, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str4.substring(9));
                                TLRPC.Document e = cn.e(mpbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(dc7.V(e));
                                spannableString.setSpan(e == null ? new nn(parseLong, (Paint.FontMetricsInt) fontMetricsInt) : new nn(e, (Paint.FontMetricsInt) fontMetricsInt), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((nnVarArr = (nn[]) editText.getSpans(i16, i17, nn.class)) != null && nnVarArr.length > 0)) {
                            i2 = 3;
                            mpbVar.performHapticFeedback(i2, 1);
                            oz3.a(str4);
                            mpbVar.s = false;
                            mpbVar.w = true;
                            mpbVar.M = (byte) 0;
                            c3bVar = mpbVar.d;
                            if (c3bVar != null) {
                                c3bVar.invalidate();
                                return;
                            }
                            return;
                        }
                        lz3[] lz3VarArr = (lz3[]) editText.getSpans(i16, i17, lz3.class);
                        if (lz3VarArr != null) {
                            for (lz3 lz3Var : lz3VarArr) {
                                editText.removeSpan(lz3Var);
                            }
                        }
                        editText.replace(i16, i17, "");
                        editText.insert(i16, m);
                        i16 -= length;
                        i3 = 3;
                        r12 = null;
                    } else {
                        i2 = i3;
                        mpbVar.performHapticFeedback(i2, 1);
                        oz3.a(str4);
                        mpbVar.s = false;
                        mpbVar.w = true;
                        mpbVar.M = (byte) 0;
                        c3bVar = mpbVar.d;
                        if (c3bVar != null) {
                        }
                    }
                }
                i2 = i3;
                mpbVar.performHapticFeedback(i2, 1);
                oz3.a(str4);
                mpbVar.s = false;
                mpbVar.w = true;
                mpbVar.M = (byte) 0;
                c3bVar = mpbVar.d;
                if (c3bVar != null) {
                }
                break;
            case 21:
                ((wfe) this.b).M0(i);
                return;
            case 22:
                f8f f8fVar8 = ((vfe) this.b).W1;
                if (f8fVar8 != null) {
                    f8fVar8.G(i - 1);
                    return;
                }
                return;
            case 23:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i18 = ThemeEditorView.EditorAlert.F1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    gh9 adapter = editorAlert.l1.getAdapter();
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
                        cne cneVar = (cne) themeEditorView.e.get(i21);
                        int i22 = cneVar.e;
                        if (i22 == yle.ye) {
                            vn2 vn2Var = themeEditorView.m;
                            dz0 j6 = nu8.j((Activity) vn2Var.c, false, 1, null);
                            j6.R = fj6.M0(2131752046, null);
                            j6.S = true;
                            CharSequence[] charSequenceArr2 = {fj6.M0(2131752036, null), fj6.M0(2131745179, null), fj6.M0(2131745186, null), fj6.M0(2131751523, null)};
                            s40 s40Var = new s40(vn2Var, b);
                            j6.O = charSequenceArr2;
                            j6.P = null;
                            j6.N = s40Var;
                            j6.show();
                            return;
                        }
                        int v0 = yle.v0(cneVar.i, i22, false);
                        cneVar.h = v0;
                        if (i21 == 0) {
                            editorAlert.k1.c(v0);
                        }
                    }
                    editorAlert.B0(true);
                    return;
                }
                return;
            case 24:
                ooe ooeVar = (ooe) this.b;
                boolean z3 = ooeVar.b1 != null;
                ooeVar.m1(i);
                if (z3 == (ooeVar.b1 == null)) {
                    ooeVar.V0();
                    ooeVar.z1();
                }
                ooeVar.B1();
                ooeVar.O0[1].a(ooeVar.b1 != null, true);
                ooeVar.U0.n1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = nm.M(52.0f);
                int i23 = left - M2;
                ome omeVar = ooeVar.U0;
                if (i23 < 0) {
                    omeVar.C0(i23, 0, null);
                    return;
                }
                int i24 = right + M2;
                if (i24 > omeVar.getMeasuredWidth()) {
                    ome omeVar2 = ooeVar.U0;
                    omeVar2.C0(i24 - omeVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 25:
                a(i, view);
                return;
            case 26:
                ((xxe) this.b).Q0(view);
                return;
            case 27:
                xxe xxeVar = ((txe) this.b).z0;
                long j7 = xxeVar.a;
                if (view instanceof fwe) {
                    lt4.m(xxeVar, j7, ((fwe) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof uxe) {
                        uxe uxeVar = (uxe) view;
                        lt4.m(xxeVar, j7, uxeVar.Q, uxeVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 28:
                rye ryeVar = (rye) this.b;
                ArrayList arrayList11 = ryeVar.a0;
                if (i < 0 || i >= arrayList11.size()) {
                    return;
                }
                oye oyeVar = (oye) arrayList11.get(i);
                long j8 = oyeVar.a;
                if (j8 != 0) {
                    ryeVar.b0 = ryeVar.b0 != j8 ? j8 : 0L;
                } else {
                    ryeVar.c0 = oyeVar.b.equals(ryeVar.c0) ? null : oyeVar.b;
                }
                nm.e0(ryeVar.V, new fye((byte) 0));
                ryeVar.l(false);
                ryeVar.n();
                return;
            default:
                y4f y4fVar = (y4f) this.b;
                gh9 adapter2 = y4fVar.n.getAdapter();
                seb sebVar = y4fVar.w;
                if (adapter2 == sebVar) {
                    jucVar = (juc) sebVar.O.get(i);
                } else {
                    x4f x4fVar = y4fVar.s;
                    jucVar = i < x4fVar.x ? (juc) x4fVar.f.get(i) : null;
                }
                if (jucVar != null) {
                    y4fVar.b(jucVar.set, null);
                    return;
                }
                return;
        }
    }
}
