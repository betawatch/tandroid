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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc9 implements uf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        wac wacVar = (wac) this.b;
        ArrayList arrayList = wacVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        tac tacVar = (tac) arrayList.get(i);
        long j = tacVar.a;
        if (j != 0) {
            if (wacVar.V == j) {
                j = 0;
            }
            wacVar.V = j;
        } else {
            wacVar.W = tacVar.b.equals(wacVar.W) ? null : tacVar.b;
        }
        bm.e0(wacVar.S, new ejc((byte) 1));
        wacVar.l(false);
        wacVar.n();
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        ogc ogcVar = (ogc) this.b;
        lg9 adapter = ogcVar.n.getAdapter();
        afb afbVar = ogcVar.w;
        if (adapter == afbVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) afbVar.L.get(i);
        } else {
            ngc ngcVar = ogcVar.s;
            stickerSetCovered = i < ngcVar.x ? (TLRPC.StickerSetCovered) ngcVar.f.get(i) : null;
        }
        if (stickerSetCovered != null) {
            ogcVar.b(stickerSetCovered.set, null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:159|(3:161|(1:163)|164)|165|(2:167|(5:169|(1:171)(1:213)|(1:173)|(1:212)(5:177|178|179|(1:181)(1:209)|182)|(5:189|190|191|192|(2:194|195)(1:196))(3:199|(3:201|(2:204|202)|205)(1:207)|206))(6:214|215|190|191|192|(0)(0)))|216|215|190|191|192|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    @Override // uf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        qc9 qc9Var;
        kic G;
        kic G2;
        kic G3;
        kic G4;
        qcb[] qcbVarArr;
        TLRPC.StickerSet stickerSet;
        fpb fpbVar;
        int intValue;
        int intValue2;
        int i2;
        nib nibVar;
        CharSequence m;
        bn[] bnVarArr;
        ArrayList arrayList;
        hh9 M;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                tc9 tc9Var = (tc9) this.b;
                ArrayList arrayList2 = tc9Var.n;
                int d = tc9Var.f.d(i);
                if (d == 0) {
                    sc9 sc9Var = tc9Var.F;
                    if (sc9Var != null) {
                        sc9Var.j(db7.C1(((TLRPC.MessagePeerReaction) arrayList2.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList2.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (qc9Var = tc9Var.H) == null) {
                    return;
                }
                qc9Var.b(tc9Var.J);
                return;
            case 1:
                md9 md9Var = (md9) this.b;
                ld9 ld9Var = md9Var.h0;
                if (ld9Var == null || !(view instanceof kd9)) {
                    return;
                }
                ld9Var.m(md9Var, ((kd9) view).e, false, false);
                return;
            case 2:
                ((rd9) this.b).h0(view);
                return;
            case 3:
                ((bn9) this.b).e0(i, view);
                return;
            case 4:
                ly9 ly9Var = (ly9) this.b;
                if (i == 1) {
                    ly9Var.b0(2131745625, new CharSequence[]{"480p", "360p"}, new ld8((byte) 29));
                    return;
                }
                if (i == 2) {
                    ly9Var.b0(2131745635, new CharSequence[]{ki6.M0(2131745634, null), ki6.M0(2131745632, null), ki6.M0(2131745633, null)}, new jy9((byte) 0));
                    return;
                }
                if (i == 3) {
                    ly9Var.b0(2131745628, new CharSequence[]{"30 FPS", "60 FPS"}, new jy9((byte) 1));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        rn0 rn0Var = wsd.f;
                        boolean z = !rn0Var.a();
                        synchronized (rn0Var) {
                            rn0Var.b = z;
                            rn0Var.a = true;
                            ila.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((z30) ly9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = ly9.d;
                    if (b >= 3) {
                        ly9Var.b0(2131745636, charSequenceArr, new jy9((byte) 2));
                        return;
                    } else {
                        charSequenceArr[b] = ly9.a0(iArr[b]);
                        b++;
                    }
                }
            case 5:
                dba dbaVar = (dba) this.b;
                kic G5 = dbaVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((k49) view).y(true, true);
                        dbaVar.R1 = (TLObject) G5.H;
                        dbaVar.U0(true);
                        dbaVar.Z1.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                iba ibaVar = (iba) this.b;
                o61 o61Var = ibaVar.T1;
                HashSet hashSet = ibaVar.Q1;
                vjc vjcVar = ibaVar.X1;
                if (vjcVar == null || (G = vjcVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((m35) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((m35) view).c(true, true);
                        G.e = true;
                    }
                    o61Var.setEnabled(hashSet.size() > 0);
                    o61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 7:
                ((lba) this.b).U0(i, view);
                return;
            case 8:
                ((SessionsActivity) this.b).m0(i);
                return;
            case 9:
                rm5 rm5Var = (rm5) view;
                wna wnaVar = ((tna) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) sy6.d0(wnaVar.a).j1.get(i);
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
                if (rm5Var.F) {
                    wnaVar.N0(j2, rm5Var);
                    return;
                }
                tL_dialog.id = j2;
                wnaVar.J0(null, tL_dialog);
                boolean z2 = wnaVar.L1.h(j2) >= 0;
                if (rm5Var.x) {
                    rm5Var.w.a(z2, true);
                    return;
                }
                return;
            case 10:
                qta qtaVar = (qta) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= ek6.g()) {
                    return;
                }
                qtaVar.n1.a(qta.y0(i5));
                qtaVar.dismiss();
                return;
            case 11:
                q0b q0bVar = (q0b) this.b;
                kic G6 = q0bVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    oj7.s1(q0bVar.a).H3(q0bVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 12:
                ((m9b) this.b).N0(i);
                return;
            case 13:
                x8b x8bVar = (x8b) this.b;
                vjc vjcVar2 = x8bVar.S1;
                if (vjcVar2 == null || (G2 = vjcVar2.G(i - 1)) == null) {
                    return;
                }
                vjc vjcVar3 = x8bVar.S1;
                if (G2.d == -1) {
                    x8bVar.T1 = !x8bVar.T1;
                    vjcVar3.O(true);
                    x8bVar.j1.B0(0, bm.M(200.0f), f73.g);
                    return;
                }
                if (G2.J(y8b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = bm.X(x8bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.I1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = x8bVar.Q1.id;
                        g7b v = g7b.v(x8bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        b05 b05Var = new b05((Object) x8bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!oj7.s1(i6).j5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                g7b.d0(context, null);
                                return;
                            } else {
                                g7b.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!o21.b() && mj0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = oj7.s1(i6).o1(j4);
                            s33 s33Var = new s33();
                            s33Var.b = "inapp";
                            s33Var.a = tL_starsGiftOption.store_product;
                            mj0.h().o(Arrays.asList(s33Var.a()), new rh(v, b05Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = oj7.s1(i6).o1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = fy0.u(g7b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new kw8(v, b05Var, tL_inputInvoiceStars, (byte) 21));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                b9b b9bVar = (b9b) this.b;
                vjc vjcVar4 = b9bVar.V1;
                if (vjcVar4 == null || (G3 = vjcVar4.G(i - 1)) == null) {
                    return;
                }
                vjc vjcVar5 = b9bVar.V1;
                if (G3.d == -1) {
                    b9bVar.W1 = !b9bVar.W1;
                    vjcVar5.O(true);
                    return;
                } else {
                    if (G3.J(y8b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = bm.X(b9bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.I1;
                        }
                        if (X2 != null) {
                            g7b.v(b9bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new eh7(b9bVar, G3, (byte) 14), b9bVar.T1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                c9b c9bVar = (c9b) this.b;
                vjc vjcVar6 = c9bVar.P1;
                if (vjcVar6 == null || (G4 = vjcVar6.G(i - 1)) == null) {
                    return;
                }
                vjc vjcVar7 = c9bVar.P1;
                if (G4.d == -1) {
                    c9bVar.Q1 = !c9bVar.Q1;
                    vjcVar7.O(true);
                    c9bVar.j1.B0(0, bm.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(y8b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = bm.X(c9bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.I1;
                        }
                        if (X3 != null) {
                            g7b.v(c9bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new eh7(c9bVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                vbb vbbVar = (vbb) this.b;
                ArrayList arrayList3 = vbbVar.O;
                ArrayList arrayList4 = vbbVar.P;
                abb abbVar = vbbVar.X;
                int i7 = abbVar.J;
                if (i >= i7 && i <= abbVar.K) {
                    sbb sbbVar = (sbb) vbbVar.z0.get(i - i7);
                    od7 od7Var = new od7(vbbVar.b, sbbVar.b, true);
                    od7Var.f0 = sbbVar;
                    vbbVar.presentFragment(od7Var);
                    return;
                }
                int i8 = abbVar.V;
                if (i >= i8 && i <= abbVar.W) {
                    ((obb) vbbVar.R.get(i - i8)).b(vbbVar);
                    return;
                }
                int i9 = abbVar.S;
                if (i >= i9 && i <= abbVar.T) {
                    ((obb) arrayList4.get(i - i9)).b(vbbVar);
                    return;
                }
                int i10 = abbVar.Y;
                if (i >= i10 && i <= abbVar.Z) {
                    ((obb) vbbVar.Q.get(i - i10)).b(vbbVar);
                    return;
                }
                if (i == abbVar.a0) {
                    int size = arrayList3.size() - arrayList4.size();
                    int i11 = vbbVar.X.a0;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    abb abbVar2 = vbbVar.X;
                    if (abbVar2 != null) {
                        abbVar2.E();
                        vbbVar.T.setItemAnimator(vbbVar.Y);
                        vbbVar.X.p(i11 + 1, size);
                        vbbVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                tcb tcbVar = (tcb) this.b;
                if (i < 1 || (qcbVarArr = tcbVar.h3) == null) {
                    return;
                }
                qcb qcbVar = qcbVarArr[i - 1];
                int M2 = bm.M(64.0f);
                if (tcbVar.getMeasuredWidth() - view.getRight() < M2) {
                    tcbVar.B0(M2 - (tcbVar.getMeasuredWidth() - view.getRight()), 0, f73.h);
                } else if (view.getLeft() < M2) {
                    tcbVar.B0(-(M2 - view.getLeft()), 0, f73.h);
                }
                cnc cncVar = tcbVar.w3;
                if (cncVar != null) {
                    cncVar.a(qcbVar);
                    return;
                }
                return;
            case 18:
                seb sebVar = (seb) this.b;
                if (view instanceof meb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = sebVar.I1;
                    e eVar = sebVar.B1;
                    cyb cybVar = sebVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof gw1)) {
                            yeb.a(tL_messages_stickerSet, eVar, cybVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, cybVar, context2);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        o40.t(null, 2131744422, arrayList5, R.drawable.menu_sticker_add, arrayList7);
                        arrayList6.add(0);
                        arrayList5.add(ki6.M0(2131744429, null));
                        arrayList7.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList6.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        cyb cybVar2 = cybVar;
                        hi hiVar = new hi(o8Var, arrayList6, tL_messages_stickerSet, eVar, cybVar2);
                        int i12 = 0;
                        while (i12 < arrayList5.size()) {
                            cyb cybVar3 = cybVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, cybVar3);
                            cybVar2 = cybVar3;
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
                if (sebVar.H1) {
                    return;
                }
                if (sebVar.M1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) sebVar.j1.f.get(i);
                    if (stickerSetCovered != null) {
                        sebVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new seb(sebVar.D1, sebVar.B1, tL_inputStickerSetID, null, null, sebVar.H0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList8 = sebVar.O1;
                if (arrayList8 != null) {
                    if (i < 0 || i >= arrayList8.size()) {
                        return;
                    }
                    mga mgaVar = (mga) sebVar.O1.get(i);
                    sebVar.K1 = mgaVar;
                    if (mgaVar.c) {
                        TextView textView = sebVar.w1;
                        textView.setText(ry3.m(mgaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        sebVar.v1.l(vt5.g(sebVar.K1.a), null, null, null, null, sebVar.K1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sebVar.s1.getLayoutParams();
                        layoutParams.topMargin = sebVar.U1;
                        sebVar.s1.setLayoutParams(layoutParams);
                        sebVar.s1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(sebVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = sebVar.I1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                sebVar.J1 = sebVar.I1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < sebVar.J1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = sebVar.J1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = sebVar.w1;
                                textView2.setText(ry3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = sebVar.w1;
                String str2 = (String) sy6.d0(sebVar.a).d0.f(sebVar.J1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(ry3.m(str2, sebVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = sebVar.I1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !iz2.e().n(view)) {
                    sebVar.v1.getImageReceiver().b0(vt5.b(sebVar.J1), null, vt5.c(xf4.x(sebVar.J1.thumbs, 90, false, null, false), sebVar.J1), null, "webp", sebVar.I1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sebVar.s1.getLayoutParams();
                    layoutParams2.topMargin = sebVar.U1;
                    sebVar.s1.setLayoutParams(layoutParams2);
                    sebVar.s1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(sebVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 19:
                hpb hpbVar = (hpb) this.b;
                String str3 = ((gpb) view).a;
                if (!hpbVar.s || (fpbVar = hpbVar.c) == null || !(fpbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (hpbVar.W != null) {
                    intValue = ((Spanned) hpbVar.c.getFieldText()).getSpanStart(hpbVar.W);
                    intValue2 = ((Spanned) hpbVar.c.getFieldText()).getSpanEnd(hpbVar.W);
                } else {
                    Integer num = hpbVar.b0;
                    if (num == null || hpbVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = hpbVar.c0.intValue();
                    hpbVar.c0 = null;
                    hpbVar.b0 = null;
                }
                Editable editText = hpbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (hpbVar.W != null) {
                    if (hpbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) hpbVar.c.getFieldText()).removeSpan(hpbVar.W);
                    }
                    hpbVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = hpbVar.c.getEditField() != null ? hpbVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(bm.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = ry3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = qm.e(hpbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(db7.U(e));
                                spannableString.setSpan(e == null ? new bn(parseLong, fontMetricsInt2) : new bn(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((bnVarArr = (bn[]) editText.getSpans(i14, i15, bn.class)) != null && bnVarArr.length > 0)) {
                            i2 = 3;
                            hpbVar.performHapticFeedback(i2, 1);
                            ry3.a(str3);
                            hpbVar.s = false;
                            hpbVar.w = true;
                            hpbVar.J = (byte) 0;
                            nibVar = hpbVar.d;
                            if (nibVar != null) {
                                nibVar.invalidate();
                                return;
                            }
                            return;
                        }
                        oy3[] oy3VarArr = (oy3[]) editText.getSpans(i14, i15, oy3.class);
                        if (oy3VarArr != null) {
                            for (oy3 oy3Var : oy3VarArr) {
                                editText.removeSpan(oy3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        hpbVar.performHapticFeedback(i2, 1);
                        ry3.a(str3);
                        hpbVar.s = false;
                        hpbVar.w = true;
                        hpbVar.J = (byte) 0;
                        nibVar = hpbVar.d;
                        if (nibVar != null) {
                        }
                    }
                }
                i2 = i3;
                hpbVar.performHapticFeedback(i2, 1);
                ry3.a(str3);
                hpbVar.s = false;
                hpbVar.w = true;
                hpbVar.J = (byte) 0;
                nibVar = hpbVar.d;
                if (nibVar != null) {
                }
                break;
            case 20:
                ((bsb) this.b).F0(i);
                return;
            case 21:
                vjc vjcVar8 = ((asb) this.b).T1;
                if (vjcVar8 != null) {
                    vjcVar8.G(i - 1);
                    return;
                }
                return;
            case 22:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    lg9 adapter = editorAlert.i1.getAdapter();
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
                        kzb kzbVar = (kzb) themeEditorView.e.get(i19);
                        int i20 = kzbVar.e;
                        if (i20 == gyb.ye) {
                            mo2 mo2Var = themeEditorView.m;
                            vy0 i21 = ft8.i((Activity) mo2Var.c, false, 1, null);
                            i21.O = ki6.M0(2131752082, null);
                            i21.P = true;
                            CharSequence[] charSequenceArr2 = {ki6.M0(2131752072, null), ki6.M0(2131745290, null), ki6.M0(2131745297, null), ki6.M0(2131751559, null)};
                            y30 y30Var = new y30(mo2Var, (byte) 5);
                            i21.L = charSequenceArr2;
                            i21.M = null;
                            i21.K = y30Var;
                            i21.show();
                            return;
                        }
                        int v0 = gyb.v0(kzbVar.i, i20, false);
                        kzbVar.h = v0;
                        if (i19 == 0) {
                            editorAlert.h1.c(v0);
                        }
                    }
                    editorAlert.A0(true);
                    return;
                }
                return;
            case 23:
                a1c a1cVar = (a1c) this.b;
                boolean z3 = a1cVar.Y0 != null;
                a1cVar.f1(i);
                if (z3 == (a1cVar.Y0 == null)) {
                    a1cVar.O0();
                    a1cVar.r1();
                }
                a1cVar.t1();
                a1cVar.L0[1].a(a1cVar.Y0 != null, true);
                a1cVar.R0.m1();
                int left = view.getLeft();
                int right = view.getRight();
                int M3 = bm.M(52.0f);
                int i22 = left - M3;
                wyb wybVar = a1cVar.R0;
                if (i22 < 0) {
                    wybVar.B0(i22, 0, null);
                    return;
                }
                int i23 = right + M3;
                if (i23 > wybVar.getMeasuredWidth()) {
                    wyb wybVar2 = a1cVar.R0;
                    wybVar2.B0(i23 - wybVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 24:
                n7c n7cVar = (n7c) this.b;
                int i24 = n7cVar.I;
                HashSet hashSet2 = n7cVar.x;
                if (view instanceof mj5) {
                    mj5 mj5Var = (mj5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) mj5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        mj5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        mj5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && n7cVar.w != -1 && n7cVar.n.getVisibility() == 0) {
                        n7cVar.w = -1;
                        n7cVar.n.animate().setListener(null).cancel();
                        n7cVar.n.animate().translationY(i24).setDuration(200L).setListener(new j7c(n7cVar, b)).start();
                        gg9 gg9Var = n7cVar.s.getVisibility() == 0 ? n7cVar.b : n7cVar.a;
                        gg9Var.i1(false);
                        int M0 = ((qb6) gg9Var.getLayoutManager()).M0();
                        if ((M0 == gg9Var.getAdapter().b() - 1 || (M0 == gg9Var.getAdapter().b() - 2 && gg9Var == n7cVar.a)) && (M = gg9Var.M(M0)) != null) {
                            int bottom = M.a.getBottom();
                            if (M0 == n7cVar.d.c - 2) {
                                bottom += bm.M(12.0f);
                            }
                            if (gg9Var.getMeasuredHeight() - bottom <= i24) {
                                gg9Var.setTranslationY(-(gg9Var.getMeasuredHeight() - bottom));
                                gg9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        n7cVar.a.setPadding(0, 0, 0, 0);
                        n7cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && n7cVar.n.getVisibility() == 8 && n7cVar.w != 1) {
                        n7cVar.w = 1;
                        n7cVar.n.setVisibility(0);
                        n7cVar.n.setTranslationY(i24);
                        n7cVar.n.animate().setListener(null).cancel();
                        n7cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new j7c(n7cVar, b2)).start();
                        n7cVar.a.setPadding(0, 0, 0, i24 - bm.M(12.0f));
                        n7cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        n7cVar.c.setText(ki6.a0("LeaveChats", null, 2131748717, ki6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    gg9 gg9Var2 = n7cVar.s.getVisibility() == 0 ? n7cVar.b : n7cVar.a;
                    int height = gg9Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        gg9Var2.B0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ((dac) this.b).J0(view);
                return;
            case 26:
                dac dacVar = ((z9c) this.b).w0;
                long j6 = dacVar.a;
                if (view instanceof m8c) {
                    ps4.m(dacVar, j6, ((m8c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof aac) {
                        aac aacVar = (aac) view;
                        ps4.m(dacVar, j6, aacVar.N, aacVar.getMessageId());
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
