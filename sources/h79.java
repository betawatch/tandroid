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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h79 implements fa9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        l4c l4cVar = (l4c) this.b;
        ArrayList arrayList = l4cVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        i4c i4cVar = (i4c) arrayList.get(i);
        long j = i4cVar.a;
        if (j != 0) {
            if (l4cVar.V == j) {
                j = 0;
            }
            l4cVar.V = j;
        } else {
            l4cVar.W = i4cVar.b.equals(l4cVar.W) ? null : i4cVar.b;
        }
        hl.e0(l4cVar.S, new z3c((byte) 0));
        l4cVar.l(false);
        l4cVar.n();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:170|(3:172|(1:174)|175)|176|(2:178|(5:180|(1:182)(1:224)|(1:184)|(1:223)(5:188|189|190|(1:192)(1:220)|193)|(5:200|201|202|203|(2:205|206)(1:207))(3:210|(3:212|(2:215|213)|216)(1:218)|217))(6:225|226|201|202|203|(0)(0)))|227|226|201|202|203|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    @Override // fa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        acc G;
        acc G2;
        acc G3;
        acc G4;
        l6b[] l6bVarArr;
        TLRPC.StickerSet stickerSet;
        vib vibVar;
        int intValue;
        int intValue2;
        int i2;
        ecb ecbVar;
        CharSequence m;
        hm[] hmVarArr;
        ArrayList arrayList;
        ub9 L;
        TLRPC.StickerSetCovered stickerSetCovered;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                w79 w79Var = (w79) this.b;
                v79 v79Var = w79Var.h0;
                if (v79Var == null || !(view instanceof u79)) {
                    return;
                }
                v79Var.a(w79Var, ((u79) view).e, false, false);
                return;
            case 1:
                ((b89) this.b).f0(view);
                return;
            case 2:
                ((vh9) this.b).c0(i, view);
                return;
            case 3:
                bt9 bt9Var = (bt9) this.b;
                if (i == 1) {
                    bt9Var.c0(2131745705, new CharSequence[]{"480p", "360p"}, new vd8((byte) 25));
                    return;
                }
                if (i == 2) {
                    bt9Var.c0(2131745715, new CharSequence[]{xd6.M0(2131745714, null), xd6.M0(2131745712, null), xd6.M0(2131745713, null)}, new vd8((byte) 26));
                    return;
                }
                if (i == 3) {
                    bt9Var.c0(2131745708, new CharSequence[]{"30 FPS", "60 FPS"}, new vd8((byte) 27));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        im0 im0Var = gmd.h;
                        im0Var.a();
                        boolean z = !im0Var.e;
                        synchronized (im0Var) {
                            im0Var.e = z;
                            im0Var.d = true;
                            im0Var.c = true;
                            sfa.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((ox0) bt9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = bt9.d;
                    if (b >= 3) {
                        bt9Var.c0(2131745716, charSequenceArr, new vd8((byte) 28));
                        return;
                    } else {
                        charSequenceArr[b] = bt9.a0(iArr[b]);
                        b++;
                    }
                }
            case 4:
                u5a u5aVar = (u5a) this.b;
                acc G5 = u5aVar.d2.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((qy8) view).y(true, true);
                        u5aVar.V1 = (TLObject) G5.H;
                        u5aVar.a1(true);
                        u5aVar.d2.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                z5a z5aVar = (z5a) this.b;
                d51 d51Var = z5aVar.X1;
                HashSet hashSet = z5aVar.U1;
                jdc jdcVar = z5aVar.b2;
                if (jdcVar == null || (G = jdcVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((kz4) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((kz4) view).c(true, true);
                        G.e = true;
                    }
                    d51Var.setEnabled(hashSet.size() > 0);
                    d51Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 6:
                ((c6a) this.b).a1(i, view);
                return;
            case 7:
                ((SessionsActivity) this.b).k0(i);
                return;
            case 8:
                hi5 hi5Var = (hi5) view;
                dia diaVar = ((aia) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) qu6.d0(diaVar.a).j1.get(i);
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
                if (hi5Var.F) {
                    diaVar.T0(j2, hi5Var);
                    return;
                }
                tL_dialog.id = j2;
                diaVar.P0(null, tL_dialog);
                boolean z2 = diaVar.P1.h(j2) >= 0;
                if (hi5Var.x) {
                    hi5Var.w.a(z2, true);
                    return;
                }
                return;
            case 9:
                wna wnaVar = (wna) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= rf6.g()) {
                    return;
                }
                wnaVar.r1.a(wna.E0(i5));
                wnaVar.dismiss();
                return;
            case 10:
                qua quaVar = (qua) this.b;
                acc G6 = quaVar.S1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    ef7.s1(quaVar.a).G3(quaVar.i1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 11:
                ((h3b) this.b).L0(i);
                return;
            case 12:
                t2b t2bVar = (t2b) this.b;
                jdc jdcVar2 = t2bVar.W1;
                if (jdcVar2 == null || (G2 = jdcVar2.G(i - 1)) == null) {
                    return;
                }
                jdc jdcVar3 = t2bVar.W1;
                if (G2.d == -1) {
                    t2bVar.X1 = !t2bVar.X1;
                    jdcVar3.O(true);
                    t2bVar.n1.z0(0, hl.M(200.0f), v43.g);
                    return;
                }
                if (G2.H(u2b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = hl.X(t2bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = t2bVar.U1.id;
                        e1b v = e1b.v(t2bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        ax4 ax4Var = new ax4((Object) t2bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!ef7.s1(i6).i5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                e1b.d0(context, null);
                                return;
                            } else {
                                e1b.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!g11.b() && di0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = ef7.s1(i6).o1(j4);
                            if3 if3Var = new if3();
                            if3Var.b = "inapp";
                            if3Var.a = tL_starsGiftOption.store_product;
                            di0.h().o(Arrays.asList(if3Var.a()), new xg(v, ax4Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = ef7.s1(i6).o1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = xw0.u(e1b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new yq8(v, ax4Var, tL_inputInvoiceStars, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                x2b x2bVar = (x2b) this.b;
                jdc jdcVar4 = x2bVar.Z1;
                if (jdcVar4 == null || (G3 = jdcVar4.G(i - 1)) == null) {
                    return;
                }
                jdc jdcVar5 = x2bVar.Z1;
                if (G3.d == -1) {
                    x2bVar.a2 = !x2bVar.a2;
                    jdcVar5.O(true);
                    return;
                } else {
                    if (G3.H(u2b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = hl.X(x2bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.H1;
                        }
                        if (X2 != null) {
                            e1b.v(x2bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new sc7(x2bVar, G3, (byte) 14), x2bVar.X1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 14:
                y2b y2bVar = (y2b) this.b;
                jdc jdcVar6 = y2bVar.T1;
                if (jdcVar6 == null || (G4 = jdcVar6.G(i - 1)) == null) {
                    return;
                }
                jdc jdcVar7 = y2bVar.T1;
                if (G4.d == -1) {
                    y2bVar.U1 = !y2bVar.U1;
                    jdcVar7.O(true);
                    y2bVar.n1.z0(0, hl.M(300.0f), null);
                    return;
                } else {
                    if (G4.H(u2b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = hl.X(y2bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.H1;
                        }
                        if (X3 != null) {
                            e1b.v(y2bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new sc7(y2bVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                q5b q5bVar = (q5b) this.b;
                ArrayList arrayList2 = q5bVar.O;
                ArrayList arrayList3 = q5bVar.P;
                v4b v4bVar = q5bVar.X;
                int i7 = v4bVar.J;
                if (i >= i7 && i <= v4bVar.K) {
                    n5b n5bVar = (n5b) q5bVar.z0.get(i - i7);
                    i97 i97Var = new i97(q5bVar.b, n5bVar.b, true);
                    i97Var.f0 = n5bVar;
                    q5bVar.presentFragment(i97Var);
                    return;
                }
                int i8 = v4bVar.V;
                if (i >= i8 && i <= v4bVar.W) {
                    ((j5b) q5bVar.R.get(i - i8)).b(q5bVar);
                    return;
                }
                int i9 = v4bVar.S;
                if (i >= i9 && i <= v4bVar.T) {
                    ((j5b) arrayList3.get(i - i9)).b(q5bVar);
                    return;
                }
                int i10 = v4bVar.Y;
                if (i >= i10 && i <= v4bVar.Z) {
                    ((j5b) q5bVar.Q.get(i - i10)).b(q5bVar);
                    return;
                }
                if (i == v4bVar.a0) {
                    int size = arrayList2.size() - arrayList3.size();
                    int i11 = q5bVar.X.a0;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    v4b v4bVar2 = q5bVar.X;
                    if (v4bVar2 != null) {
                        v4bVar2.E();
                        q5bVar.T.setItemAnimator(q5bVar.Y);
                        q5bVar.X.p(i11 + 1, size);
                        q5bVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                o6b o6bVar = (o6b) this.b;
                if (i < 1 || (l6bVarArr = o6bVar.g3) == null) {
                    return;
                }
                l6b l6bVar = l6bVarArr[i - 1];
                int M = hl.M(64.0f);
                if (o6bVar.getMeasuredWidth() - view.getRight() < M) {
                    o6bVar.z0(M - (o6bVar.getMeasuredWidth() - view.getRight()), 0, v43.h);
                } else if (view.getLeft() < M) {
                    o6bVar.z0(-(M - view.getLeft()), 0, v43.h);
                }
                ngc ngcVar = o6bVar.v3;
                if (ngcVar != null) {
                    ngcVar.a(l6bVar);
                    return;
                }
                return;
            case 17:
                p8b p8bVar = (p8b) this.b;
                if (view instanceof j8b) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p8bVar.M1;
                    e eVar = p8bVar.F1;
                    trb trbVar = p8bVar.J0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof cv1)) {
                            u8b.a(tL_messages_stickerSet, eVar, trbVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, trbVar, context2);
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        b00.s(null, 2131744511, arrayList4, R.drawable.menu_sticker_add, arrayList6);
                        arrayList5.add(0);
                        arrayList4.add(xd6.M0(2131744518, null));
                        arrayList6.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList5.add(1);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        trb trbVar2 = trbVar;
                        nh nhVar = new nh(m8Var, arrayList5, tL_messages_stickerSet, eVar, trbVar2);
                        int i12 = 0;
                        while (i12 < arrayList4.size()) {
                            trb trbVar3 = trbVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList6.get(i12)).intValue(), (CharSequence) arrayList4.get(i12), false, trbVar3);
                            trbVar2 = trbVar3;
                            c.setTag(Integer.valueOf(i12));
                            c.setOnClickListener(nhVar);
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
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
                if (p8bVar.L1) {
                    return;
                }
                if (p8bVar.Q1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) p8bVar.n1.f.get(i);
                    if (stickerSetCovered2 != null) {
                        p8bVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered2.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new p8b(p8bVar.H1, p8bVar.F1, tL_inputStickerSetID, null, null, p8bVar.J0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList7 = p8bVar.S1;
                if (arrayList7 != null) {
                    if (i < 0 || i >= arrayList7.size()) {
                        return;
                    }
                    dba dbaVar = (dba) p8bVar.S1.get(i);
                    p8bVar.O1 = dbaVar;
                    if (dbaVar.c) {
                        TextView textView = p8bVar.A1;
                        textView.setText(bw3.m(dbaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        p8bVar.z1.m(mp5.g(p8bVar.O1.a), null, null, null, null, p8bVar.O1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p8bVar.w1.getLayoutParams();
                        layoutParams.topMargin = p8bVar.Y1;
                        p8bVar.w1.setLayoutParams(layoutParams);
                        p8bVar.w1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(p8bVar.w1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = p8bVar.M1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                p8bVar.N1 = p8bVar.M1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < p8bVar.N1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = p8bVar.N1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = p8bVar.A1;
                                textView2.setText(bw3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = p8bVar.A1;
                String str2 = (String) qu6.d0(p8bVar.a).d0.f(p8bVar.N1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(bw3.m(str2, p8bVar.A1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = p8bVar.M1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !cx2.e().n(view)) {
                    p8bVar.z1.getImageReceiver().b0(mp5.b(p8bVar.N1), null, mp5.c(zc4.x(p8bVar.N1.thumbs, 90, false, null, false), p8bVar.N1), null, "webp", p8bVar.M1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) p8bVar.w1.getLayoutParams();
                    layoutParams2.topMargin = p8bVar.Y1;
                    p8bVar.w1.setLayoutParams(layoutParams2);
                    p8bVar.w1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(p8bVar.w1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 18:
                xib xibVar = (xib) this.b;
                String str3 = ((wib) view).a;
                if (!xibVar.s || (vibVar = xibVar.c) == null || !(vibVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (xibVar.W != null) {
                    intValue = ((Spanned) xibVar.c.getFieldText()).getSpanStart(xibVar.W);
                    intValue2 = ((Spanned) xibVar.c.getFieldText()).getSpanEnd(xibVar.W);
                } else {
                    Integer num = xibVar.b0;
                    if (num == null || xibVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = xibVar.c0.intValue();
                    xibVar.c0 = null;
                    xibVar.b0 = null;
                }
                Editable editText = xibVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (xibVar.W != null) {
                    if (xibVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) xibVar.c.getFieldText()).removeSpan(xibVar.W);
                    }
                    xibVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = xibVar.c.getEditField() != null ? xibVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(hl.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = bw3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = wl.e(xibVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(a77.U(e));
                                spannableString.setSpan(e == null ? new hm(parseLong, fontMetricsInt2) : new hm(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((hmVarArr = (hm[]) editText.getSpans(i14, i15, hm.class)) != null && hmVarArr.length > 0)) {
                            i2 = 3;
                            xibVar.performHapticFeedback(i2, 1);
                            bw3.a(str3);
                            xibVar.s = false;
                            xibVar.w = true;
                            xibVar.J = (byte) 0;
                            ecbVar = xibVar.d;
                            if (ecbVar != null) {
                                ecbVar.invalidate();
                                return;
                            }
                            return;
                        }
                        yv3[] yv3VarArr = (yv3[]) editText.getSpans(i14, i15, yv3.class);
                        if (yv3VarArr != null) {
                            for (yv3 yv3Var : yv3VarArr) {
                                editText.removeSpan(yv3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        xibVar.performHapticFeedback(i2, 1);
                        bw3.a(str3);
                        xibVar.s = false;
                        xibVar.w = true;
                        xibVar.J = (byte) 0;
                        ecbVar = xibVar.d;
                        if (ecbVar != null) {
                        }
                    }
                }
                i2 = i3;
                xibVar.performHapticFeedback(i2, 1);
                bw3.a(str3);
                xibVar.s = false;
                xibVar.w = true;
                xibVar.J = (byte) 0;
                ecbVar = xibVar.d;
                if (ecbVar != null) {
                }
                break;
            case 19:
                ((qlb) this.b).D0(i);
                return;
            case 20:
                jdc jdcVar8 = ((plb) this.b).X1;
                if (jdcVar8 != null) {
                    jdcVar8.G(i - 1);
                    return;
                }
                return;
            case 21:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.G1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    xa9 adapter = editorAlert.m1.getAdapter();
                    c0 c0Var = editorAlert.r1;
                    if (adapter == c0Var) {
                        int i17 = i - 1;
                        ArrayList arrayList8 = c0Var.d;
                        themeEditorView.e = (i17 < 0 || i17 >= arrayList8.size()) ? null : (ArrayList) arrayList8.get(i17);
                    } else {
                        d0 d0Var = editorAlert.s1;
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
                        xsb xsbVar = (xsb) themeEditorView.e.get(i19);
                        int i20 = xsbVar.e;
                        if (i20 == xrb.Ee) {
                            km2 km2Var = themeEditorView.m;
                            nx0 i21 = tn8.i((Activity) km2Var.c, false, 1, null);
                            i21.P = xd6.M0(2131752080, null);
                            i21.Q = true;
                            CharSequence[] charSequenceArr2 = {xd6.M0(2131752070, null), xd6.M0(2131745376, null), xd6.M0(2131745383, null), xd6.M0(2131751557, null)};
                            r20 r20Var = new r20(km2Var, (byte) 5);
                            i21.M = charSequenceArr2;
                            i21.N = null;
                            i21.L = r20Var;
                            i21.show();
                            return;
                        }
                        int w0 = xrb.w0(xsbVar.i, i20, false);
                        xsbVar.h = w0;
                        if (i19 == 0) {
                            editorAlert.l1.c(w0);
                        }
                    }
                    editorAlert.G0(true);
                    return;
                }
                return;
            case 22:
                nub nubVar = (nub) this.b;
                boolean z3 = nubVar.Y0 != null;
                nubVar.d1(i);
                if (z3 == (nubVar.Y0 == null)) {
                    nubVar.M0();
                    nubVar.p1();
                }
                nubVar.r1();
                nubVar.L0[1].a(nubVar.Y0 != null, true);
                nubVar.R0.k1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = hl.M(52.0f);
                int i22 = left - M2;
                nsb nsbVar = nubVar.R0;
                if (i22 < 0) {
                    nsbVar.z0(i22, 0, null);
                    return;
                }
                int i23 = right + M2;
                if (i23 > nsbVar.getMeasuredWidth()) {
                    nsb nsbVar2 = nubVar.R0;
                    nsbVar2.z0(i23 - nsbVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 23:
                y0c y0cVar = (y0c) this.b;
                int i24 = y0cVar.I;
                HashSet hashSet2 = y0cVar.x;
                if (view instanceof df5) {
                    df5 df5Var = (df5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) df5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        df5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        df5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && y0cVar.w != -1 && y0cVar.n.getVisibility() == 0) {
                        y0cVar.w = -1;
                        y0cVar.n.animate().setListener(null).cancel();
                        y0cVar.n.animate().translationY(i24).setDuration(200L).setListener(new u0c(y0cVar, b)).start();
                        ra9 ra9Var = y0cVar.s.getVisibility() == 0 ? y0cVar.b : y0cVar.a;
                        ra9Var.h1(false);
                        int M0 = ((e76) ra9Var.getLayoutManager()).M0();
                        if ((M0 == ra9Var.getAdapter().b() - 1 || (M0 == ra9Var.getAdapter().b() - 2 && ra9Var == y0cVar.a)) && (L = ra9Var.L(M0)) != null) {
                            int bottom = L.a.getBottom();
                            if (M0 == y0cVar.d.c - 2) {
                                bottom += hl.M(12.0f);
                            }
                            if (ra9Var.getMeasuredHeight() - bottom <= i24) {
                                ra9Var.setTranslationY(-(ra9Var.getMeasuredHeight() - bottom));
                                ra9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        y0cVar.a.setPadding(0, 0, 0, 0);
                        y0cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && y0cVar.n.getVisibility() == 8 && y0cVar.w != 1) {
                        y0cVar.w = 1;
                        y0cVar.n.setVisibility(0);
                        y0cVar.n.setTranslationY(i24);
                        y0cVar.n.animate().setListener(null).cancel();
                        y0cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new u0c(y0cVar, b2)).start();
                        y0cVar.a.setPadding(0, 0, 0, i24 - hl.M(12.0f));
                        y0cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        y0cVar.c.setText(xd6.a0("LeaveChats", null, 2131748745, xd6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    ra9 ra9Var2 = y0cVar.s.getVisibility() == 0 ? y0cVar.b : y0cVar.a;
                    int height = ra9Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        ra9Var2.z0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ((r3c) this.b).H0(view);
                return;
            case 25:
                r3c r3cVar = ((m3c) this.b).w0;
                long j6 = r3cVar.a;
                if (view instanceof x1c) {
                    up4.n(r3cVar, j6, ((x1c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof n3c) {
                        n3c n3cVar = (n3c) view;
                        up4.n(r3cVar, j6, n3cVar.O, n3cVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 26:
                a(i, view);
                return;
            case 27:
                aac aacVar = (aac) this.b;
                xa9 adapter2 = aacVar.n.getAdapter();
                w8b w8bVar = aacVar.w;
                if (adapter2 == w8bVar) {
                    stickerSetCovered = (TLRPC.StickerSetCovered) w8bVar.L.get(i);
                } else {
                    z9c z9cVar = aacVar.s;
                    stickerSetCovered = i < z9cVar.x ? (TLRPC.StickerSetCovered) z9cVar.f.get(i) : null;
                }
                if (stickerSetCovered != null) {
                    aacVar.b(stickerSetCovered.set, null);
                    return;
                }
                return;
            case 28:
                ((TwoStepVerificationActivity) this.b).j0(i);
                return;
            default:
                ((WallpapersListActivity) this.b).C0(i);
                return;
        }
    }
}
