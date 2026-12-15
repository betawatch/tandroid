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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc9 implements rf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        sac sacVar = (sac) this.b;
        ArrayList arrayList = sacVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        pac pacVar = (pac) arrayList.get(i);
        long j = pacVar.a;
        if (j != 0) {
            if (sacVar.V == j) {
                j = 0;
            }
            sacVar.V = j;
        } else {
            sacVar.W = pacVar.b.equals(sacVar.W) ? null : pacVar.b;
        }
        bm.e0(sacVar.S, new ajc((byte) 1));
        sacVar.l(false);
        sacVar.n();
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        kgc kgcVar = (kgc) this.b;
        ig9 adapter = kgcVar.n.getAdapter();
        xeb xebVar = kgcVar.w;
        if (adapter == xebVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) xebVar.L.get(i);
        } else {
            jgc jgcVar = kgcVar.s;
            stickerSetCovered = i < jgcVar.x ? (TLRPC.StickerSetCovered) jgcVar.f.get(i) : null;
        }
        if (stickerSetCovered != null) {
            kgcVar.b(stickerSetCovered.set, null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:159|(3:161|(1:163)|164)|165|(2:167|(5:169|(1:171)(1:213)|(1:173)|(1:212)(5:177|178|179|(1:181)(1:209)|182)|(5:189|190|191|192|(2:194|195)(1:196))(3:199|(3:201|(2:204|202)|205)(1:207)|206))(6:214|215|190|191|192|(0)(0)))|216|215|190|191|192|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    @Override // rf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        nc9 nc9Var;
        gic G;
        gic G2;
        gic G3;
        gic G4;
        ncb[] ncbVarArr;
        TLRPC.StickerSet stickerSet;
        zob zobVar;
        int intValue;
        int intValue2;
        int i2;
        iib iibVar;
        CharSequence m;
        bn[] bnVarArr;
        ArrayList arrayList;
        eh9 M;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                qc9 qc9Var = (qc9) this.b;
                ArrayList arrayList2 = qc9Var.n;
                int d = qc9Var.f.d(i);
                if (d == 0) {
                    pc9 pc9Var = qc9Var.F;
                    if (pc9Var != null) {
                        pc9Var.j(ab7.C1(((TLRPC.MessagePeerReaction) arrayList2.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList2.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (nc9Var = qc9Var.H) == null) {
                    return;
                }
                nc9Var.b(qc9Var.J);
                return;
            case 1:
                jd9 jd9Var = (jd9) this.b;
                id9 id9Var = jd9Var.h0;
                if (id9Var == null || !(view instanceof hd9)) {
                    return;
                }
                id9Var.m(jd9Var, ((hd9) view).e, false, false);
                return;
            case 2:
                ((od9) this.b).h0(view);
                return;
            case 3:
                ((ym9) this.b).e0(i, view);
                return;
            case 4:
                iy9 iy9Var = (iy9) this.b;
                if (i == 1) {
                    iy9Var.b0(2131745625, new CharSequence[]{"480p", "360p"}, new id8((byte) 29));
                    return;
                }
                if (i == 2) {
                    iy9Var.b0(2131745635, new CharSequence[]{hi6.M0(2131745634, null), hi6.M0(2131745632, null), hi6.M0(2131745633, null)}, new gy9((byte) 0));
                    return;
                }
                if (i == 3) {
                    iy9Var.b0(2131745628, new CharSequence[]{"30 FPS", "60 FPS"}, new gy9((byte) 1));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        rn0 rn0Var = ssd.f;
                        boolean z = !rn0Var.a();
                        synchronized (rn0Var) {
                            rn0Var.b = z;
                            rn0Var.a = true;
                            fla.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((z30) iy9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = iy9.d;
                    if (b >= 3) {
                        iy9Var.b0(2131745636, charSequenceArr, new gy9((byte) 2));
                        return;
                    } else {
                        charSequenceArr[b] = iy9.a0(iArr[b]);
                        b++;
                    }
                }
            case 5:
                aba abaVar = (aba) this.b;
                gic G5 = abaVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((g49) view).y(true, true);
                        abaVar.R1 = (TLObject) G5.H;
                        abaVar.U0(true);
                        abaVar.Z1.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                fba fbaVar = (fba) this.b;
                o61 o61Var = fbaVar.T1;
                HashSet hashSet = fbaVar.Q1;
                rjc rjcVar = fbaVar.X1;
                if (rjcVar == null || (G = rjcVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((j35) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((j35) view).c(true, true);
                        G.e = true;
                    }
                    o61Var.setEnabled(hashSet.size() > 0);
                    o61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 7:
                ((iba) this.b).U0(i, view);
                return;
            case 8:
                ((SessionsActivity) this.b).m0(i);
                return;
            case 9:
                om5 om5Var = (om5) view;
                tna tnaVar = ((qna) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) py6.d0(tnaVar.a).j1.get(i);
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
                if (om5Var.F) {
                    tnaVar.N0(j2, om5Var);
                    return;
                }
                tL_dialog.id = j2;
                tnaVar.J0(null, tL_dialog);
                boolean z2 = tnaVar.L1.h(j2) >= 0;
                if (om5Var.x) {
                    om5Var.w.a(z2, true);
                    return;
                }
                return;
            case 10:
                nta ntaVar = (nta) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= bk6.g()) {
                    return;
                }
                ntaVar.n1.a(nta.y0(i5));
                ntaVar.dismiss();
                return;
            case 11:
                n0b n0bVar = (n0b) this.b;
                gic G6 = n0bVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    lj7.s1(n0bVar.a).H3(n0bVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 12:
                ((j9b) this.b).N0(i);
                return;
            case 13:
                t8b t8bVar = (t8b) this.b;
                rjc rjcVar2 = t8bVar.S1;
                if (rjcVar2 == null || (G2 = rjcVar2.G(i - 1)) == null) {
                    return;
                }
                rjc rjcVar3 = t8bVar.S1;
                if (G2.d == -1) {
                    t8bVar.T1 = !t8bVar.T1;
                    rjcVar3.O(true);
                    t8bVar.j1.B0(0, bm.M(200.0f), f73.g);
                    return;
                }
                if (G2.J(u8b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = bm.X(t8bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.I1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = t8bVar.Q1.id;
                        d7b v = d7b.v(t8bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        yz4 yz4Var = new yz4((Object) t8bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!lj7.s1(i6).j5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                d7b.d0(context, null);
                                return;
                            } else {
                                d7b.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!o21.b() && mj0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = lj7.s1(i6).o1(j4);
                            s33 s33Var = new s33();
                            s33Var.b = "inapp";
                            s33Var.a = tL_starsGiftOption.store_product;
                            mj0.h().o(Arrays.asList(s33Var.a()), new rh(v, yz4Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = lj7.s1(i6).o1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = fy0.u(d7b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new hw8(v, yz4Var, tL_inputInvoiceStars, (byte) 21));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                y8b y8bVar = (y8b) this.b;
                rjc rjcVar4 = y8bVar.V1;
                if (rjcVar4 == null || (G3 = rjcVar4.G(i - 1)) == null) {
                    return;
                }
                rjc rjcVar5 = y8bVar.V1;
                if (G3.d == -1) {
                    y8bVar.W1 = !y8bVar.W1;
                    rjcVar5.O(true);
                    return;
                } else {
                    if (G3.J(u8b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = bm.X(y8bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.I1;
                        }
                        if (X2 != null) {
                            d7b.v(y8bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new bh7(y8bVar, G3, (byte) 14), y8bVar.T1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                z8b z8bVar = (z8b) this.b;
                rjc rjcVar6 = z8bVar.P1;
                if (rjcVar6 == null || (G4 = rjcVar6.G(i - 1)) == null) {
                    return;
                }
                rjc rjcVar7 = z8bVar.P1;
                if (G4.d == -1) {
                    z8bVar.Q1 = !z8bVar.Q1;
                    rjcVar7.O(true);
                    z8bVar.j1.B0(0, bm.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(u8b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = bm.X(z8bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.I1;
                        }
                        if (X3 != null) {
                            d7b.v(z8bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new bh7(z8bVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                sbb sbbVar = (sbb) this.b;
                ArrayList arrayList3 = sbbVar.O;
                ArrayList arrayList4 = sbbVar.P;
                xab xabVar = sbbVar.X;
                int i7 = xabVar.J;
                if (i >= i7 && i <= xabVar.K) {
                    pbb pbbVar = (pbb) sbbVar.z0.get(i - i7);
                    ld7 ld7Var = new ld7(sbbVar.b, pbbVar.b, true);
                    ld7Var.f0 = pbbVar;
                    sbbVar.presentFragment(ld7Var);
                    return;
                }
                int i8 = xabVar.V;
                if (i >= i8 && i <= xabVar.W) {
                    ((lbb) sbbVar.R.get(i - i8)).b(sbbVar);
                    return;
                }
                int i9 = xabVar.S;
                if (i >= i9 && i <= xabVar.T) {
                    ((lbb) arrayList4.get(i - i9)).b(sbbVar);
                    return;
                }
                int i10 = xabVar.Y;
                if (i >= i10 && i <= xabVar.Z) {
                    ((lbb) sbbVar.Q.get(i - i10)).b(sbbVar);
                    return;
                }
                if (i == xabVar.a0) {
                    int size = arrayList3.size() - arrayList4.size();
                    int i11 = sbbVar.X.a0;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    xab xabVar2 = sbbVar.X;
                    if (xabVar2 != null) {
                        xabVar2.E();
                        sbbVar.T.setItemAnimator(sbbVar.Y);
                        sbbVar.X.p(i11 + 1, size);
                        sbbVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                qcb qcbVar = (qcb) this.b;
                if (i < 1 || (ncbVarArr = qcbVar.h3) == null) {
                    return;
                }
                ncb ncbVar = ncbVarArr[i - 1];
                int M2 = bm.M(64.0f);
                if (qcbVar.getMeasuredWidth() - view.getRight() < M2) {
                    qcbVar.B0(M2 - (qcbVar.getMeasuredWidth() - view.getRight()), 0, f73.h);
                } else if (view.getLeft() < M2) {
                    qcbVar.B0(-(M2 - view.getLeft()), 0, f73.h);
                }
                xmc xmcVar = qcbVar.w3;
                if (xmcVar != null) {
                    xmcVar.a(ncbVar);
                    return;
                }
                return;
            case 18:
                peb pebVar = (peb) this.b;
                if (view instanceof jeb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pebVar.I1;
                    e eVar = pebVar.B1;
                    yxb yxbVar = pebVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof gw1)) {
                            veb.a(tL_messages_stickerSet, eVar, yxbVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, yxbVar, context2);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        o40.t(null, 2131744422, arrayList5, R.drawable.menu_sticker_add, arrayList7);
                        arrayList6.add(0);
                        arrayList5.add(hi6.M0(2131744429, null));
                        arrayList7.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList6.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        yxb yxbVar2 = yxbVar;
                        hi hiVar = new hi(o8Var, arrayList6, tL_messages_stickerSet, eVar, yxbVar2);
                        int i12 = 0;
                        while (i12 < arrayList5.size()) {
                            yxb yxbVar3 = yxbVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, yxbVar3);
                            yxbVar2 = yxbVar3;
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
                if (pebVar.H1) {
                    return;
                }
                if (pebVar.M1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) pebVar.j1.f.get(i);
                    if (stickerSetCovered != null) {
                        pebVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new peb(pebVar.D1, pebVar.B1, tL_inputStickerSetID, null, null, pebVar.H0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList8 = pebVar.O1;
                if (arrayList8 != null) {
                    if (i < 0 || i >= arrayList8.size()) {
                        return;
                    }
                    jga jgaVar = (jga) pebVar.O1.get(i);
                    pebVar.K1 = jgaVar;
                    if (jgaVar.c) {
                        TextView textView = pebVar.w1;
                        textView.setText(qy3.m(jgaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        pebVar.v1.l(st5.g(pebVar.K1.a), null, null, null, null, pebVar.K1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pebVar.s1.getLayoutParams();
                        layoutParams.topMargin = pebVar.U1;
                        pebVar.s1.setLayoutParams(layoutParams);
                        pebVar.s1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(pebVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = pebVar.I1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                pebVar.J1 = pebVar.I1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < pebVar.J1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = pebVar.J1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = pebVar.w1;
                                textView2.setText(qy3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = pebVar.w1;
                String str2 = (String) py6.d0(pebVar.a).d0.f(pebVar.J1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(qy3.m(str2, pebVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = pebVar.I1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !iz2.e().n(view)) {
                    pebVar.v1.getImageReceiver().b0(st5.b(pebVar.J1), null, st5.c(wf4.x(pebVar.J1.thumbs, 90, false, null, false), pebVar.J1), null, "webp", pebVar.I1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) pebVar.s1.getLayoutParams();
                    layoutParams2.topMargin = pebVar.U1;
                    pebVar.s1.setLayoutParams(layoutParams2);
                    pebVar.s1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(pebVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 19:
                bpb bpbVar = (bpb) this.b;
                String str3 = ((apb) view).a;
                if (!bpbVar.s || (zobVar = bpbVar.c) == null || !(zobVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (bpbVar.W != null) {
                    intValue = ((Spanned) bpbVar.c.getFieldText()).getSpanStart(bpbVar.W);
                    intValue2 = ((Spanned) bpbVar.c.getFieldText()).getSpanEnd(bpbVar.W);
                } else {
                    Integer num = bpbVar.b0;
                    if (num == null || bpbVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = bpbVar.c0.intValue();
                    bpbVar.c0 = null;
                    bpbVar.b0 = null;
                }
                Editable editText = bpbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (bpbVar.W != null) {
                    if (bpbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) bpbVar.c.getFieldText()).removeSpan(bpbVar.W);
                    }
                    bpbVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = bpbVar.c.getEditField() != null ? bpbVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(bm.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = qy3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = qm.e(bpbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(ab7.U(e));
                                spannableString.setSpan(e == null ? new bn(parseLong, fontMetricsInt2) : new bn(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((bnVarArr = (bn[]) editText.getSpans(i14, i15, bn.class)) != null && bnVarArr.length > 0)) {
                            i2 = 3;
                            bpbVar.performHapticFeedback(i2, 1);
                            qy3.a(str3);
                            bpbVar.s = false;
                            bpbVar.w = true;
                            bpbVar.J = (byte) 0;
                            iibVar = bpbVar.d;
                            if (iibVar != null) {
                                iibVar.invalidate();
                                return;
                            }
                            return;
                        }
                        ny3[] ny3VarArr = (ny3[]) editText.getSpans(i14, i15, ny3.class);
                        if (ny3VarArr != null) {
                            for (ny3 ny3Var : ny3VarArr) {
                                editText.removeSpan(ny3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        bpbVar.performHapticFeedback(i2, 1);
                        qy3.a(str3);
                        bpbVar.s = false;
                        bpbVar.w = true;
                        bpbVar.J = (byte) 0;
                        iibVar = bpbVar.d;
                        if (iibVar != null) {
                        }
                    }
                }
                i2 = i3;
                bpbVar.performHapticFeedback(i2, 1);
                qy3.a(str3);
                bpbVar.s = false;
                bpbVar.w = true;
                bpbVar.J = (byte) 0;
                iibVar = bpbVar.d;
                if (iibVar != null) {
                }
                break;
            case 20:
                ((urb) this.b).F0(i);
                return;
            case 21:
                rjc rjcVar8 = ((trb) this.b).T1;
                if (rjcVar8 != null) {
                    rjcVar8.G(i - 1);
                    return;
                }
                return;
            case 22:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    ig9 adapter = editorAlert.i1.getAdapter();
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
                        gzb gzbVar = (gzb) themeEditorView.e.get(i19);
                        int i20 = gzbVar.e;
                        if (i20 == cyb.ye) {
                            mo2 mo2Var = themeEditorView.m;
                            vy0 i21 = ct8.i((Activity) mo2Var.c, false, 1, null);
                            i21.O = hi6.M0(2131752082, null);
                            i21.P = true;
                            CharSequence[] charSequenceArr2 = {hi6.M0(2131752072, null), hi6.M0(2131745290, null), hi6.M0(2131745297, null), hi6.M0(2131751559, null)};
                            y30 y30Var = new y30(mo2Var, (byte) 5);
                            i21.L = charSequenceArr2;
                            i21.M = null;
                            i21.K = y30Var;
                            i21.show();
                            return;
                        }
                        int v0 = cyb.v0(gzbVar.i, i20, false);
                        gzbVar.h = v0;
                        if (i19 == 0) {
                            editorAlert.h1.c(v0);
                        }
                    }
                    editorAlert.A0(true);
                    return;
                }
                return;
            case 23:
                w0c w0cVar = (w0c) this.b;
                boolean z3 = w0cVar.Y0 != null;
                w0cVar.f1(i);
                if (z3 == (w0cVar.Y0 == null)) {
                    w0cVar.O0();
                    w0cVar.r1();
                }
                w0cVar.t1();
                w0cVar.L0[1].a(w0cVar.Y0 != null, true);
                w0cVar.R0.m1();
                int left = view.getLeft();
                int right = view.getRight();
                int M3 = bm.M(52.0f);
                int i22 = left - M3;
                syb sybVar = w0cVar.R0;
                if (i22 < 0) {
                    sybVar.B0(i22, 0, null);
                    return;
                }
                int i23 = right + M3;
                if (i23 > sybVar.getMeasuredWidth()) {
                    syb sybVar2 = w0cVar.R0;
                    sybVar2.B0(i23 - sybVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 24:
                j7c j7cVar = (j7c) this.b;
                int i24 = j7cVar.I;
                HashSet hashSet2 = j7cVar.x;
                if (view instanceof jj5) {
                    jj5 jj5Var = (jj5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) jj5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        jj5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        jj5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && j7cVar.w != -1 && j7cVar.n.getVisibility() == 0) {
                        j7cVar.w = -1;
                        j7cVar.n.animate().setListener(null).cancel();
                        j7cVar.n.animate().translationY(i24).setDuration(200L).setListener(new f7c(j7cVar, b)).start();
                        dg9 dg9Var = j7cVar.s.getVisibility() == 0 ? j7cVar.b : j7cVar.a;
                        dg9Var.i1(false);
                        int M0 = ((nb6) dg9Var.getLayoutManager()).M0();
                        if ((M0 == dg9Var.getAdapter().b() - 1 || (M0 == dg9Var.getAdapter().b() - 2 && dg9Var == j7cVar.a)) && (M = dg9Var.M(M0)) != null) {
                            int bottom = M.a.getBottom();
                            if (M0 == j7cVar.d.c - 2) {
                                bottom += bm.M(12.0f);
                            }
                            if (dg9Var.getMeasuredHeight() - bottom <= i24) {
                                dg9Var.setTranslationY(-(dg9Var.getMeasuredHeight() - bottom));
                                dg9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        j7cVar.a.setPadding(0, 0, 0, 0);
                        j7cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && j7cVar.n.getVisibility() == 8 && j7cVar.w != 1) {
                        j7cVar.w = 1;
                        j7cVar.n.setVisibility(0);
                        j7cVar.n.setTranslationY(i24);
                        j7cVar.n.animate().setListener(null).cancel();
                        j7cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new f7c(j7cVar, b2)).start();
                        j7cVar.a.setPadding(0, 0, 0, i24 - bm.M(12.0f));
                        j7cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        j7cVar.c.setText(hi6.a0("LeaveChats", null, 2131748717, hi6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    dg9 dg9Var2 = j7cVar.s.getVisibility() == 0 ? j7cVar.b : j7cVar.a;
                    int height = dg9Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        dg9Var2.B0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ((z9c) this.b).J0(view);
                return;
            case 26:
                z9c z9cVar = ((v9c) this.b).w0;
                long j6 = z9cVar.a;
                if (view instanceof i8c) {
                    os4.m(z9cVar, j6, ((i8c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof w9c) {
                        w9c w9cVar = (w9c) view;
                        os4.m(z9cVar, j6, w9cVar.N, w9cVar.getMessageId());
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
