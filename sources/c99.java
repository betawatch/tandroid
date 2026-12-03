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
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c99 implements zb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c99(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        k6c k6cVar = (k6c) this.b;
        ArrayList arrayList = k6cVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        h6c h6cVar = (h6c) arrayList.get(i);
        long j = h6cVar.a;
        if (j != 0) {
            if (k6cVar.V == j) {
                j = 0;
            }
            k6cVar.V = j;
        } else {
            k6cVar.W = h6cVar.b.equals(k6cVar.W) ? null : h6cVar.b;
        }
        ol.e0(k6cVar.S, new y5c((byte) 0));
        k6cVar.l(false);
        k6cVar.n();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:170|(3:172|(1:174)|175)|176|(2:178|(5:180|(1:182)(1:224)|(1:184)|(1:223)(5:188|189|190|(1:192)(1:220)|193)|(5:200|201|202|203|(2:205|206)(1:207))(3:210|(3:212|(2:215|213)|216)(1:218)|217))(6:225|226|201|202|203|(0)(0)))|227|226|201|202|203|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    @Override // zb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        bec G;
        bec G2;
        bec G3;
        bec G4;
        j8b[] j8bVarArr;
        TLRPC.StickerSet stickerSet;
        tkb tkbVar;
        int intValue;
        int intValue2;
        int i2;
        aeb aebVar;
        CharSequence m;
        om[] omVarArr;
        ArrayList arrayList;
        od9 L;
        TLRPC.StickerSetCovered stickerSetCovered;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                q99 q99Var = (q99) this.b;
                p99 p99Var = q99Var.h0;
                if (p99Var == null || !(view instanceof o99)) {
                    return;
                }
                p99Var.k(q99Var, ((o99) view).e, false, false);
                return;
            case 1:
                ((v99) this.b).g0(view);
                return;
            case 2:
                ((oj9) this.b).d0(i, view);
                return;
            case 3:
                tu9 tu9Var = (tu9) this.b;
                if (i == 1) {
                    tu9Var.d0(2131745700, new CharSequence[]{"480p", "360p"}, new yf8((byte) 24));
                    return;
                }
                if (i == 2) {
                    tu9Var.d0(2131745710, new CharSequence[]{of6.M0(2131745709, null), of6.M0(2131745707, null), of6.M0(2131745708, null)}, new yf8((byte) 25));
                    return;
                }
                if (i == 3) {
                    tu9Var.d0(2131745703, new CharSequence[]{"30 FPS", "60 FPS"}, new yf8((byte) 26));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        fn0 fn0Var = kod.h;
                        fn0Var.a();
                        boolean z = !fn0Var.d;
                        synchronized (fn0Var) {
                            fn0Var.d = z;
                            fn0Var.c = true;
                            fn0Var.b = true;
                            lha.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((ly0) tu9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = tu9.d;
                    if (b >= 3) {
                        tu9Var.d0(2131745711, charSequenceArr, new yf8((byte) 27));
                        return;
                    } else {
                        charSequenceArr[b] = tu9.b0(iArr[b]);
                        b++;
                    }
                }
            case 4:
                m7a m7aVar = (m7a) this.b;
                bec G5 = m7aVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((k09) view).x(true, true);
                        m7aVar.R1 = (TLObject) G5.H;
                        m7aVar.U0(true);
                        m7aVar.Z1.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                r7a r7aVar = (r7a) this.b;
                a61 a61Var = r7aVar.T1;
                HashSet hashSet = r7aVar.Q1;
                kfc kfcVar = r7aVar.X1;
                if (kfcVar == null || (G = kfcVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((a15) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((a15) view).c(true, true);
                        G.e = true;
                    }
                    a61Var.setEnabled(hashSet.size() > 0);
                    a61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 6:
                ((u7a) this.b).U0(i, view);
                return;
            case 7:
                ((SessionsActivity) this.b).l0(i);
                return;
            case 8:
                yj5 yj5Var = (yj5) view;
                yja yjaVar = ((vja) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) gw6.d0(yjaVar.a).j1.get(i);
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
                if (yj5Var.F) {
                    yjaVar.N0(j2, yj5Var);
                    return;
                }
                tL_dialog.id = j2;
                yjaVar.J0(null, tL_dialog);
                boolean z2 = yjaVar.L1.h(j2) >= 0;
                if (yj5Var.x) {
                    yj5Var.w.a(z2, true);
                    return;
                }
                return;
            case 9:
                spa spaVar = (spa) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= ih6.g()) {
                    return;
                }
                spaVar.n1.a(spa.y0(i5));
                spaVar.dismiss();
                return;
            case 10:
                nwa nwaVar = (nwa) this.b;
                bec G6 = nwaVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    yg7.s1(nwaVar.a).F3(nwaVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 11:
                ((e5b) this.b).M0(i);
                return;
            case 12:
                q4b q4bVar = (q4b) this.b;
                kfc kfcVar2 = q4bVar.S1;
                if (kfcVar2 == null || (G2 = kfcVar2.G(i - 1)) == null) {
                    return;
                }
                kfc kfcVar3 = q4bVar.S1;
                if (G2.d == -1) {
                    q4bVar.T1 = !q4bVar.T1;
                    kfcVar3.O(true);
                    q4bVar.j1.A0(0, ol.M(200.0f), j63.g);
                    return;
                }
                if (G2.I(r4b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = ol.X(q4bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = q4bVar.Q1.id;
                        b3b v = b3b.v(q4bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        qy4 qy4Var = new qy4((Object) q4bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!yg7.s1(i6).h5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                b3b.d0(context, null);
                                return;
                            } else {
                                b3b.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!d21.b() && aj0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = yg7.s1(i6).o1(j4);
                            j5 j5Var = new j5();
                            j5Var.b = "inapp";
                            j5Var.a = tL_starsGiftOption.store_product;
                            aj0.h().o(Arrays.asList(j5Var.a()), new eh(v, qy4Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = yg7.s1(i6).o1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = ux0.u(b3b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new ss8(v, qy4Var, tL_inputInvoiceStars, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                u4b u4bVar = (u4b) this.b;
                kfc kfcVar4 = u4bVar.V1;
                if (kfcVar4 == null || (G3 = kfcVar4.G(i - 1)) == null) {
                    return;
                }
                kfc kfcVar5 = u4bVar.V1;
                if (G3.d == -1) {
                    u4bVar.W1 = !u4bVar.W1;
                    kfcVar5.O(true);
                    return;
                } else {
                    if (G3.I(r4b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = ol.X(u4bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.H1;
                        }
                        if (X2 != null) {
                            b3b.v(u4bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new le7(u4bVar, G3, (byte) 14), u4bVar.T1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 14:
                v4b v4bVar = (v4b) this.b;
                kfc kfcVar6 = v4bVar.P1;
                if (kfcVar6 == null || (G4 = kfcVar6.G(i - 1)) == null) {
                    return;
                }
                kfc kfcVar7 = v4bVar.P1;
                if (G4.d == -1) {
                    v4bVar.Q1 = !v4bVar.Q1;
                    kfcVar7.O(true);
                    v4bVar.j1.A0(0, ol.M(300.0f), null);
                    return;
                } else {
                    if (G4.I(r4b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = ol.X(v4bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.H1;
                        }
                        if (X3 != null) {
                            b3b.v(v4bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new le7(v4bVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                o7b o7bVar = (o7b) this.b;
                ArrayList arrayList2 = o7bVar.O;
                ArrayList arrayList3 = o7bVar.P;
                t6b t6bVar = o7bVar.X;
                int i7 = t6bVar.J;
                if (i >= i7 && i <= t6bVar.K) {
                    l7b l7bVar = (l7b) o7bVar.z0.get(i - i7);
                    bb7 bb7Var = new bb7(o7bVar.b, l7bVar.b, true);
                    bb7Var.f0 = l7bVar;
                    o7bVar.presentFragment(bb7Var);
                    return;
                }
                int i8 = t6bVar.V;
                if (i >= i8 && i <= t6bVar.W) {
                    ((h7b) o7bVar.R.get(i - i8)).b(o7bVar);
                    return;
                }
                int i9 = t6bVar.S;
                if (i >= i9 && i <= t6bVar.T) {
                    ((h7b) arrayList3.get(i - i9)).b(o7bVar);
                    return;
                }
                int i10 = t6bVar.Y;
                if (i >= i10 && i <= t6bVar.Z) {
                    ((h7b) o7bVar.Q.get(i - i10)).b(o7bVar);
                    return;
                }
                if (i == t6bVar.a0) {
                    int size = arrayList2.size() - arrayList3.size();
                    int i11 = o7bVar.X.a0;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    t6b t6bVar2 = o7bVar.X;
                    if (t6bVar2 != null) {
                        t6bVar2.E();
                        o7bVar.T.setItemAnimator(o7bVar.Y);
                        o7bVar.X.p(i11 + 1, size);
                        o7bVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                m8b m8bVar = (m8b) this.b;
                if (i < 1 || (j8bVarArr = m8bVar.g3) == null) {
                    return;
                }
                j8b j8bVar = j8bVarArr[i - 1];
                int M = ol.M(64.0f);
                if (m8bVar.getMeasuredWidth() - view.getRight() < M) {
                    m8bVar.A0(M - (m8bVar.getMeasuredWidth() - view.getRight()), 0, j63.h);
                } else if (view.getLeft() < M) {
                    m8bVar.A0(-(M - view.getLeft()), 0, j63.h);
                }
                pic picVar = m8bVar.v3;
                if (picVar != null) {
                    picVar.a(j8bVar);
                    return;
                }
                return;
            case 17:
                mab mabVar = (mab) this.b;
                if (view instanceof gab) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mabVar.I1;
                    e eVar = mabVar.B1;
                    rtb rtbVar = mabVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof bw1)) {
                            rab.a(tL_messages_stickerSet, eVar, rtbVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, rtbVar, context2);
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        z00.s(null, 2131744505, arrayList4, R.drawable.menu_sticker_add, arrayList6);
                        arrayList5.add(0);
                        arrayList4.add(of6.M0(2131744512, null));
                        arrayList6.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList5.add(1);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        rtb rtbVar2 = rtbVar;
                        uh uhVar = new uh(m8Var, arrayList5, tL_messages_stickerSet, eVar, rtbVar2);
                        int i12 = 0;
                        while (i12 < arrayList4.size()) {
                            rtb rtbVar3 = rtbVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList6.get(i12)).intValue(), (CharSequence) arrayList4.get(i12), false, rtbVar3);
                            rtbVar2 = rtbVar3;
                            c.setTag(Integer.valueOf(i12));
                            c.setOnClickListener(uhVar);
                            i12++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        m8Var.c = (short) 100;
                        m8Var.g = true;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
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
                if (mabVar.H1) {
                    return;
                }
                if (mabVar.M1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) mabVar.j1.f.get(i);
                    if (stickerSetCovered2 != null) {
                        mabVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered2.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new mab(mabVar.D1, mabVar.B1, tL_inputStickerSetID, null, null, mabVar.H0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList7 = mabVar.O1;
                if (arrayList7 != null) {
                    if (i < 0 || i >= arrayList7.size()) {
                        return;
                    }
                    vca vcaVar = (vca) mabVar.O1.get(i);
                    mabVar.K1 = vcaVar;
                    if (vcaVar.c) {
                        TextView textView = mabVar.w1;
                        textView.setText(sx3.m(vcaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        mabVar.v1.l(cr5.g(mabVar.K1.a), null, null, null, null, mabVar.K1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mabVar.s1.getLayoutParams();
                        layoutParams.topMargin = mabVar.U1;
                        mabVar.s1.setLayoutParams(layoutParams);
                        mabVar.s1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(mabVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mabVar.I1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                mabVar.J1 = mabVar.I1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < mabVar.J1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = mabVar.J1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = mabVar.w1;
                                textView2.setText(sx3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = mabVar.w1;
                String str2 = (String) gw6.d0(mabVar.a).d0.f(mabVar.J1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(sx3.m(str2, mabVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = mabVar.I1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !oy2.e().n(view)) {
                    mabVar.v1.getImageReceiver().b0(cr5.b(mabVar.J1), null, cr5.c(pe4.x(mabVar.J1.thumbs, 90, false, null, false), mabVar.J1), null, "webp", mabVar.I1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) mabVar.s1.getLayoutParams();
                    layoutParams2.topMargin = mabVar.U1;
                    mabVar.s1.setLayoutParams(layoutParams2);
                    mabVar.s1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(mabVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 18:
                vkb vkbVar = (vkb) this.b;
                String str3 = ((ukb) view).a;
                if (!vkbVar.s || (tkbVar = vkbVar.c) == null || !(tkbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (vkbVar.W != null) {
                    intValue = ((Spanned) vkbVar.c.getFieldText()).getSpanStart(vkbVar.W);
                    intValue2 = ((Spanned) vkbVar.c.getFieldText()).getSpanEnd(vkbVar.W);
                } else {
                    Integer num = vkbVar.b0;
                    if (num == null || vkbVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = vkbVar.c0.intValue();
                    vkbVar.c0 = null;
                    vkbVar.b0 = null;
                }
                Editable editText = vkbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (vkbVar.W != null) {
                    if (vkbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) vkbVar.c.getFieldText()).removeSpan(vkbVar.W);
                    }
                    vkbVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = vkbVar.c.getEditField() != null ? vkbVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(ol.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = sx3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = dm.e(vkbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(s87.U(e));
                                spannableString.setSpan(e == null ? new om(parseLong, fontMetricsInt2) : new om(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((omVarArr = (om[]) editText.getSpans(i14, i15, om.class)) != null && omVarArr.length > 0)) {
                            i2 = 3;
                            vkbVar.performHapticFeedback(i2, 1);
                            sx3.a(str3);
                            vkbVar.s = false;
                            vkbVar.w = true;
                            vkbVar.J = (byte) 0;
                            aebVar = vkbVar.d;
                            if (aebVar != null) {
                                aebVar.invalidate();
                                return;
                            }
                            return;
                        }
                        px3[] px3VarArr = (px3[]) editText.getSpans(i14, i15, px3.class);
                        if (px3VarArr != null) {
                            for (px3 px3Var : px3VarArr) {
                                editText.removeSpan(px3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        vkbVar.performHapticFeedback(i2, 1);
                        sx3.a(str3);
                        vkbVar.s = false;
                        vkbVar.w = true;
                        vkbVar.J = (byte) 0;
                        aebVar = vkbVar.d;
                        if (aebVar != null) {
                        }
                    }
                }
                i2 = i3;
                vkbVar.performHapticFeedback(i2, 1);
                sx3.a(str3);
                vkbVar.s = false;
                vkbVar.w = true;
                vkbVar.J = (byte) 0;
                aebVar = vkbVar.d;
                if (aebVar != null) {
                }
                break;
            case 19:
                ((onb) this.b).E0(i);
                return;
            case 20:
                kfc kfcVar8 = ((nnb) this.b).T1;
                if (kfcVar8 != null) {
                    kfcVar8.G(i - 1);
                    return;
                }
                return;
            case 21:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    rc9 adapter = editorAlert.i1.getAdapter();
                    c0 c0Var = editorAlert.n1;
                    if (adapter == c0Var) {
                        int i17 = i - 1;
                        ArrayList arrayList8 = c0Var.d;
                        themeEditorView.e = (i17 < 0 || i17 >= arrayList8.size()) ? null : (ArrayList) arrayList8.get(i17);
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
                        wub wubVar = (wub) themeEditorView.e.get(i19);
                        int i20 = wubVar.e;
                        if (i20 == wtb.Ee) {
                            rn2 rn2Var = themeEditorView.m;
                            ky0 i21 = np8.i((Activity) rn2Var.c, false, 1, null);
                            i21.O = of6.M0(2131752080, null);
                            i21.P = true;
                            CharSequence[] charSequenceArr2 = {of6.M0(2131752070, null), of6.M0(2131745371, null), of6.M0(2131745378, null), of6.M0(2131751557, null)};
                            o30 o30Var = new o30(rn2Var, (byte) 5);
                            i21.L = charSequenceArr2;
                            i21.M = null;
                            i21.K = o30Var;
                            i21.show();
                            return;
                        }
                        int w0 = wtb.w0(wubVar.i, i20, false);
                        wubVar.h = w0;
                        if (i19 == 0) {
                            editorAlert.h1.c(w0);
                        }
                    }
                    editorAlert.A0(true);
                    return;
                }
                return;
            case 22:
                mwb mwbVar = (mwb) this.b;
                boolean z3 = mwbVar.Y0 != null;
                mwbVar.e1(i);
                if (z3 == (mwbVar.Y0 == null)) {
                    mwbVar.N0();
                    mwbVar.q1();
                }
                mwbVar.s1();
                mwbVar.L0[1].a(mwbVar.Y0 != null, true);
                mwbVar.R0.m1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = ol.M(52.0f);
                int i22 = left - M2;
                mub mubVar = mwbVar.R0;
                if (i22 < 0) {
                    mubVar.A0(i22, 0, null);
                    return;
                }
                int i23 = right + M2;
                if (i23 > mubVar.getMeasuredWidth()) {
                    mub mubVar2 = mwbVar.R0;
                    mubVar2.A0(i23 - mubVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 23:
                z2c z2cVar = (z2c) this.b;
                int i24 = z2cVar.I;
                HashSet hashSet2 = z2cVar.x;
                if (view instanceof ug5) {
                    ug5 ug5Var = (ug5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) ug5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        ug5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        ug5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && z2cVar.w != -1 && z2cVar.n.getVisibility() == 0) {
                        z2cVar.w = -1;
                        z2cVar.n.animate().setListener(null).cancel();
                        z2cVar.n.animate().translationY(i24).setDuration(200L).setListener(new v2c(z2cVar, b)).start();
                        lc9 lc9Var = z2cVar.s.getVisibility() == 0 ? z2cVar.b : z2cVar.a;
                        lc9Var.i1(false);
                        int M0 = ((u86) lc9Var.getLayoutManager()).M0();
                        if ((M0 == lc9Var.getAdapter().b() - 1 || (M0 == lc9Var.getAdapter().b() - 2 && lc9Var == z2cVar.a)) && (L = lc9Var.L(M0)) != null) {
                            int bottom = L.a.getBottom();
                            if (M0 == z2cVar.d.c - 2) {
                                bottom += ol.M(12.0f);
                            }
                            if (lc9Var.getMeasuredHeight() - bottom <= i24) {
                                lc9Var.setTranslationY(-(lc9Var.getMeasuredHeight() - bottom));
                                lc9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        z2cVar.a.setPadding(0, 0, 0, 0);
                        z2cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && z2cVar.n.getVisibility() == 8 && z2cVar.w != 1) {
                        z2cVar.w = 1;
                        z2cVar.n.setVisibility(0);
                        z2cVar.n.setTranslationY(i24);
                        z2cVar.n.animate().setListener(null).cancel();
                        z2cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new v2c(z2cVar, b2)).start();
                        z2cVar.a.setPadding(0, 0, 0, i24 - ol.M(12.0f));
                        z2cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        z2cVar.c.setText(of6.a0("LeaveChats", null, 2131748742, of6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    lc9 lc9Var2 = z2cVar.s.getVisibility() == 0 ? z2cVar.b : z2cVar.a;
                    int height = lc9Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        lc9Var2.A0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ((q5c) this.b).I0(view);
                return;
            case 25:
                q5c q5cVar = ((m5c) this.b).w0;
                long j6 = q5cVar.a;
                if (view instanceof y3c) {
                    jr4.n(q5cVar, j6, ((y3c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof n5c) {
                        n5c n5cVar = (n5c) view;
                        jr4.n(q5cVar, j6, n5cVar.O, n5cVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 26:
                a(i, view);
                return;
            case 27:
                acc accVar = (acc) this.b;
                rc9 adapter2 = accVar.n.getAdapter();
                tab tabVar = accVar.w;
                if (adapter2 == tabVar) {
                    stickerSetCovered = (TLRPC.StickerSetCovered) tabVar.L.get(i);
                } else {
                    zbc zbcVar = accVar.s;
                    stickerSetCovered = i < zbcVar.x ? (TLRPC.StickerSetCovered) zbcVar.f.get(i) : null;
                }
                if (stickerSetCovered != null) {
                    accVar.b(stickerSetCovered.set, null);
                    return;
                }
                return;
            case 28:
                ((TwoStepVerificationActivity) this.b).k0(i);
                return;
            default:
                ((WallpapersListActivity) this.b).D0(i);
                return;
        }
    }
}
