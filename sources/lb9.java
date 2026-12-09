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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb9 implements ve9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lb9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        TLRPC.StickerSetCovered stickerSetCovered;
        pec pecVar = (pec) this.b;
        mf9 adapter = pecVar.n.getAdapter();
        mdb mdbVar = pecVar.w;
        if (adapter == mdbVar) {
            stickerSetCovered = (TLRPC.StickerSetCovered) mdbVar.L.get(i);
        } else {
            oec oecVar = pecVar.s;
            stickerSetCovered = i < oecVar.x ? (TLRPC.StickerSetCovered) oecVar.f.get(i) : null;
        }
        if (stickerSetCovered != null) {
            pecVar.b(stickerSetCovered.set, null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:175|(3:177|(1:179)|180)|181|(2:183|(5:185|(1:187)(1:229)|(1:189)|(1:228)(5:193|194|195|(1:197)(1:225)|198)|(5:205|206|207|208|(1:210))(3:215|(3:217|(2:220|218)|221)(1:223)|222))(6:230|231|206|207|208|(0)(0)))|232|231|206|207|208|(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04b0  */
    /* JADX WARN: Type inference failed for: r0v77, types: [android.view.View, nnb] */
    /* JADX WARN: Type inference failed for: r10v10, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r10v21, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v13, types: [int[]] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [int] */
    @Override // ve9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        sb9 sb9Var;
        sgc G;
        boolean z;
        sgc G2;
        sgc G3;
        sgc G4;
        bbb[] bbbVarArr;
        TLRPC.StickerSet stickerSet;
        lnb lnbVar;
        int intValue;
        int intValue2;
        int i2;
        ?? r12;
        rcb rcbVar;
        CharSequence m;
        bn[] bnVarArr;
        ArrayList arrayList;
        ig9 L;
        int i3 = 3;
        byte b = 1;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                vb9 vb9Var = (vb9) this.b;
                ArrayList arrayList2 = vb9Var.n;
                int d = vb9Var.f.d(i);
                if (d == 0) {
                    ub9 ub9Var = vb9Var.F;
                    if (ub9Var != null) {
                        ub9Var.i(pa7.C1(((TLRPC.MessagePeerReaction) arrayList2.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList2.get(i));
                        break;
                    }
                } else if (d == 1 && (sb9Var = vb9Var.H) != null) {
                    sb9Var.b(vb9Var.J);
                    break;
                }
                break;
            case 1:
                nc9 nc9Var = (nc9) this.b;
                mc9 mc9Var = nc9Var.h0;
                if (mc9Var != null && (view instanceof lc9)) {
                    mc9Var.m(nc9Var, ((lc9) view).e, false, false);
                    break;
                }
                break;
            case 2:
                ((sc9) this.b).g0(view);
                break;
            case 3:
                ((am9) this.b).d0(i, view);
                break;
            case 4:
                ix9 ix9Var = (ix9) this.b;
                if (i == 1) {
                    ix9Var.d0(2131745649, new CharSequence[]{"480p", "360p"}, new mc8((byte) 28));
                    break;
                } else if (i == 2) {
                    ix9Var.d0(2131745659, new CharSequence[]{kh6.M0(2131745658, null), kh6.M0(2131745656, null), kh6.M0(2131745657, null)}, new mc8((byte) 29));
                    break;
                } else if (i == 3) {
                    ix9Var.d0(2131745652, new CharSequence[]{"30 FPS", "60 FPS"}, new gx9(b2));
                    break;
                } else if (i == 4) {
                    CharSequence[] charSequenceArr = new CharSequence[4];
                    while (true) {
                        int[] iArr = ix9.d;
                        if (b2 >= 3) {
                            ix9Var.d0(2131745660, charSequenceArr, new gx9((byte) 1));
                            break;
                        } else {
                            charSequenceArr[b2] = ix9.b0(iArr[b2]);
                            b2++;
                        }
                    }
                } else if (i == 7) {
                    qn0 qn0Var = xqd.g;
                    qn0Var.a();
                    qn0Var.b(!qn0Var.d);
                    ((wy0) ix9Var.c).g(i);
                    break;
                }
                break;
            case 5:
                aaa aaaVar = (aaa) this.b;
                sgc G5 = aaaVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((m39) view).w(true, true);
                        aaaVar.R1 = (TLObject) G5.H;
                        aaaVar.U0(true);
                        aaaVar.Z1.O(true);
                        break;
                    }
                }
                break;
            case 6:
                faa faaVar = (faa) this.b;
                l61 l61Var = faaVar.T1;
                HashSet hashSet = faaVar.Q1;
                bic bicVar = faaVar.X1;
                if (bicVar != null && (G = bicVar.G(i - 1)) != null) {
                    Object obj2 = G.H;
                    if (obj2 instanceof TL_stars.SavedStarGift) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                        int i4 = savedStarGift.msg_id;
                        long j = i4 == 0 ? savedStarGift.saved_id : i4;
                        if (hashSet.contains(Long.valueOf(j))) {
                            hashSet.remove(Long.valueOf(j));
                            z = true;
                            ((u25) view).c(false, true);
                            G.e = false;
                        } else {
                            z = true;
                            hashSet.add(Long.valueOf(j));
                            ((u25) view).c(true, true);
                            G.e = true;
                        }
                        l61Var.setEnabled(hashSet.size() > 0 ? z : false);
                        l61Var.c(hashSet.size(), z);
                        break;
                    }
                }
                break;
            case 7:
                ((iaa) this.b).U0(i, view);
                break;
            case 8:
                ((SessionsActivity) this.b).l0(i);
                break;
            case 9:
                sl5 sl5Var = (sl5) view;
                nma nmaVar = ((kma) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) dy6.d0(nmaVar.a).j1.get(i);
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
                if (sl5Var.F) {
                    nmaVar.N0(j2, sl5Var);
                    break;
                } else {
                    tL_dialog.id = j2;
                    nmaVar.J0(null, tL_dialog);
                    boolean z2 = nmaVar.L1.h(j2) >= 0;
                    if (sl5Var.x) {
                        sl5Var.w.a(z2, true);
                        break;
                    }
                }
                break;
            case 10:
                jsa jsaVar = (jsa) this.b;
                int i5 = i - 1;
                if (i5 >= 0 && i5 < ej6.g()) {
                    jsaVar.n1.e(jsa.y0(i5));
                    jsaVar.dismiss();
                    break;
                }
                break;
            case 11:
                gza gzaVar = (gza) this.b;
                sgc G6 = gzaVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    xi7.s1(gzaVar.a).H3(gzaVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    break;
                }
                break;
            case 12:
                ((y7b) this.b).M0(i);
                break;
            case 13:
                i7b i7bVar = (i7b) this.b;
                bic bicVar2 = i7bVar.S1;
                if (bicVar2 != null && (G2 = bicVar2.G(i - 1)) != null) {
                    bic bicVar3 = i7bVar.S1;
                    if (G2.d == -1) {
                        i7bVar.T1 = !i7bVar.T1;
                        bicVar3.O(true);
                        i7bVar.j1.A0(0, bm.M(200.0f), t63.g);
                        break;
                    } else if (G2.I(j7b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                        Context X = bm.X(i7bVar.getContext());
                        if (X == null) {
                            X = LaunchActivity.H1;
                        }
                        Context context = X;
                        if (context != null) {
                            long j4 = i7bVar.Q1.id;
                            s5b v = s5b.v(i7bVar.a, false);
                            TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                            kz4 kz4Var = new kz4((Object) i7bVar, (Object) G2, j4, (byte) 6);
                            int i6 = v.a;
                            if (xi7.s1(i6).j5()) {
                                if (o21.b() || !lj0.h().j()) {
                                    TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                                    tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                                    tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                                    tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                                    tL_inputStorePaymentStarsGift.user_id = xi7.s1(i6).o1(j4);
                                    TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                    tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift;
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    JSONObject u = fy0.u(s5b.F(), false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                                    ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new ov8(v, kz4Var, tL_inputInvoiceStars, (byte) 21));
                                    break;
                                } else {
                                    TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                                    tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                                    tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                                    tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                                    tL_inputStorePaymentStarsGift2.user_id = xi7.s1(i6).o1(j4);
                                    h33 h33Var = new h33();
                                    h33Var.b = "inapp";
                                    h33Var.a = tL_starsGiftOption.store_product;
                                    lj0.h().o(Arrays.asList(h33Var.a()), new rh(v, kz4Var, tL_inputStorePaymentStarsGift2, tL_starsGiftOption, context));
                                    break;
                                }
                            } else {
                                e Q = LaunchActivity.Q();
                                if (Q != null && Q.getContext() != null) {
                                    s5b.d0(Q.getContext(), Q.getResourceProvider());
                                    break;
                                } else {
                                    s5b.d0(context, null);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 14:
                m7b m7bVar = (m7b) this.b;
                bic bicVar4 = m7bVar.V1;
                if (bicVar4 != null && (G3 = bicVar4.G(i - 1)) != null) {
                    bic bicVar5 = m7bVar.V1;
                    if (G3.d == -1) {
                        m7bVar.W1 = !m7bVar.W1;
                        bicVar5.O(true);
                        break;
                    } else if (G3.I(j7b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = bm.X(m7bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.H1;
                        }
                        if (X2 != null) {
                            s5b.v(m7bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new lg7(m7bVar, G3, (byte) 14), m7bVar.T1);
                            break;
                        }
                    }
                }
                break;
            case 15:
                o7b o7bVar = (o7b) this.b;
                bic bicVar6 = o7bVar.P1;
                if (bicVar6 != null && (G4 = bicVar6.G(i - 1)) != null) {
                    bic bicVar7 = o7bVar.P1;
                    if (G4.d == -1) {
                        o7bVar.Q1 = !o7bVar.Q1;
                        bicVar7.O(true);
                        o7bVar.j1.A0(0, bm.M(300.0f), null);
                        break;
                    } else if (G4.I(j7b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = bm.X(o7bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.H1;
                        }
                        if (X3 != null) {
                            s5b.v(o7bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new lg7(o7bVar, G4, (byte) 15), null);
                            break;
                        }
                    }
                }
                break;
            case 16:
                hab habVar = (hab) this.b;
                ArrayList arrayList3 = habVar.O;
                ArrayList arrayList4 = habVar.P;
                m9b m9bVar = habVar.X;
                int i7 = m9bVar.J;
                if (i < i7 || i > m9bVar.K) {
                    int i8 = m9bVar.V;
                    if (i < i8 || i > m9bVar.W) {
                        int i9 = m9bVar.S;
                        if (i < i9 || i > m9bVar.T) {
                            int i10 = m9bVar.Y;
                            if (i < i10 || i > m9bVar.Z) {
                                if (i == m9bVar.a0) {
                                    int size = arrayList3.size() - arrayList4.size();
                                    int i11 = habVar.X.a0;
                                    arrayList4.clear();
                                    arrayList4.addAll(arrayList3);
                                    m9b m9bVar2 = habVar.X;
                                    if (m9bVar2 != null) {
                                        m9bVar2.E();
                                        habVar.T.setItemAnimator(habVar.Y);
                                        habVar.X.p(i11 + 1, size);
                                        habVar.X.s(i11);
                                        break;
                                    }
                                }
                            } else {
                                ((aab) habVar.Q.get(i - i10)).b(habVar);
                                break;
                            }
                        } else {
                            ((aab) arrayList4.get(i - i9)).b(habVar);
                            break;
                        }
                    } else {
                        ((aab) habVar.R.get(i - i8)).b(habVar);
                        break;
                    }
                } else {
                    eab eabVar = (eab) habVar.z0.get(i - i7);
                    zc7 zc7Var = new zc7(habVar.b, eabVar.b, true);
                    zc7Var.f0 = eabVar;
                    habVar.presentFragment(zc7Var);
                    break;
                }
                break;
            case 17:
                ebb ebbVar = (ebb) this.b;
                if (i >= 1 && (bbbVarArr = ebbVar.h3) != null) {
                    bbb bbbVar = bbbVarArr[i - 1];
                    int M = bm.M(64.0f);
                    if (ebbVar.getMeasuredWidth() - view.getRight() < M) {
                        ebbVar.A0(M - (ebbVar.getMeasuredWidth() - view.getRight()), 0, t63.h);
                    } else if (view.getLeft() < M) {
                        ebbVar.A0(-(M - view.getLeft()), 0, t63.h);
                    }
                    glc glcVar = ebbVar.w3;
                    if (glcVar != null) {
                        glcVar.a(bbbVar);
                        break;
                    }
                }
                break;
            case 18:
                fdb fdbVar = (fdb) this.b;
                if (view instanceof zcb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = fdbVar.I1;
                    e eVar = fdbVar.B1;
                    iwb iwbVar = fdbVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (eVar instanceof kw1) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, iwbVar, context2);
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            k10.s(null, 2131744452, arrayList5, R.drawable.menu_sticker_add, arrayList7);
                            arrayList6.add(0);
                            arrayList5.add(kh6.M0(2131744459, null));
                            arrayList7.add(Integer.valueOf(R.drawable.menu_sticker_select));
                            arrayList6.add(1);
                            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                            iwb iwbVar2 = iwbVar;
                            hi hiVar = new hi(o8Var, arrayList6, tL_messages_stickerSet, eVar, iwbVar2);
                            int i12 = 0;
                            while (i12 < arrayList5.size()) {
                                iwb iwbVar3 = iwbVar2;
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, iwbVar3);
                                iwbVar2 = iwbVar3;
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
                            break;
                        } else {
                            kdb.a(tL_messages_stickerSet, eVar, iwbVar);
                            break;
                        }
                    }
                } else if (!fdbVar.H1) {
                    if (fdbVar.M1 != null) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) fdbVar.j1.f.get(i);
                        if (stickerSetCovered != null) {
                            fdbVar.dismiss();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                            tL_inputStickerSetID.id = stickerSet2.id;
                            new fdb(fdbVar.D1, fdbVar.B1, tL_inputStickerSetID, null, null, fdbVar.H0).show();
                            break;
                        }
                    } else {
                        ArrayList arrayList8 = fdbVar.O1;
                        if (arrayList8 == null) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = fdbVar.I1;
                            if (tL_messages_stickerSet2 != null && i >= 0 && i < tL_messages_stickerSet2.documents.size()) {
                                fdbVar.J1 = fdbVar.I1.documents.get(i);
                                int i13 = 0;
                                while (true) {
                                    if (i13 < fdbVar.J1.attributes.size()) {
                                        TLRPC.DocumentAttribute documentAttribute = fdbVar.J1.attributes.get(i13);
                                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                                            String str = documentAttribute.alt;
                                            if (str != null && str.length() > 0) {
                                                TextView textView = fdbVar.w1;
                                                textView.setText(dy3.m(documentAttribute.alt, textView.getPaint().getFontMetricsInt(), false, null, 0));
                                            }
                                        } else {
                                            i13++;
                                        }
                                    }
                                }
                                TextView textView2 = fdbVar.w1;
                                String str2 = (String) dy6.d0(fdbVar.a).d0.f(fdbVar.J1.id);
                                textView2.setText(dy3.m(str2 != null ? str2 : "", fdbVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = fdbVar.I1;
                                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !yy2.e().n(view)) {
                                    fdbVar.v1.getImageReceiver().b0(ws5.b(fdbVar.J1), null, ws5.c(hf4.x(fdbVar.J1.thumbs, 90, false, null, false), fdbVar.J1), null, "webp", fdbVar.I1, 1);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fdbVar.s1.getLayoutParams();
                                    layoutParams.topMargin = fdbVar.U1;
                                    fdbVar.s1.setLayoutParams(layoutParams);
                                    fdbVar.s1.setVisibility(0);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(fdbVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                                    animatorSet.setDuration(200L);
                                    animatorSet.start();
                                    break;
                                }
                            }
                        } else if (i >= 0 && i < arrayList8.size()) {
                            jfa jfaVar = (jfa) fdbVar.O1.get(i);
                            fdbVar.K1 = jfaVar;
                            if (jfaVar.c) {
                                TextView textView3 = fdbVar.w1;
                                textView3.setText(dy3.m(jfaVar.b, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                                fdbVar.v1.l(ws5.g(fdbVar.K1.a), null, null, null, null, fdbVar.K1.e ? "tgs" : null, 0, null);
                                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fdbVar.s1.getLayoutParams();
                                layoutParams2.topMargin = fdbVar.U1;
                                fdbVar.s1.setLayoutParams(layoutParams2);
                                fdbVar.s1.setVisibility(0);
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(fdbVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                                animatorSet2.setDuration(200L);
                                animatorSet2.start();
                                break;
                            }
                        }
                    }
                }
                break;
            case 19:
                ?? r0 = (nnb) this.b;
                String str3 = ((mnb) view).a;
                if (r0.s && (lnbVar = r0.c) != null && (lnbVar.getFieldText() instanceof Spanned)) {
                    if (r0.W != null) {
                        intValue = ((Spanned) r0.c.getFieldText()).getSpanStart(r0.W);
                        intValue2 = ((Spanned) r0.c.getFieldText()).getSpanEnd(r0.W);
                    } else {
                        Integer num = r0.b0;
                        if (num != null && r0.c0 != null) {
                            intValue = num.intValue();
                            intValue2 = r0.c0.intValue();
                            r0.c0 = null;
                            r0.b0 = null;
                        }
                    }
                    Editable editText = r0.c.getEditText();
                    if (editText != null && intValue >= 0 && intValue2 >= 0 && intValue <= editText.length() && intValue2 <= editText.length()) {
                        if (r0.W != null) {
                            if (r0.c.getFieldText() instanceof Spannable) {
                                ((Spannable) r0.c.getFieldText()).removeSpan(r0.W);
                            }
                            r0.W = null;
                        }
                        String obj4 = editText.toString();
                        String substring = obj4.substring(intValue, intValue2);
                        int length = substring.length();
                        int i14 = intValue2 - length;
                        while (i14 >= 0) {
                            int i15 = i14 + length;
                            if (obj4.substring(i14, i15).equals(substring)) {
                                ?? fontMetricsInt = r0.c.getEditField() != null ? r0.c.getEditField().getPaint().getFontMetricsInt() : r14;
                                if (fontMetricsInt == 0) {
                                    Paint paint = new Paint();
                                    paint.setTextSize(bm.M(18.0f));
                                    fontMetricsInt = paint.getFontMetricsInt();
                                }
                                if (str3 == null || !str3.startsWith("animated_")) {
                                    m = dy3.m(str3, fontMetricsInt, b, r14, 0);
                                } else {
                                    try {
                                        long parseLong = Long.parseLong(str3.substring(9));
                                        TLRPC.Document e = qm.e(r0.a, parseLong);
                                        SpannableString spannableString = new SpannableString(pa7.U(e));
                                        spannableString.setSpan(e == null ? new bn(parseLong, (Paint.FontMetricsInt) fontMetricsInt) : new bn(e, (Paint.FontMetricsInt) fontMetricsInt), 0, spannableString.length(), 33);
                                        m = spannableString;
                                    } catch (Exception unused) {
                                        m = null;
                                    }
                                }
                                if (m == null || ((bnVarArr = (bn[]) editText.getSpans(i14, i15, bn.class)) != null && bnVarArr.length > 0)) {
                                    i2 = 3;
                                    r12 = 1;
                                    r0.performHapticFeedback(i2, r12);
                                    dy3.a(str3);
                                    r0.s = false;
                                    r0.w = r12;
                                    r0.J = (byte) 0;
                                    rcbVar = r0.d;
                                    if (rcbVar != null) {
                                        rcbVar.invalidate();
                                        break;
                                    }
                                } else {
                                    ay3[] ay3VarArr = (ay3[]) editText.getSpans(i14, i15, ay3.class);
                                    if (ay3VarArr != null) {
                                        for (ay3 ay3Var : ay3VarArr) {
                                            editText.removeSpan(ay3Var);
                                        }
                                    }
                                    editText.replace(i14, i15, "");
                                    editText.insert(i14, m);
                                    i14 -= length;
                                    i3 = 3;
                                    r14 = null;
                                    b = 1;
                                }
                            } else {
                                i2 = i3;
                                r12 = b;
                                r0.performHapticFeedback(i2, r12);
                                dy3.a(str3);
                                r0.s = false;
                                r0.w = r12;
                                r0.J = (byte) 0;
                                rcbVar = r0.d;
                                if (rcbVar != null) {
                                }
                            }
                        }
                        i2 = i3;
                        r12 = b;
                        r0.performHapticFeedback(i2, r12);
                        dy3.a(str3);
                        r0.s = false;
                        r0.w = r12;
                        r0.J = (byte) 0;
                        rcbVar = r0.d;
                        if (rcbVar != null) {
                        }
                    }
                }
                break;
            case 20:
                ((gqb) this.b).E0(i);
                break;
            case 21:
                bic bicVar8 = ((fqb) this.b).T1;
                if (bicVar8 != null) {
                    bicVar8.G(i - 1);
                    break;
                }
                break;
            case 22:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    mf9 adapter = editorAlert.i1.getAdapter();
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
                        nxb nxbVar = (nxb) themeEditorView.e.get(i19);
                        int i20 = nxbVar.e;
                        if (i20 == nwb.Ee) {
                            ao2 ao2Var = themeEditorView.m;
                            vy0 i21 = js8.i((Activity) ao2Var.c, false, 1, null);
                            i21.O = kh6.M0(2131752081, null);
                            i21.P = true;
                            CharSequence[] charSequenceArr2 = {kh6.M0(2131752071, null), kh6.M0(2131745320, null), kh6.M0(2131745327, null), kh6.M0(2131751558, null)};
                            z30 z30Var = new z30(ao2Var, (byte) 5);
                            i21.L = charSequenceArr2;
                            i21.M = null;
                            i21.K = z30Var;
                            i21.show();
                            break;
                        } else {
                            int x0 = nwb.x0(nxbVar.i, i20, false);
                            nxbVar.h = x0;
                            if (i19 == 0) {
                                editorAlert.h1.c(x0);
                            }
                        }
                    }
                    editorAlert.A0(true);
                    break;
                }
                break;
            case 23:
                dzb dzbVar = (dzb) this.b;
                boolean z3 = dzbVar.Y0 != null;
                dzbVar.e1(i);
                if (z3 == (dzbVar.Y0 == null)) {
                    dzbVar.N0();
                    dzbVar.q1();
                }
                dzbVar.s1();
                dzbVar.L0[1].a(dzbVar.Y0 != null, true);
                dzbVar.R0.m1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = bm.M(52.0f);
                int i22 = left - M2;
                dxb dxbVar = dzbVar.R0;
                if (i22 < 0) {
                    dxbVar.A0(i22, 0, null);
                    break;
                } else {
                    int i23 = right + M2;
                    if (i23 > dxbVar.getMeasuredWidth()) {
                        dxb dxbVar2 = dzbVar.R0;
                        dxbVar2.A0(i23 - dxbVar2.getMeasuredWidth(), 0, null);
                        break;
                    }
                }
                break;
            case 24:
                p5c p5cVar = (p5c) this.b;
                int i24 = p5cVar.I;
                HashSet hashSet2 = p5cVar.x;
                if (view instanceof ni5) {
                    ni5 ni5Var = (ni5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) ni5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        ni5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        ni5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && p5cVar.w != -1 && p5cVar.n.getVisibility() == 0) {
                        p5cVar.w = -1;
                        p5cVar.n.animate().setListener(null).cancel();
                        p5cVar.n.animate().translationY(i24).setDuration(200L).setListener(new l5c(p5cVar, b2)).start();
                        hf9 hf9Var = p5cVar.s.getVisibility() == 0 ? p5cVar.b : p5cVar.a;
                        hf9Var.i1(false);
                        int M0 = ((ra6) hf9Var.getLayoutManager()).M0();
                        if ((M0 == hf9Var.getAdapter().b() - 1 || (M0 == hf9Var.getAdapter().b() - 2 && hf9Var == p5cVar.a)) && (L = hf9Var.L(M0)) != null) {
                            int bottom = L.a.getBottom();
                            if (M0 == p5cVar.d.c - 2) {
                                bottom += bm.M(12.0f);
                            }
                            if (hf9Var.getMeasuredHeight() - bottom <= i24) {
                                hf9Var.setTranslationY(-(hf9Var.getMeasuredHeight() - bottom));
                                hf9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        p5cVar.a.setPadding(0, 0, 0, 0);
                        p5cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && p5cVar.n.getVisibility() == 8 && p5cVar.w != 1) {
                        p5cVar.w = 1;
                        p5cVar.n.setVisibility(0);
                        p5cVar.n.setTranslationY(i24);
                        p5cVar.n.animate().setListener(null).cancel();
                        p5cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new l5c(p5cVar, b)).start();
                        p5cVar.a.setPadding(0, 0, 0, i24 - bm.M(12.0f));
                        p5cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        p5cVar.c.setText(kh6.a0("LeaveChats", null, 2131748734, kh6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (!hashSet2.isEmpty()) {
                        hf9 hf9Var2 = p5cVar.s.getVisibility() == 0 ? p5cVar.b : p5cVar.a;
                        int height = hf9Var2.getHeight() - view.getBottom();
                        if (height < i24) {
                            hf9Var2.A0(0, i24 - height, null);
                            break;
                        }
                    }
                }
                break;
            case 25:
                ((f8c) this.b).I0(view);
                break;
            case 26:
                f8c f8cVar = ((b8c) this.b).w0;
                long j6 = f8cVar.a;
                if (view instanceof o6c) {
                    bs4.n(f8cVar, j6, ((o6c) view).getTopic(), 0);
                    break;
                } else if (view instanceof c8c) {
                    c8c c8cVar = (c8c) view;
                    bs4.n(f8cVar, j6, c8cVar.N, c8cVar.getMessageId());
                    break;
                }
                break;
            case 27:
                z8c z8cVar = (z8c) this.b;
                ArrayList arrayList10 = z8cVar.U;
                if (i >= 0 && i < arrayList10.size()) {
                    w8c w8cVar = (w8c) arrayList10.get(i);
                    long j7 = w8cVar.a;
                    if (j7 != 0) {
                        if (z8cVar.V == j7) {
                            j7 = 0;
                        }
                        z8cVar.V = j7;
                    } else {
                        z8cVar.W = w8cVar.b.equals(z8cVar.W) ? null : w8cVar.b;
                    }
                    bm.e0(z8cVar.S, new n8c((byte) 0));
                    z8cVar.l(false);
                    z8cVar.n();
                    break;
                }
                break;
            case 28:
                a(i, view);
                break;
            default:
                ((TwoStepVerificationActivity) this.b).k0(i);
                break;
        }
    }
}
