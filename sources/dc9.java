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
import org.telegram.ui.Components.c0;
import org.telegram.ui.Components.d0;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc9 implements of9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        lac lacVar = (lac) this.b;
        ArrayList arrayList = lacVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        iac iacVar = (iac) arrayList.get(i);
        long j = iacVar.a;
        if (j != 0) {
            if (lacVar.V == j) {
                j = 0;
            }
            lacVar.V = j;
        } else {
            lacVar.W = iacVar.b.equals(lacVar.W) ? null : iacVar.b;
        }
        bm.e0(lacVar.S, new tic((byte) 1));
        lacVar.l(false);
        lacVar.n();
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        dgc dgcVar = (dgc) this.b;
        fg9 adapter = dgcVar.n.getAdapter();
        teb tebVar = dgcVar.w;
        if (adapter == tebVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) tebVar.L.get(i);
        } else {
            cgc cgcVar = dgcVar.s;
            stickerSetCovered = i < cgcVar.x ? (TLRPC.StickerSetCovered) cgcVar.f.get(i) : null;
        }
        if (stickerSetCovered != null) {
            dgcVar.b(stickerSetCovered.set, null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:159|(3:161|(1:163)|164)|165|(2:167|(5:169|(1:171)(1:213)|(1:173)|(1:212)(5:177|178|179|(1:181)(1:209)|182)|(5:189|190|191|192|(2:194|195)(1:196))(3:199|(3:201|(2:204|202)|205)(1:207)|206))(6:214|215|190|191|192|(0)(0)))|216|215|190|191|192|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        kc9 kc9Var;
        zhc G;
        zhc G2;
        zhc G3;
        zhc G4;
        kcb[] kcbVarArr;
        TLRPC.StickerSet stickerSet;
        sob sobVar;
        int intValue;
        int intValue2;
        int i2;
        bib bibVar;
        CharSequence m;
        bn[] bnVarArr;
        ArrayList arrayList;
        bh9 M;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                nc9 nc9Var = (nc9) this.b;
                ArrayList arrayList2 = nc9Var.n;
                int d = nc9Var.f.d(i);
                if (d == 0) {
                    mc9 mc9Var = nc9Var.F;
                    if (mc9Var != null) {
                        mc9Var.j(xa7.C1(((TLRPC.MessagePeerReaction) arrayList2.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList2.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (kc9Var = nc9Var.H) == null) {
                    return;
                }
                kc9Var.b(nc9Var.J);
                return;
            case 1:
                gd9 gd9Var = (gd9) this.b;
                fd9 fd9Var = gd9Var.h0;
                if (fd9Var == null || !(view instanceof ed9)) {
                    return;
                }
                fd9Var.m(gd9Var, ((ed9) view).e, false, false);
                return;
            case 2:
                ((ld9) this.b).h0(view);
                return;
            case 3:
                ((vm9) this.b).e0(i, view);
                return;
            case 4:
                fy9 fy9Var = (fy9) this.b;
                if (i == 1) {
                    fy9Var.b0(2131745625, new CharSequence[]{"480p", "360p"}, new fd8((byte) 29));
                    return;
                }
                if (i == 2) {
                    fy9Var.b0(2131745635, new CharSequence[]{fi6.M0(2131745634, null), fi6.M0(2131745632, null), fi6.M0(2131745633, null)}, new dy9((byte) 0));
                    return;
                }
                if (i == 3) {
                    fy9Var.b0(2131745628, new CharSequence[]{"30 FPS", "60 FPS"}, new dy9((byte) 1));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        rn0 rn0Var = isd.f;
                        boolean z = !rn0Var.a();
                        synchronized (rn0Var) {
                            rn0Var.b = z;
                            rn0Var.a = true;
                            cla.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((z30) fy9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = fy9.d;
                    if (b >= 3) {
                        fy9Var.b0(2131745636, charSequenceArr, new dy9((byte) 2));
                        return;
                    } else {
                        charSequenceArr[b] = fy9.a0(iArr[b]);
                        b++;
                    }
                }
            case 5:
                xaa xaaVar = (xaa) this.b;
                zhc G5 = xaaVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((d49) view).y(true, true);
                        xaaVar.R1 = (TLObject) G5.H;
                        xaaVar.U0(true);
                        xaaVar.Z1.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                cba cbaVar = (cba) this.b;
                o61 o61Var = cbaVar.T1;
                HashSet hashSet = cbaVar.Q1;
                kjc kjcVar = cbaVar.X1;
                if (kjcVar == null || (G = kjcVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((h35) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((h35) view).c(true, true);
                        G.e = true;
                    }
                    o61Var.setEnabled(hashSet.size() > 0);
                    o61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 7:
                ((fba) this.b).U0(i, view);
                return;
            case 8:
                ((SessionsActivity) this.b).m0(i);
                return;
            case 9:
                mm5 mm5Var = (mm5) view;
                qna qnaVar = ((nna) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) my6.d0(qnaVar.a).j1.get(i);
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
                if (mm5Var.F) {
                    qnaVar.N0(j2, mm5Var);
                    return;
                }
                tL_dialog.id = j2;
                qnaVar.J0(null, tL_dialog);
                boolean z2 = qnaVar.L1.h(j2) >= 0;
                if (mm5Var.x) {
                    mm5Var.w.a(z2, true);
                    return;
                }
                return;
            case 10:
                kta ktaVar = (kta) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= zj6.g()) {
                    return;
                }
                ktaVar.n1.a(kta.y0(i5));
                ktaVar.dismiss();
                return;
            case 11:
                k0b k0bVar = (k0b) this.b;
                zhc G6 = k0bVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    ij7.s1(k0bVar.a).H3(k0bVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 12:
                ((g9b) this.b).N0(i);
                return;
            case 13:
                q8b q8bVar = (q8b) this.b;
                kjc kjcVar2 = q8bVar.S1;
                if (kjcVar2 == null || (G2 = kjcVar2.G(i - 1)) == null) {
                    return;
                }
                kjc kjcVar3 = q8bVar.S1;
                if (G2.d == -1) {
                    q8bVar.T1 = !q8bVar.T1;
                    kjcVar3.O(true);
                    q8bVar.j1.B0(0, bm.M(200.0f), f73.g);
                    return;
                }
                if (G2.J(r8b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = bm.X(q8bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.I1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = q8bVar.Q1.id;
                        a7b v = a7b.v(q8bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        wz4 wz4Var = new wz4((Object) q8bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!ij7.s1(i6).j5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                a7b.d0(context, null);
                                return;
                            } else {
                                a7b.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!o21.b() && mj0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = ij7.s1(i6).o1(j4);
                            s33 s33Var = new s33();
                            s33Var.b = "inapp";
                            s33Var.a = tL_starsGiftOption.store_product;
                            mj0.h().o(Arrays.asList(s33Var.a()), new rh(v, wz4Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = ij7.s1(i6).o1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = fy0.u(a7b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new ew8(v, wz4Var, tL_inputInvoiceStars, (byte) 21));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                v8b v8bVar = (v8b) this.b;
                kjc kjcVar4 = v8bVar.V1;
                if (kjcVar4 == null || (G3 = kjcVar4.G(i - 1)) == null) {
                    return;
                }
                kjc kjcVar5 = v8bVar.V1;
                if (G3.d == -1) {
                    v8bVar.W1 = !v8bVar.W1;
                    kjcVar5.O(true);
                    return;
                } else {
                    if (G3.J(r8b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = bm.X(v8bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.I1;
                        }
                        if (X2 != null) {
                            a7b.v(v8bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new yg7(v8bVar, G3, (byte) 14), v8bVar.T1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                w8b w8bVar = (w8b) this.b;
                kjc kjcVar6 = w8bVar.P1;
                if (kjcVar6 == null || (G4 = kjcVar6.G(i - 1)) == null) {
                    return;
                }
                kjc kjcVar7 = w8bVar.P1;
                if (G4.d == -1) {
                    w8bVar.Q1 = !w8bVar.Q1;
                    kjcVar7.O(true);
                    w8bVar.j1.B0(0, bm.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(r8b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = bm.X(w8bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.I1;
                        }
                        if (X3 != null) {
                            a7b.v(w8bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new yg7(w8bVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                pbb pbbVar = (pbb) this.b;
                ArrayList arrayList3 = pbbVar.O;
                ArrayList arrayList4 = pbbVar.P;
                uab uabVar = pbbVar.X;
                int i7 = uabVar.J;
                if (i >= i7 && i <= uabVar.K) {
                    mbb mbbVar = (mbb) pbbVar.z0.get(i - i7);
                    id7 id7Var = new id7(pbbVar.b, mbbVar.b, true);
                    id7Var.f0 = mbbVar;
                    pbbVar.presentFragment(id7Var);
                    return;
                }
                int i8 = uabVar.V;
                if (i >= i8 && i <= uabVar.W) {
                    ((ibb) pbbVar.R.get(i - i8)).b(pbbVar);
                    return;
                }
                int i9 = uabVar.S;
                if (i >= i9 && i <= uabVar.T) {
                    ((ibb) arrayList4.get(i - i9)).b(pbbVar);
                    return;
                }
                int i10 = uabVar.Y;
                if (i >= i10 && i <= uabVar.Z) {
                    ((ibb) pbbVar.Q.get(i - i10)).b(pbbVar);
                    return;
                }
                if (i == uabVar.a0) {
                    int size = arrayList3.size() - arrayList4.size();
                    int i11 = pbbVar.X.a0;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    uab uabVar2 = pbbVar.X;
                    if (uabVar2 != null) {
                        uabVar2.E();
                        pbbVar.T.setItemAnimator(pbbVar.Y);
                        pbbVar.X.p(i11 + 1, size);
                        pbbVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ncb ncbVar = (ncb) this.b;
                if (i < 1 || (kcbVarArr = ncbVar.h3) == null) {
                    return;
                }
                kcb kcbVar = kcbVarArr[i - 1];
                int M2 = bm.M(64.0f);
                if (ncbVar.getMeasuredWidth() - view.getRight() < M2) {
                    ncbVar.B0(M2 - (ncbVar.getMeasuredWidth() - view.getRight()), 0, f73.h);
                } else if (view.getLeft() < M2) {
                    ncbVar.B0(-(M2 - view.getLeft()), 0, f73.h);
                }
                qmc qmcVar = ncbVar.w3;
                if (qmcVar != null) {
                    qmcVar.a(kcbVar);
                    return;
                }
                return;
            case 18:
                meb mebVar = (meb) this.b;
                if (view instanceof geb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.I1;
                    e eVar = mebVar.B1;
                    rxb rxbVar = mebVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof gw1)) {
                            reb.a(tL_messages_stickerSet, eVar, rxbVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, rxbVar, context2);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        o40.t(null, 2131744422, arrayList5, R.drawable.menu_sticker_add, arrayList7);
                        arrayList6.add(0);
                        arrayList5.add(fi6.M0(2131744429, null));
                        arrayList7.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList6.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        rxb rxbVar2 = rxbVar;
                        hi hiVar = new hi(o8Var, arrayList6, tL_messages_stickerSet, eVar, rxbVar2);
                        int i12 = 0;
                        while (i12 < arrayList5.size()) {
                            rxb rxbVar3 = rxbVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, rxbVar3);
                            rxbVar2 = rxbVar3;
                            c.setTag(Integer.valueOf(i12));
                            c.setOnClickListener(hiVar);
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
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
                if (mebVar.H1) {
                    return;
                }
                if (mebVar.M1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) mebVar.j1.f.get(i);
                    if (stickerSetCovered != null) {
                        mebVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new meb(mebVar.D1, mebVar.B1, tL_inputStickerSetID, null, null, mebVar.H0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList8 = mebVar.O1;
                if (arrayList8 != null) {
                    if (i < 0 || i >= arrayList8.size()) {
                        return;
                    }
                    gga ggaVar = (gga) mebVar.O1.get(i);
                    mebVar.K1 = ggaVar;
                    if (ggaVar.c) {
                        TextView textView = mebVar.w1;
                        textView.setText(oy3.m(ggaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        mebVar.v1.l(qt5.g(mebVar.K1.a), null, null, null, null, mebVar.K1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mebVar.s1.getLayoutParams();
                        layoutParams.topMargin = mebVar.U1;
                        mebVar.s1.setLayoutParams(layoutParams);
                        mebVar.s1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(mebVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mebVar.I1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                mebVar.J1 = mebVar.I1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < mebVar.J1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = mebVar.J1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = mebVar.w1;
                                textView2.setText(oy3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = mebVar.w1;
                String str2 = (String) my6.d0(mebVar.a).d0.f(mebVar.J1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(oy3.m(str2, mebVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = mebVar.I1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !iz2.e().n(view)) {
                    mebVar.v1.getImageReceiver().b0(qt5.b(mebVar.J1), null, qt5.c(uf4.x(mebVar.J1.thumbs, 90, false, null, false), mebVar.J1), null, "webp", mebVar.I1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) mebVar.s1.getLayoutParams();
                    layoutParams2.topMargin = mebVar.U1;
                    mebVar.s1.setLayoutParams(layoutParams2);
                    mebVar.s1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(mebVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 19:
                uob uobVar = (uob) this.b;
                String str3 = ((tob) view).a;
                if (!uobVar.s || (sobVar = uobVar.c) == null || !(sobVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (uobVar.W != null) {
                    intValue = ((Spanned) uobVar.c.getFieldText()).getSpanStart(uobVar.W);
                    intValue2 = ((Spanned) uobVar.c.getFieldText()).getSpanEnd(uobVar.W);
                } else {
                    Integer num = uobVar.b0;
                    if (num == null || uobVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = uobVar.c0.intValue();
                    uobVar.c0 = null;
                    uobVar.b0 = null;
                }
                Editable editText = uobVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (uobVar.W != null) {
                    if (uobVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) uobVar.c.getFieldText()).removeSpan(uobVar.W);
                    }
                    uobVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = uobVar.c.getEditField() != null ? uobVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(bm.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = oy3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = qm.e(uobVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(xa7.U(e));
                                spannableString.setSpan(e == null ? new bn(parseLong, fontMetricsInt2) : new bn(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((bnVarArr = (bn[]) editText.getSpans(i14, i15, bn.class)) != null && bnVarArr.length > 0)) {
                            i2 = 3;
                            uobVar.performHapticFeedback(i2, 1);
                            oy3.a(str3);
                            uobVar.s = false;
                            uobVar.w = true;
                            uobVar.J = (byte) 0;
                            bibVar = uobVar.d;
                            if (bibVar != null) {
                                bibVar.invalidate();
                                return;
                            }
                            return;
                        }
                        ly3[] ly3VarArr = (ly3[]) editText.getSpans(i14, i15, ly3.class);
                        if (ly3VarArr != null) {
                            for (ly3 ly3Var : ly3VarArr) {
                                editText.removeSpan(ly3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        uobVar.performHapticFeedback(i2, 1);
                        oy3.a(str3);
                        uobVar.s = false;
                        uobVar.w = true;
                        uobVar.J = (byte) 0;
                        bibVar = uobVar.d;
                        if (bibVar != null) {
                        }
                    }
                }
                i2 = i3;
                uobVar.performHapticFeedback(i2, 1);
                oy3.a(str3);
                uobVar.s = false;
                uobVar.w = true;
                uobVar.J = (byte) 0;
                bibVar = uobVar.d;
                if (bibVar != null) {
                }
                break;
            case 20:
                ((nrb) this.b).F0(i);
                return;
            case 21:
                kjc kjcVar8 = ((mrb) this.b).T1;
                if (kjcVar8 != null) {
                    kjcVar8.G(i - 1);
                    return;
                }
                return;
            case 22:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    fg9 adapter = editorAlert.i1.getAdapter();
                    c0 c0Var = editorAlert.n1;
                    if (adapter == c0Var) {
                        int i17 = i - 1;
                        ArrayList arrayList9 = c0Var.d;
                        themeEditorView.e = (i17 < 0 || i17 >= arrayList9.size()) ? null : (ArrayList) arrayList9.get(i17);
                    } else {
                        d0 d0Var = editorAlert.o1;
                        int i18 = i - 1;
                        if (i18 < 0) {
                            d0Var.getClass();
                        } else if (i18 < d0Var.e.size()) {
                            arrayList = (ArrayList) d0Var.e.get(i18);
                            themeEditorView.e = arrayList;
                        }
                        arrayList = null;
                        themeEditorView.e = arrayList;
                    }
                    themeEditorView.f = i;
                    for (int i19 = 0; i19 < themeEditorView.e.size(); i19++) {
                        zyb zybVar = (zyb) themeEditorView.e.get(i19);
                        int i20 = zybVar.e;
                        if (i20 == vxb.ye) {
                            mo2 mo2Var = themeEditorView.m;
                            vy0 i21 = zs8.i((Activity) mo2Var.c, false, 1, null);
                            i21.O = fi6.M0(2131752082, null);
                            i21.P = true;
                            CharSequence[] charSequenceArr2 = {fi6.M0(2131752072, null), fi6.M0(2131745290, null), fi6.M0(2131745297, null), fi6.M0(2131751559, null)};
                            y30 y30Var = new y30(mo2Var, (byte) 5);
                            i21.L = charSequenceArr2;
                            i21.M = null;
                            i21.K = y30Var;
                            i21.show();
                            return;
                        }
                        int v0 = vxb.v0(zybVar.i, i20, false);
                        zybVar.h = v0;
                        if (i19 == 0) {
                            editorAlert.h1.c(v0);
                        }
                    }
                    editorAlert.A0(true);
                    return;
                }
                return;
            case 23:
                p0c p0cVar = (p0c) this.b;
                boolean z3 = p0cVar.Y0 != null;
                p0cVar.f1(i);
                if (z3 == (p0cVar.Y0 == null)) {
                    p0cVar.O0();
                    p0cVar.r1();
                }
                p0cVar.t1();
                p0cVar.L0[1].a(p0cVar.Y0 != null, true);
                p0cVar.R0.m1();
                int left = view.getLeft();
                int right = view.getRight();
                int M3 = bm.M(52.0f);
                int i22 = left - M3;
                lyb lybVar = p0cVar.R0;
                if (i22 < 0) {
                    lybVar.B0(i22, 0, null);
                    return;
                }
                int i23 = right + M3;
                if (i23 > lybVar.getMeasuredWidth()) {
                    lyb lybVar2 = p0cVar.R0;
                    lybVar2.B0(i23 - lybVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 24:
                c7c c7cVar = (c7c) this.b;
                int i24 = c7cVar.I;
                HashSet hashSet2 = c7cVar.x;
                if (view instanceof hj5) {
                    hj5 hj5Var = (hj5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) hj5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        hj5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        hj5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && c7cVar.w != -1 && c7cVar.n.getVisibility() == 0) {
                        c7cVar.w = -1;
                        c7cVar.n.animate().setListener(null).cancel();
                        c7cVar.n.animate().translationY(i24).setDuration(200L).setListener(new y6c(c7cVar, b)).start();
                        ag9 ag9Var = c7cVar.s.getVisibility() == 0 ? c7cVar.b : c7cVar.a;
                        ag9Var.i1(false);
                        int M0 = ((lb6) ag9Var.getLayoutManager()).M0();
                        if ((M0 == ag9Var.getAdapter().b() - 1 || (M0 == ag9Var.getAdapter().b() - 2 && ag9Var == c7cVar.a)) && (M = ag9Var.M(M0)) != null) {
                            int bottom = M.a.getBottom();
                            if (M0 == c7cVar.d.c - 2) {
                                bottom += bm.M(12.0f);
                            }
                            if (ag9Var.getMeasuredHeight() - bottom <= i24) {
                                ag9Var.setTranslationY(-(ag9Var.getMeasuredHeight() - bottom));
                                ag9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        c7cVar.a.setPadding(0, 0, 0, 0);
                        c7cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && c7cVar.n.getVisibility() == 8 && c7cVar.w != 1) {
                        c7cVar.w = 1;
                        c7cVar.n.setVisibility(0);
                        c7cVar.n.setTranslationY(i24);
                        c7cVar.n.animate().setListener(null).cancel();
                        c7cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new y6c(c7cVar, b2)).start();
                        c7cVar.a.setPadding(0, 0, 0, i24 - bm.M(12.0f));
                        c7cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        c7cVar.c.setText(fi6.a0("LeaveChats", null, 2131748717, fi6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    ag9 ag9Var2 = c7cVar.s.getVisibility() == 0 ? c7cVar.b : c7cVar.a;
                    int height = ag9Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        ag9Var2.B0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ((s9c) this.b).J0(view);
                return;
            case 26:
                s9c s9cVar = ((o9c) this.b).w0;
                long j6 = s9cVar.a;
                if (view instanceof b8c) {
                    ms4.m(s9cVar, j6, ((b8c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof p9c) {
                        p9c p9cVar = (p9c) view;
                        ms4.m(s9cVar, j6, p9cVar.N, p9cVar.getMessageId());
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
                ((TwoStepVerificationActivity) this.b).l0(i);
                return;
        }
    }
}
