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
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.c0;
import org.telegram.ui.Components.d0;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe9 implements ph9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fe9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        ldc ldcVar = (ldc) this.b;
        ArrayList arrayList = ldcVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        idc idcVar = (idc) arrayList.get(i);
        long j = idcVar.a;
        if (j != 0) {
            if (ldcVar.V == j) {
                j = 0;
            }
            ldcVar.V = j;
        } else {
            ldcVar.W = idcVar.b.equals(ldcVar.W) ? null : idcVar.b;
        }
        bm.e0(ldcVar.S, new slc((byte) 1));
        ldcVar.l(false);
        ldcVar.n();
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        djc djcVar = (djc) this.b;
        gi9 adapter = djcVar.n.getAdapter();
        ugb ugbVar = djcVar.w;
        if (adapter == ugbVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) ugbVar.L.get(i);
        } else {
            cjc cjcVar = djcVar.s;
            stickerSetCovered = i < cjcVar.x ? (TLRPC.StickerSetCovered) cjcVar.f.get(i) : null;
        }
        if (stickerSetCovered != null) {
            djcVar.b(stickerSetCovered.set, null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:159|(3:161|(1:163)|164)|165|(2:167|(5:169|(1:171)(1:213)|(1:173)|(1:212)(5:177|178|179|(1:181)(1:209)|182)|(5:189|190|191|192|(2:194|195)(1:196))(3:199|(3:201|(2:204|202)|205)(1:207)|206))(6:214|215|190|191|192|(0)(0)))|216|215|190|191|192|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    @Override // ph9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, View view) {
        me9 me9Var;
        ykc G;
        ykc G2;
        ykc G3;
        ykc G4;
        keb[] kebVarArr;
        TLRPC.StickerSet stickerSet;
        lrb lrbVar;
        int intValue;
        int intValue2;
        int i2;
        lnb lnbVar;
        CharSequence m;
        bn[] bnVarArr;
        ArrayList arrayList;
        cj9 N;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                pe9 pe9Var = (pe9) this.b;
                ArrayList arrayList2 = pe9Var.n;
                int d = pe9Var.f.d(i);
                if (d == 0) {
                    oe9 oe9Var = pe9Var.F;
                    if (oe9Var != null) {
                        oe9Var.j(fc7.F1(((TLRPC.MessagePeerReaction) arrayList2.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList2.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (me9Var = pe9Var.H) == null) {
                    return;
                }
                me9Var.c(pe9Var.J);
                return;
            case 1:
                hf9 hf9Var = (hf9) this.b;
                gf9 gf9Var = hf9Var.h0;
                if (gf9Var == null || !(view instanceof ff9)) {
                    return;
                }
                gf9Var.b(hf9Var, ((ff9) view).e, false, false);
                return;
            case 2:
                ((mf9) this.b).g0(view);
                return;
            case 3:
                ((yo9) this.b).d0(i, view);
                return;
            case 4:
                f0a f0aVar = (f0a) this.b;
                if (i == 1) {
                    f0aVar.a0(2131745575, new CharSequence[]{"480p", "360p"}, new ze8((byte) 29));
                    return;
                }
                if (i == 2) {
                    f0aVar.a0(2131745585, new CharSequence[]{wi6.M0(2131745584, null), wi6.M0(2131745582, null), wi6.M0(2131745583, null)}, new d0a((byte) 0));
                    return;
                }
                if (i == 3) {
                    f0aVar.a0(2131745578, new CharSequence[]{"30 FPS", "60 FPS"}, new d0a((byte) 1));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        pn0 pn0Var = ewd.f;
                        boolean z = !pn0Var.a();
                        synchronized (pn0Var) {
                            pn0Var.b = z;
                            pn0Var.a = true;
                            hna.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((z30) f0aVar.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = f0a.d;
                    if (b >= 3) {
                        f0aVar.a0(2131745586, charSequenceArr, new d0a((byte) 2));
                        return;
                    } else {
                        charSequenceArr[b] = f0a.Z(iArr[b]);
                        b++;
                    }
                }
            case 5:
                yca ycaVar = (yca) this.b;
                ykc G5 = ycaVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((d69) view).v(true, true);
                        ycaVar.R1 = (TLObject) G5.H;
                        ycaVar.V0(true);
                        ycaVar.Z1.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                dda ddaVar = (dda) this.b;
                l61 l61Var = ddaVar.T1;
                HashSet hashSet = ddaVar.Q1;
                jmc jmcVar = ddaVar.X1;
                if (jmcVar == null || (G = jmcVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((u35) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((u35) view).c(true, true);
                        G.e = true;
                    }
                    l61Var.setEnabled(hashSet.size() > 0);
                    l61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 7:
                ((gda) this.b).V0(i, view);
                return;
            case 8:
                ((SessionsActivity) this.b).l0(i);
                return;
            case 9:
                cn5 cn5Var = (cn5) view;
                tpa tpaVar = ((qpa) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) uz6.e0(tpaVar.a).j1.get(i);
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
                if (cn5Var.F) {
                    tpaVar.O0(j2, cn5Var);
                    return;
                }
                tL_dialog.id = j2;
                tpaVar.K0(null, tL_dialog);
                boolean z2 = tpaVar.L1.h(j2) >= 0;
                if (cn5Var.x) {
                    cn5Var.w.a(z2, true);
                    return;
                }
                return;
            case 10:
                hva hvaVar = (hva) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= qk6.g()) {
                    return;
                }
                hvaVar.n1.c(hva.z0(i5));
                hvaVar.dismiss();
                return;
            case 11:
                k2b k2bVar = (k2b) this.b;
                ykc G6 = k2bVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    pk7.u1(k2bVar.a).J3(k2bVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 12:
                ((fbb) this.b).N0(i);
                return;
            case 13:
                qab qabVar = (qab) this.b;
                jmc jmcVar2 = qabVar.S1;
                if (jmcVar2 == null || (G2 = jmcVar2.G(i - 1)) == null) {
                    return;
                }
                jmc jmcVar3 = qabVar.S1;
                if (G2.d == -1) {
                    qabVar.T1 = !qabVar.T1;
                    jmcVar3.O(true);
                    qabVar.j1.C0(0, bm.M(200.0f), a73.g);
                    return;
                }
                if (G2.J(rab.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = bm.X(qabVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.L1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j4 = qabVar.Q1.id;
                        a9b v = a9b.v(qabVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        f05 f05Var = new f05((Object) qabVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!pk7.u1(i6).l5()) {
                            e R = LaunchActivity.R();
                            if (R == null || R.getContext() == null) {
                                a9b.d0(context, null);
                                return;
                            } else {
                                a9b.d0(R.getContext(), R.getResourceProvider());
                                return;
                            }
                        }
                        if (!l21.b() && mj0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = pk7.u1(i6).q1(j4);
                            j5 j5Var = new j5();
                            j5Var.b = "inapp";
                            j5Var.a = tL_starsGiftOption.store_product;
                            mj0.h().o(Arrays.asList(j5Var.a()), new rh(v, f05Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = pk7.u1(i6).q1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                        JSONObject u = by0.u(a9b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                        }
                        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tLMethod_payments_getPaymentForm, new lc8((Object) v, (Object) f05Var, (Object) tL_inputInvoiceStars, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                uab uabVar = (uab) this.b;
                jmc jmcVar4 = uabVar.V1;
                if (jmcVar4 == null || (G3 = jmcVar4.G(i - 1)) == null) {
                    return;
                }
                jmc jmcVar5 = uabVar.V1;
                if (G3.d == -1) {
                    uabVar.W1 = !uabVar.W1;
                    jmcVar5.O(true);
                    return;
                } else {
                    if (G3.J(rab.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = bm.X(uabVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.L1;
                        }
                        if (X2 != null) {
                            a9b.v(uabVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new ji7(uabVar, G3, (byte) 14), uabVar.T1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                vab vabVar = (vab) this.b;
                jmc jmcVar6 = vabVar.P1;
                if (jmcVar6 == null || (G4 = jmcVar6.G(i - 1)) == null) {
                    return;
                }
                jmc jmcVar7 = vabVar.P1;
                if (G4.d == -1) {
                    vabVar.Q1 = !vabVar.Q1;
                    jmcVar7.O(true);
                    vabVar.j1.C0(0, bm.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(rab.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = bm.X(vabVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.L1;
                        }
                        if (X3 != null) {
                            a9b.v(vabVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new ji7(vabVar, G4, (byte) 15), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                pdb pdbVar = (pdb) this.b;
                ArrayList arrayList3 = pdbVar.O;
                ArrayList arrayList4 = pdbVar.P;
                ucb ucbVar = pdbVar.X;
                int i7 = ucbVar.J;
                if (i >= i7 && i <= ucbVar.K) {
                    mdb mdbVar = (mdb) pdbVar.z0.get(i - i7);
                    pe7 pe7Var = new pe7(pdbVar.b, mdbVar.b, true);
                    pe7Var.f0 = mdbVar;
                    pdbVar.presentFragment(pe7Var);
                    return;
                }
                int i8 = ucbVar.V;
                if (i >= i8 && i <= ucbVar.W) {
                    ((idb) pdbVar.R.get(i - i8)).b(pdbVar);
                    return;
                }
                int i9 = ucbVar.S;
                if (i >= i9 && i <= ucbVar.T) {
                    ((idb) arrayList4.get(i - i9)).b(pdbVar);
                    return;
                }
                int i10 = ucbVar.Y;
                if (i >= i10 && i <= ucbVar.Z) {
                    ((idb) pdbVar.Q.get(i - i10)).b(pdbVar);
                    return;
                }
                if (i == ucbVar.a0) {
                    int size = arrayList3.size() - arrayList4.size();
                    int i11 = pdbVar.X.a0;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    ucb ucbVar2 = pdbVar.X;
                    if (ucbVar2 != null) {
                        ucbVar2.E();
                        pdbVar.T.setItemAnimator(pdbVar.Y);
                        pdbVar.X.p(i11 + 1, size);
                        pdbVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                neb nebVar = (neb) this.b;
                if (i < 1 || (kebVarArr = nebVar.g3) == null) {
                    return;
                }
                keb kebVar = kebVarArr[i - 1];
                int M = bm.M(64.0f);
                if (nebVar.getMeasuredWidth() - view.getRight() < M) {
                    nebVar.C0(M - (nebVar.getMeasuredWidth() - view.getRight()), 0, a73.h);
                } else if (view.getLeft() < M) {
                    nebVar.C0(-(M - view.getLeft()), 0, a73.h);
                }
                cqc cqcVar = nebVar.v3;
                if (cqcVar != null) {
                    cqcVar.a(kebVar);
                    return;
                }
                return;
            case 18:
                ngb ngbVar = (ngb) this.b;
                if (view instanceof hgb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ngbVar.I1;
                    e eVar = ngbVar.B1;
                    k0c k0cVar = ngbVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof zv1)) {
                            sgb.a(tL_messages_stickerSet, eVar, k0cVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, k0cVar, context2);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        o40.t(null, 2131744343, arrayList5, R.drawable.menu_sticker_add, arrayList7);
                        arrayList6.add(0);
                        arrayList5.add(wi6.M0(2131744350, null));
                        arrayList7.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList6.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        k0c k0cVar2 = k0cVar;
                        hi hiVar = new hi(o8Var, arrayList6, tL_messages_stickerSet, eVar, k0cVar2);
                        int i12 = 0;
                        while (i12 < arrayList5.size()) {
                            k0c k0cVar3 = k0cVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, k0cVar3);
                            k0cVar2 = k0cVar3;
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
                if (ngbVar.H1) {
                    return;
                }
                if (ngbVar.M1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) ngbVar.j1.f.get(i);
                    if (stickerSetCovered != null) {
                        ngbVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new ngb(ngbVar.D1, ngbVar.B1, tL_inputStickerSetID, null, null, ngbVar.H0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList8 = ngbVar.O1;
                if (arrayList8 != null) {
                    if (i < 0 || i >= arrayList8.size()) {
                        return;
                    }
                    iia iiaVar = (iia) ngbVar.O1.get(i);
                    ngbVar.K1 = iiaVar;
                    if (iiaVar.c) {
                        TextView textView = ngbVar.w1;
                        textView.setText(sy3.m(iiaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        ngbVar.v1.l(gu5.g(ngbVar.K1.a), null, null, null, null, ngbVar.K1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ngbVar.s1.getLayoutParams();
                        layoutParams.topMargin = ngbVar.U1;
                        ngbVar.s1.setLayoutParams(layoutParams);
                        ngbVar.s1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ngbVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ngbVar.I1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                ngbVar.J1 = ngbVar.I1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < ngbVar.J1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = ngbVar.J1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = ngbVar.w1;
                                textView2.setText(sy3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = ngbVar.w1;
                String str2 = (String) uz6.e0(ngbVar.a).d0.f(ngbVar.J1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(sy3.m(str2, ngbVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = ngbVar.I1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !fz2.e().n(view)) {
                    ngbVar.v1.getImageReceiver().Z(gu5.b(ngbVar.J1), null, gu5.c(uf4.y(ngbVar.J1.thumbs, 90, false, null, false), ngbVar.J1), null, "webp", ngbVar.I1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ngbVar.s1.getLayoutParams();
                    layoutParams2.topMargin = ngbVar.U1;
                    ngbVar.s1.setLayoutParams(layoutParams2);
                    ngbVar.s1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(ngbVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 19:
                nrb nrbVar = (nrb) this.b;
                String str3 = ((mrb) view).a;
                if (!nrbVar.s || (lrbVar = nrbVar.c) == null || !(lrbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (nrbVar.W != null) {
                    intValue = ((Spanned) nrbVar.c.getFieldText()).getSpanStart(nrbVar.W);
                    intValue2 = ((Spanned) nrbVar.c.getFieldText()).getSpanEnd(nrbVar.W);
                } else {
                    Integer num = nrbVar.b0;
                    if (num == null || nrbVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = nrbVar.c0.intValue();
                    nrbVar.c0 = null;
                    nrbVar.b0 = null;
                }
                Editable editText = nrbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (nrbVar.W != null) {
                    if (nrbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) nrbVar.c.getFieldText()).removeSpan(nrbVar.W);
                    }
                    nrbVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = nrbVar.c.getEditField() != null ? nrbVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(bm.M(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = sy3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = qm.e(nrbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(fc7.V(e));
                                spannableString.setSpan(e == null ? new bn(parseLong, fontMetricsInt2) : new bn(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((bnVarArr = (bn[]) editText.getSpans(i14, i15, bn.class)) != null && bnVarArr.length > 0)) {
                            i2 = 3;
                            nrbVar.performHapticFeedback(i2, 1);
                            sy3.a(str3);
                            nrbVar.s = false;
                            nrbVar.w = true;
                            nrbVar.J = (byte) 0;
                            lnbVar = nrbVar.d;
                            if (lnbVar != null) {
                                lnbVar.invalidate();
                                return;
                            }
                            return;
                        }
                        py3[] py3VarArr = (py3[]) editText.getSpans(i14, i15, py3.class);
                        if (py3VarArr != null) {
                            for (py3 py3Var : py3VarArr) {
                                editText.removeSpan(py3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        nrbVar.performHapticFeedback(i2, 1);
                        sy3.a(str3);
                        nrbVar.s = false;
                        nrbVar.w = true;
                        nrbVar.J = (byte) 0;
                        lnbVar = nrbVar.d;
                        if (lnbVar != null) {
                        }
                    }
                }
                i2 = i3;
                nrbVar.performHapticFeedback(i2, 1);
                sy3.a(str3);
                nrbVar.s = false;
                nrbVar.w = true;
                nrbVar.J = (byte) 0;
                lnbVar = nrbVar.d;
                if (lnbVar != null) {
                }
                break;
            case 20:
                ((hub) this.b).F0(i);
                return;
            case 21:
                jmc jmcVar8 = ((gub) this.b).T1;
                if (jmcVar8 != null) {
                    jmcVar8.G(i - 1);
                    return;
                }
                return;
            case 22:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    gi9 adapter = editorAlert.i1.getAdapter();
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
                        t1c t1cVar = (t1c) themeEditorView.e.get(i19);
                        int i20 = t1cVar.e;
                        if (i20 == p0c.ye) {
                            ko2 ko2Var = themeEditorView.m;
                            ry0 j5 = vu8.j((Activity) ko2Var.c, false, 1, null);
                            j5.O = wi6.M0(2131752079, null);
                            j5.P = true;
                            CharSequence[] charSequenceArr2 = {wi6.M0(2131752069, null), wi6.M0(2131745240, null), wi6.M0(2131745247, null), wi6.M0(2131751556, null)};
                            y30 y30Var = new y30(ko2Var, (byte) 5);
                            j5.L = charSequenceArr2;
                            j5.M = null;
                            j5.K = y30Var;
                            j5.show();
                            return;
                        }
                        int v0 = p0c.v0(t1cVar.i, i20, false);
                        t1cVar.h = v0;
                        if (i19 == 0) {
                            editorAlert.h1.c(v0);
                        }
                    }
                    editorAlert.B0(true);
                    return;
                }
                return;
            case 23:
                k3c k3cVar = (k3c) this.b;
                boolean z3 = k3cVar.Y0 != null;
                k3cVar.f1(i);
                if (z3 == (k3cVar.Y0 == null)) {
                    k3cVar.O0();
                    k3cVar.r1();
                }
                k3cVar.t1();
                k3cVar.L0[1].a(k3cVar.Y0 != null, true);
                k3cVar.R0.n1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = bm.M(52.0f);
                int i21 = left - M2;
                f1c f1cVar = k3cVar.R0;
                if (i21 < 0) {
                    f1cVar.C0(i21, 0, null);
                    return;
                }
                int i22 = right + M2;
                if (i22 > f1cVar.getMeasuredWidth()) {
                    f1c f1cVar2 = k3cVar.R0;
                    f1cVar2.C0(i22 - f1cVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 24:
                cac cacVar = (cac) this.b;
                int i23 = cacVar.I;
                HashSet hashSet2 = cacVar.x;
                if (view instanceof xj5) {
                    xj5 xj5Var = (xj5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) xj5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j6 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j6));
                        xj5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j6));
                        xj5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && cacVar.w != -1 && cacVar.n.getVisibility() == 0) {
                        cacVar.w = -1;
                        cacVar.n.animate().setListener(null).cancel();
                        cacVar.n.animate().translationY(i23).setDuration(200L).setListener(new y9c(cacVar, b)).start();
                        bi9 bi9Var = cacVar.s.getVisibility() == 0 ? cacVar.b : cacVar.a;
                        bi9Var.j1(false);
                        int M0 = ((cc6) bi9Var.getLayoutManager()).M0();
                        if ((M0 == bi9Var.getAdapter().b() - 1 || (M0 == bi9Var.getAdapter().b() - 2 && bi9Var == cacVar.a)) && (N = bi9Var.N(M0)) != null) {
                            int bottom = N.a.getBottom();
                            if (M0 == cacVar.d.c - 2) {
                                bottom += bm.M(12.0f);
                            }
                            if (bi9Var.getMeasuredHeight() - bottom <= i23) {
                                bi9Var.setTranslationY(-(bi9Var.getMeasuredHeight() - bottom));
                                bi9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        cacVar.a.setPadding(0, 0, 0, 0);
                        cacVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && cacVar.n.getVisibility() == 8 && cacVar.w != 1) {
                        cacVar.w = 1;
                        cacVar.n.setVisibility(0);
                        cacVar.n.setTranslationY(i23);
                        cacVar.n.animate().setListener(null).cancel();
                        cacVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new y9c(cacVar, b2)).start();
                        cacVar.a.setPadding(0, 0, 0, i23 - bm.M(12.0f));
                        cacVar.b.setPadding(0, 0, 0, i23);
                    }
                    if (!hashSet2.isEmpty()) {
                        cacVar.c.setText(wi6.a0("LeaveChats", null, 2131748668, wi6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    bi9 bi9Var2 = cacVar.s.getVisibility() == 0 ? cacVar.b : cacVar.a;
                    int height = bi9Var2.getHeight() - view.getBottom();
                    if (height < i23) {
                        bi9Var2.C0(0, i23 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ((scc) this.b).J0(view);
                return;
            case 26:
                scc sccVar = ((occ) this.b).w0;
                long j7 = sccVar.a;
                if (view instanceof bbc) {
                    ps4.m(sccVar, j7, ((bbc) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof pcc) {
                        pcc pccVar = (pcc) view;
                        ps4.m(sccVar, j7, pccVar.N, pccVar.getMessageId());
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
                ((TwoStepVerificationActivity) this.b).k0(i);
                return;
        }
    }
}
