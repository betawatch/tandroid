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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k89 implements hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        q5c q5cVar = (q5c) this.b;
        ArrayList arrayList = q5cVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        n5c n5cVar = (n5c) arrayList.get(i);
        long j = n5cVar.a;
        if (j != 0) {
            if (q5cVar.V == j) {
                j = 0;
            }
            q5cVar.V = j;
        } else {
            q5cVar.W = n5cVar.b.equals(q5cVar.W) ? null : n5cVar.b;
        }
        gl.e0(q5cVar.S, new e5c((byte) 0));
        q5cVar.l(false);
        q5cVar.n();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:170|(3:172|(1:174)|175)|176|(2:178|(5:180|(1:182)(1:224)|(1:184)|(1:223)(5:188|189|190|(1:192)(1:220)|193)|(5:200|201|202|203|(2:205|206)(1:207))(3:210|(3:212|(2:215|213)|216)(1:218)|217))(6:225|226|201|202|203|(0)(0)))|227|226|201|202|203|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    @Override // hb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        fdc G;
        fdc G2;
        fdc G3;
        fdc G4;
        q7b[] q7bVarArr;
        TLRPC.StickerSet stickerSet;
        akb akbVar;
        int intValue;
        int intValue2;
        int i2;
        hdb hdbVar;
        CharSequence m;
        gm[] gmVarArr;
        ArrayList arrayList;
        yc9 L;
        TLRPC.StickerSetCovered stickerSetCovered;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                y89 y89Var = (y89) this.b;
                x89 x89Var = y89Var.h0;
                if (x89Var == null || !(view instanceof w89)) {
                    return;
                }
                x89Var.j(y89Var, ((w89) view).e, false, false);
                return;
            case 1:
                ((d99) this.b).f0(view);
                return;
            case 2:
                ((zi9) this.b).c0(i, view);
                return;
            case 3:
                du9 du9Var = (du9) this.b;
                if (i == 1) {
                    du9Var.c0(2131745705, new CharSequence[]{"480p", "360p"}, new ze8((byte) 25));
                    return;
                }
                if (i == 2) {
                    du9Var.c0(2131745715, new CharSequence[]{ve6.M0(2131745714, null), ve6.M0(2131745712, null), ve6.M0(2131745713, null)}, new ze8((byte) 26));
                    return;
                }
                if (i == 3) {
                    du9Var.c0(2131745708, new CharSequence[]{"30 FPS", "60 FPS"}, new ze8((byte) 27));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        tm0 tm0Var = knd.h;
                        tm0Var.a();
                        boolean z = !tm0Var.e;
                        synchronized (tm0Var) {
                            tm0Var.e = z;
                            tm0Var.d = true;
                            tm0Var.c = true;
                            wga.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((zx0) du9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = du9.d;
                    if (b >= 3) {
                        du9Var.c0(2131745716, charSequenceArr, new ze8((byte) 28));
                        return;
                    } else {
                        charSequenceArr[b] = du9.a0(iArr[b]);
                        b++;
                    }
                }
            case 4:
                w6a w6aVar = (w6a) this.b;
                fdc G5 = w6aVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((tz8) view).x(true, true);
                        w6aVar.R1 = (TLObject) G5.H;
                        w6aVar.U0(true);
                        w6aVar.Z1.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                c7a c7aVar = (c7a) this.b;
                o51 o51Var = c7aVar.T1;
                HashSet hashSet = c7aVar.Q1;
                oec oecVar = c7aVar.X1;
                if (oecVar == null || (G = oecVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((h05) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((h05) view).c(true, true);
                        G.e = true;
                    }
                    o51Var.setEnabled(hashSet.size() > 0);
                    o51Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 6:
                ((f7a) this.b).U0(i, view);
                return;
            case 7:
                ((SessionsActivity) this.b).k0(i);
                return;
            case 8:
                fj5 fj5Var = (fj5) view;
                ija ijaVar = ((fja) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) ov6.d0(ijaVar.a).j1.get(i);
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
                if (fj5Var.F) {
                    ijaVar.N0(j2, fj5Var);
                    return;
                }
                tL_dialog.id = j2;
                ijaVar.J0(null, tL_dialog);
                boolean z2 = ijaVar.L1.h(j2) >= 0;
                if (fj5Var.x) {
                    fj5Var.w.a(z2, true);
                    return;
                }
                return;
            case 9:
                dpa dpaVar = (dpa) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= pg6.g()) {
                    return;
                }
                dpaVar.n1.a(dpa.y0(i5));
                dpaVar.dismiss();
                return;
            case 10:
                uva uvaVar = (uva) this.b;
                fdc G6 = uvaVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    fg7.s1(uvaVar.a).G3(uvaVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 11:
                ((l4b) this.b).L0(i);
                return;
            case 12:
                x3b x3bVar = (x3b) this.b;
                oec oecVar2 = x3bVar.S1;
                if (oecVar2 == null || (G2 = oecVar2.G(i - 1)) == null) {
                    return;
                }
                oec oecVar3 = x3bVar.S1;
                if (G2.d == -1) {
                    x3bVar.T1 = !x3bVar.T1;
                    oecVar3.O(true);
                    x3bVar.j1.A0(0, gl.M(200.0f), q53.g);
                    return;
                }
                if (G2.I(y3b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = gl.X(x3bVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.H1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = x3bVar.Q1.id;
                        i2b v = i2b.v(x3bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        xx4 xx4Var = new xx4((Object) x3bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!fg7.s1(i6).i5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                i2b.d0(context, null);
                                return;
                            } else {
                                i2b.d0(Q.getContext(), Q.getResourceProvider());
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
                            ni0.h().o(Arrays.asList(j5Var.a()), new wg(v, xx4Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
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
                        JSONObject u = ix0.u(i2b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new cs8(v, xx4Var, tL_inputInvoiceStars, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                b4b b4bVar = (b4b) this.b;
                oec oecVar4 = b4bVar.V1;
                if (oecVar4 == null || (G3 = oecVar4.G(i - 1)) == null) {
                    return;
                }
                oec oecVar5 = b4bVar.V1;
                if (G3.d == -1) {
                    b4bVar.W1 = !b4bVar.W1;
                    oecVar5.O(true);
                    return;
                } else {
                    if (G3.I(y3b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = gl.X(b4bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.H1;
                        }
                        if (X2 != null) {
                            i2b.v(b4bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new td7(b4bVar, G3, (byte) 14), b4bVar.T1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 14:
                c4b c4bVar = (c4b) this.b;
                oec oecVar6 = c4bVar.P1;
                if (oecVar6 == null || (G4 = oecVar6.G(i - 1)) == null) {
                    return;
                }
                oec oecVar7 = c4bVar.P1;
                if (G4.d == -1) {
                    c4bVar.Q1 = !c4bVar.Q1;
                    oecVar7.O(true);
                    c4bVar.j1.A0(0, gl.M(300.0f), null);
                    return;
                } else {
                    if (G4.I(y3b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = gl.X(c4bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.H1;
                        }
                        if (X3 != null) {
                            i2b.v(c4bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new td7(c4bVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                v6b v6bVar = (v6b) this.b;
                ArrayList arrayList2 = v6bVar.O;
                ArrayList arrayList3 = v6bVar.P;
                a6b a6bVar = v6bVar.X;
                int i7 = a6bVar.J;
                if (i >= i7 && i <= a6bVar.K) {
                    s6b s6bVar = (s6b) v6bVar.z0.get(i - i7);
                    ja7 ja7Var = new ja7(v6bVar.b, s6bVar.b, true);
                    ja7Var.f0 = s6bVar;
                    v6bVar.presentFragment(ja7Var);
                    return;
                }
                int i8 = a6bVar.V;
                if (i >= i8 && i <= a6bVar.W) {
                    ((o6b) v6bVar.R.get(i - i8)).b(v6bVar);
                    return;
                }
                int i9 = a6bVar.S;
                if (i >= i9 && i <= a6bVar.T) {
                    ((o6b) arrayList3.get(i - i9)).b(v6bVar);
                    return;
                }
                int i10 = a6bVar.Y;
                if (i >= i10 && i <= a6bVar.Z) {
                    ((o6b) v6bVar.Q.get(i - i10)).b(v6bVar);
                    return;
                }
                if (i == a6bVar.a0) {
                    int size = arrayList2.size() - arrayList3.size();
                    int i11 = v6bVar.X.a0;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    a6b a6bVar2 = v6bVar.X;
                    if (a6bVar2 != null) {
                        a6bVar2.E();
                        v6bVar.T.setItemAnimator(v6bVar.Y);
                        v6bVar.X.p(i11 + 1, size);
                        v6bVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                t7b t7bVar = (t7b) this.b;
                if (i < 1 || (q7bVarArr = t7bVar.g3) == null) {
                    return;
                }
                q7b q7bVar = q7bVarArr[i - 1];
                int M = gl.M(64.0f);
                if (t7bVar.getMeasuredWidth() - view.getRight() < M) {
                    t7bVar.A0(M - (t7bVar.getMeasuredWidth() - view.getRight()), 0, q53.h);
                } else if (view.getLeft() < M) {
                    t7bVar.A0(-(M - view.getLeft()), 0, q53.h);
                }
                shc shcVar = t7bVar.v3;
                if (shcVar != null) {
                    shcVar.a(q7bVar);
                    return;
                }
                return;
            case 17:
                t9b t9bVar = (t9b) this.b;
                if (view instanceof n9b) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = t9bVar.I1;
                    e eVar = t9bVar.B1;
                    ysb ysbVar = t9bVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof ov1)) {
                            y9b.a(tL_messages_stickerSet, eVar, ysbVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, ysbVar, context2);
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        m00.s(null, 2131744511, arrayList4, R.drawable.menu_sticker_add, arrayList6);
                        arrayList5.add(0);
                        arrayList4.add(ve6.M0(2131744518, null));
                        arrayList6.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList5.add(1);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        ysb ysbVar2 = ysbVar;
                        mh mhVar = new mh(m8Var, arrayList5, tL_messages_stickerSet, eVar, ysbVar2);
                        int i12 = 0;
                        while (i12 < arrayList4.size()) {
                            ysb ysbVar3 = ysbVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList6.get(i12)).intValue(), (CharSequence) arrayList4.get(i12), false, ysbVar3);
                            ysbVar2 = ysbVar3;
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
                if (t9bVar.H1) {
                    return;
                }
                if (t9bVar.M1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) t9bVar.j1.f.get(i);
                    if (stickerSetCovered2 != null) {
                        t9bVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered2.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new t9b(t9bVar.D1, t9bVar.B1, tL_inputStickerSetID, null, null, t9bVar.H0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList7 = t9bVar.O1;
                if (arrayList7 != null) {
                    if (i < 0 || i >= arrayList7.size()) {
                        return;
                    }
                    gca gcaVar = (gca) t9bVar.O1.get(i);
                    t9bVar.K1 = gcaVar;
                    if (gcaVar.c) {
                        TextView textView = t9bVar.w1;
                        textView.setText(zw3.m(gcaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        t9bVar.v1.m(jq5.g(t9bVar.K1.a), null, null, null, null, t9bVar.K1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t9bVar.s1.getLayoutParams();
                        layoutParams.topMargin = t9bVar.U1;
                        t9bVar.s1.setLayoutParams(layoutParams);
                        t9bVar.s1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(t9bVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = t9bVar.I1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                t9bVar.J1 = t9bVar.I1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < t9bVar.J1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = t9bVar.J1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = t9bVar.w1;
                                textView2.setText(zw3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = t9bVar.w1;
                String str2 = (String) ov6.d0(t9bVar.a).d0.f(t9bVar.J1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(zw3.m(str2, t9bVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = t9bVar.I1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !vx2.e().n(view)) {
                    t9bVar.v1.getImageReceiver().b0(jq5.b(t9bVar.J1), null, jq5.c(vd4.x(t9bVar.J1.thumbs, 90, false, null, false), t9bVar.J1), null, "webp", t9bVar.I1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) t9bVar.s1.getLayoutParams();
                    layoutParams2.topMargin = t9bVar.U1;
                    t9bVar.s1.setLayoutParams(layoutParams2);
                    t9bVar.s1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(t9bVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 18:
                ckb ckbVar = (ckb) this.b;
                String str3 = ((bkb) view).a;
                if (!ckbVar.s || (akbVar = ckbVar.c) == null || !(akbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (ckbVar.W != null) {
                    intValue = ((Spanned) ckbVar.c.getFieldText()).getSpanStart(ckbVar.W);
                    intValue2 = ((Spanned) ckbVar.c.getFieldText()).getSpanEnd(ckbVar.W);
                } else {
                    Integer num = ckbVar.b0;
                    if (num == null || ckbVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = ckbVar.c0.intValue();
                    ckbVar.c0 = null;
                    ckbVar.b0 = null;
                }
                Editable editText = ckbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (ckbVar.W != null) {
                    if (ckbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) ckbVar.c.getFieldText()).removeSpan(ckbVar.W);
                    }
                    ckbVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = ckbVar.c.getEditField() != null ? ckbVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(gl.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = zw3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = vl.e(ckbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(a87.U(e));
                                spannableString.setSpan(e == null ? new gm(parseLong, fontMetricsInt2) : new gm(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((gmVarArr = (gm[]) editText.getSpans(i14, i15, gm.class)) != null && gmVarArr.length > 0)) {
                            i2 = 3;
                            ckbVar.performHapticFeedback(i2, 1);
                            zw3.a(str3);
                            ckbVar.s = false;
                            ckbVar.w = true;
                            ckbVar.J = (byte) 0;
                            hdbVar = ckbVar.d;
                            if (hdbVar != null) {
                                hdbVar.invalidate();
                                return;
                            }
                            return;
                        }
                        ww3[] ww3VarArr = (ww3[]) editText.getSpans(i14, i15, ww3.class);
                        if (ww3VarArr != null) {
                            for (ww3 ww3Var : ww3VarArr) {
                                editText.removeSpan(ww3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        ckbVar.performHapticFeedback(i2, 1);
                        zw3.a(str3);
                        ckbVar.s = false;
                        ckbVar.w = true;
                        ckbVar.J = (byte) 0;
                        hdbVar = ckbVar.d;
                        if (hdbVar != null) {
                        }
                    }
                }
                i2 = i3;
                ckbVar.performHapticFeedback(i2, 1);
                zw3.a(str3);
                ckbVar.s = false;
                ckbVar.w = true;
                ckbVar.J = (byte) 0;
                hdbVar = ckbVar.d;
                if (hdbVar != null) {
                }
                break;
            case 19:
                ((vmb) this.b).D0(i);
                return;
            case 20:
                oec oecVar8 = ((umb) this.b).T1;
                if (oecVar8 != null) {
                    oecVar8.G(i - 1);
                    return;
                }
                return;
            case 21:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    bc9 adapter = editorAlert.i1.getAdapter();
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
                        cub cubVar = (cub) themeEditorView.e.get(i19);
                        int i20 = cubVar.e;
                        if (i20 == ctb.Ee) {
                            dn2 dn2Var = themeEditorView.m;
                            yx0 i21 = yo8.i((Activity) dn2Var.c, false, 1, null);
                            i21.O = ve6.M0(2131752080, null);
                            i21.P = true;
                            CharSequence[] charSequenceArr2 = {ve6.M0(2131752070, null), ve6.M0(2131745376, null), ve6.M0(2131745383, null), ve6.M0(2131751557, null)};
                            b30 b30Var = new b30(dn2Var, (byte) 5);
                            i21.L = charSequenceArr2;
                            i21.M = null;
                            i21.K = b30Var;
                            i21.show();
                            return;
                        }
                        int w0 = ctb.w0(cubVar.i, i20, false);
                        cubVar.h = w0;
                        if (i19 == 0) {
                            editorAlert.h1.c(w0);
                        }
                    }
                    editorAlert.A0(true);
                    return;
                }
                return;
            case 22:
                svb svbVar = (svb) this.b;
                boolean z3 = svbVar.Y0 != null;
                svbVar.d1(i);
                if (z3 == (svbVar.Y0 == null)) {
                    svbVar.M0();
                    svbVar.p1();
                }
                svbVar.r1();
                svbVar.L0[1].a(svbVar.Y0 != null, true);
                svbVar.R0.l1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = gl.M(52.0f);
                int i22 = left - M2;
                stb stbVar = svbVar.R0;
                if (i22 < 0) {
                    stbVar.A0(i22, 0, null);
                    return;
                }
                int i23 = right + M2;
                if (i23 > stbVar.getMeasuredWidth()) {
                    stb stbVar2 = svbVar.R0;
                    stbVar2.A0(i23 - stbVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 23:
                f2c f2cVar = (f2c) this.b;
                int i24 = f2cVar.I;
                HashSet hashSet2 = f2cVar.x;
                if (view instanceof bg5) {
                    bg5 bg5Var = (bg5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) bg5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        bg5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        bg5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && f2cVar.w != -1 && f2cVar.n.getVisibility() == 0) {
                        f2cVar.w = -1;
                        f2cVar.n.animate().setListener(null).cancel();
                        f2cVar.n.animate().translationY(i24).setDuration(200L).setListener(new b2c(f2cVar, b)).start();
                        tb9 tb9Var = f2cVar.s.getVisibility() == 0 ? f2cVar.b : f2cVar.a;
                        tb9Var.i1(false);
                        int M0 = ((b86) tb9Var.getLayoutManager()).M0();
                        if ((M0 == tb9Var.getAdapter().b() - 1 || (M0 == tb9Var.getAdapter().b() - 2 && tb9Var == f2cVar.a)) && (L = tb9Var.L(M0)) != null) {
                            int bottom = L.a.getBottom();
                            if (M0 == f2cVar.d.c - 2) {
                                bottom += gl.M(12.0f);
                            }
                            if (tb9Var.getMeasuredHeight() - bottom <= i24) {
                                tb9Var.setTranslationY(-(tb9Var.getMeasuredHeight() - bottom));
                                tb9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        f2cVar.a.setPadding(0, 0, 0, 0);
                        f2cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && f2cVar.n.getVisibility() == 8 && f2cVar.w != 1) {
                        f2cVar.w = 1;
                        f2cVar.n.setVisibility(0);
                        f2cVar.n.setTranslationY(i24);
                        f2cVar.n.animate().setListener(null).cancel();
                        f2cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new b2c(f2cVar, b2)).start();
                        f2cVar.a.setPadding(0, 0, 0, i24 - gl.M(12.0f));
                        f2cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        f2cVar.c.setText(ve6.a0("LeaveChats", null, 2131748745, ve6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    tb9 tb9Var2 = f2cVar.s.getVisibility() == 0 ? f2cVar.b : f2cVar.a;
                    int height = tb9Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        tb9Var2.A0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ((w4c) this.b).H0(view);
                return;
            case 25:
                w4c w4cVar = ((s4c) this.b).w0;
                long j6 = w4cVar.a;
                if (view instanceof e3c) {
                    rq4.n(w4cVar, j6, ((e3c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof t4c) {
                        t4c t4cVar = (t4c) view;
                        rq4.n(w4cVar, j6, t4cVar.O, t4cVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 26:
                a(i, view);
                return;
            case 27:
                fbc fbcVar = (fbc) this.b;
                bc9 adapter2 = fbcVar.n.getAdapter();
                aab aabVar = fbcVar.w;
                if (adapter2 == aabVar) {
                    stickerSetCovered = (TLRPC.StickerSetCovered) aabVar.L.get(i);
                } else {
                    ebc ebcVar = fbcVar.s;
                    stickerSetCovered = i < ebcVar.x ? (TLRPC.StickerSetCovered) ebcVar.f.get(i) : null;
                }
                if (stickerSetCovered != null) {
                    fbcVar.b(stickerSetCovered.set, null);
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
