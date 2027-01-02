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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jua(WalletEngine2 walletEngine2, sjf sjfVar, joe joeVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = sjfVar;
        this.e = joeVar;
        this.d = str;
        this.f = str2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:163|164|(1:173)(5:166|167|(1:169)|170|171)|172)|160|161) */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x045f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0460, code lost:
    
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
        xfb xfbVar = xfb.b;
        SQLiteCursor sQLiteCursor = null;
        sQLiteCursor = null;
        JSONObject jSONObject = null;
        r3 = null;
        btc btcVar = null;
        m mVar = null;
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
                ((nva) obj4).Z((String) obj2, (hnb) obj3, new j55((qjf) obj, (byte) 1));
                return;
            case 1:
                hg7 hg7Var = (hg7) obj4;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj3;
                mr9 mr9Var = (mr9) obj;
                try {
                    try {
                        sQLiteCursor = hg7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
                        int i3 = 0;
                        long j3 = 0;
                        while (sQLiteCursor.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    cwc a = cwc.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    if (a != null) {
                                        arrayList.add(a);
                                    }
                                    byteBufferValue.reuse();
                                    i3 = (int) sQLiteCursor.longValue(1);
                                    j3 = sQLiteCursor.longValue(2);
                                }
                            } catch (Exception e) {
                                e = e;
                                i = i3;
                                j = j3;
                                xc4.g(e, z);
                                j2 = j;
                                i2 = i;
                                pm.h3(new xi(mr9Var, arrayList, i2, j2, arrayList3, arrayList2));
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
                            ylc ylcVar = ((cwc) obj6).released_by;
                            if (ylcVar != null) {
                                long n = pth.n(ylcVar);
                                if (n > j5) {
                                    arrayList4.add(Long.valueOf(n));
                                } else if (n < j5) {
                                    arrayList5.add(Long.valueOf(-n));
                                }
                            }
                            j4 = j5;
                        }
                        if (!arrayList5.isEmpty()) {
                            hg7Var.T(TextUtils.join(",", arrayList5), arrayList2);
                        }
                        if (!arrayList4.isEmpty()) {
                            hg7Var.o0(arrayList4, arrayList3, false);
                        }
                        sQLiteCursor.dispose();
                        j2 = j3;
                        i2 = i3;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    j = 0;
                    z = true;
                    i = 0;
                }
                pm.h3(new xi(mr9Var, arrayList, i2, j2, arrayList3, arrayList2));
                return;
            case 2:
                nva nvaVar = (nva) obj4;
                bvb bvbVar = (bvb) obj5;
                qjf qjfVar = (qjf) obj;
                TLObject tLObject = (TLObject) obj2;
                b1c b1cVar = (b1c) obj3;
                if (bvbVar != null) {
                    qjfVar.a(Boolean.FALSE, bvbVar.text);
                    return;
                }
                if (tLObject instanceof mqd) {
                    mqd mqdVar = (mqd) tLObject;
                    mqdVar.invoice.recurring = true;
                    rd7.w1(nvaVar.a).o4(mqdVar.users, false);
                    mVar = new m(mqdVar, b1cVar, null);
                } else if (tLObject instanceof qqd) {
                    mVar = new m((qqd) tLObject);
                }
                if (mVar == null) {
                    qjfVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                    return;
                }
                mVar.d1 = new lc6(qjfVar);
                e R = LaunchActivity.R();
                if (R != null) {
                    if (!pm.w1(R)) {
                        R.presentFragment(mVar);
                        return;
                    }
                    th0 th0Var = new th0();
                    th0Var.a = true;
                    R.showAsSheet(mVar, th0Var);
                    return;
                }
                return;
            case 3:
                TLObject tLObject2 = (TLObject) obj2;
                i4c i4cVar = (i4c) obj3;
                xjf xjfVar = (xjf) obj;
                int i5 = ((nva) obj4).a;
                ((bf) obj5).dismiss();
                if (tLObject2 instanceof zqd) {
                    zqd zqdVar = (zqd) tLObject2;
                    rd7.w1(i5).o4(zqdVar.users, false);
                    rd7.w1(i5).h4(zqdVar.chats, false);
                    while (r5 < zqdVar.gifts.size()) {
                        btc btcVar2 = zqdVar.gifts.get(r5);
                        if (((i4cVar instanceof l4c) && ((l4c) i4cVar).msg_id == btcVar2.msg_id) || ((i4cVar instanceof j4c) && ((j4c) i4cVar).saved_id == btcVar2.saved_id)) {
                            btcVar = btcVar2;
                        } else {
                            r5++;
                        }
                    }
                }
                xjfVar.a(btcVar);
                return;
            case 4:
                List list = (List) obj4;
                qjf qjfVar2 = (qjf) obj;
                z5c z5cVar = (z5c) obj5;
                myc mycVar = (myc) obj2;
                Activity activity = (Activity) obj3;
                if (list.isEmpty()) {
                    xc4.b("StarsController.buy queryProductDetails done: no products");
                    pm.h3(new a55(qjfVar2, (byte) 5));
                    return;
                }
                wq8 wq8Var = (wq8) list.get(0);
                tq8 a2 = wq8Var.a();
                if (a2 == null) {
                    xc4.b("StarsController.buy queryProductDetails done: no details");
                    pm.h3(new a55(qjfVar2, (byte) 6));
                    return;
                }
                z5cVar.currency = a2.c;
                z5cVar.amount = (long) (Math.pow(10.0d, vj0.h().g(mycVar.currency)) * (a2.b / 1000000.0d));
                vj0.h().c(wq8Var.c, new lx(qjfVar2, (byte) 17));
                vj0.h().h = new a55(qjfVar2, (byte) 7);
                xc4.b("StarsController.buy launchBillingFlow");
                vj0 h = vj0.h();
                l5 a3 = l5.a(yhf.w0);
                yg2 yg2Var = new yg2((byte) 8, (boolean) r5);
                yg2Var.f0((wq8) list.get(0));
                h.k(activity, a3, z5cVar, Collections.singletonList(yg2Var.e()));
                return;
            case 5:
                i2b i2bVar = (i2b) obj4;
                String str2 = (String) obj2;
                bvb bvbVar2 = (bvb) obj5;
                TLObject tLObject3 = (TLObject) obj3;
                TextView textView = (TextView) obj;
                i2bVar.i2 = 0;
                String str3 = i2bVar.h2;
                if (str3 == null || !str3.equals(str2)) {
                    return;
                }
                if (bvbVar2 == null && dja.b(xfbVar, tLObject3)) {
                    textView.setText(md6.M0(2131748877, null));
                    fwe.X(textView, eve.q6, i2bVar.K0);
                    i2bVar.j2 = true;
                    return;
                } else {
                    textView.setText(md6.M0(2131748872, null));
                    fwe.X(textView, eve.j7, i2bVar.K0);
                    i2bVar.j2 = false;
                    return;
                }
            case 6:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList6 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((mce) obj5).emoticon;
                k2b k2bVar = (k2b) ((wq9) obj4).b;
                if (str4.equals(k2bVar.V)) {
                    k2bVar.S = 0;
                    if (tLObject4 instanceof rpd) {
                        rpd rpdVar = (rpd) tLObject4;
                        int size2 = arrayList6.size();
                        int size3 = rpdVar.stickers.size();
                        for (int i6 = 0; i6 < size3; i6++) {
                            dsb dsbVar = rpdVar.stickers.get(i6);
                            if (longSparseArray.indexOfKey(dsbVar.id) < 0) {
                                arrayList6.add(dsbVar);
                            }
                        }
                        if (size2 != arrayList6.size()) {
                            k2bVar.M.put(arrayList6, k2bVar.V);
                            if (size2 == 0) {
                                k2bVar.N.add(arrayList6);
                            }
                            k2bVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e7b e7bVar = (e7b) obj4;
                TLObject tLObject5 = (TLObject) obj2;
                jke jkeVar = (jke) obj3;
                bvb bvbVar3 = (bvb) obj;
                j7b j7bVar = e7bVar.d0;
                ((bf) obj5).dismiss();
                if (!(tLObject5 instanceof lsd)) {
                    if (bvbVar3 != null) {
                        ey0 ey0Var = j7bVar.c;
                        int i7 = j7b.W1;
                        new d41(ey0Var, j7bVar.K0).f0(bvbVar3, true);
                        return;
                    }
                    return;
                }
                d13[] d13VarArr = new d13[1];
                Context context = e7bVar.getContext();
                int i8 = j7b.W1;
                d13 d13Var = new d13(context, j7bVar.a, jkeVar, (lsd) tLObject5, j7bVar.E1 ? null : new qe9(e7bVar, d13VarArr, (byte) 22), new e53());
                d13VarArr[0] = d13Var;
                d13Var.show();
                return;
            case 8:
                ae aeVar = (ae) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                x8d x8dVar = (x8d) obj2;
                wfb wfbVar = (wfb) obj3;
                bvb bvbVar4 = (bvb) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (dja.b(xfbVar, tLObject6)) {
                        w31 I = d41.b0(T).I(R.raw.gift, md6.M0(2131746389, null), md6.M0(2131746388, null));
                        I.j = 5000;
                        I.j();
                        return;
                    }
                    if (x8dVar != null) {
                        int i9 = x8dVar.flags2;
                        if (wfbVar == null) {
                            x8dVar.flags2 = i9 & (-33);
                        } else {
                            x8dVar.flags2 = i9 | 32;
                        }
                        x8dVar.birthday = wfbVar;
                        hg7.c0(aeVar.a).r2(x8dVar, false);
                    }
                    if (bvbVar4 == null || (str = bvbVar4.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                        sr2.u(null, 2131743230, d41.b0(T), R.raw.error, 36);
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(((a82) aeVar.c).getContext());
                    String M0 = md6.M0(2131746385, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = md6.M0(2131746386, null);
                    b50.v(null, 2131747363, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                ((sze) obj4).k((ViewGroup) obj5, (ave) obj2, (kn0) obj3, (s8b) obj);
                return;
            case 10:
                c8f c8fVar = (c8f) obj4;
                rd7 rd7Var = (rd7) obj5;
                xvb xvbVar = (xvb) obj2;
                uv5 uv5Var = (uv5) obj3;
                uv5 uv5Var2 = (uv5) obj;
                ku1 ku1Var = c8fVar.s;
                if (!rd7Var.t2(c8fVar.f, xvbVar.id, null)) {
                    uv5Var.N(uv5Var2);
                    return;
                }
                uv5Var.v();
                is7.o(c8fVar.e).L(c8fVar.f, xvbVar.id, false);
                if (d41.a(ku1Var)) {
                    d41.z(ku1Var, 4, 0, c8fVar.h).j();
                    return;
                }
                return;
            case 11:
                fcf fcfVar = (fcf) obj4;
                n57 n57Var = (n57) obj5;
                String str5 = (String) obj2;
                y21 y21Var = (y21) obj3;
                n57Var.k.originalLanguage = str5;
                fcfVar.getMessagesStorage().e2(y21Var.a, n57Var.k);
                fcfVar.U.remove(y21Var);
                ((lo2) obj).a(str5);
                return;
            case 12:
                ((WalletEngine2) obj4).lambda$emulateSendNFT$22((AtomicBoolean) obj5, (qjf) obj, (TL_wallet.walletTransaction) obj3, (String) obj2);
                return;
            case 13:
                ((WalletEngine2) obj4).lambda$prepareSend$52((sjf) obj5, (joe) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                n6g n6gVar = (n6g) obj3;
                String str6 = (String) obj2;
                jv0 jv0Var = (jv0) obj;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                boolean z2 = i21.a;
                webView.onPause();
                webView.destroy();
                pm.F2(webView);
                pm.F2(n6gVar);
                try {
                    jSONObject = y8i.c(str6);
                } catch (Exception e3) {
                    xc4.g(e3, true);
                }
                jv0Var.a(jSONObject);
                return;
        }
    }

    public /* synthetic */ jua(i2b i2bVar, String str, bvb bvbVar, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = i2bVar;
        this.d = str;
        this.c = bvbVar;
        this.e = tLObject;
        this.f = textView;
    }

    public /* synthetic */ jua(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ jua(List list, qjf qjfVar, z5c z5cVar, myc mycVar, Activity activity) {
        this.a = (byte) 4;
        this.b = list;
        this.f = qjfVar;
        this.c = z5cVar;
        this.d = mycVar;
        this.e = activity;
    }

    public /* synthetic */ jua(nva nvaVar, bvb bvbVar, qjf qjfVar, TLObject tLObject, b1c b1cVar) {
        this.a = (byte) 2;
        this.b = nvaVar;
        this.c = bvbVar;
        this.f = qjfVar;
        this.d = tLObject;
        this.e = b1cVar;
    }

    public /* synthetic */ jua(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, qjf qjfVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = qjfVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public /* synthetic */ jua(boolean[] zArr, WebView webView, n6g n6gVar, String str, jv0 jv0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = n6gVar;
        this.d = str;
        this.f = jv0Var;
    }
}
