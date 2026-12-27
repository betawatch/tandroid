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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pfb(WalletEngine2 walletEngine2, lhe lheVar, lkd lkdVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = lheVar;
        this.e = lkdVar;
        this.d = str;
        this.f = str2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:163|164|(1:173)(5:166|167|(1:169)|170|171)|172)|160|161) */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0456, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0457, code lost:
    
        r5 = r6;
        r1 = r13;
        r4 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [org.telegram.tgnet.tl.TL_stars$SavedStarGift] */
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
        SQLiteCursor sQLiteCursor2 = null;
        JSONObject jSONObject = null;
        p pVar = null;
        sQLiteCursor = null;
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
                ((sgb) obj4).Z((String) obj2, (TLRPC.ChatInvite) obj3, new ae5((jhe) obj, (byte) 1));
                return;
            case 1:
                at7 at7Var = (at7) obj4;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj3;
                qha qhaVar = (qha) obj;
                try {
                    try {
                        sQLiteCursor2 = at7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
                        int i3 = 0;
                        long j3 = 0;
                        while (sQLiteCursor2.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = sQLiteCursor2.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    TL_stars.StarGift TLdeserialize = TL_stars.StarGift.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    if (TLdeserialize != null) {
                                        arrayList.add(TLdeserialize);
                                    }
                                    byteBufferValue.reuse();
                                    i3 = (int) sQLiteCursor2.longValue(1);
                                    j3 = sQLiteCursor2.longValue(2);
                                }
                            } catch (Exception e) {
                                e = e;
                                i = i3;
                                j = j3;
                                mk4.g(e, z);
                                j2 = j;
                                i2 = i;
                                an.h3(new cg(qhaVar, arrayList, i2, j2, arrayList3, arrayList2));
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
                                long n = dm3.n(peer);
                                if (n > j5) {
                                    arrayList4.add(Long.valueOf(n));
                                } else if (n < j5) {
                                    arrayList5.add(Long.valueOf(-n));
                                }
                            }
                            j4 = j5;
                        }
                        if (!arrayList5.isEmpty()) {
                            at7Var.S(TextUtils.join(",", arrayList5), arrayList2);
                        }
                        if (!arrayList4.isEmpty()) {
                            at7Var.n0(arrayList4, arrayList3, false);
                        }
                        sQLiteCursor2.dispose();
                        j2 = j3;
                        i2 = i3;
                    } catch (Exception e2) {
                        e = e2;
                        j = 0;
                        z = true;
                        i = 0;
                    }
                    an.h3(new cg(qhaVar, arrayList, i2, j2, arrayList3, arrayList2));
                    return;
                } finally {
                    if (0 != 0) {
                        sQLiteCursor.dispose();
                    }
                }
            case 2:
                TLObject tLObject = (TLObject) obj2;
                t4c t4cVar = (t4c) obj3;
                qhe qheVar = (qhe) obj;
                int i5 = ((sgb) obj4).a;
                ((df) obj5).dismiss();
                if (tLObject instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject;
                    kq7.w1(i5).q4(tL_payments_savedStarGifts.users, false);
                    kq7.w1(i5).j4(tL_payments_savedStarGifts.chats, false);
                    while (r5 < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(r5);
                        if (((t4cVar instanceof w4c) && ((w4c) t4cVar).msg_id == savedStarGift.msg_id) || ((t4cVar instanceof u4c) && ((u4c) t4cVar).saved_id == savedStarGift.saved_id)) {
                            sQLiteCursor = savedStarGift;
                        } else {
                            r5++;
                        }
                    }
                }
                qheVar.a(sQLiteCursor);
                return;
            case 3:
                sgb sgbVar = (sgb) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                jhe jheVar = (jhe) obj;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) obj3;
                if (tL_error != null) {
                    jheVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject2 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                    paymentForm.invoice.recurring = true;
                    kq7.w1(sgbVar.a).q4(paymentForm.users, false);
                    pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject2 instanceof doc) {
                    pVar = new p((doc) tLObject2);
                }
                if (pVar == null) {
                    jheVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                    return;
                }
                pVar.d1 = new qha(jheVar, (byte) 15);
                e R = LaunchActivity.R();
                if (R != null) {
                    if (!an.w1(R)) {
                        R.presentFragment(pVar);
                        return;
                    }
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    R.showAsSheet(pVar, ti0Var);
                    return;
                }
                return;
            case 4:
                List list = (List) obj4;
                jhe jheVar2 = (jhe) obj;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj5;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj3;
                if (list.isEmpty()) {
                    mk4.b("StarsController.buy queryProductDetails done: no products");
                    an.h3(new ud5(jheVar2, b2));
                    return;
                }
                w59 w59Var = (w59) list.get(0);
                t59 a = w59Var.a();
                if (a == null) {
                    mk4.b("StarsController.buy queryProductDetails done: no details");
                    an.h3(new ud5(jheVar2, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                vk0.h().c(w59Var.c, new ey(jheVar2, (byte) 17));
                vk0.h().h = new ud5(jheVar2, (byte) 6);
                mk4.b("StarsController.buy launchBillingFlow");
                vk0 h = vk0.h();
                k5 a2 = k5.a(mfe.w0);
                sl2 sl2Var = new sl2((byte) 8, (boolean) r5);
                sl2Var.c0((w59) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(sl2Var.k()));
                return;
            case 5:
                bob bobVar = (bob) obj4;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject3 = (TLObject) obj3;
                TextView textView = (TextView) obj;
                bobVar.i2 = 0;
                String str3 = bobVar.h2;
                if (str3 == null || !str3.equals(str2)) {
                    return;
                }
                if (tL_error2 == null && (tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    textView.setText(qo6.M0(2131748877, null));
                    qsd.X(textView, ord.q6, bobVar.K0);
                    bobVar.j2 = true;
                    return;
                } else {
                    textView.setText(qo6.M0(2131748872, null));
                    qsd.X(textView, ord.j7, bobVar.K0);
                    bobVar.j2 = false;
                    return;
                }
            case 6:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList6 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((k8d) obj5).emoticon;
                iob iobVar = ((hob) obj4).a;
                if (str4.equals(iobVar.V)) {
                    iobVar.S = 0;
                    if (tLObject4 instanceof qnc) {
                        qnc qncVar = (qnc) tLObject4;
                        int size2 = arrayList6.size();
                        int size3 = qncVar.stickers.size();
                        for (int i6 = 0; i6 < size3; i6++) {
                            TLRPC.Document document = qncVar.stickers.get(i6);
                            if (longSparseArray.indexOfKey(document.id) < 0) {
                                arrayList6.add(document);
                            }
                        }
                        if (size2 != arrayList6.size()) {
                            iobVar.M.put(arrayList6, iobVar.V);
                            if (size2 == 0) {
                                iobVar.N.add(arrayList6);
                            }
                            iobVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ktb ktbVar = (ktb) obj4;
                TLObject tLObject5 = (TLObject) obj2;
                fgd fgdVar = (fgd) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                ptb ptbVar = ktbVar.d0;
                ((df) obj5).dismiss();
                if (!(tLObject5 instanceof ipc)) {
                    if (tL_error3 != null) {
                        uz0 uz0Var = ptbVar.c;
                        int i7 = ptb.W1;
                        new x51(uz0Var, ptbVar.K0).g0(tL_error3, true);
                        return;
                    }
                    return;
                }
                q63[] q63VarArr = new q63[1];
                Context context = ktbVar.getContext();
                int i8 = ptb.W1;
                q63 q63Var = new q63(context, ptbVar.a, fgdVar, (ipc) tLObject5, ptbVar.E1 ? null : new pu9(ktbVar, q63VarArr, (byte) 23), new ua3());
                q63VarArr[0] = q63Var;
                q63Var.show();
                return;
            case 8:
                xyb xybVar = (xyb) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                        q51 I = x51.b0(T).I(R.raw.gift, qo6.M0(2131746422, null), qo6.M0(2131746421, null));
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
                        at7.b0(xybVar.a).q2(userFull, false);
                    }
                    if (tL_error4 == null || (str = tL_error4.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                        sw2.v(null, 2131743328, x51.b0(T), R.raw.error, 36);
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xybVar.b.getContext());
                    String M0 = qo6.M0(2131746418, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131746419, null);
                    w50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                ((owd) obj4).k((ViewGroup) obj5, (krd) obj2, (po0) obj3, (zub) obj);
                return;
            case 10:
                m5e m5eVar = (m5e) obj4;
                kq7 kq7Var = (kq7) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                y66 y66Var = (y66) obj3;
                y66 y66Var2 = (y66) obj;
                rx1 rx1Var = m5eVar.s;
                if (!kq7Var.t2(m5eVar.f, tL_forumTopic.id, null)) {
                    y66Var.N(y66Var2);
                    return;
                }
                y66Var.v();
                c58.n(m5eVar.e).G(m5eVar.f, tL_forumTopic.id, false);
                if (x51.a(rx1Var)) {
                    x51.z(rx1Var, 4, 0, m5eVar.h).j();
                    return;
                }
                return;
            case 11:
                l9e l9eVar = (l9e) obj4;
                vh7 vh7Var = (vh7) obj5;
                String str5 = (String) obj2;
                q41 q41Var = (q41) obj3;
                vh7Var.k.originalLanguage = str5;
                l9eVar.getMessagesStorage().d2(q41Var.a, vh7Var.k);
                l9eVar.Q.remove(q41Var);
                ((kt2) obj).a(str5);
                return;
            case 12:
                ((WalletEngine2) obj4).lambda$emulateSendNFT$22((AtomicBoolean) obj5, (jhe) obj, (TL_wallet.walletTransaction) obj3, (String) obj2);
                return;
            case 13:
                ((WalletEngine2) obj4).lambda$prepareSend$52((lhe) obj5, (lkd) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                k79 k79Var = (k79) obj3;
                String str6 = (String) obj2;
                yw0 yw0Var = (yw0) obj;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                boolean z2 = a41.a;
                webView.onPause();
                webView.destroy();
                an.F2(webView);
                an.F2(k79Var);
                try {
                    jSONObject = d6h.c(str6);
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                yw0Var.a(jSONObject);
                return;
        }
    }

    public /* synthetic */ pfb(bob bobVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = bobVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public /* synthetic */ pfb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ pfb(List list, jhe jheVar, TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup, TL_stars.TL_starsTopupOption tL_starsTopupOption, Activity activity) {
        this.a = (byte) 4;
        this.b = list;
        this.f = jheVar;
        this.c = tL_inputStorePaymentStarsTopup;
        this.d = tL_starsTopupOption;
        this.e = activity;
    }

    public /* synthetic */ pfb(sgb sgbVar, TLRPC.TL_error tL_error, jhe jheVar, TLObject tLObject, TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars) {
        this.a = (byte) 3;
        this.b = sgbVar;
        this.c = tL_error;
        this.f = jheVar;
        this.d = tLObject;
        this.e = tL_inputInvoiceStars;
    }

    public /* synthetic */ pfb(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, jhe jheVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = jheVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public /* synthetic */ pfb(boolean[] zArr, WebView webView, k79 k79Var, String str, yw0 yw0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = k79Var;
        this.d = str;
        this.f = yw0Var;
    }
}
