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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua9 implements qd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ua9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:186|(3:188|(1:190)|191)|192|(2:194|(5:196|(1:198)(1:240)|(1:200)|(1:239)(5:204|205|206|(1:208)(1:236)|209)|(5:216|217|218|219|(1:221))(3:226|(3:228|(2:231|229)|232)(1:234)|233))(6:241|242|217|218|219|(0)(0)))|243|242|217|218|219|(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04e3  */
    /* JADX WARN: Type inference failed for: r0v73, types: [android.view.View, rmb] */
    /* JADX WARN: Type inference failed for: r10v10, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r10v21, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v13, types: [int[]] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r8v2, types: [int] */
    @Override // qd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        yfc G;
        boolean z;
        yfc G2;
        yfc G3;
        yfc G4;
        gab[] gabVarArr;
        TLRPC.StickerSet stickerSet;
        pmb pmbVar;
        int intValue;
        int intValue2;
        int i2;
        ?? r12;
        zfb zfbVar;
        CharSequence m;
        um[] umVarArr;
        ArrayList arrayList;
        ef9 L;
        TLRPC.StickerSetCovered stickerSetCovered;
        int i3 = 3;
        byte b = 1;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                ib9 ib9Var = (ib9) this.b;
                hb9 hb9Var = ib9Var.h0;
                if (hb9Var != null && (view instanceof gb9)) {
                    hb9Var.p(ib9Var, ((gb9) view).e, false, false);
                    break;
                }
                break;
            case 1:
                ((nb9) this.b).g0(view);
                break;
            case 2:
                ((gl9) this.b).d0(i, view);
                break;
            case 3:
                mw9 mw9Var = (mw9) this.b;
                if (i == 1) {
                    mw9Var.d0(2131745658, new CharSequence[]{"480p", "360p"}, new hb8((byte) 28));
                    break;
                } else if (i == 2) {
                    mw9Var.d0(2131745668, new CharSequence[]{fg6.M0(2131745667, null), fg6.M0(2131745665, null), fg6.M0(2131745666, null)}, new hb8((byte) 29));
                    break;
                } else if (i == 3) {
                    mw9Var.d0(2131745661, new CharSequence[]{"30 FPS", "60 FPS"}, new kw9(b2));
                    break;
                } else if (i == 4) {
                    CharSequence[] charSequenceArr = new CharSequence[4];
                    while (true) {
                        int[] iArr = mw9.d;
                        if (b2 >= 3) {
                            mw9Var.d0(2131745669, charSequenceArr, new kw9((byte) 1));
                            break;
                        } else {
                            charSequenceArr[b2] = mw9.b0(iArr[b2]);
                            b2++;
                        }
                    }
                } else if (i == 7) {
                    ln0 ln0Var = eqd.g;
                    ln0Var.a();
                    ln0Var.b(!ln0Var.d);
                    ((ry0) mw9Var.c).g(i);
                    break;
                }
                break;
            case 4:
                f9a f9aVar = (f9a) this.b;
                yfc G5 = f9aVar.Z1.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((c29) view).x(true, true);
                        f9aVar.R1 = (TLObject) G5.H;
                        f9aVar.U0(true);
                        f9aVar.Z1.O(true);
                        break;
                    }
                }
                break;
            case 5:
                k9a k9aVar = (k9a) this.b;
                g61 g61Var = k9aVar.T1;
                HashSet hashSet = k9aVar.Q1;
                hhc hhcVar = k9aVar.X1;
                if (hhcVar != null && (G = hhcVar.G(i - 1)) != null) {
                    Object obj2 = G.H;
                    if (obj2 instanceof TL_stars.SavedStarGift) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                        int i4 = savedStarGift.msg_id;
                        long j = i4 == 0 ? savedStarGift.saved_id : i4;
                        if (hashSet.contains(Long.valueOf(j))) {
                            hashSet.remove(Long.valueOf(j));
                            z = true;
                            ((q15) view).c(false, true);
                            G.e = false;
                        } else {
                            z = true;
                            hashSet.add(Long.valueOf(j));
                            ((q15) view).c(true, true);
                            G.e = true;
                        }
                        g61Var.setEnabled(hashSet.size() > 0 ? z : false);
                        g61Var.c(hashSet.size(), z);
                        break;
                    }
                }
                break;
            case 6:
                ((n9a) this.b).U0(i, view);
                break;
            case 7:
                ((SessionsActivity) this.b).l0(i);
                break;
            case 8:
                ok5 ok5Var = (ok5) view;
                qla qlaVar = ((nla) this.b).L;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) yw6.d0(qlaVar.a).j1.get(i);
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
                if (ok5Var.F) {
                    qlaVar.N0(j2, ok5Var);
                    break;
                } else {
                    tL_dialog.id = j2;
                    qlaVar.J0(null, tL_dialog);
                    boolean z2 = qlaVar.L1.h(j2) >= 0;
                    if (ok5Var.x) {
                        ok5Var.w.a(z2, true);
                        break;
                    }
                }
                break;
            case 9:
                nra nraVar = (nra) this.b;
                int i5 = i - 1;
                if (i5 >= 0 && i5 < zh6.g()) {
                    nraVar.n1.e(nra.y0(i5));
                    nraVar.dismiss();
                    break;
                }
                break;
            case 10:
                kya kyaVar = (kya) this.b;
                yfc G6 = kyaVar.O1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    qh7.s1(kyaVar.a).H3(kyaVar.f1, (TLRPC.User) obj3, null, 0, null, false, false);
                    break;
                }
                break;
            case 11:
                ((c7b) this.b).M0(i);
                break;
            case 12:
                m6b m6bVar = (m6b) this.b;
                hhc hhcVar2 = m6bVar.S1;
                if (hhcVar2 != null && (G2 = hhcVar2.G(i - 1)) != null) {
                    hhc hhcVar3 = m6bVar.S1;
                    if (G2.d == -1) {
                        m6bVar.T1 = !m6bVar.T1;
                        hhcVar3.O(true);
                        m6bVar.j1.A0(0, ul.M(200.0f), n63.g);
                        break;
                    } else if (G2.I(n6b.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                        Context X = ul.X(m6bVar.getContext());
                        if (X == null) {
                            X = LaunchActivity.H1;
                        }
                        Context context = X;
                        if (context != null) {
                            long j4 = m6bVar.Q1.id;
                            x4b v = x4b.v(m6bVar.a, false);
                            TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                            gz4 gz4Var = new gz4((Object) m6bVar, (Object) G2, j4, (byte) 6);
                            int i6 = v.a;
                            if (qh7.s1(i6).j5()) {
                                if (j21.b() || !gj0.h().j()) {
                                    TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                                    tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                                    tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                                    tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                                    tL_inputStorePaymentStarsGift.user_id = qh7.s1(i6).o1(j4);
                                    TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                    tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift;
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                    JSONObject u = ay0.u(x4b.F(), false);
                                    if (u != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                        tL_dataJSON.data = u.toString();
                                        tL_payments_getPaymentForm.flags |= 1;
                                    }
                                    tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                                    ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new ju8(v, gz4Var, tL_inputInvoiceStars, (byte) 20));
                                    break;
                                } else {
                                    TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                                    tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                                    tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                                    tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                                    tL_inputStorePaymentStarsGift2.user_id = qh7.s1(i6).o1(j4);
                                    b33 b33Var = new b33();
                                    b33Var.b = "inapp";
                                    b33Var.a = tL_starsGiftOption.store_product;
                                    gj0.h().o(Arrays.asList(b33Var.a()), new lh(v, gz4Var, tL_inputStorePaymentStarsGift2, tL_starsGiftOption, context));
                                    break;
                                }
                            } else {
                                e Q = LaunchActivity.Q();
                                if (Q != null && Q.getContext() != null) {
                                    x4b.d0(Q.getContext(), Q.getResourceProvider());
                                    break;
                                } else {
                                    x4b.d0(context, null);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 13:
                q6b q6bVar = (q6b) this.b;
                hhc hhcVar4 = q6bVar.V1;
                if (hhcVar4 != null && (G3 = hhcVar4.G(i - 1)) != null) {
                    hhc hhcVar5 = q6bVar.V1;
                    if (G3.d == -1) {
                        q6bVar.W1 = !q6bVar.W1;
                        hhcVar5.O(true);
                        break;
                    } else if (G3.I(n6b.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = ul.X(q6bVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.H1;
                        }
                        if (X2 != null) {
                            x4b.v(q6bVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new ff7(q6bVar, G3, (byte) 14), q6bVar.T1);
                            break;
                        }
                    }
                }
                break;
            case 14:
                r6b r6bVar = (r6b) this.b;
                hhc hhcVar6 = r6bVar.P1;
                if (hhcVar6 != null && (G4 = hhcVar6.G(i - 1)) != null) {
                    hhc hhcVar7 = r6bVar.P1;
                    if (G4.d == -1) {
                        r6bVar.Q1 = !r6bVar.Q1;
                        hhcVar7.O(true);
                        r6bVar.j1.A0(0, ul.M(300.0f), null);
                        break;
                    } else if (G4.I(n6b.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = ul.X(r6bVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.H1;
                        }
                        if (X3 != null) {
                            x4b.v(r6bVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new ff7(r6bVar, G4, (byte) 15), null);
                            break;
                        }
                    }
                }
                break;
            case 15:
                l9b l9bVar = (l9b) this.b;
                ArrayList arrayList2 = l9bVar.O;
                ArrayList arrayList3 = l9bVar.P;
                q8b q8bVar = l9bVar.X;
                int i7 = q8bVar.J;
                if (i < i7 || i > q8bVar.K) {
                    int i8 = q8bVar.V;
                    if (i < i8 || i > q8bVar.W) {
                        int i9 = q8bVar.S;
                        if (i < i9 || i > q8bVar.T) {
                            int i10 = q8bVar.Y;
                            if (i < i10 || i > q8bVar.Z) {
                                if (i == q8bVar.a0) {
                                    int size = arrayList2.size() - arrayList3.size();
                                    int i11 = l9bVar.X.a0;
                                    arrayList3.clear();
                                    arrayList3.addAll(arrayList2);
                                    q8b q8bVar2 = l9bVar.X;
                                    if (q8bVar2 != null) {
                                        q8bVar2.E();
                                        l9bVar.T.setItemAnimator(l9bVar.Y);
                                        l9bVar.X.p(i11 + 1, size);
                                        l9bVar.X.r(i11);
                                        break;
                                    }
                                }
                            } else {
                                ((e9b) l9bVar.Q.get(i - i10)).b(l9bVar);
                                break;
                            }
                        } else {
                            ((e9b) arrayList3.get(i - i9)).b(l9bVar);
                            break;
                        }
                    } else {
                        ((e9b) l9bVar.R.get(i - i8)).b(l9bVar);
                        break;
                    }
                } else {
                    i9b i9bVar = (i9b) l9bVar.z0.get(i - i7);
                    tb7 tb7Var = new tb7(l9bVar.b, i9bVar.b, true);
                    tb7Var.f0 = i9bVar;
                    l9bVar.presentFragment(tb7Var);
                    break;
                }
                break;
            case 16:
                jab jabVar = (jab) this.b;
                if (i >= 1 && (gabVarArr = jabVar.h3) != null) {
                    gab gabVar = gabVarArr[i - 1];
                    int M = ul.M(64.0f);
                    if (jabVar.getMeasuredWidth() - view.getRight() < M) {
                        jabVar.A0(M - (jabVar.getMeasuredWidth() - view.getRight()), 0, n63.h);
                    } else if (view.getLeft() < M) {
                        jabVar.A0(-(M - view.getLeft()), 0, n63.h);
                    }
                    mkc mkcVar = jabVar.w3;
                    if (mkcVar != null) {
                        mkcVar.a(gabVar);
                        break;
                    }
                }
                break;
            case 17:
                icb icbVar = (icb) this.b;
                if (view instanceof ccb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = icbVar.I1;
                    e eVar = icbVar.B1;
                    nvb nvbVar = icbVar.H0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (eVar instanceof gw1) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, nvbVar, context2);
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            f10.s(null, 2131744461, arrayList4, R.drawable.menu_sticker_add, arrayList6);
                            arrayList5.add(0);
                            arrayList4.add(fg6.M0(2131744468, null));
                            arrayList6.add(Integer.valueOf(R.drawable.menu_sticker_select));
                            arrayList5.add(1);
                            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                            nvb nvbVar2 = nvbVar;
                            bi biVar = new bi(o8Var, arrayList5, tL_messages_stickerSet, eVar, nvbVar2);
                            int i12 = 0;
                            while (i12 < arrayList4.size()) {
                                nvb nvbVar3 = nvbVar2;
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList6.get(i12)).intValue(), (CharSequence) arrayList4.get(i12), false, nvbVar3);
                                nvbVar2 = nvbVar3;
                                c.setTag(Integer.valueOf(i12));
                                c.setOnClickListener(biVar);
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
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
                            o8Var.setInputMethodMode(2);
                            o8Var.getContentView().setFocusableInTouchMode(true);
                            int[] iArr2 = new int[2];
                            view.getLocationInWindow(iArr2);
                            o8Var.showAtLocation(view, 0, ((view.getMeasuredWidth() / 2) + iArr2[0]) - (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() / 2), ((view.getMeasuredHeight() / 2) + iArr2[1]) - (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() / 2));
                            o8Var.b();
                            break;
                        } else {
                            ncb.a(tL_messages_stickerSet, eVar, nvbVar);
                            break;
                        }
                    }
                } else if (!icbVar.H1) {
                    if (icbVar.M1 != null) {
                        TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) icbVar.j1.f.get(i);
                        if (stickerSetCovered2 != null) {
                            icbVar.dismiss();
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet2 = stickerSetCovered2.set;
                            tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                            tL_inputStickerSetID.id = stickerSet2.id;
                            new icb(icbVar.D1, icbVar.B1, tL_inputStickerSetID, null, null, icbVar.H0).show();
                            break;
                        }
                    } else {
                        ArrayList arrayList7 = icbVar.O1;
                        if (arrayList7 == null) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = icbVar.I1;
                            if (tL_messages_stickerSet2 != null && i >= 0 && i < tL_messages_stickerSet2.documents.size()) {
                                icbVar.J1 = icbVar.I1.documents.get(i);
                                int i13 = 0;
                                while (true) {
                                    if (i13 < icbVar.J1.attributes.size()) {
                                        TLRPC.DocumentAttribute documentAttribute = icbVar.J1.attributes.get(i13);
                                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                                            String str = documentAttribute.alt;
                                            if (str != null && str.length() > 0) {
                                                TextView textView = icbVar.w1;
                                                textView.setText(yx3.m(documentAttribute.alt, textView.getPaint().getFontMetricsInt(), false, null, 0));
                                            }
                                        } else {
                                            i13++;
                                        }
                                    }
                                }
                                TextView textView2 = icbVar.w1;
                                String str2 = (String) yw6.d0(icbVar.a).d0.f(icbVar.J1.id);
                                textView2.setText(yx3.m(str2 != null ? str2 : "", icbVar.w1.getPaint().getFontMetricsInt(), false, null, 0));
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = icbVar.I1;
                                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !ty2.e().n(view)) {
                                    icbVar.v1.getImageReceiver().b0(sr5.b(icbVar.J1), null, sr5.c(df4.x(icbVar.J1.thumbs, 90, false, null, false), icbVar.J1), null, "webp", icbVar.I1, 1);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) icbVar.s1.getLayoutParams();
                                    layoutParams.topMargin = icbVar.U1;
                                    icbVar.s1.setLayoutParams(layoutParams);
                                    icbVar.s1.setVisibility(0);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(icbVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                                    animatorSet.setDuration(200L);
                                    animatorSet.start();
                                    break;
                                }
                            }
                        } else if (i >= 0 && i < arrayList7.size()) {
                            oea oeaVar = (oea) icbVar.O1.get(i);
                            icbVar.K1 = oeaVar;
                            if (oeaVar.c) {
                                TextView textView3 = icbVar.w1;
                                textView3.setText(yx3.m(oeaVar.b, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                                icbVar.v1.l(sr5.g(icbVar.K1.a), null, null, null, null, icbVar.K1.e ? "tgs" : null, 0, null);
                                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) icbVar.s1.getLayoutParams();
                                layoutParams2.topMargin = icbVar.U1;
                                icbVar.s1.setLayoutParams(layoutParams2);
                                icbVar.s1.setVisibility(0);
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(icbVar.s1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                                animatorSet2.setDuration(200L);
                                animatorSet2.start();
                                break;
                            }
                        }
                    }
                }
                break;
            case 18:
                ?? r0 = (rmb) this.b;
                String str3 = ((qmb) view).a;
                if (r0.s && (pmbVar = r0.c) != null && (pmbVar.getFieldText() instanceof Spanned)) {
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
                                    paint.setTextSize(ul.M(18.0f));
                                    fontMetricsInt = paint.getFontMetricsInt();
                                }
                                if (str3 == null || !str3.startsWith("animated_")) {
                                    m = yx3.m(str3, fontMetricsInt, b, r14, 0);
                                } else {
                                    try {
                                        long parseLong = Long.parseLong(str3.substring(9));
                                        TLRPC.Document e = jm.e(r0.a, parseLong);
                                        SpannableString spannableString = new SpannableString(k97.U(e));
                                        spannableString.setSpan(e == null ? new um(parseLong, (Paint.FontMetricsInt) fontMetricsInt) : new um(e, (Paint.FontMetricsInt) fontMetricsInt), 0, spannableString.length(), 33);
                                        m = spannableString;
                                    } catch (Exception unused) {
                                        m = null;
                                    }
                                }
                                if (m == null || ((umVarArr = (um[]) editText.getSpans(i14, i15, um.class)) != null && umVarArr.length > 0)) {
                                    i2 = 3;
                                    r12 = 1;
                                    r0.performHapticFeedback(i2, r12);
                                    yx3.a(str3);
                                    r0.s = false;
                                    r0.w = r12;
                                    r0.J = (byte) 0;
                                    zfbVar = r0.d;
                                    if (zfbVar != null) {
                                        zfbVar.invalidate();
                                        break;
                                    }
                                } else {
                                    vx3[] vx3VarArr = (vx3[]) editText.getSpans(i14, i15, vx3.class);
                                    if (vx3VarArr != null) {
                                        for (vx3 vx3Var : vx3VarArr) {
                                            editText.removeSpan(vx3Var);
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
                                yx3.a(str3);
                                r0.s = false;
                                r0.w = r12;
                                r0.J = (byte) 0;
                                zfbVar = r0.d;
                                if (zfbVar != null) {
                                }
                            }
                        }
                        i2 = i3;
                        r12 = b;
                        r0.performHapticFeedback(i2, r12);
                        yx3.a(str3);
                        r0.s = false;
                        r0.w = r12;
                        r0.J = (byte) 0;
                        zfbVar = r0.d;
                        if (zfbVar != null) {
                        }
                    }
                }
                break;
            case 19:
                ((kpb) this.b).E0(i);
                break;
            case 20:
                hhc hhcVar8 = ((jpb) this.b).T1;
                if (hhcVar8 != null) {
                    hhcVar8.G(i - 1);
                    break;
                }
                break;
            case 21:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i16 = ThemeEditorView.EditorAlert.C1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    ie9 adapter = editorAlert.i1.getAdapter();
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
                        swb swbVar = (swb) themeEditorView.e.get(i19);
                        int i20 = swbVar.e;
                        if (i20 == svb.Ee) {
                            vn2 vn2Var = themeEditorView.m;
                            qy0 i21 = er8.i((Activity) vn2Var.c, false, 1, null);
                            i21.O = fg6.M0(2131752081, null);
                            i21.P = true;
                            CharSequence[] charSequenceArr2 = {fg6.M0(2131752071, null), fg6.M0(2131745329, null), fg6.M0(2131745336, null), fg6.M0(2131751558, null)};
                            u30 u30Var = new u30(vn2Var, (byte) 5);
                            i21.L = charSequenceArr2;
                            i21.M = null;
                            i21.K = u30Var;
                            i21.show();
                            break;
                        } else {
                            int x0 = svb.x0(swbVar.i, i20, false);
                            swbVar.h = x0;
                            if (i19 == 0) {
                                editorAlert.h1.c(x0);
                            }
                        }
                    }
                    editorAlert.A0(true);
                    break;
                }
                break;
            case 22:
                jyb jybVar = (jyb) this.b;
                boolean z3 = jybVar.Y0 != null;
                jybVar.e1(i);
                if (z3 == (jybVar.Y0 == null)) {
                    jybVar.N0();
                    jybVar.q1();
                }
                jybVar.s1();
                jybVar.L0[1].a(jybVar.Y0 != null, true);
                jybVar.R0.m1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = ul.M(52.0f);
                int i22 = left - M2;
                iwb iwbVar = jybVar.R0;
                if (i22 < 0) {
                    iwbVar.A0(i22, 0, null);
                    break;
                } else {
                    int i23 = right + M2;
                    if (i23 > iwbVar.getMeasuredWidth()) {
                        iwb iwbVar2 = jybVar.R0;
                        iwbVar2.A0(i23 - iwbVar2.getMeasuredWidth(), 0, null);
                        break;
                    }
                }
                break;
            case 23:
                v4c v4cVar = (v4c) this.b;
                int i24 = v4cVar.I;
                HashSet hashSet2 = v4cVar.x;
                if (view instanceof jh5) {
                    jh5 jh5Var = (jh5) view;
                    TLRPC.Chat chat = (TLRPC.Chat) jh5Var.getObject();
                    boolean contains = hashSet2.contains(Long.valueOf(chat.id));
                    long j5 = chat.id;
                    if (contains) {
                        hashSet2.remove(Long.valueOf(j5));
                        jh5Var.c(false, true);
                    } else {
                        hashSet2.add(Long.valueOf(j5));
                        jh5Var.c(true, true);
                    }
                    if (hashSet2.isEmpty() && v4cVar.w != -1 && v4cVar.n.getVisibility() == 0) {
                        v4cVar.w = -1;
                        v4cVar.n.animate().setListener(null).cancel();
                        v4cVar.n.animate().translationY(i24).setDuration(200L).setListener(new r4c(v4cVar, b2)).start();
                        ce9 ce9Var = v4cVar.s.getVisibility() == 0 ? v4cVar.b : v4cVar.a;
                        ce9Var.i1(false);
                        int M0 = ((l96) ce9Var.getLayoutManager()).M0();
                        if ((M0 == ce9Var.getAdapter().b() - 1 || (M0 == ce9Var.getAdapter().b() - 2 && ce9Var == v4cVar.a)) && (L = ce9Var.L(M0)) != null) {
                            int bottom = L.a.getBottom();
                            if (M0 == v4cVar.d.c - 2) {
                                bottom += ul.M(12.0f);
                            }
                            if (ce9Var.getMeasuredHeight() - bottom <= i24) {
                                ce9Var.setTranslationY(-(ce9Var.getMeasuredHeight() - bottom));
                                ce9Var.animate().translationY(0.0f).setDuration(200L).start();
                            }
                        }
                        v4cVar.a.setPadding(0, 0, 0, 0);
                        v4cVar.b.setPadding(0, 0, 0, 0);
                    }
                    if (!hashSet2.isEmpty() && v4cVar.n.getVisibility() == 8 && v4cVar.w != 1) {
                        v4cVar.w = 1;
                        v4cVar.n.setVisibility(0);
                        v4cVar.n.setTranslationY(i24);
                        v4cVar.n.animate().setListener(null).cancel();
                        v4cVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new r4c(v4cVar, b)).start();
                        v4cVar.a.setPadding(0, 0, 0, i24 - ul.M(12.0f));
                        v4cVar.b.setPadding(0, 0, 0, i24);
                    }
                    if (!hashSet2.isEmpty()) {
                        v4cVar.c.setText(fg6.a0("LeaveChats", null, 2131748743, fg6.G(hashSet2.size(), "Chats", new Object[0])));
                    }
                    if (!hashSet2.isEmpty()) {
                        ce9 ce9Var2 = v4cVar.s.getVisibility() == 0 ? v4cVar.b : v4cVar.a;
                        int height = ce9Var2.getHeight() - view.getBottom();
                        if (height < i24) {
                            ce9Var2.A0(0, i24 - height, null);
                            break;
                        }
                    }
                }
                break;
            case 24:
                ((l7c) this.b).I0(view);
                break;
            case 25:
                l7c l7cVar = ((h7c) this.b).w0;
                long j6 = l7cVar.a;
                if (view instanceof u5c) {
                    vr4.n(l7cVar, j6, ((u5c) view).getTopic(), 0);
                    break;
                } else if (view instanceof i7c) {
                    i7c i7cVar = (i7c) view;
                    vr4.n(l7cVar, j6, i7cVar.N, i7cVar.getMessageId());
                    break;
                }
                break;
            case 26:
                f8c f8cVar = (f8c) this.b;
                ArrayList arrayList9 = f8cVar.U;
                if (i >= 0 && i < arrayList9.size()) {
                    c8c c8cVar = (c8c) arrayList9.get(i);
                    long j7 = c8cVar.a;
                    if (j7 != 0) {
                        if (f8cVar.V == j7) {
                            j7 = 0;
                        }
                        f8cVar.V = j7;
                    } else {
                        f8cVar.W = c8cVar.b.equals(f8cVar.W) ? null : c8cVar.b;
                    }
                    ul.e0(f8cVar.S, new t7c((byte) 0));
                    f8cVar.l(false);
                    f8cVar.n();
                    break;
                }
                break;
            case 27:
                vdc vdcVar = (vdc) this.b;
                ie9 adapter2 = vdcVar.n.getAdapter();
                pcb pcbVar = vdcVar.w;
                if (adapter2 == pcbVar) {
                    stickerSetCovered = (TLRPC.StickerSetCovered) pcbVar.L.get(i);
                } else {
                    udc udcVar = vdcVar.s;
                    stickerSetCovered = i < udcVar.x ? (TLRPC.StickerSetCovered) udcVar.f.get(i) : null;
                }
                if (stickerSetCovered != null) {
                    vdcVar.b(stickerSetCovered.set, null);
                    break;
                }
                break;
            case 28:
                ((TwoStepVerificationActivity) this.b).k0(i);
                break;
            default:
                ((WallpapersListActivity) this.b).D0(i);
                break;
        }
    }
}
