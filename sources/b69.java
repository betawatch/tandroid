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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b69 implements z89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b69(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        e3c e3cVar = (e3c) this.b;
        ArrayList arrayList = e3cVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        b3c b3cVar = (b3c) arrayList.get(i);
        long j = b3cVar.a;
        if (j != 0) {
            if (e3cVar.V == j) {
                j = 0;
            }
            e3cVar.V = j;
        } else {
            e3cVar.W = b3cVar.b.equals(e3cVar.W) ? null : b3cVar.b;
        }
        gl.e0(e3cVar.S, new s2c((byte) 0));
        e3cVar.l(false);
        e3cVar.n();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:170|(3:172|(1:174)|175)|176|(2:178|(5:180|(1:182)(1:224)|(1:184)|(1:223)(5:188|189|190|(1:192)(1:220)|193)|(5:200|201|202|203|(2:205|206)(1:207))(3:210|(3:212|(2:215|213)|216)(1:218)|217))(6:225|226|201|202|203|(0)(0)))|227|226|201|202|203|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    @Override // z89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, View view) {
        tac G;
        tac G2;
        tac G3;
        tac G4;
        f5b[] f5bVarArr;
        TLRPC.StickerSet stickerSet;
        ohb ohbVar;
        int intValue;
        int intValue2;
        int i2;
        wab wabVar;
        CharSequence m;
        gm[] gmVarArr;
        ArrayList arrayList;
        na9 L;
        TLRPC.StickerSetCovered stickerSetCovered;
        byte b = 14;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b2 = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                q69 q69Var = (q69) this.b;
                p69 p69Var = q69Var.h0;
                if (p69Var == null || !(view instanceof o69)) {
                    return;
                }
                p69Var.a(q69Var, ((o69) view).e, false, false);
                return;
            case 1:
                ((v69) this.b).e0(view);
                return;
            case 2:
                ((og9) this.b).b0(i, view);
                return;
            case 3:
                ur9 ur9Var = (ur9) this.b;
                if (i == 1) {
                    ur9Var.b0(2131745705, new CharSequence[]{"480p", "360p"}, new q09((byte) 14));
                    return;
                }
                if (i == 2) {
                    ur9Var.b0(2131745715, new CharSequence[]{sc6.M0(2131745714, null), sc6.M0(2131745712, null), sc6.M0(2131745713, null)}, new q09((byte) 15));
                    return;
                }
                if (i == 3) {
                    ur9Var.b0(2131745708, new CharSequence[]{"30 FPS", "60 FPS"}, new q09((byte) 16));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        im0 im0Var = mkd.h;
                        im0Var.a();
                        boolean z = !im0Var.d;
                        synchronized (im0Var) {
                            im0Var.d = z;
                            im0Var.c = true;
                            im0Var.b = true;
                            mea.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((ox0) ur9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = ur9.d;
                    if (b2 >= 3) {
                        ur9Var.b0(2131745716, charSequenceArr, new q09((byte) 17));
                        return;
                    } else {
                        charSequenceArr[b2] = ur9.Z(iArr[b2]);
                        b2++;
                    }
                }
            case 4:
                m4a m4aVar = (m4a) this.b;
                tac G5 = m4aVar.d2.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((hx8) view).A(true, true);
                        m4aVar.V1 = (TLObject) G5.H;
                        m4aVar.a1(true);
                        m4aVar.d2.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                s4a s4aVar = (s4a) this.b;
                d51 d51Var = s4aVar.X1;
                HashSet hashSet = s4aVar.U1;
                ccc cccVar = s4aVar.b2;
                if (cccVar == null || (G = cccVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((py4) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((py4) view).c(true, true);
                        G.e = true;
                    }
                    d51Var.setEnabled(hashSet.size() > 0);
                    d51Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 6:
                ((v4a) this.b).a1(i, view);
                return;
            case 7:
                ((SessionsActivity) this.b).j0(i);
                return;
            case 8:
                dh5 dh5Var = (dh5) view;
                xga xgaVar = ((uga) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) ot6.d0(xgaVar.a).j1.get(i);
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
                if (dh5Var.F) {
                    xgaVar.T0(j2, dh5Var);
                    return;
                }
                tL_dialog.id = j2;
                xgaVar.P0(null, tL_dialog);
                boolean z2 = xgaVar.P1.h(j2) >= 0;
                if (dh5Var.x) {
                    dh5Var.w.a(z2, true);
                    return;
                }
                return;
            case 9:
                pma pmaVar = (pma) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= me6.g()) {
                    return;
                }
                pmaVar.r1.a(pma.E0(i5));
                pmaVar.dismiss();
                return;
            case 10:
                ita itaVar = (ita) this.b;
                tac G6 = itaVar.S1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    ce7.s1(itaVar.a).G3(itaVar.i1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 11:
                ((b2b) this.b).L0(i);
                return;
            case 12:
                n1b n1bVar = (n1b) this.b;
                ccc cccVar2 = n1bVar.W1;
                if (cccVar2 == null || (G2 = cccVar2.G(i - 1)) == null) {
                    return;
                }
                ccc cccVar3 = n1bVar.W1;
                if (G2.d == -1) {
                    n1bVar.X1 = !n1bVar.X1;
                    cccVar3.O(true);
                    n1bVar.n1.z0(0, gl.M(200.0f), t43.g);
                    return;
                }
                if (G2.H(o1b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = gl.X(n1bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = n1bVar.U1.id;
                        wza v = wza.v(n1bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        fw4 fw4Var = new fw4((Object) n1bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!ce7.s1(i6).i5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                wza.d0(context, null);
                                return;
                            } else {
                                wza.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!g11.b() && di0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = ce7.s1(i6).o1(j4);
                            ff3 ff3Var = new ff3();
                            ff3Var.b = "inapp";
                            ff3Var.a = tL_starsGiftOption.store_product;
                            di0.h().o(Arrays.asList(ff3Var.a()), new wg(v, fw4Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = ce7.s1(i6).o1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = xw0.u(wza.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new qp8(v, fw4Var, tL_inputInvoiceStars, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                r1b r1bVar = (r1b) this.b;
                ccc cccVar4 = r1bVar.Z1;
                if (cccVar4 == null || (G3 = cccVar4.G(i - 1)) == null) {
                    return;
                }
                ccc cccVar5 = r1bVar.Z1;
                if (G3.d == -1) {
                    r1bVar.a2 = !r1bVar.a2;
                    cccVar5.O(true);
                    return;
                } else {
                    if (G3.H(o1b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = gl.X(r1bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.H1;
                        }
                        if (X2 != null) {
                            wza.v(r1bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new qb7(r1bVar, G3, (byte) 13), r1bVar.X1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 14:
                s1b s1bVar = (s1b) this.b;
                ccc cccVar6 = s1bVar.T1;
                if (cccVar6 == null || (G4 = cccVar6.G(i - 1)) == null) {
                    return;
                }
                ccc cccVar7 = s1bVar.T1;
                if (G4.d == -1) {
                    s1bVar.U1 = !s1bVar.U1;
                    cccVar7.O(true);
                    s1bVar.n1.z0(0, gl.M(300.0f), null);
                    return;
                } else {
                    if (G4.H(o1b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = gl.X(s1bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.H1;
                        }
                        if (X3 != null) {
                            wza.v(s1bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new qb7(s1bVar, G4, b), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                k4b k4bVar = (k4b) this.b;
                ArrayList arrayList2 = k4bVar.O;
                ArrayList arrayList3 = k4bVar.P;
                p3b p3bVar = k4bVar.X;
                int i7 = p3bVar.J;
                if (i >= i7 && i <= p3bVar.K) {
                    h4b h4bVar = (h4b) k4bVar.z0.get(i - i7);
                    g87 g87Var = new g87(k4bVar.b, h4bVar.b, true);
                    g87Var.f0 = h4bVar;
                    k4bVar.presentFragment(g87Var);
                    return;
                }
                int i8 = p3bVar.V;
                if (i >= i8 && i <= p3bVar.W) {
                    ((d4b) k4bVar.R.get(i - i8)).b(k4bVar);
                    return;
                }
                int i9 = p3bVar.S;
                if (i >= i9 && i <= p3bVar.T) {
                    ((d4b) arrayList3.get(i - i9)).b(k4bVar);
                    return;
                }
                int i10 = p3bVar.Y;
                if (i >= i10 && i <= p3bVar.Z) {
                    ((d4b) k4bVar.Q.get(i - i10)).b(k4bVar);
                    return;
                }
                if (i == p3bVar.a0) {
                    int size = arrayList2.size() - arrayList3.size();
                    int i11 = k4bVar.X.a0;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    p3b p3bVar2 = k4bVar.X;
                    if (p3bVar2 != null) {
                        p3bVar2.E();
                        k4bVar.T.setItemAnimator(k4bVar.Y);
                        k4bVar.X.p(i11 + 1, size);
                        k4bVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                i5b i5bVar = (i5b) this.b;
                if (i < 1 || (f5bVarArr = i5bVar.g3) == null) {
                    return;
                }
                f5b f5bVar = f5bVarArr[i - 1];
                int M = gl.M(64.0f);
                if (i5bVar.getMeasuredWidth() - view.getRight() < M) {
                    i5bVar.z0(M - (i5bVar.getMeasuredWidth() - view.getRight()), 0, t43.h);
                } else if (view.getLeft() < M) {
                    i5bVar.z0(-(M - view.getLeft()), 0, t43.h);
                }
                gfc gfcVar = i5bVar.v3;
                if (gfcVar != null) {
                    gfcVar.a(f5bVar);
                    return;
                }
                return;
            case 17:
                i7b i7bVar = (i7b) this.b;
                if (view instanceof c7b) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i7bVar.M1;
                    e eVar = i7bVar.F1;
                    kqb kqbVar = i7bVar.J0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof cv1)) {
                            n7b.a(tL_messages_stickerSet, eVar, kqbVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, kqbVar, context2);
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        b00.s(null, 2131744511, arrayList4, R.drawable.menu_sticker_add, arrayList6);
                        arrayList5.add(0);
                        arrayList4.add(sc6.M0(2131744518, null));
                        arrayList6.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList5.add(1);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        kqb kqbVar2 = kqbVar;
                        mh mhVar = new mh(m8Var, arrayList5, tL_messages_stickerSet, eVar, kqbVar2);
                        int i12 = 0;
                        while (i12 < arrayList4.size()) {
                            kqb kqbVar3 = kqbVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList6.get(i12)).intValue(), (CharSequence) arrayList4.get(i12), false, kqbVar3);
                            kqbVar2 = kqbVar3;
                            c.setTag(Integer.valueOf(i12));
                            c.setOnClickListener(mhVar);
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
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
                if (i7bVar.L1) {
                    return;
                }
                if (i7bVar.Q1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) i7bVar.n1.f.get(i);
                    if (stickerSetCovered2 != null) {
                        i7bVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered2.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new i7b(i7bVar.H1, i7bVar.F1, tL_inputStickerSetID, null, null, i7bVar.J0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList7 = i7bVar.S1;
                if (arrayList7 != null) {
                    if (i < 0 || i >= arrayList7.size()) {
                        return;
                    }
                    w9a w9aVar = (w9a) i7bVar.S1.get(i);
                    i7bVar.O1 = w9aVar;
                    if (w9aVar.c) {
                        TextView textView = i7bVar.A1;
                        textView.setText(yv3.m(w9aVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        i7bVar.z1.m(io5.g(i7bVar.O1.a), null, null, null, null, i7bVar.O1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i7bVar.w1.getLayoutParams();
                        layoutParams.topMargin = i7bVar.Y1;
                        i7bVar.w1.setLayoutParams(layoutParams);
                        i7bVar.w1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(i7bVar.w1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = i7bVar.M1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                i7bVar.N1 = i7bVar.M1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < i7bVar.N1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = i7bVar.N1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = i7bVar.A1;
                                textView2.setText(yv3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = i7bVar.A1;
                String str2 = (String) ot6.d0(i7bVar.a).d0.f(i7bVar.N1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(yv3.m(str2, i7bVar.A1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = i7bVar.M1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !ax2.e().n(view)) {
                    i7bVar.z1.getImageReceiver().b0(io5.b(i7bVar.N1), null, io5.c(tc4.x(i7bVar.N1.thumbs, 90, false, null, false), i7bVar.N1), null, "webp", i7bVar.M1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) i7bVar.w1.getLayoutParams();
                    layoutParams2.topMargin = i7bVar.Y1;
                    i7bVar.w1.setLayoutParams(layoutParams2);
                    i7bVar.w1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(i7bVar.w1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 18:
                qhb qhbVar = (qhb) this.b;
                String str3 = ((phb) view).a;
                if (!qhbVar.s || (ohbVar = qhbVar.c) == null || !(ohbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (qhbVar.W != null) {
                    intValue = ((Spanned) qhbVar.c.getFieldText()).getSpanStart(qhbVar.W);
                    intValue2 = ((Spanned) qhbVar.c.getFieldText()).getSpanEnd(qhbVar.W);
                } else {
                    Integer num = qhbVar.b0;
                    if (num == null || qhbVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = qhbVar.c0.intValue();
                    qhbVar.c0 = null;
                    qhbVar.b0 = null;
                }
                Editable editText = qhbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (qhbVar.W != null) {
                    if (qhbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) qhbVar.c.getFieldText()).removeSpan(qhbVar.W);
                    }
                    qhbVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = qhbVar.c.getEditField() != null ? qhbVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(gl.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = yv3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = vl.e(qhbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(y57.U(e));
                                spannableString.setSpan(e == null ? new gm(parseLong, fontMetricsInt2) : new gm(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((gmVarArr = (gm[]) editText.getSpans(i14, i15, gm.class)) != null && gmVarArr.length > 0)) {
                            i2 = 3;
                            qhbVar.performHapticFeedback(i2, 1);
                            yv3.a(str3);
                            qhbVar.s = false;
                            qhbVar.w = true;
                            qhbVar.J = (byte) 0;
                            wabVar = qhbVar.d;
                            if (wabVar != null) {
                                wabVar.invalidate();
                                return;
                            }
                            return;
                        }
                        vv3[] vv3VarArr = (vv3[]) editText.getSpans(i14, i15, vv3.class);
                        if (vv3VarArr != null) {
                            for (vv3 vv3Var : vv3VarArr) {
                                editText.removeSpan(vv3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        qhbVar.performHapticFeedback(i2, 1);
                        yv3.a(str3);
                        qhbVar.s = false;
                        qhbVar.w = true;
                        qhbVar.J = (byte) 0;
                        wabVar = qhbVar.d;
                        if (wabVar != null) {
                        }
                    }
                }
                i2 = i3;
                qhbVar.performHapticFeedback(i2, 1);
                yv3.a(str3);
                qhbVar.s = false;
                qhbVar.w = true;
                qhbVar.J = (byte) 0;
                wabVar = qhbVar.d;
                if (wabVar != null) {
                }
                break;
            case 19:
                ((ikb) this.b).D0(i);
                return;
            case 20:
                ccc cccVar8 = ((hkb) this.b).X1;
                if (cccVar8 != null) {
                    cccVar8.G(i - 1);
                    return;
                }
                return;
            case 21:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.G1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    r99 adapter = editorAlert.m1.getAdapter();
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
                        prb prbVar = (prb) themeEditorView.e.get(i19);
                        int i20 = prbVar.e;
                        if (i20 == pqb.Ee) {
                            jm2 jm2Var = themeEditorView.m;
                            nx0 i21 = km8.i((Activity) jm2Var.c, false, 1, null);
                            i21.P = sc6.M0(2131752080, null);
                            i21.Q = true;
                            CharSequence[] charSequenceArr2 = {sc6.M0(2131752070, null), sc6.M0(2131745376, null), sc6.M0(2131745383, null), sc6.M0(2131751557, null)};
                            r20 r20Var = new r20(jm2Var, (byte) 5);
                            i21.M = charSequenceArr2;
                            i21.N = null;
                            i21.L = r20Var;
                            i21.show();
                            return;
                        }
                        int w0 = pqb.w0(prbVar.i, i20, false);
                        prbVar.h = w0;
                        if (i19 == 0) {
                            editorAlert.l1.c(w0);
                        }
                    }
                    editorAlert.G0(true);
                    return;
                }
                return;
            case 22:
                ftb ftbVar = (ftb) this.b;
                boolean z3 = ftbVar.Y0 != null;
                ftbVar.d1(i);
                if (z3 == (ftbVar.Y0 == null)) {
                    ftbVar.M0();
                    ftbVar.p1();
                }
                ftbVar.r1();
                ftbVar.L0[1].a(ftbVar.Y0 != null, true);
                ftbVar.R0.k1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = gl.M(52.0f);
                int i22 = left - M2;
                frb frbVar = ftbVar.R0;
                if (i22 < 0) {
                    frbVar.z0(i22, 0, null);
                    return;
                }
                int i23 = right + M2;
                if (i23 > frbVar.getMeasuredWidth()) {
                    frb frbVar2 = ftbVar.R0;
                    frbVar2.z0(i23 - frbVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 23:
                rzb rzbVar = (rzb) this.b;
                int i24 = rzbVar.I;
                HashSet hashSet2 = rzbVar.x;
                if (view instanceof zd5) {
                    zd5 zd5Var = (zd5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) zd5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        zd5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        zd5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && rzbVar.w != -1 && rzbVar.n.getVisibility() == 0) {
                        rzbVar.w = -1;
                        rzbVar.n.animate().setListener(null).cancel();
                        rzbVar.n.animate().translationY(i24).setDuration(200L).setListener(new nzb(rzbVar, b2)).start();
                        l99 l99Var = rzbVar.s.getVisibility() == 0 ? rzbVar.b : rzbVar.a;
                        l99Var.h1(false);
                        int M0 = ((a66) l99Var.getLayoutManager()).M0();
                        if ((M0 == l99Var.getAdapter().b() - 1 || (M0 == l99Var.getAdapter().b() - 2 && l99Var == rzbVar.a)) && (L = l99Var.L(M0)) != null) {
                            int bottom = L.a.getBottom();
                            if (M0 == rzbVar.d.c - 2) {
                                bottom += gl.M(12.0f);
                            }
                            if (l99Var.getMeasuredHeight() - bottom <= i24) {
                                l99Var.setTranslationY(-(l99Var.getMeasuredHeight() - bottom));
                                l99Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        rzbVar.a.setPadding(0, 0, 0, 0);
                        rzbVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && rzbVar.n.getVisibility() == 8 && rzbVar.w != 1) {
                        rzbVar.w = 1;
                        rzbVar.n.setVisibility(0);
                        rzbVar.n.setTranslationY(i24);
                        rzbVar.n.animate().setListener(null).cancel();
                        rzbVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new nzb(rzbVar, b3)).start();
                        rzbVar.a.setPadding(0, 0, 0, i24 - gl.M(12.0f));
                        rzbVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        rzbVar.c.setText(sc6.a0("LeaveChats", null, 2131748745, sc6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    l99 l99Var2 = rzbVar.s.getVisibility() == 0 ? rzbVar.b : rzbVar.a;
                    int height = l99Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        l99Var2.z0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ((k2c) this.b).H0(view);
                return;
            case 25:
                k2c k2cVar = ((f2c) this.b).w0;
                long j6 = k2cVar.a;
                if (view instanceof q0c) {
                    pp4.n(k2cVar, j6, ((q0c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof g2c) {
                        g2c g2cVar = (g2c) view;
                        pp4.n(k2cVar, j6, g2cVar.O, g2cVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 26:
                a(i, view);
                return;
            case 27:
                t8c t8cVar = (t8c) this.b;
                r99 adapter2 = t8cVar.n.getAdapter();
                p7b p7bVar = t8cVar.w;
                if (adapter2 == p7bVar) {
                    stickerSetCovered = (TLRPC.StickerSetCovered) p7bVar.L.get(i);
                } else {
                    s8c s8cVar = t8cVar.s;
                    stickerSetCovered = i < s8cVar.x ? (TLRPC.StickerSetCovered) s8cVar.f.get(i) : null;
                }
                if (stickerSetCovered != null) {
                    t8cVar.b(stickerSetCovered.set, null);
                    return;
                }
                return;
            case 28:
                ((TwoStepVerificationActivity) this.b).i0(i);
                return;
            default:
                ((WallpapersListActivity) this.b).C0(i);
                return;
        }
    }
}
