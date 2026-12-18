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
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj9 implements pm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fj9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        fjc fjcVar = (fjc) this.b;
        ArrayList arrayList = fjcVar.a0;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        cjc cjcVar = (cjc) arrayList.get(i);
        long j = cjcVar.a;
        if (j != 0) {
            if (fjcVar.b0 == j) {
                j = 0;
            }
            fjcVar.b0 = j;
        } else {
            fjcVar.c0 = cjcVar.b.equals(fjcVar.c0) ? null : cjcVar.b;
        }
        cm.e0(fjcVar.V, new trc((byte) 1));
        fjcVar.l(false);
        fjcVar.n();
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        epc epcVar = (epc) this.b;
        gn9 adapter = epcVar.n.getAdapter();
        smb smbVar = epcVar.w;
        if (adapter == smbVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) smbVar.O.get(i);
        } else {
            dpc dpcVar = epcVar.s;
            stickerSetCovered = i < dpcVar.x ? (TLRPC.StickerSetCovered) dpcVar.f.get(i) : null;
        }
        if (stickerSetCovered != null) {
            epcVar.b(stickerSetCovered.set, null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:159|(3:161|(1:163)|164)|165|(2:167|(5:169|(1:171)(1:213)|(1:173)|(1:212)(5:177|178|179|(1:181)(1:209)|182)|(5:189|190|191|192|(2:194|195)(1:196))(3:199|(3:201|(2:204|202)|205)(1:207)|206))(6:214|215|190|191|192|(0)(0)))|216|215|190|191|192|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    @Override // pm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        mj9 mj9Var;
        zqc G;
        zqc G2;
        zqc G3;
        zqc G4;
        ikb[] ikbVarArr;
        TLRPC.StickerSet stickerSet;
        exb exbVar;
        int intValue;
        int intValue2;
        int i2;
        ylb ylbVar;
        CharSequence m;
        cn[] cnVarArr;
        ArrayList arrayList;
        co9 N;
        byte b = 5;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b2 = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                pj9 pj9Var = (pj9) this.b;
                ArrayList arrayList2 = pj9Var.n;
                int d = pj9Var.f.d(i);
                if (d == 0) {
                    oj9 oj9Var = pj9Var.I;
                    if (oj9Var != null) {
                        oj9Var.h(ug7.C1(((TLRPC.MessagePeerReaction) arrayList2.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList2.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (mj9Var = pj9Var.K) == null) {
                    return;
                }
                mj9Var.c(pj9Var.M);
                return;
            case 1:
                hk9 hk9Var = (hk9) this.b;
                gk9 gk9Var = hk9Var.k0;
                if (gk9Var == null || !(view instanceof fk9)) {
                    return;
                }
                gk9Var.z(hk9Var, ((fk9) view).e, false, false);
                return;
            case 2:
                ((mk9) this.b).n0(view);
                return;
            case 3:
                ((au9) this.b).k0(i, view);
                return;
            case 4:
                s5a s5aVar = (s5a) this.b;
                if (i == 1) {
                    s5aVar.h0(2131745589, new CharSequence[]{"480p", "360p"}, new xt9((byte) 4));
                    return;
                }
                if (i == 2) {
                    s5aVar.h0(2131745599, new CharSequence[]{on6.M0(2131745598, null), on6.M0(2131745596, null), on6.M0(2131745597, null)}, new xt9((byte) 5));
                    return;
                }
                if (i == 3) {
                    s5aVar.h0(2131745592, new CharSequence[]{"30 FPS", "60 FPS"}, new xt9((byte) 6));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        io0 io0Var = d3e.f;
                        boolean z = !io0Var.a();
                        synchronized (io0Var) {
                            io0Var.b = z;
                            io0Var.a = true;
                            gta.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((j40) s5aVar.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = s5a.d;
                    if (b2 >= 3) {
                        s5aVar.h0(2131745600, charSequenceArr, new xt9((byte) 7));
                        return;
                    } else {
                        charSequenceArr[b2] = s5a.g0(iArr[b2]);
                        b2++;
                    }
                }
            case 5:
                wia wiaVar = (wia) this.b;
                zqc G5 = wiaVar.c2.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((cb9) view).w(true, true);
                        wiaVar.U1 = (TLObject) G5.H;
                        wiaVar.U0(true);
                        wiaVar.c2.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                bja bjaVar = (bja) this.b;
                f71 f71Var = bjaVar.W1;
                HashSet hashSet = bjaVar.T1;
                ksc kscVar = bjaVar.a2;
                if (kscVar == null || (G = kscVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((o75) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((o75) view).c(true, true);
                        G.e = true;
                    }
                    f71Var.setEnabled(hashSet.size() > 0);
                    f71Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 7:
                ((eja) this.b).U0(i, view);
                return;
            case 8:
                ((SessionsActivity) this.b).s0(i);
                return;
            case 9:
                jr5 jr5Var = (jr5) view;
                tva tvaVar = ((qva) this.b).O;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) l47.d0(tvaVar.a).m1.get(i);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                TLRPC.Peer peer = tL_topPeer.peer;
                long j2 = peer.user_id;
                if (j2 == 0) {
                    long j3 = peer.channel_id;
                    if (j3 == 0) {
                        j3 = peer.chat_id;
                        if (j3 == 0) {
                            j2 = 0;
                        }
                    }
                    j2 = -j3;
                }
                if (jr5Var.I) {
                    tvaVar.N0(j2, jr5Var);
                    return;
                }
                tL_dialog.id = j2;
                tvaVar.J0(null, tL_dialog);
                boolean z2 = tvaVar.O1.h(j2) >= 0;
                if (jr5Var.x) {
                    jr5Var.w.a(z2, true);
                    return;
                }
                return;
            case 10:
                j1b j1bVar = (j1b) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= jp6.g()) {
                    return;
                }
                j1bVar.q1.a(j1b.x0(i5));
                j1bVar.dismiss();
                return;
            case 11:
                j8b j8bVar = (j8b) this.b;
                zqc G6 = j8bVar.R1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    ep7.s1(j8bVar.a).H3(j8bVar.i1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 12:
                ((fhb) this.b).U0(i);
                return;
            case 13:
                qgb qgbVar = (qgb) this.b;
                ksc kscVar2 = qgbVar.V1;
                if (kscVar2 == null || (G2 = kscVar2.G(i - 1)) == null) {
                    return;
                }
                ksc kscVar3 = qgbVar.V1;
                if (G2.d == -1) {
                    qgbVar.W1 = !qgbVar.W1;
                    kscVar3.O(true);
                    qgbVar.m1.C0(0, cm.M(200.0f), i83.g);
                    return;
                }
                if (G2.J(rgb.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = cm.X(qgbVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.L1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = qgbVar.T1.id;
                        afb v = afb.v(qgbVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        c45 c45Var = new c45((Object) qgbVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!ep7.s1(i6).j5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                afb.d0(context, null);
                                return;
                            } else {
                                afb.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!g31.b() && yj0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = ep7.s1(i6).o1(j4);
                            pa5 pa5Var = new pa5();
                            pa5Var.c = "inapp";
                            pa5Var.b = tL_starsGiftOption.store_product;
                            yj0.h().o(Arrays.asList(pa5Var.a()), new sh(v, c45Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = ep7.s1(i6).o1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = ty0.u(afb.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new nh8((Object) v, (Object) c45Var, (Object) tL_inputInvoiceStars, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ugb ugbVar = (ugb) this.b;
                ksc kscVar4 = ugbVar.Y1;
                if (kscVar4 == null || (G3 = kscVar4.G(i - 1)) == null) {
                    return;
                }
                ksc kscVar5 = ugbVar.Y1;
                if (G3.d == -1) {
                    ugbVar.Z1 = !ugbVar.Z1;
                    kscVar5.O(true);
                    return;
                } else {
                    if (G3.J(rgb.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = cm.X(ugbVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.L1;
                        }
                        if (X2 != null) {
                            afb.v(ugbVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new tm7(ugbVar, G3, (byte) 14), ugbVar.W1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                vgb vgbVar = (vgb) this.b;
                ksc kscVar6 = vgbVar.S1;
                if (kscVar6 == null || (G4 = kscVar6.G(i - 1)) == null) {
                    return;
                }
                ksc kscVar7 = vgbVar.S1;
                if (G4.d == -1) {
                    vgbVar.T1 = !vgbVar.T1;
                    kscVar7.O(true);
                    vgbVar.m1.C0(0, cm.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(rgb.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = cm.X(vgbVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.L1;
                        }
                        if (X3 != null) {
                            afb.v(vgbVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new tm7(vgbVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                njb njbVar = (njb) this.b;
                ArrayList arrayList3 = njbVar.R;
                ArrayList arrayList4 = njbVar.S;
                tib tibVar = njbVar.a0;
                int i7 = tibVar.M;
                if (i >= i7 && i <= tibVar.N) {
                    ljb ljbVar = (ljb) njbVar.C0.get(i - i7);
                    ej7 ej7Var = new ej7(njbVar.b, ljbVar.b, true);
                    ej7Var.i0 = ljbVar;
                    njbVar.presentFragment(ej7Var);
                    return;
                }
                int i8 = tibVar.Y;
                if (i >= i8 && i <= tibVar.Z) {
                    ((hjb) njbVar.U.get(i - i8)).b(njbVar);
                    return;
                }
                int i9 = tibVar.V;
                if (i >= i9 && i <= tibVar.W) {
                    ((hjb) arrayList4.get(i - i9)).b(njbVar);
                    return;
                }
                int i10 = tibVar.b0;
                if (i >= i10 && i <= tibVar.c0) {
                    ((hjb) njbVar.T.get(i - i10)).b(njbVar);
                    return;
                }
                if (i == tibVar.d0) {
                    int size = arrayList3.size() - arrayList4.size();
                    int i11 = njbVar.a0.d0;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    tib tibVar2 = njbVar.a0;
                    if (tibVar2 != null) {
                        tibVar2.E();
                        njbVar.W.setItemAnimator(njbVar.b0);
                        njbVar.a0.p(i11 + 1, size);
                        njbVar.a0.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                lkb lkbVar = (lkb) this.b;
                if (i < 1 || (ikbVarArr = lkbVar.k3) == null) {
                    return;
                }
                ikb ikbVar = ikbVarArr[i - 1];
                int M = cm.M(64.0f);
                if (lkbVar.getMeasuredWidth() - view.getRight() < M) {
                    lkbVar.C0(M - (lkbVar.getMeasuredWidth() - view.getRight()), 0, i83.h);
                } else if (view.getLeft() < M) {
                    lkbVar.C0(-(M - view.getLeft()), 0, i83.h);
                }
                yvc yvcVar = lkbVar.z3;
                if (yvcVar != null) {
                    yvcVar.a(ikbVar);
                    return;
                }
                return;
            case 18:
                lmb lmbVar = (lmb) this.b;
                if (view instanceof fmb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = lmbVar.L1;
                    e eVar = lmbVar.E1;
                    f6c f6cVar = lmbVar.K0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof zw1)) {
                            qmb.a(tL_messages_stickerSet, eVar, f6cVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, f6cVar, context2);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        y40.t(null, 2131744386, arrayList5, R.drawable.menu_sticker_add, arrayList7);
                        arrayList6.add(0);
                        arrayList5.add(on6.M0(2131744393, null));
                        arrayList7.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList6.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        f6c f6cVar2 = f6cVar;
                        ii iiVar = new ii(o8Var, arrayList6, tL_messages_stickerSet, eVar, f6cVar2);
                        int i12 = 0;
                        while (i12 < arrayList5.size()) {
                            f6c f6cVar3 = f6cVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, f6cVar3);
                            f6cVar2 = f6cVar3;
                            c.setTag(Integer.valueOf(i12));
                            c.setOnClickListener(iiVar);
                            i12++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        o8Var.c = (short) 100;
                        o8Var.g = true;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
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
                if (lmbVar.K1) {
                    return;
                }
                if (lmbVar.P1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) lmbVar.m1.f.get(i);
                    if (stickerSetCovered != null) {
                        lmbVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new lmb(lmbVar.G1, lmbVar.E1, tL_inputStickerSetID, null, null, lmbVar.K0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList8 = lmbVar.R1;
                if (arrayList8 != null) {
                    if (i < 0 || i >= arrayList8.size()) {
                        return;
                    }
                    goa goaVar = (goa) lmbVar.R1.get(i);
                    lmbVar.N1 = goaVar;
                    if (goaVar.c) {
                        TextView textView = lmbVar.z1;
                        textView.setText(m14.m(goaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        lmbVar.y1.l(qy5.g(lmbVar.N1.a), null, null, null, null, lmbVar.N1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lmbVar.v1.getLayoutParams();
                        layoutParams.topMargin = lmbVar.X1;
                        lmbVar.v1.setLayoutParams(layoutParams);
                        lmbVar.v1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lmbVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = lmbVar.L1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                lmbVar.M1 = lmbVar.L1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < lmbVar.M1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = lmbVar.M1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = lmbVar.z1;
                                textView2.setText(m14.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = lmbVar.z1;
                String str2 = (String) l47.d0(lmbVar.a).g0.f(lmbVar.M1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(m14.m(str2, lmbVar.z1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = lmbVar.L1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !n03.e().n(view)) {
                    lmbVar.y1.getImageReceiver().a0(qy5.b(lmbVar.M1), null, qy5.c(kj4.x(lmbVar.M1.thumbs, 90, false, null, false), lmbVar.M1), null, "webp", lmbVar.L1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lmbVar.v1.getLayoutParams();
                    layoutParams2.topMargin = lmbVar.X1;
                    lmbVar.v1.setLayoutParams(layoutParams2);
                    lmbVar.v1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(lmbVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 19:
                gxb gxbVar = (gxb) this.b;
                String str3 = ((fxb) view).a;
                if (!gxbVar.s || (exbVar = gxbVar.c) == null || !(exbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (gxbVar.c0 != null) {
                    intValue = ((Spanned) gxbVar.c.getFieldText()).getSpanStart(gxbVar.c0);
                    intValue2 = ((Spanned) gxbVar.c.getFieldText()).getSpanEnd(gxbVar.c0);
                } else {
                    Integer num = gxbVar.e0;
                    if (num == null || gxbVar.f0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = gxbVar.f0.intValue();
                    gxbVar.f0 = null;
                    gxbVar.e0 = null;
                }
                Editable editText = gxbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (gxbVar.c0 != null) {
                    if (gxbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) gxbVar.c.getFieldText()).removeSpan(gxbVar.c0);
                    }
                    gxbVar.c0 = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = gxbVar.c.getEditField() != null ? gxbVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(cm.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = m14.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = rm.e(gxbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(ug7.U(e));
                                spannableString.setSpan(e == null ? new cn(parseLong, fontMetricsInt2) : new cn(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((cnVarArr = (cn[]) editText.getSpans(i14, i15, cn.class)) != null && cnVarArr.length > 0)) {
                            i2 = 3;
                            gxbVar.performHapticFeedback(i2, 1);
                            m14.a(str3);
                            gxbVar.s = false;
                            gxbVar.w = true;
                            gxbVar.M = (byte) 0;
                            ylbVar = gxbVar.d;
                            if (ylbVar != null) {
                                ylbVar.invalidate();
                                return;
                            }
                            return;
                        }
                        j14[] j14VarArr = (j14[]) editText.getSpans(i14, i15, j14.class);
                        if (j14VarArr != null) {
                            for (j14 j14Var : j14VarArr) {
                                editText.removeSpan(j14Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        gxbVar.performHapticFeedback(i2, 1);
                        m14.a(str3);
                        gxbVar.s = false;
                        gxbVar.w = true;
                        gxbVar.M = (byte) 0;
                        ylbVar = gxbVar.d;
                        if (ylbVar != null) {
                        }
                    }
                }
                i2 = i3;
                gxbVar.performHapticFeedback(i2, 1);
                m14.a(str3);
                gxbVar.s = false;
                gxbVar.w = true;
                gxbVar.M = (byte) 0;
                ylbVar = gxbVar.d;
                if (ylbVar != null) {
                }
                break;
            case 20:
                ((c0c) this.b).M0(i);
                return;
            case 21:
                ksc kscVar8 = ((b0c) this.b).W1;
                if (kscVar8 != null) {
                    kscVar8.G(i - 1);
                    return;
                }
                return;
            case 22:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.F1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    gn9 adapter = editorAlert.l1.getAdapter();
                    d0 d0Var = editorAlert.q1;
                    if (adapter == d0Var) {
                        int i17 = i - 1;
                        ArrayList arrayList9 = d0Var.d;
                        themeEditorView.e = (i17 < 0 || i17 >= arrayList9.size()) ? null : (ArrayList) arrayList9.get(i17);
                    } else {
                        e0 e0Var = editorAlert.r1;
                        int i18 = i - 1;
                        if (i18 < 0) {
                            e0Var.getClass();
                        } else if (i18 < e0Var.e.size()) {
                            arrayList = (ArrayList) e0Var.e.get(i18);
                            themeEditorView.e = arrayList;
                        }
                        arrayList = null;
                        themeEditorView.e = arrayList;
                    }
                    themeEditorView.f = i;
                    for (int i19 = 0; i19 < themeEditorView.e.size(); i19++) {
                        o7c o7cVar = (o7c) themeEditorView.e.get(i19);
                        int i20 = o7cVar.e;
                        if (i20 == j6c.ye) {
                            pp2 pp2Var = themeEditorView.m;
                            jz0 i21 = wz8.i((Activity) pp2Var.c, false, 1, null);
                            i21.R = on6.M0(2131752082, null);
                            i21.S = true;
                            CharSequence[] charSequenceArr2 = {on6.M0(2131752072, null), on6.M0(2131745254, null), on6.M0(2131745261, null), on6.M0(2131751559, null)};
                            i40 i40Var = new i40(pp2Var, b);
                            i21.O = charSequenceArr2;
                            i21.P = null;
                            i21.N = i40Var;
                            i21.show();
                            return;
                        }
                        int v0 = j6c.v0(o7cVar.i, i20, false);
                        o7cVar.h = v0;
                        if (i19 == 0) {
                            editorAlert.k1.c(v0);
                        }
                    }
                    editorAlert.A0(true);
                    return;
                }
                return;
            case 23:
                f9c f9cVar = (f9c) this.b;
                boolean z3 = f9cVar.b1 != null;
                f9cVar.m1(i);
                if (z3 == (f9cVar.b1 == null)) {
                    f9cVar.V0();
                    f9cVar.y1();
                }
                f9cVar.A1();
                f9cVar.O0[1].a(f9cVar.b1 != null, true);
                f9cVar.U0.m1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = cm.M(52.0f);
                int i22 = left - M2;
                a7c a7cVar = f9cVar.U0;
                if (i22 < 0) {
                    a7cVar.C0(i22, 0, null);
                    return;
                }
                int i23 = right + M2;
                if (i23 > a7cVar.getMeasuredWidth()) {
                    a7c a7cVar2 = f9cVar.U0;
                    a7cVar2.C0(i23 - a7cVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 24:
                ufc ufcVar = (ufc) this.b;
                int i24 = ufcVar.L;
                HashSet hashSet2 = ufcVar.x;
                if (view instanceof fo5) {
                    fo5 fo5Var = (fo5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) fo5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        fo5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        fo5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && ufcVar.w != -1 && ufcVar.n.getVisibility() == 0) {
                        ufcVar.w = -1;
                        ufcVar.n.animate().setListener(null).cancel();
                        ufcVar.n.animate().translationY(i24).setDuration(200L).setListener(new qfc(ufcVar, b2)).start();
                        bn9 bn9Var = ufcVar.s.getVisibility() == 0 ? ufcVar.b : ufcVar.a;
                        bn9Var.i1(false);
                        int M0 = ((ug6) bn9Var.getLayoutManager()).M0();
                        if ((M0 == bn9Var.getAdapter().b() - 1 || (M0 == bn9Var.getAdapter().b() - 2 && bn9Var == ufcVar.a)) && (N = bn9Var.N(M0)) != null) {
                            int bottom = N.a.getBottom();
                            if (M0 == ufcVar.d.c - 2) {
                                bottom += cm.M(12.0f);
                            }
                            if (bn9Var.getMeasuredHeight() - bottom <= i24) {
                                bn9Var.setTranslationY(-(bn9Var.getMeasuredHeight() - bottom));
                                bn9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        ufcVar.a.setPadding(0, 0, 0, 0);
                        ufcVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && ufcVar.n.getVisibility() == 8 && ufcVar.w != 1) {
                        ufcVar.w = 1;
                        ufcVar.n.setVisibility(0);
                        ufcVar.n.setTranslationY(i24);
                        ufcVar.n.animate().setListener(null).cancel();
                        ufcVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new qfc(ufcVar, b3)).start();
                        ufcVar.a.setPadding(0, 0, 0, i24 - cm.M(12.0f));
                        ufcVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        ufcVar.c.setText(on6.a0("LeaveChats", null, 2131748681, on6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    bn9 bn9Var2 = ufcVar.s.getVisibility() == 0 ? ufcVar.b : ufcVar.a;
                    int height = bn9Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        bn9Var2.C0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ((lic) this.b).Q0(view);
                return;
            case 26:
                lic licVar = ((hic) this.b).z0;
                long j6 = licVar.a;
                if (view instanceof tgc) {
                    lw4.m(licVar, j6, ((tgc) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof iic) {
                        iic iicVar = (iic) view;
                        lw4.m(licVar, j6, iicVar.Q, iicVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 27:
                a(i, view);
                return;
            case 28:
                b(i, view);
                return;
            default:
                ((TwoStepVerificationActivity) this.b).r0(i);
                return;
        }
    }
}
