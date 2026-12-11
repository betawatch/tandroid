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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb9 implements me9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cb9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        s8c s8cVar = (s8c) this.b;
        ArrayList arrayList = s8cVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        p8c p8cVar = (p8c) arrayList.get(i);
        long j = p8cVar.a;
        if (j != 0) {
            if (s8cVar.V == j) {
                j = 0;
            }
            s8cVar.V = j;
        } else {
            s8cVar.W = p8cVar.b.equals(s8cVar.W) ? null : p8cVar.b;
        }
        am.e0(s8cVar.S, new ahc((byte) 1));
        s8cVar.l(false);
        s8cVar.n();
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        kec kecVar = (kec) this.b;
        df9 adapter = kecVar.n.getAdapter();
        hdb hdbVar = kecVar.w;
        if (adapter == hdbVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) hdbVar.L.get(i);
        } else {
            jec jecVar = kecVar.s;
            stickerSetCovered = i < jecVar.x ? (TLRPC.StickerSetCovered) jecVar.f.get(i) : null;
        }
        if (stickerSetCovered != null) {
            kecVar.b(stickerSetCovered.set, null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:159|(3:161|(1:163)|164)|165|(2:167|(5:169|(1:171)(1:213)|(1:173)|(1:212)(5:177|178|179|(1:181)(1:209)|182)|(5:189|190|191|192|(2:194|195)(1:196))(3:199|(3:201|(2:204|202)|205)(1:207)|206))(6:214|215|190|191|192|(0)(0)))|216|215|190|191|192|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    @Override // me9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        jb9 jb9Var;
        ggc G;
        ggc G2;
        ggc G3;
        ggc G4;
        xab[] xabVarArr;
        TLRPC.StickerSet stickerSet;
        hnb hnbVar;
        int intValue;
        int intValue2;
        int i2;
        pgb pgbVar;
        CharSequence m;
        an[] anVarArr;
        ArrayList arrayList;
        zf9 L;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                mb9 mb9Var = (mb9) this.b;
                ArrayList arrayList2 = mb9Var.n;
                int d = mb9Var.f.d(i);
                if (d == 0) {
                    lb9 lb9Var = mb9Var.F;
                    if (lb9Var != null) {
                        lb9Var.i(ca7.C1(((TLRPC.MessagePeerReaction) arrayList2.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList2.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (jb9Var = mb9Var.H) == null) {
                    return;
                }
                jb9Var.b(mb9Var.J);
                return;
            case 1:
                ec9 ec9Var = (ec9) this.b;
                dc9 dc9Var = ec9Var.h0;
                if (dc9Var == null || !(view instanceof cc9)) {
                    return;
                }
                dc9Var.l(ec9Var, ((cc9) view).e, false, false);
                return;
            case 2:
                ((jc9) this.b).h0(view);
                return;
            case 3:
                ((sl9) this.b).e0(i, view);
                return;
            case 4:
                zw9 zw9Var = (zw9) this.b;
                if (i == 1) {
                    zw9Var.b0(2131745641, new CharSequence[]{"480p", "360p"}, new dc8((byte) 28));
                    return;
                }
                if (i == 2) {
                    zw9Var.b0(2131745651, new CharSequence[]{jh6.M0(2131745650, null), jh6.M0(2131745648, null), jh6.M0(2131745649, null)}, new dc8((byte) 29));
                    return;
                }
                if (i == 3) {
                    zw9Var.b0(2131745644, new CharSequence[]{"30 FPS", "60 FPS"}, new xw9(b));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        rn0 rn0Var = qqd.f;
                        boolean z = !rn0Var.a();
                        synchronized (rn0Var) {
                            rn0Var.b = z;
                            rn0Var.a = true;
                            sja.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((z30) zw9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = zw9.d;
                    if (b >= 3) {
                        zw9Var.b0(2131745652, charSequenceArr, new xw9(b2));
                        return;
                    } else {
                        charSequenceArr[b] = zw9.a0(iArr[b]);
                        b++;
                    }
                }
            case 5:
                s9a s9aVar = (s9a) this.b;
                ggc G5 = s9aVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((b39) view).w(true, true);
                        s9aVar.R1 = (TLObject) G5.H;
                        s9aVar.U0(true);
                        s9aVar.Z1.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                x9a x9aVar = (x9a) this.b;
                l61 l61Var = x9aVar.T1;
                HashSet hashSet = x9aVar.Q1;
                rhc rhcVar = x9aVar.X1;
                if (rhcVar == null || (G = rhcVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((u25) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((u25) view).c(true, true);
                        G.e = true;
                    }
                    l61Var.setEnabled(hashSet.size() > 0);
                    l61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 7:
                ((aaa) this.b).U0(i, view);
                return;
            case 8:
                ((SessionsActivity) this.b).m0(i);
                return;
            case 9:
                rl5 rl5Var = (rl5) view;
                gma gmaVar = ((dma) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) rx6.d0(gmaVar.a).j1.get(i);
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
                if (rl5Var.F) {
                    gmaVar.N0(j2, rl5Var);
                    return;
                }
                tL_dialog.id = j2;
                gmaVar.J0(null, tL_dialog);
                boolean z2 = gmaVar.L1.h(j2) >= 0;
                if (rl5Var.x) {
                    rl5Var.w.a(z2, true);
                    return;
                }
                return;
            case 10:
                bsa bsaVar = (bsa) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= dj6.g()) {
                    return;
                }
                bsaVar.n1.e(bsa.y0(i5));
                bsaVar.dismiss();
                return;
            case 11:
                aza azaVar = (aza) this.b;
                ggc G6 = azaVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    li7.s1(azaVar.a).H3(azaVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 12:
                ((t7b) this.b).N0(i);
                return;
            case 13:
                e7b e7bVar = (e7b) this.b;
                rhc rhcVar2 = e7bVar.S1;
                if (rhcVar2 == null || (G2 = rhcVar2.G(i - 1)) == null) {
                    return;
                }
                rhc rhcVar3 = e7bVar.S1;
                if (G2.d == -1) {
                    e7bVar.T1 = !e7bVar.T1;
                    rhcVar3.O(true);
                    e7bVar.j1.A0(0, am.M(200.0f), r63.g);
                    return;
                }
                if (G2.I(f7b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = am.X(e7bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.I1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = e7bVar.Q1.id;
                        o5b v = o5b.v(e7bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        iz4 iz4Var = new iz4((Object) e7bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!li7.s1(i6).j5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                o5b.d0(context, null);
                                return;
                            } else {
                                o5b.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!o21.b() && mj0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = li7.s1(i6).o1(j4);
                            f33 f33Var = new f33();
                            f33Var.b = "inapp";
                            f33Var.a = tL_starsGiftOption.store_product;
                            mj0.h().o(Arrays.asList(f33Var.a()), new qh(v, iz4Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = li7.s1(i6).o1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = fy0.u(o5b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new fv8(v, iz4Var, tL_inputInvoiceStars, (byte) 21));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                i7b i7bVar = (i7b) this.b;
                rhc rhcVar4 = i7bVar.V1;
                if (rhcVar4 == null || (G3 = rhcVar4.G(i - 1)) == null) {
                    return;
                }
                rhc rhcVar5 = i7bVar.V1;
                if (G3.d == -1) {
                    i7bVar.W1 = !i7bVar.W1;
                    rhcVar5.O(true);
                    return;
                } else {
                    if (G3.I(f7b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = am.X(i7bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.I1;
                        }
                        if (X2 != null) {
                            o5b.v(i7bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new yf7(i7bVar, G3, (byte) 14), i7bVar.T1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                j7b j7bVar = (j7b) this.b;
                rhc rhcVar6 = j7bVar.P1;
                if (rhcVar6 == null || (G4 = rhcVar6.G(i - 1)) == null) {
                    return;
                }
                rhc rhcVar7 = j7bVar.P1;
                if (G4.d == -1) {
                    j7bVar.Q1 = !j7bVar.Q1;
                    rhcVar7.O(true);
                    j7bVar.j1.A0(0, am.M(300.0f), null);
                    return;
                } else {
                    if (G4.I(f7b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = am.X(j7bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.I1;
                        }
                        if (X3 != null) {
                            o5b.v(j7bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new yf7(j7bVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                cab cabVar = (cab) this.b;
                ArrayList arrayList3 = cabVar.O;
                ArrayList arrayList4 = cabVar.P;
                h9b h9bVar = cabVar.X;
                int i7 = h9bVar.J;
                if (i >= i7 && i <= h9bVar.K) {
                    z9b z9bVar = (z9b) cabVar.z0.get(i - i7);
                    nc7 nc7Var = new nc7(cabVar.b, z9bVar.b, true);
                    nc7Var.f0 = z9bVar;
                    cabVar.presentFragment(nc7Var);
                    return;
                }
                int i8 = h9bVar.V;
                if (i >= i8 && i <= h9bVar.W) {
                    ((v9b) cabVar.R.get(i - i8)).b(cabVar);
                    return;
                }
                int i9 = h9bVar.S;
                if (i >= i9 && i <= h9bVar.T) {
                    ((v9b) arrayList4.get(i - i9)).b(cabVar);
                    return;
                }
                int i10 = h9bVar.Y;
                if (i >= i10 && i <= h9bVar.Z) {
                    ((v9b) cabVar.Q.get(i - i10)).b(cabVar);
                    return;
                }
                if (i == h9bVar.a0) {
                    int size = arrayList3.size() - arrayList4.size();
                    int i11 = cabVar.X.a0;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    h9b h9bVar2 = cabVar.X;
                    if (h9bVar2 != null) {
                        h9bVar2.E();
                        cabVar.T.setItemAnimator(cabVar.Y);
                        cabVar.X.p(i11 + 1, size);
                        cabVar.X.r(i11);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                abb abbVar = (abb) this.b;
                if (i < 1 || (xabVarArr = abbVar.h3) == null) {
                    return;
                }
                xab xabVar = xabVarArr[i - 1];
                int M = am.M(64.0f);
                if (abbVar.getMeasuredWidth() - view.getRight() < M) {
                    abbVar.A0(M - (abbVar.getMeasuredWidth() - view.getRight()), 0, r63.h);
                } else if (view.getLeft() < M) {
                    abbVar.A0(-(M - view.getLeft()), 0, r63.h);
                }
                xkc xkcVar = abbVar.w3;
                if (xkcVar != null) {
                    xkcVar.a(xabVar);
                    return;
                }
                return;
            case 18:
                adb adbVar = (adb) this.b;
                if (view instanceof ucb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = adbVar.I1;
                    e eVar = adbVar.B1;
                    ewb ewbVar = adbVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof hw1)) {
                            fdb.a(tL_messages_stickerSet, eVar, ewbVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, ewbVar, context2);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        j10.s(null, 2131744438, arrayList5, R.drawable.menu_sticker_add, arrayList7);
                        arrayList6.add(0);
                        arrayList5.add(jh6.M0(2131744445, null));
                        arrayList7.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList6.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        ewb ewbVar2 = ewbVar;
                        gi giVar = new gi(o8Var, arrayList6, tL_messages_stickerSet, eVar, ewbVar2);
                        int i12 = 0;
                        while (i12 < arrayList5.size()) {
                            ewb ewbVar3 = ewbVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, ewbVar3);
                            ewbVar2 = ewbVar3;
                            c.setTag(Integer.valueOf(i12));
                            c.setOnClickListener(giVar);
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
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
                if (adbVar.H1) {
                    return;
                }
                if (adbVar.M1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) adbVar.j1.f.get(i);
                    if (stickerSetCovered != null) {
                        adbVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new adb(adbVar.D1, adbVar.B1, tL_inputStickerSetID, null, null, adbVar.H0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList8 = adbVar.O1;
                if (arrayList8 != null) {
                    if (i < 0 || i >= arrayList8.size()) {
                        return;
                    }
                    bfa bfaVar = (bfa) adbVar.O1.get(i);
                    adbVar.K1 = bfaVar;
                    if (bfaVar.c) {
                        TextView textView = adbVar.w1;
                        textView.setText(ay3.m(bfaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        adbVar.v1.l(vs5.g(adbVar.K1.a), null, null, null, null, adbVar.K1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) adbVar.s1.getLayoutParams();
                        layoutParams.topMargin = adbVar.U1;
                        adbVar.s1.setLayoutParams(layoutParams);
                        adbVar.s1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(adbVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = adbVar.I1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                adbVar.J1 = adbVar.I1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < adbVar.J1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = adbVar.J1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = adbVar.w1;
                                textView2.setText(ay3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = adbVar.w1;
                String str2 = (String) rx6.d0(adbVar.a).d0.f(adbVar.J1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(ay3.m(str2, adbVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = adbVar.I1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !vy2.e().n(view)) {
                    adbVar.v1.getImageReceiver().b0(vs5.b(adbVar.J1), null, vs5.c(gf4.x(adbVar.J1.thumbs, 90, false, null, false), adbVar.J1), null, "webp", adbVar.I1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) adbVar.s1.getLayoutParams();
                    layoutParams2.topMargin = adbVar.U1;
                    adbVar.s1.setLayoutParams(layoutParams2);
                    adbVar.s1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(adbVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 19:
                jnb jnbVar = (jnb) this.b;
                String str3 = ((inb) view).a;
                if (!jnbVar.s || (hnbVar = jnbVar.c) == null || !(hnbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (jnbVar.W != null) {
                    intValue = ((Spanned) jnbVar.c.getFieldText()).getSpanStart(jnbVar.W);
                    intValue2 = ((Spanned) jnbVar.c.getFieldText()).getSpanEnd(jnbVar.W);
                } else {
                    Integer num = jnbVar.b0;
                    if (num == null || jnbVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = jnbVar.c0.intValue();
                    jnbVar.c0 = null;
                    jnbVar.b0 = null;
                }
                Editable editText = jnbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (jnbVar.W != null) {
                    if (jnbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) jnbVar.c.getFieldText()).removeSpan(jnbVar.W);
                    }
                    jnbVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = jnbVar.c.getEditField() != null ? jnbVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(am.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = ay3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = pm.e(jnbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(ca7.U(e));
                                spannableString.setSpan(e == null ? new an(parseLong, fontMetricsInt2) : new an(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((anVarArr = (an[]) editText.getSpans(i14, i15, an.class)) != null && anVarArr.length > 0)) {
                            i2 = 3;
                            jnbVar.performHapticFeedback(i2, 1);
                            ay3.a(str3);
                            jnbVar.s = false;
                            jnbVar.w = true;
                            jnbVar.J = (byte) 0;
                            pgbVar = jnbVar.d;
                            if (pgbVar != null) {
                                pgbVar.invalidate();
                                return;
                            }
                            return;
                        }
                        xx3[] xx3VarArr = (xx3[]) editText.getSpans(i14, i15, xx3.class);
                        if (xx3VarArr != null) {
                            for (xx3 xx3Var : xx3VarArr) {
                                editText.removeSpan(xx3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        jnbVar.performHapticFeedback(i2, 1);
                        ay3.a(str3);
                        jnbVar.s = false;
                        jnbVar.w = true;
                        jnbVar.J = (byte) 0;
                        pgbVar = jnbVar.d;
                        if (pgbVar != null) {
                        }
                    }
                }
                i2 = i3;
                jnbVar.performHapticFeedback(i2, 1);
                ay3.a(str3);
                jnbVar.s = false;
                jnbVar.w = true;
                jnbVar.J = (byte) 0;
                pgbVar = jnbVar.d;
                if (pgbVar != null) {
                }
                break;
            case 20:
                ((cqb) this.b).F0(i);
                return;
            case 21:
                rhc rhcVar8 = ((bqb) this.b).T1;
                if (rhcVar8 != null) {
                    rhcVar8.G(i - 1);
                    return;
                }
                return;
            case 22:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    df9 adapter = editorAlert.i1.getAdapter();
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
                        jxb jxbVar = (jxb) themeEditorView.e.get(i19);
                        int i20 = jxbVar.e;
                        if (i20 == jwb.Ee) {
                            ao2 ao2Var = themeEditorView.m;
                            vy0 i21 = zr8.i((Activity) ao2Var.c, false, 1, null);
                            i21.O = jh6.M0(2131752082, null);
                            i21.P = true;
                            CharSequence[] charSequenceArr2 = {jh6.M0(2131752072, null), jh6.M0(2131745306, null), jh6.M0(2131745313, null), jh6.M0(2131751559, null)};
                            y30 y30Var = new y30(ao2Var, (byte) 5);
                            i21.L = charSequenceArr2;
                            i21.M = null;
                            i21.K = y30Var;
                            i21.show();
                            return;
                        }
                        int x0 = jwb.x0(jxbVar.i, i20, false);
                        jxbVar.h = x0;
                        if (i19 == 0) {
                            editorAlert.h1.c(x0);
                        }
                    }
                    editorAlert.A0(true);
                    return;
                }
                return;
            case 23:
                zyb zybVar = (zyb) this.b;
                boolean z3 = zybVar.Y0 != null;
                zybVar.f1(i);
                if (z3 == (zybVar.Y0 == null)) {
                    zybVar.O0();
                    zybVar.r1();
                }
                zybVar.t1();
                zybVar.L0[1].a(zybVar.Y0 != null, true);
                zybVar.R0.m1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = am.M(52.0f);
                int i22 = left - M2;
                zwb zwbVar = zybVar.R0;
                if (i22 < 0) {
                    zwbVar.A0(i22, 0, null);
                    return;
                }
                int i23 = right + M2;
                if (i23 > zwbVar.getMeasuredWidth()) {
                    zwb zwbVar2 = zybVar.R0;
                    zwbVar2.A0(i23 - zwbVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 24:
                j5c j5cVar = (j5c) this.b;
                int i24 = j5cVar.I;
                HashSet hashSet2 = j5cVar.x;
                if (view instanceof mi5) {
                    mi5 mi5Var = (mi5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) mi5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        mi5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        mi5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && j5cVar.w != -1 && j5cVar.n.getVisibility() == 0) {
                        j5cVar.w = -1;
                        j5cVar.n.animate().setListener(null).cancel();
                        j5cVar.n.animate().translationY(i24).setDuration(200L).setListener(new f5c(j5cVar, b)).start();
                        ye9 ye9Var = j5cVar.s.getVisibility() == 0 ? j5cVar.b : j5cVar.a;
                        ye9Var.i1(false);
                        int M0 = ((pa6) ye9Var.getLayoutManager()).M0();
                        if ((M0 == ye9Var.getAdapter().b() - 1 || (M0 == ye9Var.getAdapter().b() - 2 && ye9Var == j5cVar.a)) && (L = ye9Var.L(M0)) != null) {
                            int bottom = L.a.getBottom();
                            if (M0 == j5cVar.d.c - 2) {
                                bottom += am.M(12.0f);
                            }
                            if (ye9Var.getMeasuredHeight() - bottom <= i24) {
                                ye9Var.setTranslationY(-(ye9Var.getMeasuredHeight() - bottom));
                                ye9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        j5cVar.a.setPadding(0, 0, 0, 0);
                        j5cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && j5cVar.n.getVisibility() == 8 && j5cVar.w != 1) {
                        j5cVar.w = 1;
                        j5cVar.n.setVisibility(0);
                        j5cVar.n.setTranslationY(i24);
                        j5cVar.n.animate().setListener(null).cancel();
                        j5cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new f5c(j5cVar, b2)).start();
                        j5cVar.a.setPadding(0, 0, 0, i24 - am.M(12.0f));
                        j5cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        j5cVar.c.setText(jh6.a0("LeaveChats", null, 2131748726, jh6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    ye9 ye9Var2 = j5cVar.s.getVisibility() == 0 ? j5cVar.b : j5cVar.a;
                    int height = ye9Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        ye9Var2.A0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ((z7c) this.b).J0(view);
                return;
            case 26:
                z7c z7cVar = ((v7c) this.b).w0;
                long j6 = z7cVar.a;
                if (view instanceof i6c) {
                    zr4.n(z7cVar, j6, ((i6c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof w7c) {
                        w7c w7cVar = (w7c) view;
                        zr4.n(z7cVar, j6, w7cVar.N, w7cVar.getMessageId());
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
