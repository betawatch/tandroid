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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qeb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qeb(WalletEngine2 walletEngine2, zfe zfeVar, bjd bjdVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = zfeVar;
        this.e = bjdVar;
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
                ((tfb) obj4).Z((String) obj2, (TLRPC.ChatInvite) obj3, new zd5((xfe) obj, (byte) 1));
                return;
            case 1:
                ms7 ms7Var = (ms7) obj4;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj3;
                vja vjaVar = (vja) obj;
                try {
                    try {
                        sQLiteCursor2 = ms7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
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
                                lk4.g(e, z);
                                j2 = j;
                                i2 = i;
                                an.h3(new cg(vjaVar, arrayList, i2, j2, arrayList3, arrayList2));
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
                                long n = cm3.n(peer);
                                if (n > j5) {
                                    arrayList4.add(Long.valueOf(n));
                                } else if (n < j5) {
                                    arrayList5.add(Long.valueOf(-n));
                                }
                            }
                            j4 = j5;
                        }
                        if (!arrayList5.isEmpty()) {
                            ms7Var.S(TextUtils.join(",", arrayList5), arrayList2);
                        }
                        if (!arrayList4.isEmpty()) {
                            ms7Var.n0(arrayList4, arrayList3, false);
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
                    an.h3(new cg(vjaVar, arrayList, i2, j2, arrayList3, arrayList2));
                    return;
                } finally {
                    if (0 != 0) {
                        sQLiteCursor.dispose();
                    }
                }
            case 2:
                TLObject tLObject = (TLObject) obj2;
                m3c m3cVar = (m3c) obj3;
                ege egeVar = (ege) obj;
                int i5 = ((tfb) obj4).a;
                ((df) obj5).dismiss();
                if (tLObject instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject;
                    wp7.w1(i5).q4(tL_payments_savedStarGifts.users, false);
                    wp7.w1(i5).j4(tL_payments_savedStarGifts.chats, false);
                    while (r5 < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift = tL_payments_savedStarGifts.gifts.get(r5);
                        if (((m3cVar instanceof p3c) && ((p3c) m3cVar).msg_id == savedStarGift.msg_id) || ((m3cVar instanceof n3c) && ((n3c) m3cVar).saved_id == savedStarGift.saved_id)) {
                            sQLiteCursor = savedStarGift;
                        } else {
                            r5++;
                        }
                    }
                }
                egeVar.a(sQLiteCursor);
                return;
            case 3:
                tfb tfbVar = (tfb) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                xfe xfeVar = (xfe) obj;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) obj3;
                if (tL_error != null) {
                    xfeVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject2 instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                    paymentForm.invoice.recurring = true;
                    wp7.w1(tfbVar.a).q4(paymentForm.users, false);
                    pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject2 instanceof vmc) {
                    pVar = new p((vmc) tLObject2);
                }
                if (pVar == null) {
                    xfeVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                    return;
                }
                pVar.d1 = new vja(xfeVar, (byte) 13);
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
                xfe xfeVar2 = (xfe) obj;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj5;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj3;
                if (list.isEmpty()) {
                    lk4.b("StarsController.buy queryProductDetails done: no products");
                    an.h3(new td5(xfeVar2, b2));
                    return;
                }
                x49 x49Var = (x49) list.get(0);
                u49 a = x49Var.a();
                if (a == null) {
                    lk4.b("StarsController.buy queryProductDetails done: no details");
                    an.h3(new td5(xfeVar2, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                vk0.h().c(x49Var.c, new ey(xfeVar2, (byte) 17));
                vk0.h().h = new td5(xfeVar2, (byte) 6);
                lk4.b("StarsController.buy launchBillingFlow");
                vk0 h = vk0.h();
                k5 a2 = k5.a(aee.w0);
                rl2 rl2Var = new rl2((byte) 8, (boolean) r5);
                rl2Var.c0((x49) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(rl2Var.k()));
                return;
            case 5:
                cnb cnbVar = (cnb) obj4;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject3 = (TLObject) obj3;
                TextView textView = (TextView) obj;
                cnbVar.i2 = 0;
                String str3 = cnbVar.h2;
                if (str3 == null || !str3.equals(str2)) {
                    return;
                }
                if (tL_error2 == null && (tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    textView.setText(oo6.M0(2131748877, null));
                    hrd.X(textView, fqd.q6, cnbVar.K0);
                    cnbVar.j2 = true;
                    return;
                } else {
                    textView.setText(oo6.M0(2131748872, null));
                    hrd.X(textView, fqd.j7, cnbVar.K0);
                    cnbVar.j2 = false;
                    return;
                }
            case 6:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList6 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((a7d) obj5).emoticon;
                jnb jnbVar = ((inb) obj4).a;
                if (str4.equals(jnbVar.V)) {
                    jnbVar.S = 0;
                    if (tLObject4 instanceof imc) {
                        imc imcVar = (imc) tLObject4;
                        int size2 = arrayList6.size();
                        int size3 = imcVar.stickers.size();
                        for (int i6 = 0; i6 < size3; i6++) {
                            TLRPC.Document document = imcVar.stickers.get(i6);
                            if (longSparseArray.indexOfKey(document.id) < 0) {
                                arrayList6.add(document);
                            }
                        }
                        if (size2 != arrayList6.size()) {
                            jnbVar.M.put(arrayList6, jnbVar.V);
                            if (size2 == 0) {
                                jnbVar.N.add(arrayList6);
                            }
                            jnbVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                lsb lsbVar = (lsb) obj4;
                TLObject tLObject5 = (TLObject) obj2;
                ved vedVar = (ved) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                qsb qsbVar = lsbVar.d0;
                ((df) obj5).dismiss();
                if (!(tLObject5 instanceof aoc)) {
                    if (tL_error3 != null) {
                        uz0 uz0Var = qsbVar.c;
                        int i7 = qsb.W1;
                        new w51(uz0Var, qsbVar.K0).g0(tL_error3, true);
                        return;
                    }
                    return;
                }
                p63[] p63VarArr = new p63[1];
                Context context = lsbVar.getContext();
                int i8 = qsb.W1;
                p63 p63Var = new p63(context, qsbVar.a, vedVar, (aoc) tLObject5, qsbVar.E1 ? null : new qt9(lsbVar, p63VarArr, (byte) 23), new ta3());
                p63VarArr[0] = p63Var;
                p63Var.show();
                return;
            case 8:
                qxb qxbVar = (qxb) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                        p51 I = w51.b0(T).I(R.raw.gift, oo6.M0(2131746422, null), oo6.M0(2131746421, null));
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
                        ms7.b0(qxbVar.a).q2(userFull, false);
                    }
                    if (tL_error4 == null || (str = tL_error4.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                        rw2.v(null, 2131743328, w51.b0(T), R.raw.error, 36);
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qxbVar.b.getContext());
                    String M0 = oo6.M0(2131746418, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = oo6.M0(2131746419, null);
                    w50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                ((bvd) obj4).k((ViewGroup) obj5, (bqd) obj2, (po0) obj3, (aub) obj);
                return;
            case 10:
                z3e z3eVar = (z3e) obj4;
                wp7 wp7Var = (wp7) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                w66 w66Var = (w66) obj3;
                w66 w66Var2 = (w66) obj;
                qx1 qx1Var = z3eVar.s;
                if (!wp7Var.t2(z3eVar.f, tL_forumTopic.id, null)) {
                    w66Var.N(w66Var2);
                    return;
                }
                w66Var.v();
                o48.n(z3eVar.e).G(z3eVar.f, tL_forumTopic.id, false);
                if (w51.a(qx1Var)) {
                    w51.z(qx1Var, 4, 0, z3eVar.h).j();
                    return;
                }
                return;
            case 11:
                z7e z7eVar = (z7e) obj4;
                hh7 hh7Var = (hh7) obj5;
                String str5 = (String) obj2;
                p41 p41Var = (p41) obj3;
                hh7Var.k.originalLanguage = str5;
                z7eVar.getMessagesStorage().d2(p41Var.a, hh7Var.k);
                z7eVar.Q.remove(p41Var);
                ((jt2) obj).a(str5);
                return;
            case 12:
                ((WalletEngine2) obj4).lambda$emulateSendNFT$22((AtomicBoolean) obj5, (xfe) obj, (TL_wallet.walletTransaction) obj3, (String) obj2);
                return;
            case 13:
                ((WalletEngine2) obj4).lambda$prepareSend$52((zfe) obj5, (bjd) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                l69 l69Var = (l69) obj3;
                String str6 = (String) obj2;
                yw0 yw0Var = (yw0) obj;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                boolean z2 = z31.a;
                webView.onPause();
                webView.destroy();
                an.F2(webView);
                an.F2(l69Var);
                try {
                    jSONObject = p4h.c(str6);
                } catch (Exception e3) {
                    lk4.g(e3, true);
                }
                yw0Var.a(jSONObject);
                return;
        }
    }

    public /* synthetic */ qeb(cnb cnbVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = cnbVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public /* synthetic */ qeb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ qeb(List list, xfe xfeVar, TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup, TL_stars.TL_starsTopupOption tL_starsTopupOption, Activity activity) {
        this.a = (byte) 4;
        this.b = list;
        this.f = xfeVar;
        this.c = tL_inputStorePaymentStarsTopup;
        this.d = tL_starsTopupOption;
        this.e = activity;
    }

    public /* synthetic */ qeb(tfb tfbVar, TLRPC.TL_error tL_error, xfe xfeVar, TLObject tLObject, TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars) {
        this.a = (byte) 3;
        this.b = tfbVar;
        this.c = tL_error;
        this.f = xfeVar;
        this.d = tLObject;
        this.e = tL_inputInvoiceStars;
    }

    public /* synthetic */ qeb(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, xfe xfeVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = xfeVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public /* synthetic */ qeb(boolean[] zArr, WebView webView, l69 l69Var, String str, yw0 yw0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = l69Var;
        this.d = str;
        this.f = yw0Var;
    }
}
