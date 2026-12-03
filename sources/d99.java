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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d99 implements ac9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d99(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        l6c l6cVar = (l6c) this.b;
        ArrayList arrayList = l6cVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        i6c i6cVar = (i6c) arrayList.get(i);
        long j = i6cVar.a;
        if (j != 0) {
            if (l6cVar.V == j) {
                j = 0;
            }
            l6cVar.V = j;
        } else {
            l6cVar.W = i6cVar.b.equals(l6cVar.W) ? null : i6cVar.b;
        }
        pl.e0(l6cVar.S, new z5c((byte) 0));
        l6cVar.l(false);
        l6cVar.n();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:170|(3:172|(1:174)|175)|176|(2:178|(5:180|(1:182)(1:224)|(1:184)|(1:223)(5:188|189|190|(1:192)(1:220)|193)|(5:200|201|202|203|(2:205|206)(1:207))(3:210|(3:212|(2:215|213)|216)(1:218)|217))(6:225|226|201|202|203|(0)(0)))|227|226|201|202|203|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    @Override // ac9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        cec G;
        cec G2;
        cec G3;
        cec G4;
        k8b[] k8bVarArr;
        TLRPC.StickerSet stickerSet;
        ukb ukbVar;
        int intValue;
        int intValue2;
        int i2;
        beb bebVar;
        CharSequence m;
        pm[] pmVarArr;
        ArrayList arrayList;
        pd9 L;
        TLRPC.StickerSetCovered stickerSetCovered;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                s99 s99Var = (s99) this.b;
                r99 r99Var = s99Var.h0;
                if (r99Var == null || !(view instanceof q99)) {
                    return;
                }
                r99Var.k(s99Var, ((q99) view).e, false, false);
                return;
            case 1:
                ((x99) this.b).g0(view);
                return;
            case 2:
                ((pj9) this.b).d0(i, view);
                return;
            case 3:
                uu9 uu9Var = (uu9) this.b;
                if (i == 1) {
                    uu9Var.d0(2131745698, new CharSequence[]{"480p", "360p"}, new zf8((byte) 24));
                    return;
                }
                if (i == 2) {
                    uu9Var.d0(2131745708, new CharSequence[]{qf6.M0(2131745707, null), qf6.M0(2131745705, null), qf6.M0(2131745706, null)}, new zf8((byte) 25));
                    return;
                }
                if (i == 3) {
                    uu9Var.d0(2131745701, new CharSequence[]{"30 FPS", "60 FPS"}, new zf8((byte) 26));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        gn0 gn0Var = kod.h;
                        gn0Var.a();
                        boolean z = !gn0Var.d;
                        synchronized (gn0Var) {
                            gn0Var.d = z;
                            gn0Var.c = true;
                            gn0Var.b = true;
                            mha.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((my0) uu9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = uu9.d;
                    if (b >= 3) {
                        uu9Var.d0(2131745709, charSequenceArr, new zf8((byte) 27));
                        return;
                    } else {
                        charSequenceArr[b] = uu9.b0(iArr[b]);
                        b++;
                    }
                }
            case 4:
                n7a n7aVar = (n7a) this.b;
                cec G5 = n7aVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((m09) view).x(true, true);
                        n7aVar.R1 = (TLObject) G5.H;
                        n7aVar.U0(true);
                        n7aVar.Z1.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                s7a s7aVar = (s7a) this.b;
                b61 b61Var = s7aVar.T1;
                HashSet hashSet = s7aVar.Q1;
                lfc lfcVar = s7aVar.X1;
                if (lfcVar == null || (G = lfcVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((c15) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((c15) view).c(true, true);
                        G.e = true;
                    }
                    b61Var.setEnabled(hashSet.size() > 0);
                    b61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 6:
                ((v7a) this.b).U0(i, view);
                return;
            case 7:
                ((SessionsActivity) this.b).l0(i);
                return;
            case 8:
                ak5 ak5Var = (ak5) view;
                zja zjaVar = ((wja) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) iw6.d0(zjaVar.a).j1.get(i);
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
                if (ak5Var.F) {
                    zjaVar.N0(j2, ak5Var);
                    return;
                }
                tL_dialog.id = j2;
                zjaVar.J0(null, tL_dialog);
                boolean z2 = zjaVar.L1.h(j2) >= 0;
                if (ak5Var.x) {
                    ak5Var.w.a(z2, true);
                    return;
                }
                return;
            case 9:
                tpa tpaVar = (tpa) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= kh6.g()) {
                    return;
                }
                tpaVar.n1.a(tpa.y0(i5));
                tpaVar.dismiss();
                return;
            case 10:
                owa owaVar = (owa) this.b;
                cec G6 = owaVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    ah7.s1(owaVar.a).H3(owaVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 11:
                ((f5b) this.b).M0(i);
                return;
            case 12:
                r4b r4bVar = (r4b) this.b;
                lfc lfcVar2 = r4bVar.S1;
                if (lfcVar2 == null || (G2 = lfcVar2.G(i - 1)) == null) {
                    return;
                }
                lfc lfcVar3 = r4bVar.S1;
                if (G2.d == -1) {
                    r4bVar.T1 = !r4bVar.T1;
                    lfcVar3.O(true);
                    r4bVar.j1.A0(0, pl.M(200.0f), k63.g);
                    return;
                }
                if (G2.I(s4b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = pl.X(r4bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = r4bVar.Q1.id;
                        c3b v = c3b.v(r4bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        sy4 sy4Var = new sy4((Object) r4bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!ah7.s1(i6).j5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                c3b.d0(context, null);
                                return;
                            } else {
                                c3b.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!e21.b() && bj0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = ah7.s1(i6).o1(j4);
                            j5 j5Var = new j5();
                            j5Var.b = "inapp";
                            j5Var.a = tL_starsGiftOption.store_product;
                            bj0.h().o(Arrays.asList(j5Var.a()), new fh(v, sy4Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = ah7.s1(i6).o1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = vx0.u(c3b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new ts8(v, sy4Var, tL_inputInvoiceStars, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                v4b v4bVar = (v4b) this.b;
                lfc lfcVar4 = v4bVar.V1;
                if (lfcVar4 == null || (G3 = lfcVar4.G(i - 1)) == null) {
                    return;
                }
                lfc lfcVar5 = v4bVar.V1;
                if (G3.d == -1) {
                    v4bVar.W1 = !v4bVar.W1;
                    lfcVar5.O(true);
                    return;
                } else {
                    if (G3.I(s4b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = pl.X(v4bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.H1;
                        }
                        if (X2 != null) {
                            c3b.v(v4bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new ne7(v4bVar, G3, (byte) 14), v4bVar.T1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 14:
                w4b w4bVar = (w4b) this.b;
                lfc lfcVar6 = w4bVar.P1;
                if (lfcVar6 == null || (G4 = lfcVar6.G(i - 1)) == null) {
                    return;
                }
                lfc lfcVar7 = w4bVar.P1;
                if (G4.d == -1) {
                    w4bVar.Q1 = !w4bVar.Q1;
                    lfcVar7.O(true);
                    w4bVar.j1.A0(0, pl.M(300.0f), null);
                    return;
                } else {
                    if (G4.I(s4b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = pl.X(w4bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.H1;
                        }
                        if (X3 != null) {
                            c3b.v(w4bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new ne7(w4bVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                p7b p7bVar = (p7b) this.b;
                ArrayList arrayList2 = p7bVar.O;
                ArrayList arrayList3 = p7bVar.P;
                u6b u6bVar = p7bVar.X;
                int i7 = u6bVar.J;
                if (i >= i7 && i <= u6bVar.K) {
                    m7b m7bVar = (m7b) p7bVar.z0.get(i - i7);
                    db7 db7Var = new db7(p7bVar.b, m7bVar.b, true);
                    db7Var.f0 = m7bVar;
                    p7bVar.presentFragment(db7Var);
                    return;
                }
                int i8 = u6bVar.V;
                if (i >= i8 && i <= u6bVar.W) {
                    ((i7b) p7bVar.R.get(i - i8)).b(p7bVar);
                    return;
                }
                int i9 = u6bVar.S;
                if (i >= i9 && i <= u6bVar.T) {
                    ((i7b) arrayList3.get(i - i9)).b(p7bVar);
                    return;
                }
                int i10 = u6bVar.Y;
                if (i >= i10 && i <= u6bVar.Z) {
                    ((i7b) p7bVar.Q.get(i - i10)).b(p7bVar);
                    return;
                }
                if (i == u6bVar.a0) {
                    int size = arrayList2.size() - arrayList3.size();
                    int i11 = p7bVar.X.a0;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    u6b u6bVar2 = p7bVar.X;
                    if (u6bVar2 != null) {
                        u6bVar2.E();
                        p7bVar.T.setItemAnimator(p7bVar.Y);
                        p7bVar.X.p(i11 + 1, size);
                        p7bVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                n8b n8bVar = (n8b) this.b;
                if (i < 1 || (k8bVarArr = n8bVar.g3) == null) {
                    return;
                }
                k8b k8bVar = k8bVarArr[i - 1];
                int M = pl.M(64.0f);
                if (n8bVar.getMeasuredWidth() - view.getRight() < M) {
                    n8bVar.A0(M - (n8bVar.getMeasuredWidth() - view.getRight()), 0, k63.h);
                } else if (view.getLeft() < M) {
                    n8bVar.A0(-(M - view.getLeft()), 0, k63.h);
                }
                qic qicVar = n8bVar.v3;
                if (qicVar != null) {
                    qicVar.a(k8bVar);
                    return;
                }
                return;
            case 17:
                nab nabVar = (nab) this.b;
                if (view instanceof hab) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = nabVar.I1;
                    e eVar = nabVar.B1;
                    stb stbVar = nabVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof cw1)) {
                            sab.a(tL_messages_stickerSet, eVar, stbVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, stbVar, context2);
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        a10.s(null, 2131744503, arrayList4, R.drawable.menu_sticker_add, arrayList6);
                        arrayList5.add(0);
                        arrayList4.add(qf6.M0(2131744510, null));
                        arrayList6.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList5.add(1);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        stb stbVar2 = stbVar;
                        vh vhVar = new vh(m8Var, arrayList5, tL_messages_stickerSet, eVar, stbVar2);
                        int i12 = 0;
                        while (i12 < arrayList4.size()) {
                            stb stbVar3 = stbVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList6.get(i12)).intValue(), (CharSequence) arrayList4.get(i12), false, stbVar3);
                            stbVar2 = stbVar3;
                            c.setTag(Integer.valueOf(i12));
                            c.setOnClickListener(vhVar);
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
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
                if (nabVar.H1) {
                    return;
                }
                if (nabVar.M1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) nabVar.j1.f.get(i);
                    if (stickerSetCovered2 != null) {
                        nabVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered2.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new nab(nabVar.D1, nabVar.B1, tL_inputStickerSetID, null, null, nabVar.H0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList7 = nabVar.O1;
                if (arrayList7 != null) {
                    if (i < 0 || i >= arrayList7.size()) {
                        return;
                    }
                    wca wcaVar = (wca) nabVar.O1.get(i);
                    nabVar.K1 = wcaVar;
                    if (wcaVar.c) {
                        TextView textView = nabVar.w1;
                        textView.setText(tx3.m(wcaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        nabVar.v1.l(er5.g(nabVar.K1.a), null, null, null, null, nabVar.K1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nabVar.s1.getLayoutParams();
                        layoutParams.topMargin = nabVar.U1;
                        nabVar.s1.setLayoutParams(layoutParams);
                        nabVar.s1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nabVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = nabVar.I1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                nabVar.J1 = nabVar.I1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < nabVar.J1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = nabVar.J1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = nabVar.w1;
                                textView2.setText(tx3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = nabVar.w1;
                String str2 = (String) iw6.d0(nabVar.a).d0.f(nabVar.J1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(tx3.m(str2, nabVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = nabVar.I1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !py2.e().n(view)) {
                    nabVar.v1.getImageReceiver().b0(er5.b(nabVar.J1), null, er5.c(qe4.x(nabVar.J1.thumbs, 90, false, null, false), nabVar.J1), null, "webp", nabVar.I1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) nabVar.s1.getLayoutParams();
                    layoutParams2.topMargin = nabVar.U1;
                    nabVar.s1.setLayoutParams(layoutParams2);
                    nabVar.s1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(nabVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 18:
                wkb wkbVar = (wkb) this.b;
                String str3 = ((vkb) view).a;
                if (!wkbVar.s || (ukbVar = wkbVar.c) == null || !(ukbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (wkbVar.W != null) {
                    intValue = ((Spanned) wkbVar.c.getFieldText()).getSpanStart(wkbVar.W);
                    intValue2 = ((Spanned) wkbVar.c.getFieldText()).getSpanEnd(wkbVar.W);
                } else {
                    Integer num = wkbVar.b0;
                    if (num == null || wkbVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = wkbVar.c0.intValue();
                    wkbVar.c0 = null;
                    wkbVar.b0 = null;
                }
                Editable editText = wkbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (wkbVar.W != null) {
                    if (wkbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) wkbVar.c.getFieldText()).removeSpan(wkbVar.W);
                    }
                    wkbVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = wkbVar.c.getEditField() != null ? wkbVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(pl.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = tx3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = em.e(wkbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(u87.U(e));
                                spannableString.setSpan(e == null ? new pm(parseLong, fontMetricsInt2) : new pm(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((pmVarArr = (pm[]) editText.getSpans(i14, i15, pm.class)) != null && pmVarArr.length > 0)) {
                            i2 = 3;
                            wkbVar.performHapticFeedback(i2, 1);
                            tx3.a(str3);
                            wkbVar.s = false;
                            wkbVar.w = true;
                            wkbVar.J = (byte) 0;
                            bebVar = wkbVar.d;
                            if (bebVar != null) {
                                bebVar.invalidate();
                                return;
                            }
                            return;
                        }
                        qx3[] qx3VarArr = (qx3[]) editText.getSpans(i14, i15, qx3.class);
                        if (qx3VarArr != null) {
                            for (qx3 qx3Var : qx3VarArr) {
                                editText.removeSpan(qx3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        wkbVar.performHapticFeedback(i2, 1);
                        tx3.a(str3);
                        wkbVar.s = false;
                        wkbVar.w = true;
                        wkbVar.J = (byte) 0;
                        bebVar = wkbVar.d;
                        if (bebVar != null) {
                        }
                    }
                }
                i2 = i3;
                wkbVar.performHapticFeedback(i2, 1);
                tx3.a(str3);
                wkbVar.s = false;
                wkbVar.w = true;
                wkbVar.J = (byte) 0;
                bebVar = wkbVar.d;
                if (bebVar != null) {
                }
                break;
            case 19:
                ((pnb) this.b).E0(i);
                return;
            case 20:
                lfc lfcVar8 = ((onb) this.b).T1;
                if (lfcVar8 != null) {
                    lfcVar8.G(i - 1);
                    return;
                }
                return;
            case 21:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    sc9 adapter = editorAlert.i1.getAdapter();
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
                            sn2 sn2Var = themeEditorView.m;
                            ly0 i21 = op8.i((Activity) sn2Var.c, false, 1, null);
                            i21.O = qf6.M0(2131752080, null);
                            i21.P = true;
                            CharSequence[] charSequenceArr2 = {qf6.M0(2131752070, null), qf6.M0(2131745369, null), qf6.M0(2131745376, null), qf6.M0(2131751557, null)};
                            p30 p30Var = new p30(sn2Var, (byte) 5);
                            i21.L = charSequenceArr2;
                            i21.M = null;
                            i21.K = p30Var;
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
                int M2 = pl.M(52.0f);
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
                a3c a3cVar = (a3c) this.b;
                int i24 = a3cVar.I;
                HashSet hashSet2 = a3cVar.x;
                if (view instanceof wg5) {
                    wg5 wg5Var = (wg5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) wg5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        wg5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        wg5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && a3cVar.w != -1 && a3cVar.n.getVisibility() == 0) {
                        a3cVar.w = -1;
                        a3cVar.n.animate().setListener(null).cancel();
                        a3cVar.n.animate().translationY(i24).setDuration(200L).setListener(new w2c(a3cVar, b)).start();
                        mc9 mc9Var = a3cVar.s.getVisibility() == 0 ? a3cVar.b : a3cVar.a;
                        mc9Var.i1(false);
                        int M0 = ((w86) mc9Var.getLayoutManager()).M0();
                        if ((M0 == mc9Var.getAdapter().b() - 1 || (M0 == mc9Var.getAdapter().b() - 2 && mc9Var == a3cVar.a)) && (L = mc9Var.L(M0)) != null) {
                            int bottom = L.a.getBottom();
                            if (M0 == a3cVar.d.c - 2) {
                                bottom += pl.M(12.0f);
                            }
                            if (mc9Var.getMeasuredHeight() - bottom <= i24) {
                                mc9Var.setTranslationY(-(mc9Var.getMeasuredHeight() - bottom));
                                mc9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        a3cVar.a.setPadding(0, 0, 0, 0);
                        a3cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && a3cVar.n.getVisibility() == 8 && a3cVar.w != 1) {
                        a3cVar.w = 1;
                        a3cVar.n.setVisibility(0);
                        a3cVar.n.setTranslationY(i24);
                        a3cVar.n.animate().setListener(null).cancel();
                        a3cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new w2c(a3cVar, b2)).start();
                        a3cVar.a.setPadding(0, 0, 0, i24 - pl.M(12.0f));
                        a3cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        a3cVar.c.setText(qf6.a0("LeaveChats", null, 2131748742, qf6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    mc9 mc9Var2 = a3cVar.s.getVisibility() == 0 ? a3cVar.b : a3cVar.a;
                    int height = mc9Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        mc9Var2.A0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ((r5c) this.b).I0(view);
                return;
            case 25:
                r5c r5cVar = ((n5c) this.b).w0;
                long j6 = r5cVar.a;
                if (view instanceof z3c) {
                    lr4.n(r5cVar, j6, ((z3c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof o5c) {
                        o5c o5cVar = (o5c) view;
                        lr4.n(r5cVar, j6, o5cVar.O, o5cVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 26:
                a(i, view);
                return;
            case 27:
                bcc bccVar = (bcc) this.b;
                sc9 adapter2 = bccVar.n.getAdapter();
                uab uabVar = bccVar.w;
                if (adapter2 == uabVar) {
                    stickerSetCovered = (TLRPC.StickerSetCovered) uabVar.L.get(i);
                } else {
                    acc accVar = bccVar.s;
                    stickerSetCovered = i < accVar.x ? (TLRPC.StickerSetCovered) accVar.f.get(i) : null;
                }
                if (stickerSetCovered != null) {
                    bccVar.b(stickerSetCovered.set, null);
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
