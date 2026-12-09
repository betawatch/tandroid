// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ q4b(WalletEngine2 walletEngine2, blc blcVar, TL_wallet.sendTransfer sendtransfer, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = blcVar;
        this.e = sendtransfer;
        this.d = str;
        this.f = str2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:164|165|(1:174)(5:167|168|(1:170)|171|172)|173)|161|162) */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0457, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0458, code lost:
    
        r5 = r6;
        r1 = r13;
        r4 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v5, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        int i;
        long j2;
        int i2;
        String str;
        byte b = this.a;
        byte b2 = 4;
        SQLiteCursor sQLiteCursor = null;
        sQLiteCursor = null;
        JSONObject jSONObject = null;
        r3 = null;
        TL_stars.SavedStarGift savedStarGift = null;
        p pVar = null;
        boolean z = true;
        ?? r5 = 0;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        Object obj4 = this.b;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ((boolean[]) obj5)[0] = true;
                ((s5b) obj4).Z((String) obj2, (TLRPC.ChatInvite) obj3, new n75((zkc) obj, (byte) 1));
                return;
            case 1:
                ml7 ml7Var = (ml7) obj4;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj3;
                hoa hoaVar = (hoa) obj;
                try {
                    try {
                        sQLiteCursor = ml7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
                        int i3 = 0;
                        long j3 = 0;
                        while (sQLiteCursor.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    TL_stars.StarGift TLdeserialize = TL_stars.StarGift.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    if (TLdeserialize != null) {
                                        arrayList.add(TLdeserialize);
                                    }
                                    byteBufferValue.reuse();
                                    i3 = (int) sQLiteCursor.longValue(1);
                                    j3 = sQLiteCursor.longValue(2);
                                }
                            } catch (Exception e) {
                                e = e;
                                i = i3;
                                j = j3;
                                mf4.g(e, z);
                                j2 = j;
                                i2 = i;
                                bm.f3(new bf(hoaVar, arrayList, i2, j2, arrayList3, arrayList2));
                                return;
                            }
                        }
                        long j4 = 0;
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj6 = arrayList.get(i4);
                            i4++;
                            long j5 = j4;
                            TLRPC.Peer peer = ((TL_stars.StarGift) obj6).released_by;
                            if (peer != null) {
                                long n = gi3.n(peer);
                                if (n > j5) {
                                    arrayList4.add(Long.valueOf(n));
                                } else if (n < j5) {
                                    arrayList5.add(Long.valueOf(-n));
                                }
                            }
                            j4 = j5;
                        }
                        if (!arrayList5.isEmpty()) {
                            ml7Var.R(TextUtils.join(",", arrayList5), arrayList2);
                        }
                        if (!arrayList4.isEmpty()) {
                            ml7Var.m0(arrayList4, arrayList3, false);
                        }
                        sQLiteCursor.dispose();
                        j2 = j3;
                        i2 = i3;
                    } catch (Exception e2) {
                        e = e2;
                        j = 0;
                        z = true;
                        i = 0;
                    }
                    bm.f3(new bf(hoaVar, arrayList, i2, j2, arrayList3, arrayList2));
                    return;
                } finally {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
            case 2:
                s5b s5bVar = (s5b) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                zkc zkcVar = (zkc) obj;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) obj3;
                if (tL_error != null) {
                    zkcVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                    paymentForm.invoice.recurring = true;
                    xi7.s1(s5bVar.a).k4(paymentForm.users, false);
                    pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject);
                }
                if (pVar == null) {
                    zkcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                    return;
                }
                pVar.a1 = new hoa(zkcVar, (byte) 8);
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    if (!bm.v1(Q)) {
                        Q.presentFragment(pVar);
                        return;
                    }
                    jh0 jh0Var = new jh0();
                    jh0Var.a = true;
                    Q.showAsSheet(pVar, jh0Var);
                    return;
                }
                return;
            case 3:
                List list = (List) obj4;
                zkc zkcVar2 = (zkc) obj;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj5;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj3;
                if (list.isEmpty()) {
                    mf4.b("StarsController.buy queryProductDetails done: no products");
                    bm.f3(new j75(zkcVar2, b2));
                    return;
                }
                xw8 xw8Var = (xw8) list.get(0);
                uw8 a = xw8Var.a();
                if (a == null) {
                    mf4.b("StarsController.buy queryProductDetails done: no details");
                    bm.f3(new j75(zkcVar2, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                lj0.h().c(xw8Var.c, new dx(zkcVar2, (byte) 17));
                lj0.h().h = new j75(zkcVar2, (byte) 6);
                mf4.b("StarsController.buy launchBillingFlow");
                lj0 h = lj0.h();
                k5 a2 = k5.a(njc.t0);
                i37 i37Var = new i37((byte) 7, (boolean) r5);
                i37Var.T((xw8) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(i37Var.f()));
                return;
            case 4:
                TLObject tLObject2 = (TLObject) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj3;
                glc glcVar = (glc) obj;
                int i5 = ((s5b) obj4).a;
                ((de) obj5).dismiss();
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    xi7.s1(i5).k4(tL_payments_savedStarGifts.users, false);
                    xi7.s1(i5).d4(tL_payments_savedStarGifts.chats, false);
                    while (r5 < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift2 = tL_payments_savedStarGifts.gifts.get(r5);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift2.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift2.saved_id)) {
                            savedStarGift = savedStarGift2;
                        } else {
                            r5++;
                        }
                    }
                }
                glcVar.a(savedStarGift);
                return;
            case 5:
                fdb fdbVar = (fdb) obj4;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject3 = (TLObject) obj3;
                TextView textView = (TextView) obj;
                fdbVar.f2 = 0;
                String str3 = fdbVar.e2;
                if (str3 == null || !str3.equals(str2)) {
                    return;
                }
                if (tL_error2 == null && (tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    textView.setText(kh6.M0(2131748973, null));
                    lxb.X(textView, nwb.w6, fdbVar.H0);
                    fdbVar.g2 = true;
                    return;
                } else {
                    textView.setText(kh6.M0(2131748968, null));
                    lxb.X(textView, nwb.p7, fdbVar.H0);
                    fdbVar.g2 = false;
                    return;
                }
            case 6:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList6 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLRPC.TL_messages_getStickers) obj5).emoticon;
                mdb mdbVar = ((ldb) obj4).a;
                if (str4.equals(mdbVar.S)) {
                    mdbVar.P = 0;
                    if (tLObject4 instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject4;
                        int size2 = arrayList6.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i6 = 0; i6 < size3; i6++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i6);
                            if (longSparseArray.indexOfKey(document.id) < 0) {
                                arrayList6.add(document);
                            }
                        }
                        if (size2 != arrayList6.size()) {
                            mdbVar.J.put(arrayList6, mdbVar.S);
                            if (size2 == 0) {
                                mdbVar.K.add(arrayList6);
                            }
                            mdbVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                fib fibVar = (fib) obj4;
                TLObject tLObject5 = (TLObject) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                kib kibVar = fibVar.a0;
                ((de) obj5).dismiss();
                if (!(tLObject5 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    if (tL_error3 != null) {
                        my0 my0Var = kibVar.c;
                        int i7 = kib.T1;
                        new m41(my0Var, kibVar.H0).g0(tL_error3, true);
                        return;
                    }
                    return;
                }
                g43[] g43VarArr = new g43[1];
                Context context = fibVar.getContext();
                int i8 = kib.T1;
                g43 g43Var = new g43(context, kibVar.a, getgroupcallstreamrtmpurl, (TL_phone.groupCallStreamRtmpUrl) tLObject5, kibVar.B1 ? null : new jp9(fibVar, g43VarArr, (byte) 16), new g83());
                g43VarArr[0] = g43Var;
                g43Var.show();
                return;
            case 8:
                inb inbVar = (inb) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                        e41 I = m41.b0(S).I(R.raw.gift, kh6.M0(2131746524, null), kh6.M0(2131746523, null));
                        I.j = 5000;
                        I.j();
                        return;
                    }
                    if (userFull != null) {
                        int i9 = userFull.flags2;
                        if (tL_birthday == null) {
                            userFull.flags2 = i9 & (-33);
                        } else {
                            userFull.flags2 = i9 | 32;
                        }
                        userFull.birthday = tL_birthday;
                        ml7.a0(inbVar.a).m2(userFull, false);
                    }
                    if (tL_error4 == null || (str = tL_error4.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                        lu2.u(null, 2131743467, m41.b0(S), R.raw.error, 36);
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(inbVar.b.getContext());
                    String M0 = kh6.M0(2131746520, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = kh6.M0(2131746521, null);
                    k10.u(null, 2131747497, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                ((y0c) obj4).e((ViewGroup) obj5, (iwb) obj2, (bn0) obj3, (tjb) obj);
                return;
            case 10:
                x9c x9cVar = (x9c) obj4;
                xi7 xi7Var = (xi7) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                wz5 wz5Var = (wz5) obj3;
                wz5 wz5Var2 = (wz5) obj;
                kw1 kw1Var = x9cVar.s;
                if (!xi7Var.p2(x9cVar.f, tL_forumTopic.id, null)) {
                    wz5Var.N(wz5Var2);
                    return;
                }
                wz5Var.v();
                cx7.n(x9cVar.e).G(x9cVar.f, tL_forumTopic.id, false);
                if (m41.a(kw1Var)) {
                    m41.z(kw1Var, 4, 0, x9cVar.h).j();
                    return;
                }
                return;
            case 11:
                ndc ndcVar = (ndc) obj4;
                pa7 pa7Var = (pa7) obj5;
                String str5 = (String) obj2;
                e31 e31Var = (e31) obj3;
                pa7Var.k.originalLanguage = str5;
                ndcVar.getMessagesStorage().a2(e31Var.a, pa7Var.k);
                ndcVar.M.remove(e31Var);
                ((zq2) obj).a(str5);
                return;
            case 12:
                ((WalletEngine2) obj4).lambda$emulateSendNFT$22((AtomicBoolean) obj5, (zkc) obj, (TL_wallet.walletTransaction) obj3, (String) obj2);
                return;
            case 13:
                ((WalletEngine2) obj4).lambda$prepareSend$52((blc) obj5, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                mz8 mz8Var = (mz8) obj3;
                String str6 = (String) obj2;
                qv0 qv0Var = (qv0) obj;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                boolean z2 = o21.a;
                webView.onPause();
                webView.destroy();
                bm.E2(webView);
                bm.E2(mz8Var);
                try {
                    jSONObject = new JSONObject(str6);
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
                qv0Var.a(jSONObject);
                return;
        }
    }

    public /* synthetic */ q4b(fdb fdbVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = fdbVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public /* synthetic */ q4b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ q4b(List list, zkc zkcVar, TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup, TL_stars.TL_starsTopupOption tL_starsTopupOption, Activity activity) {
        this.a = (byte) 3;
        this.b = list;
        this.f = zkcVar;
        this.c = tL_inputStorePaymentStarsTopup;
        this.d = tL_starsTopupOption;
        this.e = activity;
    }

    public /* synthetic */ q4b(s5b s5bVar, TLRPC.TL_error tL_error, zkc zkcVar, TLObject tLObject, TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars) {
        this.a = (byte) 2;
        this.b = s5bVar;
        this.c = tL_error;
        this.f = zkcVar;
        this.d = tLObject;
        this.e = tL_inputInvoiceStars;
    }

    public /* synthetic */ q4b(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, zkc zkcVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = zkcVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public /* synthetic */ q4b(boolean[] zArr, WebView webView, mz8 mz8Var, String str, qv0 qv0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = mz8Var;
        this.d = str;
        this.f = qv0Var;
    }
}
