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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l89 implements ib9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        s5c s5cVar = (s5c) this.b;
        ArrayList arrayList = s5cVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        p5c p5cVar = (p5c) arrayList.get(i);
        long j = p5cVar.a;
        if (j != 0) {
            if (s5cVar.V == j) {
                j = 0;
            }
            s5cVar.V = j;
        } else {
            s5cVar.W = p5cVar.b.equals(s5cVar.W) ? null : p5cVar.b;
        }
        gl.e0(s5cVar.S, new g5c((byte) 0));
        s5cVar.l(false);
        s5cVar.n();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:170|(3:172|(1:174)|175)|176|(2:178|(5:180|(1:182)(1:224)|(1:184)|(1:223)(5:188|189|190|(1:192)(1:220)|193)|(5:200|201|202|203|(2:205|206)(1:207))(3:210|(3:212|(2:215|213)|216)(1:218)|217))(6:225|226|201|202|203|(0)(0)))|227|226|201|202|203|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    @Override // ib9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        hdc G;
        hdc G2;
        hdc G3;
        hdc G4;
        r7b[] r7bVarArr;
        TLRPC.StickerSet stickerSet;
        bkb bkbVar;
        int intValue;
        int intValue2;
        int i2;
        idb idbVar;
        CharSequence m;
        gm[] gmVarArr;
        ArrayList arrayList;
        zc9 L;
        TLRPC.StickerSetCovered stickerSetCovered;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                a99 a99Var = (a99) this.b;
                z89 z89Var = a99Var.h0;
                if (z89Var == null || !(view instanceof y89)) {
                    return;
                }
                z89Var.j(a99Var, ((y89) view).e, false, false);
                return;
            case 1:
                ((f99) this.b).g0(view);
                return;
            case 2:
                ((zi9) this.b).d0(i, view);
                return;
            case 3:
                eu9 eu9Var = (eu9) this.b;
                if (i == 1) {
                    eu9Var.d0(2131745703, new CharSequence[]{"480p", "360p"}, new af8((byte) 25));
                    return;
                }
                if (i == 2) {
                    eu9Var.d0(2131745713, new CharSequence[]{ue6.M0(2131745712, null), ue6.M0(2131745710, null), ue6.M0(2131745711, null)}, new af8((byte) 26));
                    return;
                }
                if (i == 3) {
                    eu9Var.d0(2131745706, new CharSequence[]{"30 FPS", "60 FPS"}, new af8((byte) 27));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        tm0 tm0Var = lnd.h;
                        tm0Var.a();
                        boolean z = !tm0Var.e;
                        synchronized (tm0Var) {
                            tm0Var.e = z;
                            tm0Var.d = true;
                            tm0Var.c = true;
                            xga.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((zx0) eu9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = eu9.d;
                    if (b >= 3) {
                        eu9Var.d0(2131745714, charSequenceArr, new af8((byte) 28));
                        return;
                    } else {
                        charSequenceArr[b] = eu9.b0(iArr[b]);
                        b++;
                    }
                }
            case 4:
                x6a x6aVar = (x6a) this.b;
                hdc G5 = x6aVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((uz8) view).x(true, true);
                        x6aVar.R1 = (TLObject) G5.H;
                        x6aVar.U0(true);
                        x6aVar.Z1.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                d7a d7aVar = (d7a) this.b;
                o51 o51Var = d7aVar.T1;
                HashSet hashSet = d7aVar.Q1;
                qec qecVar = d7aVar.X1;
                if (qecVar == null || (G = qecVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((g05) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((g05) view).c(true, true);
                        G.e = true;
                    }
                    o51Var.setEnabled(hashSet.size() > 0);
                    o51Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 6:
                ((g7a) this.b).U0(i, view);
                return;
            case 7:
                ((SessionsActivity) this.b).l0(i);
                return;
            case 8:
                ej5 ej5Var = (ej5) view;
                jja jjaVar = ((gja) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) nv6.d0(jjaVar.a).j1.get(i);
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
                if (ej5Var.F) {
                    jjaVar.N0(j2, ej5Var);
                    return;
                }
                tL_dialog.id = j2;
                jjaVar.J0(null, tL_dialog);
                boolean z2 = jjaVar.L1.h(j2) >= 0;
                if (ej5Var.x) {
                    ej5Var.w.a(z2, true);
                    return;
                }
                return;
            case 9:
                epa epaVar = (epa) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= og6.g()) {
                    return;
                }
                epaVar.n1.a(epa.y0(i5));
                epaVar.dismiss();
                return;
            case 10:
                vva vvaVar = (vva) this.b;
                hdc G6 = vvaVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    fg7.s1(vvaVar.a).G3(vvaVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 11:
                ((m4b) this.b).M0(i);
                return;
            case 12:
                y3b y3bVar = (y3b) this.b;
                qec qecVar2 = y3bVar.S1;
                if (qecVar2 == null || (G2 = qecVar2.G(i - 1)) == null) {
                    return;
                }
                qec qecVar3 = y3bVar.S1;
                if (G2.d == -1) {
                    y3bVar.T1 = !y3bVar.T1;
                    qecVar3.O(true);
                    y3bVar.j1.A0(0, gl.M(200.0f), q53.g);
                    return;
                }
                if (G2.I(z3b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = gl.X(y3bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = y3bVar.Q1.id;
                        j2b v = j2b.v(y3bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        wx4 wx4Var = new wx4((Object) y3bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!fg7.s1(i6).i5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                j2b.d0(context, null);
                                return;
                            } else {
                                j2b.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!r11.b() && ni0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = fg7.s1(i6).o1(j4);
                            j5 j5Var = new j5();
                            j5Var.b = "inapp";
                            j5Var.a = tL_starsGiftOption.store_product;
                            ni0.h().o(Arrays.asList(j5Var.a()), new wg(v, wx4Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = fg7.s1(i6).o1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = ix0.u(j2b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new es8(v, wx4Var, tL_inputInvoiceStars, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                c4b c4bVar = (c4b) this.b;
                qec qecVar4 = c4bVar.V1;
                if (qecVar4 == null || (G3 = qecVar4.G(i - 1)) == null) {
                    return;
                }
                qec qecVar5 = c4bVar.V1;
                if (G3.d == -1) {
                    c4bVar.W1 = !c4bVar.W1;
                    qecVar5.O(true);
                    return;
                } else {
                    if (G3.I(z3b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = gl.X(c4bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.H1;
                        }
                        if (X2 != null) {
                            j2b.v(c4bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new td7(c4bVar, G3, (byte) 14), c4bVar.T1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 14:
                d4b d4bVar = (d4b) this.b;
                qec qecVar6 = d4bVar.P1;
                if (qecVar6 == null || (G4 = qecVar6.G(i - 1)) == null) {
                    return;
                }
                qec qecVar7 = d4bVar.P1;
                if (G4.d == -1) {
                    d4bVar.Q1 = !d4bVar.Q1;
                    qecVar7.O(true);
                    d4bVar.j1.A0(0, gl.M(300.0f), null);
                    return;
                } else {
                    if (G4.I(z3b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = gl.X(d4bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.H1;
                        }
                        if (X3 != null) {
                            j2b.v(d4bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new td7(d4bVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                w6b w6bVar = (w6b) this.b;
                ArrayList arrayList2 = w6bVar.O;
                ArrayList arrayList3 = w6bVar.P;
                b6b b6bVar = w6bVar.X;
                int i7 = b6bVar.J;
                if (i >= i7 && i <= b6bVar.K) {
                    t6b t6bVar = (t6b) w6bVar.z0.get(i - i7);
                    ia7 ia7Var = new ia7(w6bVar.b, t6bVar.b, true);
                    ia7Var.f0 = t6bVar;
                    w6bVar.presentFragment(ia7Var);
                    return;
                }
                int i8 = b6bVar.V;
                if (i >= i8 && i <= b6bVar.W) {
                    ((p6b) w6bVar.R.get(i - i8)).b(w6bVar);
                    return;
                }
                int i9 = b6bVar.S;
                if (i >= i9 && i <= b6bVar.T) {
                    ((p6b) arrayList3.get(i - i9)).b(w6bVar);
                    return;
                }
                int i10 = b6bVar.Y;
                if (i >= i10 && i <= b6bVar.Z) {
                    ((p6b) w6bVar.Q.get(i - i10)).b(w6bVar);
                    return;
                }
                if (i == b6bVar.a0) {
                    int size = arrayList2.size() - arrayList3.size();
                    int i11 = w6bVar.X.a0;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    b6b b6bVar2 = w6bVar.X;
                    if (b6bVar2 != null) {
                        b6bVar2.E();
                        w6bVar.T.setItemAnimator(w6bVar.Y);
                        w6bVar.X.p(i11 + 1, size);
                        w6bVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                u7b u7bVar = (u7b) this.b;
                if (i < 1 || (r7bVarArr = u7bVar.g3) == null) {
                    return;
                }
                r7b r7bVar = r7bVarArr[i - 1];
                int M = gl.M(64.0f);
                if (u7bVar.getMeasuredWidth() - view.getRight() < M) {
                    u7bVar.A0(M - (u7bVar.getMeasuredWidth() - view.getRight()), 0, q53.h);
                } else if (view.getLeft() < M) {
                    u7bVar.A0(-(M - view.getLeft()), 0, q53.h);
                }
                vhc vhcVar = u7bVar.v3;
                if (vhcVar != null) {
                    vhcVar.a(r7bVar);
                    return;
                }
                return;
            case 17:
                u9b u9bVar = (u9b) this.b;
                if (view instanceof o9b) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u9bVar.I1;
                    e eVar = u9bVar.B1;
                    atb atbVar = u9bVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof ov1)) {
                            z9b.a(tL_messages_stickerSet, eVar, atbVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, atbVar, context2);
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        m00.s(null, 2131744509, arrayList4, R.drawable.menu_sticker_add, arrayList6);
                        arrayList5.add(0);
                        arrayList4.add(ue6.M0(2131744516, null));
                        arrayList6.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList5.add(1);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        atb atbVar2 = atbVar;
                        mh mhVar = new mh(m8Var, arrayList5, tL_messages_stickerSet, eVar, atbVar2);
                        int i12 = 0;
                        while (i12 < arrayList4.size()) {
                            atb atbVar3 = atbVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList6.get(i12)).intValue(), (CharSequence) arrayList4.get(i12), false, atbVar3);
                            atbVar2 = atbVar3;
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
                if (u9bVar.H1) {
                    return;
                }
                if (u9bVar.M1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) u9bVar.j1.f.get(i);
                    if (stickerSetCovered2 != null) {
                        u9bVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered2.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new u9b(u9bVar.D1, u9bVar.B1, tL_inputStickerSetID, null, null, u9bVar.H0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList7 = u9bVar.O1;
                if (arrayList7 != null) {
                    if (i < 0 || i >= arrayList7.size()) {
                        return;
                    }
                    hca hcaVar = (hca) u9bVar.O1.get(i);
                    u9bVar.K1 = hcaVar;
                    if (hcaVar.c) {
                        TextView textView = u9bVar.w1;
                        textView.setText(yw3.m(hcaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        u9bVar.v1.m(iq5.g(u9bVar.K1.a), null, null, null, null, u9bVar.K1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u9bVar.s1.getLayoutParams();
                        layoutParams.topMargin = u9bVar.U1;
                        u9bVar.s1.setLayoutParams(layoutParams);
                        u9bVar.s1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(u9bVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = u9bVar.I1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                u9bVar.J1 = u9bVar.I1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < u9bVar.J1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = u9bVar.J1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = u9bVar.w1;
                                textView2.setText(yw3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = u9bVar.w1;
                String str2 = (String) nv6.d0(u9bVar.a).d0.f(u9bVar.J1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(yw3.m(str2, u9bVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = u9bVar.I1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !vx2.e().n(view)) {
                    u9bVar.v1.getImageReceiver().b0(iq5.b(u9bVar.J1), null, iq5.c(ud4.x(u9bVar.J1.thumbs, 90, false, null, false), u9bVar.J1), null, "webp", u9bVar.I1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) u9bVar.s1.getLayoutParams();
                    layoutParams2.topMargin = u9bVar.U1;
                    u9bVar.s1.setLayoutParams(layoutParams2);
                    u9bVar.s1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(u9bVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 18:
                dkb dkbVar = (dkb) this.b;
                String str3 = ((ckb) view).a;
                if (!dkbVar.s || (bkbVar = dkbVar.c) == null || !(bkbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (dkbVar.W != null) {
                    intValue = ((Spanned) dkbVar.c.getFieldText()).getSpanStart(dkbVar.W);
                    intValue2 = ((Spanned) dkbVar.c.getFieldText()).getSpanEnd(dkbVar.W);
                } else {
                    Integer num = dkbVar.b0;
                    if (num == null || dkbVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = dkbVar.c0.intValue();
                    dkbVar.c0 = null;
                    dkbVar.b0 = null;
                }
                Editable editText = dkbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (dkbVar.W != null) {
                    if (dkbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) dkbVar.c.getFieldText()).removeSpan(dkbVar.W);
                    }
                    dkbVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = dkbVar.c.getEditField() != null ? dkbVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(gl.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = yw3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = vl.e(dkbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(z77.U(e));
                                spannableString.setSpan(e == null ? new gm(parseLong, fontMetricsInt2) : new gm(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((gmVarArr = (gm[]) editText.getSpans(i14, i15, gm.class)) != null && gmVarArr.length > 0)) {
                            i2 = 3;
                            dkbVar.performHapticFeedback(i2, 1);
                            yw3.a(str3);
                            dkbVar.s = false;
                            dkbVar.w = true;
                            dkbVar.J = (byte) 0;
                            idbVar = dkbVar.d;
                            if (idbVar != null) {
                                idbVar.invalidate();
                                return;
                            }
                            return;
                        }
                        vw3[] vw3VarArr = (vw3[]) editText.getSpans(i14, i15, vw3.class);
                        if (vw3VarArr != null) {
                            for (vw3 vw3Var : vw3VarArr) {
                                editText.removeSpan(vw3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        dkbVar.performHapticFeedback(i2, 1);
                        yw3.a(str3);
                        dkbVar.s = false;
                        dkbVar.w = true;
                        dkbVar.J = (byte) 0;
                        idbVar = dkbVar.d;
                        if (idbVar != null) {
                        }
                    }
                }
                i2 = i3;
                dkbVar.performHapticFeedback(i2, 1);
                yw3.a(str3);
                dkbVar.s = false;
                dkbVar.w = true;
                dkbVar.J = (byte) 0;
                idbVar = dkbVar.d;
                if (idbVar != null) {
                }
                break;
            case 19:
                ((wmb) this.b).E0(i);
                return;
            case 20:
                qec qecVar8 = ((vmb) this.b).T1;
                if (qecVar8 != null) {
                    qecVar8.G(i - 1);
                    return;
                }
                return;
            case 21:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    cc9 adapter = editorAlert.i1.getAdapter();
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
                        eub eubVar = (eub) themeEditorView.e.get(i19);
                        int i20 = eubVar.e;
                        if (i20 == etb.Ee) {
                            dn2 dn2Var = themeEditorView.m;
                            yx0 i21 = zo8.i((Activity) dn2Var.c, false, 1, null);
                            i21.O = ue6.M0(2131752080, null);
                            i21.P = true;
                            CharSequence[] charSequenceArr2 = {ue6.M0(2131752070, null), ue6.M0(2131745374, null), ue6.M0(2131745381, null), ue6.M0(2131751557, null)};
                            b30 b30Var = new b30(dn2Var, (byte) 5);
                            i21.L = charSequenceArr2;
                            i21.M = null;
                            i21.K = b30Var;
                            i21.show();
                            return;
                        }
                        int w0 = etb.w0(eubVar.i, i20, false);
                        eubVar.h = w0;
                        if (i19 == 0) {
                            editorAlert.h1.c(w0);
                        }
                    }
                    editorAlert.A0(true);
                    return;
                }
                return;
            case 22:
                uvb uvbVar = (uvb) this.b;
                boolean z3 = uvbVar.Y0 != null;
                uvbVar.e1(i);
                if (z3 == (uvbVar.Y0 == null)) {
                    uvbVar.N0();
                    uvbVar.q1();
                }
                uvbVar.s1();
                uvbVar.L0[1].a(uvbVar.Y0 != null, true);
                uvbVar.R0.l1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = gl.M(52.0f);
                int i22 = left - M2;
                utb utbVar = uvbVar.R0;
                if (i22 < 0) {
                    utbVar.A0(i22, 0, null);
                    return;
                }
                int i23 = right + M2;
                if (i23 > utbVar.getMeasuredWidth()) {
                    utb utbVar2 = uvbVar.R0;
                    utbVar2.A0(i23 - utbVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 23:
                h2c h2cVar = (h2c) this.b;
                int i24 = h2cVar.I;
                HashSet hashSet2 = h2cVar.x;
                if (view instanceof ag5) {
                    ag5 ag5Var = (ag5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) ag5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        ag5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        ag5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && h2cVar.w != -1 && h2cVar.n.getVisibility() == 0) {
                        h2cVar.w = -1;
                        h2cVar.n.animate().setListener(null).cancel();
                        h2cVar.n.animate().translationY(i24).setDuration(200L).setListener(new d2c(h2cVar, b)).start();
                        ub9 ub9Var = h2cVar.s.getVisibility() == 0 ? h2cVar.b : h2cVar.a;
                        ub9Var.i1(false);
                        int M0 = ((a86) ub9Var.getLayoutManager()).M0();
                        if ((M0 == ub9Var.getAdapter().b() - 1 || (M0 == ub9Var.getAdapter().b() - 2 && ub9Var == h2cVar.a)) && (L = ub9Var.L(M0)) != null) {
                            int bottom = L.a.getBottom();
                            if (M0 == h2cVar.d.c - 2) {
                                bottom += gl.M(12.0f);
                            }
                            if (ub9Var.getMeasuredHeight() - bottom <= i24) {
                                ub9Var.setTranslationY(-(ub9Var.getMeasuredHeight() - bottom));
                                ub9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        h2cVar.a.setPadding(0, 0, 0, 0);
                        h2cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && h2cVar.n.getVisibility() == 8 && h2cVar.w != 1) {
                        h2cVar.w = 1;
                        h2cVar.n.setVisibility(0);
                        h2cVar.n.setTranslationY(i24);
                        h2cVar.n.animate().setListener(null).cancel();
                        h2cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new d2c(h2cVar, b2)).start();
                        h2cVar.a.setPadding(0, 0, 0, i24 - gl.M(12.0f));
                        h2cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        h2cVar.c.setText(ue6.a0("LeaveChats", null, 2131748745, ue6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    ub9 ub9Var2 = h2cVar.s.getVisibility() == 0 ? h2cVar.b : h2cVar.a;
                    int height = ub9Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        ub9Var2.A0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ((y4c) this.b).I0(view);
                return;
            case 25:
                y4c y4cVar = ((u4c) this.b).w0;
                long j6 = y4cVar.a;
                if (view instanceof g3c) {
                    qq4.n(y4cVar, j6, ((g3c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof v4c) {
                        v4c v4cVar = (v4c) view;
                        qq4.n(y4cVar, j6, v4cVar.O, v4cVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 26:
                a(i, view);
                return;
            case 27:
                ibc ibcVar = (ibc) this.b;
                cc9 adapter2 = ibcVar.n.getAdapter();
                bab babVar = ibcVar.w;
                if (adapter2 == babVar) {
                    stickerSetCovered = (TLRPC.StickerSetCovered) babVar.L.get(i);
                } else {
                    hbc hbcVar = ibcVar.s;
                    stickerSetCovered = i < hbcVar.x ? (TLRPC.StickerSetCovered) hbcVar.f.get(i) : null;
                }
                if (stickerSetCovered != null) {
                    ibcVar.b(stickerSetCovered.set, null);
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
