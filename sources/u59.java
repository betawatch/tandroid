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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u59 implements i99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u59(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        o3c o3cVar = (o3c) this.b;
        ArrayList arrayList = o3cVar.U;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        l3c l3cVar = (l3c) arrayList.get(i);
        long j = l3cVar.a;
        if (j != 0) {
            if (o3cVar.V == j) {
                j = 0;
            }
            o3cVar.V = j;
        } else {
            o3cVar.W = l3cVar.b.equals(o3cVar.W) ? null : l3cVar.b;
        }
        hm.d0(o3cVar.S, new c3c((byte) 0));
        o3cVar.l(false);
        o3cVar.n();
    }

    private final void b(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        e9c e9cVar = (e9c) this.b;
        aa9 adapter = e9cVar.n.getAdapter();
        w7b w7bVar = e9cVar.w;
        if (adapter == w7bVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) w7bVar.L.get(i);
        } else {
            d9c d9cVar = e9cVar.s;
            stickerSetCovered = i < d9cVar.x ? (TLRPC.StickerSetCovered) d9cVar.f.get(i) : null;
        }
        if (stickerSetCovered != null) {
            e9cVar.b(stickerSetCovered.set, null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:159|(3:161|(1:163)|164)|165|(2:167|(5:169|(1:171)(1:213)|(1:173)|(1:212)(5:177|178|179|(1:181)(1:209)|182)|(5:189|190|191|192|(2:194|195)(1:196))(3:199|(3:201|(2:204|202)|205)(1:207)|206))(6:214|215|190|191|192|(0)(0)))|216|215|190|191|192|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    @Override // i99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        b69 b69Var;
        ebc G;
        ebc G2;
        ebc G3;
        ebc G4;
        m5b[] m5bVarArr;
        TLRPC.StickerSet stickerSet;
        yhb yhbVar;
        int intValue;
        int intValue2;
        int i2;
        ebb ebbVar;
        CharSequence m;
        hn[] hnVarArr;
        ArrayList arrayList;
        xa9 L;
        int i3 = 3;
        Paint.FontMetricsInt fontMetricsInt = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                e69 e69Var = (e69) this.b;
                ArrayList arrayList2 = e69Var.n;
                int d = e69Var.f.d(i);
                if (d == 0) {
                    d69 d69Var = e69Var.F;
                    if (d69Var != null) {
                        d69Var.i(s67.B1(((TLRPC.MessagePeerReaction) arrayList2.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList2.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (b69Var = e69Var.H) == null) {
                    return;
                }
                b69Var.c(e69Var.J);
                return;
            case 1:
                x69 x69Var = (x69) this.b;
                w69 w69Var = x69Var.h0;
                if (w69Var == null || !(view instanceof v69)) {
                    return;
                }
                w69Var.a(x69Var, ((v69) view).e, false, false);
                return;
            case 2:
                ((c79) this.b).g0(view);
                return;
            case 3:
                ((yg9) this.b).d0(i, view);
                return;
            case 4:
                cs9 cs9Var = (cs9) this.b;
                if (i == 1) {
                    cs9Var.d0(2131745681, new CharSequence[]{"480p", "360p"}, new vr8((byte) 20));
                    return;
                }
                if (i == 2) {
                    cs9Var.d0(2131745691, new CharSequence[]{nd6.M0(2131745690, null), nd6.M0(2131745688, null), nd6.M0(2131745689, null)}, new vr8((byte) 21));
                    return;
                }
                if (i == 3) {
                    cs9Var.d0(2131745684, new CharSequence[]{"30 FPS", "60 FPS"}, new vr8((byte) 22));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        in0 in0Var = zkd.h;
                        in0Var.a();
                        boolean z = !in0Var.e;
                        synchronized (in0Var) {
                            in0Var.e = z;
                            in0Var.d = true;
                            in0Var.c = true;
                            sea.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((ny0) cs9Var.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = cs9.d;
                    if (b >= 3) {
                        cs9Var.d0(2131745692, charSequenceArr, new vr8((byte) 23));
                        return;
                    } else {
                        charSequenceArr[b] = cs9.b0(iArr[b]);
                        b++;
                    }
                }
            case 5:
                u4a u4aVar = (u4a) this.b;
                ebc G5 = u4aVar.d2.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((rx8) view).y(true, true);
                        u4aVar.V1 = (TLObject) G5.H;
                        u4aVar.a1(true);
                        u4aVar.d2.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                z4a z4aVar = (z4a) this.b;
                c61 c61Var = z4aVar.X1;
                HashSet hashSet = z4aVar.U1;
                ncc nccVar = z4aVar.b2;
                if (nccVar == null || (G = nccVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i4 = savedStarGift.msg_id;
                    long j = i4 == 0 ? savedStarGift.saved_id : i4;
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                        ((lz4) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j));
                        ((lz4) view).c(true, true);
                        G.e = true;
                    }
                    c61Var.setEnabled(hashSet.size() > 0);
                    c61Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 7:
                ((c5a) this.b).a1(i, view);
                return;
            case 8:
                ((SessionsActivity) this.b).l0(i);
                return;
            case 9:
                yh5 yh5Var = (yh5) view;
                dha dhaVar = ((aha) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) iu6.d0(dhaVar.a).j1.get(i);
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
                if (yh5Var.F) {
                    dhaVar.T0(j2, yh5Var);
                    return;
                }
                tL_dialog.id = j2;
                dhaVar.P0(null, tL_dialog);
                boolean z2 = dhaVar.P1.h(j2) >= 0;
                if (yh5Var.x) {
                    yh5Var.w.a(z2, true);
                    return;
                }
                return;
            case 10:
                yma ymaVar = (yma) this.b;
                int i5 = i - 1;
                if (i5 < 0 || i5 >= hf6.g()) {
                    return;
                }
                ymaVar.r1.a(yma.E0(i5));
                ymaVar.dismiss();
                return;
            case 11:
                rta rtaVar = (rta) this.b;
                ebc G6 = rtaVar.S1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    ye7.t1(rtaVar.a).H3(rtaVar.i1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 12:
                ((h2b) this.b).M0(i);
                return;
            case 13:
                t1b t1bVar = (t1b) this.b;
                ncc nccVar2 = t1bVar.W1;
                if (nccVar2 == null || (G2 = nccVar2.G(i - 1)) == null) {
                    return;
                }
                ncc nccVar3 = t1bVar.W1;
                if (G2.d == -1) {
                    t1bVar.X1 = !t1bVar.X1;
                    nccVar3.O(true);
                    t1bVar.n1.y0(0, hm.L(200.0f), r53.g);
                    return;
                }
                if (G2.H(u1b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context W = hm.W(t1bVar.getContext());
                    if (W == null) {
                        W = LaunchActivity.H1;
                    }
                    Context context = W;
                    if (context != null) {
                        long j4 = t1bVar.U1.id;
                        e0b v = e0b.v(t1bVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        ax4 ax4Var = new ax4((Object) t1bVar, (Object) G2, j4, (byte) 6);
                        int i6 = v.a;
                        if (!ye7.t1(i6).j5()) {
                            e Q = LaunchActivity.Q();
                            if (Q == null || Q.getContext() == null) {
                                e0b.d0(context, null);
                                return;
                            } else {
                                e0b.d0(Q.getContext(), Q.getResourceProvider());
                                return;
                            }
                        }
                        if (!f21.b() && dj0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = ye7.t1(i6).p1(j4);
                            j5 j5Var = new j5();
                            j5Var.b = "inapp";
                            j5Var.a = tL_starsGiftOption.store_product;
                            dj0.h().o(Arrays.asList(j5Var.a()), new xh(v, ax4Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = ye7.t1(i6).p1(j4);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                        JSONObject u = wx0.u(e0b.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                            tL_payments_getPaymentForm.flags |= 1;
                        }
                        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new dq8((Object) v, (Object) ax4Var, (Object) tL_inputInvoiceStars, (byte) 18));
                        return;
                    }
                    return;
                }
                return;
            case 14:
                x1b x1bVar = (x1b) this.b;
                ncc nccVar4 = x1bVar.Z1;
                if (nccVar4 == null || (G3 = nccVar4.G(i - 1)) == null) {
                    return;
                }
                ncc nccVar5 = x1bVar.Z1;
                if (G3.d == -1) {
                    x1bVar.a2 = !x1bVar.a2;
                    nccVar5.O(true);
                    return;
                } else {
                    if (G3.H(u1b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity W2 = hm.W(x1bVar.getContext());
                        if (W2 == null) {
                            W2 = LaunchActivity.H1;
                        }
                        if (W2 != null) {
                            e0b.v(x1bVar.a, false).d(W2, (TL_stars.TL_starsTopupOption) G3.H, new yb7(x1bVar, G3, (byte) 15), x1bVar.X1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 15:
                y1b y1bVar = (y1b) this.b;
                ncc nccVar6 = y1bVar.T1;
                if (nccVar6 == null || (G4 = nccVar6.G(i - 1)) == null) {
                    return;
                }
                ncc nccVar7 = y1bVar.T1;
                if (G4.d == -1) {
                    y1bVar.U1 = !y1bVar.U1;
                    nccVar7.O(true);
                    y1bVar.n1.y0(0, hm.L(300.0f), null);
                    return;
                } else {
                    if (G4.H(u1b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity W3 = hm.W(y1bVar.getContext());
                        if (W3 == null) {
                            W3 = LaunchActivity.H1;
                        }
                        if (W3 != null) {
                            e0b.v(y1bVar.a, false).d(W3, (TL_stars.TL_starsTopupOption) G4.H, new yb7(y1bVar, G4, (byte) 16), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                q4b q4bVar = (q4b) this.b;
                ArrayList arrayList3 = q4bVar.O;
                ArrayList arrayList4 = q4bVar.P;
                v3b v3bVar = q4bVar.X;
                int i7 = v3bVar.J;
                if (i >= i7 && i <= v3bVar.K) {
                    n4b n4bVar = (n4b) q4bVar.z0.get(i - i7);
                    a97 a97Var = new a97(q4bVar.b, n4bVar.b, true);
                    a97Var.f0 = n4bVar;
                    q4bVar.presentFragment(a97Var);
                    return;
                }
                int i8 = v3bVar.V;
                if (i >= i8 && i <= v3bVar.W) {
                    ((j4b) q4bVar.R.get(i - i8)).b(q4bVar);
                    return;
                }
                int i9 = v3bVar.S;
                if (i >= i9 && i <= v3bVar.T) {
                    ((j4b) arrayList4.get(i - i9)).b(q4bVar);
                    return;
                }
                int i10 = v3bVar.Y;
                if (i >= i10 && i <= v3bVar.Z) {
                    ((j4b) q4bVar.Q.get(i - i10)).b(q4bVar);
                    return;
                }
                if (i == v3bVar.a0) {
                    int size = arrayList3.size() - arrayList4.size();
                    int i11 = q4bVar.X.a0;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    v3b v3bVar2 = q4bVar.X;
                    if (v3bVar2 != null) {
                        v3bVar2.E();
                        q4bVar.T.setItemAnimator(q4bVar.Y);
                        q4bVar.X.p(i11 + 1, size);
                        q4bVar.X.s(i11);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                p5b p5bVar = (p5b) this.b;
                if (i < 1 || (m5bVarArr = p5bVar.g3) == null) {
                    return;
                }
                m5b m5bVar = m5bVarArr[i - 1];
                int L2 = hm.L(64.0f);
                if (p5bVar.getMeasuredWidth() - view.getRight() < L2) {
                    p5bVar.y0(L2 - (p5bVar.getMeasuredWidth() - view.getRight()), 0, r53.h);
                } else if (view.getLeft() < L2) {
                    p5bVar.y0(-(L2 - view.getLeft()), 0, r53.h);
                }
                rfc rfcVar = p5bVar.v3;
                if (rfcVar != null) {
                    rfcVar.a(m5bVar);
                    return;
                }
                return;
            case 18:
                p7b p7bVar = (p7b) this.b;
                if (view instanceof j7b) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p7bVar.M1;
                    e eVar = p7bVar.F1;
                    wqb wqbVar = p7bVar.J0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof zv1)) {
                            u7b.a(tL_messages_stickerSet, eVar, wqbVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, wqbVar, context2);
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        b10.s(null, 2131744487, arrayList5, R.drawable.menu_sticker_add, arrayList7);
                        arrayList6.add(0);
                        arrayList5.add(nd6.M0(2131744494, null));
                        arrayList7.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList6.add(1);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        wqb wqbVar2 = wqbVar;
                        ni niVar = new ni(m8Var, arrayList6, tL_messages_stickerSet, eVar, wqbVar2);
                        int i12 = 0;
                        while (i12 < arrayList5.size()) {
                            wqb wqbVar3 = wqbVar2;
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, wqbVar3);
                            wqbVar2 = wqbVar3;
                            c.setTag(Integer.valueOf(i12));
                            c.setOnClickListener(niVar);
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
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
                if (p7bVar.L1) {
                    return;
                }
                if (p7bVar.Q1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) p7bVar.n1.f.get(i);
                    if (stickerSetCovered != null) {
                        p7bVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new p7b(p7bVar.H1, p7bVar.F1, tL_inputStickerSetID, null, null, p7bVar.J0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList8 = p7bVar.S1;
                if (arrayList8 != null) {
                    if (i < 0 || i >= arrayList8.size()) {
                        return;
                    }
                    caa caaVar = (caa) p7bVar.S1.get(i);
                    p7bVar.O1 = caaVar;
                    if (caaVar.c) {
                        TextView textView = p7bVar.A1;
                        textView.setText(uw3.m(caaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        p7bVar.z1.m(ep5.g(p7bVar.O1.a), null, null, null, null, p7bVar.O1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p7bVar.w1.getLayoutParams();
                        layoutParams.topMargin = p7bVar.Y1;
                        p7bVar.w1.setLayoutParams(layoutParams);
                        p7bVar.w1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(p7bVar.w1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = p7bVar.M1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                p7bVar.N1 = p7bVar.M1.documents.get(i);
                int i13 = 0;
                while (true) {
                    if (i13 < p7bVar.N1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = p7bVar.N1.attributes.get(i13);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str = documentAttribute.alt;
                            if (str != null && str.length() > 0) {
                                TextView textView2 = p7bVar.A1;
                                textView2.setText(uw3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i13++;
                        }
                    }
                }
                TextView textView3 = p7bVar.A1;
                String str2 = (String) iu6.d0(p7bVar.a).d0.f(p7bVar.N1.id);
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(uw3.m(str2, p7bVar.A1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = p7bVar.M1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !xx2.e().n(view)) {
                    p7bVar.z1.getImageReceiver().b0(ep5.b(p7bVar.N1), null, ep5.c(ad4.w(p7bVar.N1.thumbs, 90, false, null, false), p7bVar.N1), null, "webp", p7bVar.M1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) p7bVar.w1.getLayoutParams();
                    layoutParams2.topMargin = p7bVar.Y1;
                    p7bVar.w1.setLayoutParams(layoutParams2);
                    p7bVar.w1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(p7bVar.w1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 19:
                aib aibVar = (aib) this.b;
                String str3 = ((zhb) view).a;
                if (!aibVar.s || (yhbVar = aibVar.c) == null || !(yhbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (aibVar.W != null) {
                    intValue = ((Spanned) aibVar.c.getFieldText()).getSpanStart(aibVar.W);
                    intValue2 = ((Spanned) aibVar.c.getFieldText()).getSpanEnd(aibVar.W);
                } else {
                    Integer num = aibVar.b0;
                    if (num == null || aibVar.c0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = aibVar.c0.intValue();
                    aibVar.c0 = null;
                    aibVar.b0 = null;
                }
                Editable editText = aibVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (aibVar.W != null) {
                    if (aibVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) aibVar.c.getFieldText()).removeSpan(aibVar.W);
                    }
                    aibVar.W = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i14 = intValue2 - length;
                while (i14 >= 0) {
                    int i15 = i14 + length;
                    if (obj4.substring(i14, i15).equals(substring)) {
                        Paint.FontMetricsInt fontMetricsInt2 = aibVar.c.getEditField() != null ? aibVar.c.getEditField().getPaint().getFontMetricsInt() : fontMetricsInt;
                        if (fontMetricsInt2 == null) {
                            Paint paint = new Paint();
                            paint.setTextSize(hm.L(18.0f));
                            fontMetricsInt2 = paint.getFontMetricsInt();
                        }
                        if (str3 == null || !str3.startsWith("animated_")) {
                            m = uw3.m(str3, fontMetricsInt2, true, fontMetricsInt, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str3.substring(9));
                                TLRPC.Document e = wm.e(aibVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(s67.U(e));
                                spannableString.setSpan(e == null ? new hn(parseLong, fontMetricsInt2) : new hn(e, fontMetricsInt2), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((hnVarArr = (hn[]) editText.getSpans(i14, i15, hn.class)) != null && hnVarArr.length > 0)) {
                            i2 = 3;
                            aibVar.performHapticFeedback(i2, 1);
                            uw3.a(str3);
                            aibVar.s = false;
                            aibVar.w = true;
                            aibVar.J = (byte) 0;
                            ebbVar = aibVar.d;
                            if (ebbVar != null) {
                                ebbVar.invalidate();
                                return;
                            }
                            return;
                        }
                        rw3[] rw3VarArr = (rw3[]) editText.getSpans(i14, i15, rw3.class);
                        if (rw3VarArr != null) {
                            for (rw3 rw3Var : rw3VarArr) {
                                editText.removeSpan(rw3Var);
                            }
                        }
                        editText.replace(i14, i15, "");
                        editText.insert(i14, m);
                        i14 -= length;
                        i3 = 3;
                        fontMetricsInt = null;
                    } else {
                        i2 = i3;
                        aibVar.performHapticFeedback(i2, 1);
                        uw3.a(str3);
                        aibVar.s = false;
                        aibVar.w = true;
                        aibVar.J = (byte) 0;
                        ebbVar = aibVar.d;
                        if (ebbVar != null) {
                        }
                    }
                }
                i2 = i3;
                aibVar.performHapticFeedback(i2, 1);
                uw3.a(str3);
                aibVar.s = false;
                aibVar.w = true;
                aibVar.J = (byte) 0;
                ebbVar = aibVar.d;
                if (ebbVar != null) {
                }
                break;
            case 20:
                ((tkb) this.b).E0(i);
                return;
            case 21:
                ncc nccVar8 = ((skb) this.b).X1;
                if (nccVar8 != null) {
                    nccVar8.G(i - 1);
                    return;
                }
                return;
            case 22:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.G1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    aa9 adapter = editorAlert.m1.getAdapter();
                    c0 c0Var = editorAlert.r1;
                    if (adapter == c0Var) {
                        int i17 = i - 1;
                        ArrayList arrayList9 = c0Var.d;
                        themeEditorView.e = (i17 < 0 || i17 >= arrayList9.size()) ? null : (ArrayList) arrayList9.get(i17);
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
                        csb csbVar = (csb) themeEditorView.e.get(i19);
                        int i20 = csbVar.e;
                        if (i20 == brb.Ee) {
                            hn2 hn2Var = themeEditorView.m;
                            my0 i21 = um8.i((Activity) hn2Var.c, false, 1, null);
                            i21.P = nd6.M0(2131752056, null);
                            i21.Q = true;
                            CharSequence[] charSequenceArr2 = {nd6.M0(2131752046, null), nd6.M0(2131745352, null), nd6.M0(2131745359, null), nd6.M0(2131751533, null)};
                            r30 r30Var = new r30(hn2Var, (byte) 5);
                            i21.M = charSequenceArr2;
                            i21.N = null;
                            i21.L = r30Var;
                            i21.show();
                            return;
                        }
                        int w0 = brb.w0(csbVar.i, i20, false);
                        csbVar.h = w0;
                        if (i19 == 0) {
                            editorAlert.l1.c(w0);
                        }
                    }
                    editorAlert.G0(true);
                    return;
                }
                return;
            case 23:
                stb stbVar = (stb) this.b;
                boolean z3 = stbVar.Y0 != null;
                stbVar.e1(i);
                if (z3 == (stbVar.Y0 == null)) {
                    stbVar.N0();
                    stbVar.q1();
                }
                stbVar.s1();
                stbVar.L0[1].a(stbVar.Y0 != null, true);
                stbVar.R0.j1();
                int left = view.getLeft();
                int right = view.getRight();
                int L3 = hm.L(52.0f);
                int i22 = left - L3;
                srb srbVar = stbVar.R0;
                if (i22 < 0) {
                    srbVar.y0(i22, 0, null);
                    return;
                }
                int i23 = right + L3;
                if (i23 > srbVar.getMeasuredWidth()) {
                    srb srbVar2 = stbVar.R0;
                    srbVar2.y0(i23 - srbVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 24:
                b0c b0cVar = (b0c) this.b;
                int i24 = b0cVar.I;
                HashSet hashSet2 = b0cVar.x;
                if (view instanceof ue5) {
                    ue5 ue5Var = (ue5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) ue5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        ue5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        ue5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && b0cVar.w != -1 && b0cVar.n.getVisibility() == 0) {
                        b0cVar.w = -1;
                        b0cVar.n.animate().setListener(null).cancel();
                        b0cVar.n.animate().translationY(i24).setDuration(200L).setListener(new xzb(b0cVar, b)).start();
                        u99 u99Var = b0cVar.s.getVisibility() == 0 ? b0cVar.b : b0cVar.a;
                        u99Var.g1(false);
                        int M0 = ((v66) u99Var.getLayoutManager()).M0();
                        if ((M0 == u99Var.getAdapter().b() - 1 || (M0 == u99Var.getAdapter().b() - 2 && u99Var == b0cVar.a)) && (L = u99Var.L(M0)) != null) {
                            int bottom = L.a.getBottom();
                            if (M0 == b0cVar.d.c - 2) {
                                bottom += hm.L(12.0f);
                            }
                            if (u99Var.getMeasuredHeight() - bottom <= i24) {
                                u99Var.setTranslationY(-(u99Var.getMeasuredHeight() - bottom));
                                u99Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        b0cVar.a.setPadding(0, 0, 0, 0);
                        b0cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && b0cVar.n.getVisibility() == 8 && b0cVar.w != 1) {
                        b0cVar.w = 1;
                        b0cVar.n.setVisibility(0);
                        b0cVar.n.setTranslationY(i24);
                        b0cVar.n.animate().setListener(null).cancel();
                        b0cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new xzb(b0cVar, b2)).start();
                        b0cVar.a.setPadding(0, 0, 0, i24 - hm.L(12.0f));
                        b0cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        b0cVar.c.setText(nd6.a0("LeaveChats", null, 2131748721, nd6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (hashSet2.isEmpty()) {
                        return;
                    }
                    u99 u99Var2 = b0cVar.s.getVisibility() == 0 ? b0cVar.b : b0cVar.a;
                    int height = u99Var2.getHeight() - view.getBottom();
                    if (height < i24) {
                        u99Var2.y0(0, i24 - height, null);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ((u2c) this.b).I0(view);
                return;
            case 26:
                u2c u2cVar = ((q2c) this.b).w0;
                long j6 = u2cVar.a;
                if (view instanceof b1c) {
                    up4.n(u2cVar, j6, ((b1c) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof r2c) {
                        r2c r2cVar = (r2c) view;
                        up4.n(u2cVar, j6, r2cVar.O, r2cVar.getMessageId());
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
