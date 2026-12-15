// default package

import android.app.Activity;
import android.content.Context;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.p;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k6b(ljb ljbVar, de deVar, TLObject tLObject, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = ljbVar;
        this.b = deVar;
        this.e = tLObject;
        this.f = getgroupcallstreamrtmpurl;
        this.d = tL_error;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        byte b2 = 4;
        p pVar = null;
        JSONObject jSONObject = null;
        r3 = null;
        TL_stars.SavedStarGift savedStarGift = null;
        ?? r5 = 0;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.b;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                a7b a7bVar = (a7b) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                jmc jmcVar = (jmc) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) obj;
                if (tL_error != null) {
                    jmcVar.a(Boolean.FALSE, tL_error.text);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        ij7.s1(a7bVar.a).k4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                    } else if (tLObject instanceof TLRPC.PaymentReceipt) {
                        pVar = new p((TLRPC.PaymentReceipt) tLObject);
                    }
                    if (pVar != null) {
                        pVar.a1 = new jpa(jmcVar, (byte) 8);
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            if (bm.v1(Q)) {
                                kh0 kh0Var = new kh0();
                                kh0Var.a = true;
                                Q.showAsSheet(pVar, kh0Var);
                                break;
                            } else {
                                Q.presentFragment(pVar);
                                break;
                            }
                        }
                    } else {
                        jmcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            case 1:
                List list = (List) obj5;
                jmc jmcVar2 = (jmc) obj3;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj4;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    zf4.b("StarsController.buy queryProductDetails done: no products");
                    bm.f3(new z75(jmcVar2, b2));
                    break;
                } else {
                    ox8 ox8Var = (ox8) list.get(0);
                    lx8 a = ox8Var.a();
                    if (a == null) {
                        zf4.b("StarsController.buy queryProductDetails done: no details");
                        bm.f3(new z75(jmcVar2, (byte) 5));
                        break;
                    } else {
                        tL_inputStorePaymentStarsTopup.currency = a.c;
                        tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                        mj0.h().c(ox8Var.c, new dx(jmcVar2, (byte) 17));
                        mj0.h().h = new z75(jmcVar2, (byte) 6);
                        zf4.b("StarsController.buy launchBillingFlow");
                        mj0 h = mj0.h();
                        k5 a2 = k5.a(wkc.t0);
                        r37 r37Var = new r37((byte) 7, (boolean) r5);
                        r37Var.T((ox8) list.get(0));
                        h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(r37Var.h()));
                        break;
                    }
                }
            case 2:
                TLObject tLObject2 = (TLObject) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj3;
                qmc qmcVar = (qmc) obj;
                int i = ((a7b) obj5).a;
                ((de) obj4).dismiss();
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    ij7.s1(i).k4(tL_payments_savedStarGifts.users, false);
                    ij7.s1(i).d4(tL_payments_savedStarGifts.chats, false);
                    while (r5 < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift2 = tL_payments_savedStarGifts.gifts.get(r5);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift2.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift2.saved_id)) {
                            savedStarGift = savedStarGift2;
                        } else {
                            r5++;
                        }
                    }
                }
                qmcVar.a(savedStarGift);
                break;
            case 3:
                meb mebVar = (meb) obj5;
                String str2 = (String) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                TextView textView = (TextView) obj;
                mebVar.f2 = 0;
                String str3 = mebVar.e2;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error2 != null || !(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                        textView.setText(fi6.M0(2131748951, null));
                        xyb.X(textView, vxb.j7, mebVar.H0);
                        mebVar.g2 = false;
                        break;
                    } else {
                        textView.setText(fi6.M0(2131748956, null));
                        xyb.X(textView, vxb.q6, mebVar.H0);
                        mebVar.g2 = true;
                        break;
                    }
                }
                break;
            case 4:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLRPC.TL_messages_getStickers) obj4).emoticon;
                teb tebVar = ((seb) obj5).a;
                if (str4.equals(tebVar.S)) {
                    tebVar.P = 0;
                    if (tLObject4 instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject4;
                        int size = arrayList.size();
                        int size2 = tL_messages_stickers.stickers.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i2);
                            if (longSparseArray.indexOfKey(document.id) < 0) {
                                arrayList.add(document);
                            }
                        }
                        if (size != arrayList.size()) {
                            tebVar.J.put(arrayList, tebVar.S);
                            if (size == 0) {
                                tebVar.K.add(arrayList);
                            }
                            tebVar.f();
                            break;
                        }
                    }
                }
                break;
            case 5:
                ljb ljbVar = (ljb) obj5;
                TLObject tLObject5 = (TLObject) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                rjb rjbVar = ljbVar.a0;
                ((de) obj3).dismiss();
                if (tLObject5 instanceof TL_phone.groupCallStreamRtmpUrl) {
                    r43[] r43VarArr = new r43[1];
                    Context context = ljbVar.getContext();
                    int i3 = rjb.T1;
                    r43 r43Var = new r43(context, rjbVar.a, getgroupcallstreamrtmpurl, (TL_phone.groupCallStreamRtmpUrl) tLObject5, rjbVar.B1 ? null : new qo9(ljbVar, r43VarArr, (byte) 18), new s83());
                    r43VarArr[0] = r43Var;
                    r43Var.show();
                    break;
                } else if (tL_error3 != null) {
                    my0 my0Var = rjbVar.c;
                    int i4 = rjb.T1;
                    new m41(my0Var, rjbVar.H0).g0(tL_error3, true);
                    break;
                }
                break;
            case 6:
                pob pobVar = (pob) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                        e41 I = m41.b0(S).I(R.raw.gift, fi6.M0(2131746500, null), fi6.M0(2131746499, null));
                        I.j = 5000;
                        I.j();
                        break;
                    } else {
                        if (userFull != null) {
                            int i5 = userFull.flags2;
                            if (tL_birthday == null) {
                                userFull.flags2 = i5 & (-33);
                            } else {
                                userFull.flags2 = i5 | 32;
                            }
                            userFull.birthday = tL_birthday;
                            wl7.a0(pobVar.a).o2(userFull, false);
                        }
                        if (tL_error4 != null && (str = tL_error4.text) != null && str.startsWith("FLOOD_WAIT_")) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pobVar.b.getContext());
                            String M0 = fi6.M0(2131746496, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = fi6.M0(2131746497, null);
                            o40.v(null, 2131747473, alertDialog$Builder, null);
                            break;
                        } else {
                            zu2.u(null, 2131743437, m41.b0(S), R.raw.error, 36);
                            break;
                        }
                    }
                }
                break;
            case 7:
                ((k2c) obj5).e((ViewGroup) obj4, (rxb) obj3, (cn0) obj2, (alb) obj);
                break;
            case 8:
                kbc kbcVar = (kbc) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                q06 q06Var = (q06) obj2;
                q06 q06Var2 = (q06) obj;
                gw1 gw1Var = kbcVar.s;
                if (((ij7) obj4).p2(kbcVar.f, tL_forumTopic.id, null)) {
                    q06Var.v();
                    mx7.n(kbcVar.e).G(kbcVar.f, tL_forumTopic.id, false);
                    if (m41.a(gw1Var)) {
                        m41.z(gw1Var, 4, 0, kbcVar.h).j();
                        break;
                    }
                } else {
                    q06Var.N(q06Var2);
                    break;
                }
                break;
            case 9:
                afc afcVar = (afc) obj5;
                xa7 xa7Var = (xa7) obj4;
                String str5 = (String) obj3;
                e31 e31Var = (e31) obj2;
                xa7Var.k.originalLanguage = str5;
                afcVar.getMessagesStorage().b2(e31Var.a, xa7Var.k);
                afcVar.M.remove(e31Var);
                ((kr2) obj).a(str5);
                break;
            case 10:
                ((WalletEngine2) obj5).lambda$emulateSendNFT$22((AtomicBoolean) obj4, (jmc) obj3, (TL_wallet.walletTransaction) obj2, (String) obj);
                break;
            case 11:
                ((WalletEngine2) obj5).lambda$prepareSend$52((lmc) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                break;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                e09 e09Var = (e09) obj3;
                String str6 = (String) obj2;
                qv0 qv0Var = (qv0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z = o21.a;
                    webView.onPause();
                    webView.destroy();
                    bm.E2(webView);
                    bm.E2(e09Var);
                    try {
                        jSONObject = new JSONObject(str6);
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                    qv0Var.a(jSONObject);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ k6b(pob pobVar, TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = pobVar;
        this.e = tLObject;
        this.b = userFull;
        this.f = tL_birthday;
        this.d = tL_error;
    }

    public /* synthetic */ k6b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ k6b(Object obj, Object obj2, TLObject tLObject, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = tLObject;
        this.b = obj3;
        this.f = obj4;
    }

    public /* synthetic */ k6b(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = tLObject;
        this.e = tLObject2;
        this.f = callback;
    }
}
