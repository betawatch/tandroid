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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hc9 implements sf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        uac uacVar = (uac) this.b;
        ArrayList arrayList = uacVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        rac racVar = (rac) arrayList.get(i);
        long j = racVar.a;
        if (j != 0) {
            if (uacVar.V == j) {
                j = 0;
            }
            uacVar.V = j;
        } else {
            uacVar.W = racVar.b.equals(uacVar.W) ? null : racVar.b;
        }
        bm.e0(uacVar.S, new cjc((byte) 1));
        uacVar.l(false);
        uacVar.n();
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        mgc mgcVar = (mgc) this.b;
        jg9 adapter = mgcVar.n.getAdapter();
        yeb yebVar = mgcVar.w;
        if (adapter == yebVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) yebVar.L.get(i);
        } else {
            lgc lgcVar = mgcVar.s;
            stickerSetCovered = i < lgcVar.x ? (TLRPC.StickerSetCovered) lgcVar.f.get(i) : null;
        }
        if (stickerSetCovered != null) {
            mgcVar.b(stickerSetCovered.set, null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:159|(3:161|(1:163)|164)|165|(2:167|(5:169|(1:171)(1:213)|(1:173)|(1:212)(5:177|178|179|(1:181)(1:209)|182)|(5:189|190|191|192|(2:194|195)(1:196))(3:199|(3:201|(2:204|202)|205)(1:207)|206))(6:214|215|190|191|192|(0)(0)))|216|215|190|191|192|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    @Override // sf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        oc9 oc9Var;
        iic G;
        iic G2;
        iic G3;
        iic G4;
        ocb[] ocbVarArr;
        TLRPC.StickerSet stickerSet;
        dpb dpbVar;
        int intValue;
        int intValue2;
        int i2;
        lib libVar;
        CharSequence m;
        bn[] bnVarArr;
        ArrayList arrayList;
        fh9 M;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                rc9 rc9Var = (rc9) this.b;
                ArrayList arrayList2 = rc9Var.n;
                int d = rc9Var.f.d(i);
                if (d == 0) {
                    qc9 qc9Var = rc9Var.F;
                    if (qc9Var != null) {
                        qc9Var.j(bb7.C1(((TLRPC.MessagePeerReaction) arrayList2.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList2.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (oc9Var = rc9Var.H) == null) {
                    return;
                }
                oc9Var.b(rc9Var.J);
                return;
            case 1:
                kd9 kd9Var = (kd9) this.b;
                jd9 jd9Var = kd9Var.h0;
                if (jd9Var == null || !(view instanceof id9)) {
                    return;
                }
                jd9Var.m(kd9Var, ((id9) view).e, false, false);
                return;
            case 2:
                ((pd9) this.b).h0(view);
                return;
            case 3:
                ((zm9) this.b).e0(i, view);
                return;
            case 4:
                jy9 jy9Var = (jy9) this.b;
                if (i == 1) {
                    jy9Var.b0(2131745625, new CharSequence[]{"480p", "360p"}, new jd8((byte) 29));
                    return;
                }
                if (i == 2) {
                    jy9Var.b0(2131745635, new CharSequence[]{ii6.M0(2131745634, null), ii6.M0(2131745632, null), ii6.M0(2131745633, null)}, new hy9((byte) 0));
                    return;
                }
                if (i == 3) {
                    jy9Var.b0(2131745628, new CharSequence[]{"30 FPS", "60 FPS"}, new hy9((byte) 1));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        rn0 rn0Var = usd.f;
                        boolean z = !rn0Var.a();
                        synchronized (rn0Var) {
                            rn0Var.b = z;
                            rn0Var.a = true;
                            gla.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((z30) jy9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = jy9.d;
                    if (b >= 3) {
                        jy9Var.b0(2131745636, charSequenceArr, new hy9((byte) 2));
                        return;
                    } else {
                        charSequenceArr[b] = jy9.a0(iArr[b]);
                        b++;
                    }
                }
            case 5:
                bba bbaVar = (bba) this.b;
                iic G5 = bbaVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((h49) view).y(true, true);
                        bbaVar.R1 = (TLObject) G5.H;
                        bbaVar.U0(true);
                        bbaVar.Z1.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                gba gbaVar = (gba) this.b;
                o61 o61Var = gbaVar.T1;
                HashSet hashSet = gbaVar.Q1;
                tjc tjcVar = gbaVar.X1;
                if (tjcVar == null || (G = tjcVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((k35) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((k35) view).c(true, true);
                        G.e = true;
                    }
                    o61Var.setEnabled(hashSet.size() > 0);
                    o61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 7:
                ((jba) this.b).U0(i, view);
                return;
            case 8:
                ((SessionsActivity) this.b).m0(i);
                return;
            case 9:
                pm5 pm5Var = (pm5) view;
                una unaVar = ((rna) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) qy6.d0(unaVar.a).j1.get(i);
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
                if (pm5Var.F) {
                    unaVar.N0(j2, pm5Var);
                    return;
                }
                tL_dialog.id = j2;
                unaVar.J0(null, tL_dialog);
                boolean z2 = unaVar.L1.h(j2) >= 0;
                if (pm5Var.x) {
                    pm5Var.w.a(z2, true);
                    return;
                }
                return;
            case 10:
                ota otaVar = (ota) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= ck6.g()) {
                    return;
                }
                otaVar.n1.a(ota.y0(i5));
                otaVar.dismiss();
                return;
            case 11:
                o0b o0bVar = (o0b) this.b;
                iic G6 = o0bVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    mj7.s1(o0bVar.a).H3(o0bVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 12:
                ((k9b) this.b).N0(i);
                return;
            case 13:
                u8b u8bVar = (u8b) this.b;
                tjc tjcVar2 = u8bVar.S1;
                if (tjcVar2 == null || (G2 = tjcVar2.G(i - 1)) == null) {
                    return;
                }
                tjc tjcVar3 = u8bVar.S1;
                if (G2.d == -1) {
                    u8bVar.T1 = !u8bVar.T1;
                    tjcVar3.O(true);
                    u8bVar.j1.B0(0, bm.M(200.0f), f73.g);
                    return;
                }
                if (G2.J(v8b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = bm.X(u8bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.I1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = u8bVar.Q1.id;
                        e7b v = e7b.v(u8bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        zz4 zz4Var = new zz4((Object) u8bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!mj7.s1(i6).j5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                e7b.d0(context, null);
                                return;
                            } else {
                                e7b.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!o21.b() && mj0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = mj7.s1(i6).o1(j4);
                            s33 s33Var = new s33();
                            s33Var.b = "inapp";
                            s33Var.a = tL_starsGiftOption.store_product;
                            mj0.h().o(Arrays.asList(s33Var.a()), new rh(v, zz4Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = mj7.s1(i6).o1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = fy0.u(e7b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new iw8(v, zz4Var, tL_inputInvoiceStars, (byte) 21));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                z8b z8bVar = (z8b) this.b;
                tjc tjcVar4 = z8bVar.V1;
                if (tjcVar4 == null || (G3 = tjcVar4.G(i - 1)) == null) {
                    return;
                }
                tjc tjcVar5 = z8bVar.V1;
                if (G3.d == -1) {
                    z8bVar.W1 = !z8bVar.W1;
                    tjcVar5.O(true);
                    return;
                } else {
                    if (G3.J(v8b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = bm.X(z8bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.I1;
                        }
                        if (X2 != null) {
                            e7b.v(z8bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new ch7(z8bVar, G3, (byte) 14), z8bVar.T1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                a9b a9bVar = (a9b) this.b;
                tjc tjcVar6 = a9bVar.P1;
                if (tjcVar6 == null || (G4 = tjcVar6.G(i - 1)) == null) {
                    return;
                }
                tjc tjcVar7 = a9bVar.P1;
                if (G4.d == -1) {
                    a9bVar.Q1 = !a9bVar.Q1;
                    tjcVar7.O(true);
                    a9bVar.j1.B0(0, bm.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(v8b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = bm.X(a9bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.I1;
                        }
                        if (X3 != null) {
                            e7b.v(a9bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new ch7(a9bVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                tbb tbbVar = (tbb) this.b;
                ArrayList arrayList3 = tbbVar.O;
                ArrayList arrayList4 = tbbVar.P;
                yab yabVar = tbbVar.X;
                int i7 = yabVar.J;
                if (i >= i7 && i <= yabVar.K) {
                    qbb qbbVar = (qbb) tbbVar.z0.get(i - i7);
                    md7 md7Var = new md7(tbbVar.b, qbbVar.b, true);
                    md7Var.f0 = qbbVar;
                    tbbVar.presentFragment(md7Var);
                    return;
                }
                int i8 = yabVar.V;
                if (i >= i8 && i <= yabVar.W) {
                    ((mbb) tbbVar.R.get(i - i8)).b(tbbVar);
                    return;
                }
                int i9 = yabVar.S;
                if (i >= i9 && i <= yabVar.T) {
                    ((mbb) arrayList4.get(i - i9)).b(tbbVar);
                    return;
                }
                int i10 = yabVar.Y;
                if (i >= i10 && i <= yabVar.Z) {
                    ((mbb) tbbVar.Q.get(i - i10)).b(tbbVar);
                    return;
                }
                if (i == yabVar.a0) {
                    int size = arrayList3.size() - arrayList4.size();
                    int i11 = tbbVar.X.a0;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    yab yabVar2 = tbbVar.X;
                    if (yabVar2 != null) {
                        yabVar2.E();
                        tbbVar.T.setItemAnimator(tbbVar.Y);
                        tbbVar.X.p(i11 + 1, size);
                        tbbVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                rcb rcbVar = (rcb) this.b;
                if (i < 1 || (ocbVarArr = rcbVar.h3) == null) {
                    return;
                }
                ocb ocbVar = ocbVarArr[i - 1];
                int M2 = bm.M(64.0f);
                if (rcbVar.getMeasuredWidth() - view.getRight() < M2) {
                    rcbVar.B0(M2 - (rcbVar.getMeasuredWidth() - view.getRight()), 0, f73.h);
                } else if (view.getLeft() < M2) {
                    rcbVar.B0(-(M2 - view.getLeft()), 0, f73.h);
                }
                zmc zmcVar = rcbVar.w3;
                if (zmcVar != null) {
                    zmcVar.a(ocbVar);
                    return;
                }
                return;
            case 18:
                qeb qebVar = (qeb) this.b;
                if (view instanceof keb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = qebVar.I1;
                    e eVar = qebVar.B1;
                    ayb aybVar = qebVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof gw1)) {
                            web.a(tL_messages_stickerSet, eVar, aybVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, aybVar, context2);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        o40.t(null, 2131744422, arrayList5, R.drawable.menu_sticker_add, arrayList7);
                        arrayList6.add(0);
                        arrayList5.add(ii6.M0(2131744429, null));
                        arrayList7.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList6.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        ayb aybVar2 = aybVar;
                        hi hiVar = new hi(o8Var, arrayList6, tL_messages_stickerSet, eVar, aybVar2);
                        int i12 = 0;
                        while (i12 < arrayList5.size()) {
                            ayb aybVar3 = aybVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, aybVar3);
                            aybVar2 = aybVar3;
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
                if (qebVar.H1) {
                    return;
                }
                if (qebVar.M1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) qebVar.j1.f.get(i);
                    if (stickerSetCovered != null) {
                        qebVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new qeb(qebVar.D1, qebVar.B1, tL_inputStickerSetID, null, null, qebVar.H0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList8 = qebVar.O1;
                if (arrayList8 != null) {
                    if (i < 0 || i >= arrayList8.size()) {
                        return;
                    }
                    kga kgaVar = (kga) qebVar.O1.get(i);
                    qebVar.K1 = kgaVar;
                    if (kgaVar.c) {
                        TextView textView = qebVar.w1;
                        textView.setText(ry3.m(kgaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        qebVar.v1.l(tt5.g(qebVar.K1.a), null, null, null, null, qebVar.K1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qebVar.s1.getLayoutParams();
                        layoutParams.topMargin = qebVar.U1;
                        qebVar.s1.setLayoutParams(layoutParams);
                        qebVar.s1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(qebVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = qebVar.I1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                qebVar.J1 = qebVar.I1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < qebVar.J1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = qebVar.J1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = qebVar.w1;
                                textView2.setText(ry3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = qebVar.w1;
                String str2 = (String) qy6.d0(qebVar.a).d0.f(qebVar.J1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(ry3.m(str2, qebVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = qebVar.I1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !iz2.e().n(view)) {
                    qebVar.v1.getImageReceiver().b0(tt5.b(qebVar.J1), null, tt5.c(xf4.x(qebVar.J1.thumbs, 90, false, null, false), qebVar.J1), null, "webp", qebVar.I1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) qebVar.s1.getLayoutParams();
                    layoutParams2.topMargin = qebVar.U1;
                    qebVar.s1.setLayoutParams(layoutParams2);
                    qebVar.s1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(qebVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 19:
                fpb fpbVar = (fpb) this.b;
                String str3 = ((epb) view).a;
                if (!fpbVar.s || (dpbVar = fpbVar.c) == null || !(dpbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (fpbVar.W != null) {
                    intValue = ((Spanned) fpbVar.c.getFieldText()).getSpanStart(fpbVar.W);
                    intValue2 = ((Spanned) fpbVar.c.getFieldText()).getSpanEnd(fpbVar.W);
                } else {
                    Integer num = fpbVar.b0;
                    if (num == null || fpbVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = fpbVar.c0.intValue();
                    fpbVar.c0 = null;
                    fpbVar.b0 = null;
                }
                Editable editText = fpbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (fpbVar.W != null) {
                    if (fpbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) fpbVar.c.getFieldText()).removeSpan(fpbVar.W);
                    }
                    fpbVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = fpbVar.c.getEditField() != null ? fpbVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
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
                                TLRPC.Document e = qm.e(fpbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(bb7.U(e));
                                spannableString.setSpan(e == null ? new bn(parseLong, fontMetricsInt2) : new bn(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((bnVarArr = (bn[]) editText.getSpans(i14, i15, bn.class)) != null && bnVarArr.length > 0)) {
                            i2 = 3;
                            fpbVar.performHapticFeedback(i2, 1);
                            ry3.a(str3);
                            fpbVar.s = false;
                            fpbVar.w = true;
                            fpbVar.J = (byte) 0;
                            libVar = fpbVar.d;
                            if (libVar != null) {
                                libVar.invalidate();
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
                        fpbVar.performHapticFeedback(i2, 1);
                        ry3.a(str3);
                        fpbVar.s = false;
                        fpbVar.w = true;
                        fpbVar.J = (byte) 0;
                        libVar = fpbVar.d;
                        if (libVar != null) {
                        }
                    }
                }
                i2 = i3;
                fpbVar.performHapticFeedback(i2, 1);
                ry3.a(str3);
                fpbVar.s = false;
                fpbVar.w = true;
                fpbVar.J = (byte) 0;
                libVar = fpbVar.d;
                if (libVar != null) {
                }
                break;
            case 20:
                ((yrb) this.b).F0(i);
                return;
            case 21:
                tjc tjcVar8 = ((xrb) this.b).T1;
                if (tjcVar8 != null) {
                    tjcVar8.G(i - 1);
                    return;
                }
                return;
            case 22:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    jg9 adapter = editorAlert.i1.getAdapter();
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
                        izb izbVar = (izb) themeEditorView.e.get(i19);
                        int i20 = izbVar.e;
                        if (i20 == eyb.ye) {
                            mo2 mo2Var = themeEditorView.m;
                            vy0 i21 = dt8.i((Activity) mo2Var.c, false, 1, null);
                            i21.O = ii6.M0(2131752082, null);
                            i21.P = true;
                            CharSequence[] charSequenceArr2 = {ii6.M0(2131752072, null), ii6.M0(2131745290, null), ii6.M0(2131745297, null), ii6.M0(2131751559, null)};
                            y30 y30Var = new y30(mo2Var, (byte) 5);
                            i21.L = charSequenceArr2;
                            i21.M = null;
                            i21.K = y30Var;
                            i21.show();
                            return;
                        }
                        int v0 = eyb.v0(izbVar.i, i20, false);
                        izbVar.h = v0;
                        if (i19 == 0) {
                            editorAlert.h1.c(v0);
                        }
                    }
                    editorAlert.A0(true);
                    return;
                }
                return;
            case 23:
                y0c y0cVar = (y0c) this.b;
                boolean z3 = y0cVar.Y0 != null;
                y0cVar.f1(i);
                if (z3 == (y0cVar.Y0 == null)) {
                    y0cVar.O0();
                    y0cVar.r1();
                }
                y0cVar.t1();
                y0cVar.L0[1].a(y0cVar.Y0 != null, true);
                y0cVar.R0.m1();
                int left = view.getLeft();
                int right = view.getRight();
                int M3 = bm.M(52.0f);
                int i22 = left - M3;
                uyb uybVar = y0cVar.R0;
                if (i22 < 0) {
                    uybVar.B0(i22, 0, null);
                    return;
                }
                int i23 = right + M3;
                if (i23 > uybVar.getMeasuredWidth()) {
                    uyb uybVar2 = y0cVar.R0;
                    uybVar2.B0(i23 - uybVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 24:
                l7c l7cVar = (l7c) this.b;
                int i24 = l7cVar.I;
                HashSet hashSet2 = l7cVar.x;
                if (view instanceof kj5) {
                    kj5 kj5Var = (kj5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) kj5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        kj5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        kj5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && l7cVar.w != -1 && l7cVar.n.getVisibility() == 0) {
                        l7cVar.w = -1;
                        l7cVar.n.animate().setListener(null).cancel();
                        l7cVar.n.animate().translationY(i24).setDuration(200L).setListener(new h7c(l7cVar, b)).start();
                        eg9 eg9Var = l7cVar.s.getVisibility() == 0 ? l7cVar.b : l7cVar.a;
                        eg9Var.i1(false);
                        int M0 = ((ob6) eg9Var.getLayoutManager()).M0();
                        if ((M0 == eg9Var.getAdapter().b() - 1 || (M0 == eg9Var.getAdapter().b() - 2 && eg9Var == l7cVar.a)) && (M = eg9Var.M(M0)) != null) {
                            int bottom = M.a.getBottom();
                            if (M0 == l7cVar.d.c - 2) {
                                bottom += bm.M(12.0f);
                            }
                            if (eg9Var.getMeasuredHeight() - bottom <= i24) {
                                eg9Var.setTranslationY(-(eg9Var.getMeasuredHeight() - bottom));
                                eg9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        l7cVar.a.setPadding(0, 0, 0, 0);
                        l7cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && l7cVar.n.getVisibility() == 8 && l7cVar.w != 1) {
                        l7cVar.w = 1;
                        l7cVar.n.setVisibility(0);
                        l7cVar.n.setTranslationY(i24);
                        l7cVar.n.animate().setListener(null).cancel();
                        l7cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new h7c(l7cVar, b2)).start();
                        l7cVar.a.setPadding(0, 0, 0, i24 - bm.M(12.0f));
                        l7cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        l7cVar.c.setText(ii6.a0("LeaveChats", null, 2131748717, ii6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    eg9 eg9Var2 = l7cVar.s.getVisibility() == 0 ? l7cVar.b : l7cVar.a;
                    int height = eg9Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        eg9Var2.B0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ((bac) this.b).J0(view);
                return;
            case 26:
                bac bacVar = ((x9c) this.b).w0;
                long j6 = bacVar.a;
                if (view instanceof k8c) {
                    ps4.m(bacVar, j6, ((k8c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof y9c) {
                        y9c y9cVar = (y9c) view;
                        ps4.m(bacVar, j6, y9cVar.N, y9cVar.getMessageId());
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
