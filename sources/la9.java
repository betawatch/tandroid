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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class la9 implements hd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ la9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        z7c z7cVar = (z7c) this.b;
        ArrayList arrayList = z7cVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        w7c w7cVar = (w7c) arrayList.get(i);
        long j = w7cVar.a;
        if (j != 0) {
            if (z7cVar.V == j) {
                j = 0;
            }
            z7cVar.V = j;
        } else {
            z7cVar.W = w7cVar.b.equals(z7cVar.W) ? null : w7cVar.b;
        }
        pl.e0(z7cVar.S, new n7c((byte) 0));
        z7cVar.l(false);
        z7cVar.n();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:170|(3:172|(1:174)|175)|176|(2:178|(5:180|(1:182)(1:224)|(1:184)|(1:223)(5:188|189|190|(1:192)(1:220)|193)|(5:200|201|202|203|(2:205|206)(1:207))(3:210|(3:212|(2:215|213)|216)(1:218)|217))(6:225|226|201|202|203|(0)(0)))|227|226|201|202|203|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    @Override // hd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        rfc G;
        rfc G2;
        rfc G3;
        rfc G4;
        x9b[] x9bVarArr;
        TLRPC.StickerSet stickerSet;
        hmb hmbVar;
        int intValue;
        int intValue2;
        int i2;
        qfb qfbVar;
        CharSequence m;
        pm[] pmVarArr;
        ArrayList arrayList;
        ue9 L;
        TLRPC.StickerSetCovered stickerSetCovered;
        int i3 = 3;
        byte b = 2;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b2 = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                za9 za9Var = (za9) this.b;
                ya9 ya9Var = za9Var.h0;
                if (ya9Var == null || !(view instanceof xa9)) {
                    return;
                }
                ya9Var.j(za9Var, ((xa9) view).e, false, false);
                return;
            case 1:
                ((eb9) this.b).g0(view);
                return;
            case 2:
                ((vk9) this.b).d0(i, view);
                return;
            case 3:
                bw9 bw9Var = (bw9) this.b;
                if (i == 1) {
                    bw9Var.d0(2131745657, new CharSequence[]{"480p", "360p"}, new ab8((byte) 29));
                    return;
                }
                if (i == 2) {
                    bw9Var.d0(2131745667, new CharSequence[]{ag6.M0(2131745666, null), ag6.M0(2131745664, null), ag6.M0(2131745665, null)}, new zv9(b2));
                    return;
                }
                if (i == 3) {
                    bw9Var.d0(2131745660, new CharSequence[]{"30 FPS", "60 FPS"}, new zv9(b3));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        gn0 gn0Var = aqd.h;
                        gn0Var.a();
                        boolean z = !gn0Var.d;
                        synchronized (gn0Var) {
                            gn0Var.d = z;
                            gn0Var.c = true;
                            gn0Var.b = true;
                            tia.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((my0) bw9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = bw9.d;
                    if (b2 >= 3) {
                        bw9Var.d0(2131745668, charSequenceArr, new zv9(b));
                        return;
                    } else {
                        charSequenceArr[b2] = bw9.b0(iArr[b2]);
                        b2++;
                    }
                }
            case 4:
                u8a u8aVar = (u8a) this.b;
                rfc G5 = u8aVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((t19) view).w(true, true);
                        u8aVar.R1 = (TLObject) G5.H;
                        u8aVar.U0(true);
                        u8aVar.Z1.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                z8a z8aVar = (z8a) this.b;
                b61 b61Var = z8aVar.T1;
                HashSet hashSet = z8aVar.Q1;
                ahc ahcVar = z8aVar.X1;
                if (ahcVar == null || (G = ahcVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((k15) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((k15) view).c(true, true);
                        G.e = true;
                    }
                    b61Var.setEnabled(hashSet.size() > 0);
                    b61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 6:
                ((c9a) this.b).U0(i, view);
                return;
            case 7:
                ((SessionsActivity) this.b).l0(i);
                return;
            case 8:
                ik5 ik5Var = (ik5) view;
                fla flaVar = ((cla) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) sw6.d0(flaVar.a).j1.get(i);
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
                if (ik5Var.F) {
                    flaVar.N0(j2, ik5Var);
                    return;
                }
                tL_dialog.id = j2;
                flaVar.J0(null, tL_dialog);
                boolean z2 = flaVar.L1.h(j2) >= 0;
                if (ik5Var.x) {
                    ik5Var.w.a(z2, true);
                    return;
                }
                return;
            case 9:
                ara araVar = (ara) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= uh6.g()) {
                    return;
                }
                araVar.n1.a(ara.y0(i5));
                araVar.dismiss();
                return;
            case 10:
                bya byaVar = (bya) this.b;
                rfc G6 = byaVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    kh7.s1(byaVar.a).H3(byaVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 11:
                ((t6b) this.b).M0(i);
                return;
            case 12:
                d6b d6bVar = (d6b) this.b;
                ahc ahcVar2 = d6bVar.S1;
                if (ahcVar2 == null || (G2 = ahcVar2.G(i - 1)) == null) {
                    return;
                }
                ahc ahcVar3 = d6bVar.S1;
                if (G2.d == -1) {
                    d6bVar.T1 = !d6bVar.T1;
                    ahcVar3.O(true);
                    d6bVar.j1.A0(0, pl.M(200.0f), j63.g);
                    return;
                }
                if (G2.I(e6b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = pl.X(d6bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = d6bVar.Q1.id;
                        o4b v = o4b.v(d6bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        az4 az4Var = new az4((Object) d6bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!kh7.s1(i6).j5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                o4b.d0(context, null);
                                return;
                            } else {
                                o4b.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!e21.b() && bj0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = kh7.s1(i6).o1(j4);
                            j5 j5Var = new j5();
                            j5Var.b = "inapp";
                            j5Var.a = tL_starsGiftOption.store_product;
                            bj0.h().o(Arrays.asList(j5Var.a()), new fh(v, az4Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = kh7.s1(i6).o1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = vx0.u(o4b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new du8(v, az4Var, tL_inputInvoiceStars, (byte) 20));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                h6b h6bVar = (h6b) this.b;
                ahc ahcVar4 = h6bVar.V1;
                if (ahcVar4 == null || (G3 = ahcVar4.G(i - 1)) == null) {
                    return;
                }
                ahc ahcVar5 = h6bVar.V1;
                if (G3.d == -1) {
                    h6bVar.W1 = !h6bVar.W1;
                    ahcVar5.O(true);
                    return;
                } else {
                    if (G3.I(e6b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = pl.X(h6bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.H1;
                        }
                        if (X2 != null) {
                            o4b.v(h6bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new xe7(h6bVar, G3, (byte) 14), h6bVar.T1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 14:
                i6b i6bVar = (i6b) this.b;
                ahc ahcVar6 = i6bVar.P1;
                if (ahcVar6 == null || (G4 = ahcVar6.G(i - 1)) == null) {
                    return;
                }
                ahc ahcVar7 = i6bVar.P1;
                if (G4.d == -1) {
                    i6bVar.Q1 = !i6bVar.Q1;
                    ahcVar7.O(true);
                    i6bVar.j1.A0(0, pl.M(300.0f), null);
                    return;
                } else {
                    if (G4.I(e6b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = pl.X(i6bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.H1;
                        }
                        if (X3 != null) {
                            o4b.v(i6bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new xe7(i6bVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                c9b c9bVar = (c9b) this.b;
                ArrayList arrayList2 = c9bVar.O;
                ArrayList arrayList3 = c9bVar.P;
                h8b h8bVar = c9bVar.X;
                int i7 = h8bVar.J;
                if (i >= i7 && i <= h8bVar.K) {
                    z8b z8bVar = (z8b) c9bVar.z0.get(i - i7);
                    nb7 nb7Var = new nb7(c9bVar.b, z8bVar.b, true);
                    nb7Var.f0 = z8bVar;
                    c9bVar.presentFragment(nb7Var);
                    return;
                }
                int i8 = h8bVar.V;
                if (i >= i8 && i <= h8bVar.W) {
                    ((v8b) c9bVar.R.get(i - i8)).b(c9bVar);
                    return;
                }
                int i9 = h8bVar.S;
                if (i >= i9 && i <= h8bVar.T) {
                    ((v8b) arrayList3.get(i - i9)).b(c9bVar);
                    return;
                }
                int i10 = h8bVar.Y;
                if (i >= i10 && i <= h8bVar.Z) {
                    ((v8b) c9bVar.Q.get(i - i10)).b(c9bVar);
                    return;
                }
                if (i == h8bVar.a0) {
                    int size = arrayList2.size() - arrayList3.size();
                    int i11 = c9bVar.X.a0;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    h8b h8bVar2 = c9bVar.X;
                    if (h8bVar2 != null) {
                        h8bVar2.E();
                        c9bVar.T.setItemAnimator(c9bVar.Y);
                        c9bVar.X.p(i11 + 1, size);
                        c9bVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                aab aabVar = (aab) this.b;
                if (i < 1 || (x9bVarArr = aabVar.g3) == null) {
                    return;
                }
                x9b x9bVar = x9bVarArr[i - 1];
                int M = pl.M(64.0f);
                if (aabVar.getMeasuredWidth() - view.getRight() < M) {
                    aabVar.A0(M - (aabVar.getMeasuredWidth() - view.getRight()), 0, j63.h);
                } else if (view.getLeft() < M) {
                    aabVar.A0(-(M - view.getLeft()), 0, j63.h);
                }
                fkc fkcVar = aabVar.v3;
                if (fkcVar != null) {
                    fkcVar.a(x9bVar);
                    return;
                }
                return;
            case 17:
                zbb zbbVar = (zbb) this.b;
                if (view instanceof tbb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zbbVar.I1;
                    e eVar = zbbVar.B1;
                    hvb hvbVar = zbbVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof bw1)) {
                            ecb.a(tL_messages_stickerSet, eVar, hvbVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, hvbVar, context2);
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        a10.s(null, 2131744460, arrayList4, R.drawable.menu_sticker_add, arrayList6);
                        arrayList5.add(0);
                        arrayList4.add(ag6.M0(2131744467, null));
                        arrayList6.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList5.add(1);
                        n8 n8Var = new n8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        hvb hvbVar2 = hvbVar;
                        vh vhVar = new vh(n8Var, arrayList5, tL_messages_stickerSet, eVar, hvbVar2);
                        int i12 = 0;
                        while (i12 < arrayList4.size()) {
                            hvb hvbVar3 = hvbVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList6.get(i12)).intValue(), (CharSequence) arrayList4.get(i12), false, hvbVar3);
                            hvbVar2 = hvbVar3;
                            c.setTag(Integer.valueOf(i12));
                            c.setOnClickListener(vhVar);
                            i12++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        n8Var.c = (short) 100;
                        n8Var.g = true;
                        n8Var.setOutsideTouchable(true);
                        n8Var.setClippingEnabled(true);
                        n8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        n8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                        n8Var.setInputMethodMode(2);
                        n8Var.getContentView().setFocusableInTouchMode(true);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        n8Var.showAtLocation(view, 0, ((view.getMeasuredWidth() / 2) + iArr2[0]) - (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() / 2), ((view.getMeasuredHeight() / 2) + iArr2[1]) - (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() / 2));
                        n8Var.b();
                        return;
                    }
                    return;
                }
                if (zbbVar.H1) {
                    return;
                }
                if (zbbVar.M1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) zbbVar.j1.f.get(i);
                    if (stickerSetCovered2 != null) {
                        zbbVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered2.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new zbb(zbbVar.D1, zbbVar.B1, tL_inputStickerSetID, null, null, zbbVar.H0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList7 = zbbVar.O1;
                if (arrayList7 != null) {
                    if (i < 0 || i >= arrayList7.size()) {
                        return;
                    }
                    dea deaVar = (dea) zbbVar.O1.get(i);
                    zbbVar.K1 = deaVar;
                    if (deaVar.c) {
                        TextView textView = zbbVar.w1;
                        textView.setText(ux3.m(deaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        zbbVar.v1.l(lr5.g(zbbVar.K1.a), null, null, null, null, zbbVar.K1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zbbVar.s1.getLayoutParams();
                        layoutParams.topMargin = zbbVar.U1;
                        zbbVar.s1.setLayoutParams(layoutParams);
                        zbbVar.s1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zbbVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = zbbVar.I1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                zbbVar.J1 = zbbVar.I1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < zbbVar.J1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = zbbVar.J1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = zbbVar.w1;
                                textView2.setText(ux3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = zbbVar.w1;
                String str2 = (String) sw6.d0(zbbVar.a).d0.f(zbbVar.J1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(ux3.m(str2, zbbVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = zbbVar.I1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !oy2.e().n(view)) {
                    zbbVar.v1.getImageReceiver().b0(lr5.b(zbbVar.J1), null, lr5.c(ze4.x(zbbVar.J1.thumbs, 90, false, null, false), zbbVar.J1), null, "webp", zbbVar.I1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zbbVar.s1.getLayoutParams();
                    layoutParams2.topMargin = zbbVar.U1;
                    zbbVar.s1.setLayoutParams(layoutParams2);
                    zbbVar.s1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(zbbVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 18:
                jmb jmbVar = (jmb) this.b;
                String str3 = ((imb) view).a;
                if (!jmbVar.s || (hmbVar = jmbVar.c) == null || !(hmbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (jmbVar.W != null) {
                    intValue = ((Spanned) jmbVar.c.getFieldText()).getSpanStart(jmbVar.W);
                    intValue2 = ((Spanned) jmbVar.c.getFieldText()).getSpanEnd(jmbVar.W);
                } else {
                    Integer num = jmbVar.b0;
                    if (num == null || jmbVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = jmbVar.c0.intValue();
                    jmbVar.c0 = null;
                    jmbVar.b0 = null;
                }
                Editable editText = jmbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (jmbVar.W != null) {
                    if (jmbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) jmbVar.c.getFieldText()).removeSpan(jmbVar.W);
                    }
                    jmbVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = jmbVar.c.getEditField() != null ? jmbVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(pl.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = ux3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = em.e(jmbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(e97.U(e));
                                spannableString.setSpan(e == null ? new pm(parseLong, fontMetricsInt2) : new pm(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((pmVarArr = (pm[]) editText.getSpans(i14, i15, pm.class)) != null && pmVarArr.length > 0)) {
                            i2 = 3;
                            jmbVar.performHapticFeedback(i2, 1);
                            ux3.a(str3);
                            jmbVar.s = false;
                            jmbVar.w = true;
                            jmbVar.J = (byte) 0;
                            qfbVar = jmbVar.d;
                            if (qfbVar != null) {
                                qfbVar.invalidate();
                                return;
                            }
                            return;
                        }
                        rx3[] rx3VarArr = (rx3[]) editText.getSpans(i14, i15, rx3.class);
                        if (rx3VarArr != null) {
                            for (rx3 rx3Var : rx3VarArr) {
                                editText.removeSpan(rx3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        jmbVar.performHapticFeedback(i2, 1);
                        ux3.a(str3);
                        jmbVar.s = false;
                        jmbVar.w = true;
                        jmbVar.J = (byte) 0;
                        qfbVar = jmbVar.d;
                        if (qfbVar != null) {
                        }
                    }
                }
                i2 = i3;
                jmbVar.performHapticFeedback(i2, 1);
                ux3.a(str3);
                jmbVar.s = false;
                jmbVar.w = true;
                jmbVar.J = (byte) 0;
                qfbVar = jmbVar.d;
                if (qfbVar != null) {
                }
                break;
            case 19:
                ((cpb) this.b).E0(i);
                return;
            case 20:
                ahc ahcVar8 = ((bpb) this.b).T1;
                if (ahcVar8 != null) {
                    ahcVar8.G(i - 1);
                    return;
                }
                return;
            case 21:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    yd9 adapter = editorAlert.i1.getAdapter();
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
                        lwb lwbVar = (lwb) themeEditorView.e.get(i19);
                        int i20 = lwbVar.e;
                        if (i20 == lvb.Ee) {
                            rn2 rn2Var = themeEditorView.m;
                            ly0 i21 = xq8.i((Activity) rn2Var.c, false, 1, null);
                            i21.O = ag6.M0(2131752080, null);
                            i21.P = true;
                            CharSequence[] charSequenceArr2 = {ag6.M0(2131752070, null), ag6.M0(2131745328, null), ag6.M0(2131745335, null), ag6.M0(2131751557, null)};
                            p30 p30Var = new p30(rn2Var, (byte) 5);
                            i21.L = charSequenceArr2;
                            i21.M = null;
                            i21.K = p30Var;
                            i21.show();
                            return;
                        }
                        int w0 = lvb.w0(lwbVar.i, i20, false);
                        lwbVar.h = w0;
                        if (i19 == 0) {
                            editorAlert.h1.c(w0);
                        }
                    }
                    editorAlert.A0(true);
                    return;
                }
                return;
            case 22:
                cyb cybVar = (cyb) this.b;
                boolean z3 = cybVar.Y0 != null;
                cybVar.e1(i);
                if (z3 == (cybVar.Y0 == null)) {
                    cybVar.N0();
                    cybVar.q1();
                }
                cybVar.s1();
                cybVar.L0[1].a(cybVar.Y0 != null, true);
                cybVar.R0.l1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = pl.M(52.0f);
                int i22 = left - M2;
                bwb bwbVar = cybVar.R0;
                if (i22 < 0) {
                    bwbVar.A0(i22, 0, null);
                    return;
                }
                int i23 = right + M2;
                if (i23 > bwbVar.getMeasuredWidth()) {
                    bwb bwbVar2 = cybVar.R0;
                    bwbVar2.A0(i23 - bwbVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 23:
                o4c o4cVar = (o4c) this.b;
                int i24 = o4cVar.I;
                HashSet hashSet2 = o4cVar.x;
                if (view instanceof dh5) {
                    dh5 dh5Var = (dh5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) dh5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        dh5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        dh5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && o4cVar.w != -1 && o4cVar.n.getVisibility() == 0) {
                        o4cVar.w = -1;
                        o4cVar.n.animate().setListener(null).cancel();
                        o4cVar.n.animate().translationY(i24).setDuration(200L).setListener(new k4c(o4cVar, b2)).start();
                        td9 td9Var = o4cVar.s.getVisibility() == 0 ? o4cVar.b : o4cVar.a;
                        td9Var.h1(false);
                        int M0 = ((g96) td9Var.getLayoutManager()).M0();
                        if ((M0 == td9Var.getAdapter().b() - 1 || (M0 == td9Var.getAdapter().b() - 2 && td9Var == o4cVar.a)) && (L = td9Var.L(M0)) != null) {
                            int bottom = L.a.getBottom();
                            if (M0 == o4cVar.d.c - 2) {
                                bottom += pl.M(12.0f);
                            }
                            if (td9Var.getMeasuredHeight() - bottom <= i24) {
                                td9Var.setTranslationY(-(td9Var.getMeasuredHeight() - bottom));
                                td9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        o4cVar.a.setPadding(0, 0, 0, 0);
                        o4cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && o4cVar.n.getVisibility() == 8 && o4cVar.w != 1) {
                        o4cVar.w = 1;
                        o4cVar.n.setVisibility(0);
                        o4cVar.n.setTranslationY(i24);
                        o4cVar.n.animate().setListener(null).cancel();
                        o4cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new k4c(o4cVar, b3)).start();
                        o4cVar.a.setPadding(0, 0, 0, i24 - pl.M(12.0f));
                        o4cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        o4cVar.c.setText(ag6.a0("LeaveChats", null, 2131748742, ag6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    td9 td9Var2 = o4cVar.s.getVisibility() == 0 ? o4cVar.b : o4cVar.a;
                    int height = td9Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        td9Var2.A0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ((f7c) this.b).I0(view);
                return;
            case 25:
                f7c f7cVar = ((b7c) this.b).w0;
                long j6 = f7cVar.a;
                if (view instanceof n5c) {
                    tr4.n(f7cVar, j6, ((n5c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof c7c) {
                        c7c c7cVar = (c7c) view;
                        tr4.n(f7cVar, j6, c7cVar.O, c7cVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 26:
                a(i, view);
                return;
            case 27:
                qdc qdcVar = (qdc) this.b;
                yd9 adapter2 = qdcVar.n.getAdapter();
                gcb gcbVar = qdcVar.w;
                if (adapter2 == gcbVar) {
                    stickerSetCovered = (TLRPC.StickerSetCovered) gcbVar.L.get(i);
                } else {
                    pdc pdcVar = qdcVar.s;
                    stickerSetCovered = i < pdcVar.x ? (TLRPC.StickerSetCovered) pdcVar.f.get(i) : null;
                }
                if (stickerSetCovered != null) {
                    qdcVar.b(stickerSetCovered.set, null);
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
