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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class iza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ iza(WalletEngine2 walletEngine2, tjf tjfVar, coe coeVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = tjfVar;
        this.e = coeVar;
        this.d = str;
        this.f = str2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:163|164|(1:173)(5:166|167|(1:169)|170|171)|172)|160|161) */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x045d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x045e, code lost:
    
        r5 = r6;
        r1 = r13;
        r4 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r3v0, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v5, types: [org.telegram.ui.ActionBar.e, org.telegram.ui.m] */
    /* JADX WARN: Type inference failed for: r3v6 */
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
        flb flbVar = flb.b;
        ?? r3 = 0;
        SQLiteCursor sQLiteCursor = null;
        JSONObject jSONObject = null;
        r3 = null;
        etc etcVar = null;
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
                ((l0b) obj4).Z((String) obj2, (bsb) obj3, new f75((rjf) obj, (byte) 1));
                return;
            case 1:
                wi7 wi7Var = (wi7) obj4;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj3;
                uv9 uv9Var = (uv9) obj;
                try {
                    try {
                        sQLiteCursor = wi7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
                        int i3 = 0;
                        long j3 = 0;
                        while (sQLiteCursor.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    fwc TLdeserialize = fwc.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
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
                                qe4.g(e, z);
                                j2 = j;
                                i2 = i;
                                pm.h3(new yi(uv9Var, arrayList, i2, j2, arrayList3, arrayList2));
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
                            bnc bncVar = ((fwc) obj6).released_by;
                            if (bncVar != null) {
                                long n = nth.n(bncVar);
                                if (n > j5) {
                                    arrayList4.add(Long.valueOf(n));
                                } else if (n < j5) {
                                    arrayList5.add(Long.valueOf(-n));
                                }
                            }
                            j4 = j5;
                        }
                        if (!arrayList5.isEmpty()) {
                            wi7Var.T(TextUtils.join(",", arrayList5), arrayList2);
                        }
                        if (!arrayList4.isEmpty()) {
                            wi7Var.o0(arrayList4, arrayList3, false);
                        }
                        sQLiteCursor.dispose();
                        j2 = j3;
                        i2 = i3;
                    } finally {
                        if (0 != 0) {
                            r3.dispose();
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    j = 0;
                    z = true;
                    i = 0;
                }
                pm.h3(new yi(uv9Var, arrayList, i2, j2, arrayList3, arrayList2));
                return;
            case 2:
                l0b l0bVar = (l0b) obj4;
                jxb jxbVar = (jxb) obj5;
                rjf rjfVar = (rjf) obj;
                TLObject tLObject = (TLObject) obj2;
                u2c u2cVar = (u2c) obj3;
                if (jxbVar != null) {
                    rjfVar.a(Boolean.FALSE, jxbVar.text);
                    return;
                }
                if (tLObject instanceof hqd) {
                    hqd hqdVar = (hqd) tLObject;
                    hqdVar.invoice.recurring = true;
                    gg7.w1(l0bVar.a).o4(hqdVar.users, false);
                    r3 = new m(hqdVar, u2cVar, null);
                } else if (tLObject instanceof lqd) {
                    r3 = new m((lqd) tLObject);
                }
                if (r3 == 0) {
                    rjfVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                    return;
                }
                r3.d1 = new ne6(rjfVar);
                ?? R = LaunchActivity.R();
                if (R != 0) {
                    if (!pm.w1(R)) {
                        R.presentFragment(r3);
                        return;
                    }
                    uh0 uh0Var = new uh0();
                    uh0Var.a = true;
                    R.showAsSheet(r3, uh0Var);
                    return;
                }
                return;
            case 3:
                TLObject tLObject2 = (TLObject) obj2;
                y5c y5cVar = (y5c) obj3;
                yjf yjfVar = (yjf) obj;
                int i5 = ((l0b) obj4).a;
                ((bf) obj5).dismiss();
                if (tLObject2 instanceof uqd) {
                    uqd uqdVar = (uqd) tLObject2;
                    gg7.w1(i5).o4(uqdVar.users, false);
                    gg7.w1(i5).h4(uqdVar.chats, false);
                    while (r5 < uqdVar.gifts.size()) {
                        etc etcVar2 = uqdVar.gifts.get(r5);
                        if (((y5cVar instanceof b6c) && ((b6c) y5cVar).msg_id == etcVar2.msg_id) || ((y5cVar instanceof z5c) && ((z5c) y5cVar).saved_id == etcVar2.saved_id)) {
                            etcVar = etcVar2;
                        } else {
                            r5++;
                        }
                    }
                }
                yjfVar.a(etcVar);
                return;
            case 4:
                List list = (List) obj4;
                rjf rjfVar2 = (rjf) obj;
                p7c p7cVar = (p7c) obj5;
                jyc jycVar = (jyc) obj2;
                Activity activity = (Activity) obj3;
                if (list.isEmpty()) {
                    qe4.b("StarsController.buy queryProductDetails done: no products");
                    pm.h3(new x65(rjfVar2, (byte) 5));
                    return;
                }
                zt8 zt8Var = (zt8) list.get(0);
                wt8 a = zt8Var.a();
                if (a == null) {
                    qe4.b("StarsController.buy queryProductDetails done: no details");
                    pm.h3(new x65(rjfVar2, (byte) 6));
                    return;
                }
                p7cVar.currency = a.c;
                p7cVar.amount = (long) (Math.pow(10.0d, wj0.h().g(jycVar.currency)) * (a.b / 1000000.0d));
                wj0.h().c(zt8Var.c, new lx(rjfVar2, (byte) 17));
                wj0.h().h = new x65(rjfVar2, (byte) 7);
                qe4.b("StarsController.buy launchBillingFlow");
                wj0 h = wj0.h();
                l5 a2 = l5.a(zhf.w0);
                uh2 uh2Var = new uh2((byte) 8, (boolean) r5);
                uh2Var.q0((zt8) list.get(0));
                h.k(activity, a2, p7cVar, Collections.singletonList(uh2Var.S()));
                return;
            case 5:
                l7b l7bVar = (l7b) obj4;
                String str2 = (String) obj2;
                jxb jxbVar2 = (jxb) obj5;
                TLObject tLObject3 = (TLObject) obj3;
                TextView textView = (TextView) obj;
                l7bVar.i2 = 0;
                String str3 = l7bVar.h2;
                if (str3 == null || !str3.equals(str2)) {
                    return;
                }
                if (jxbVar2 == null && loa.d(flbVar, tLObject3)) {
                    textView.setText(rf6.M0(2131748877, null));
                    bwe.X(textView, ave.q6, l7bVar.K0);
                    l7bVar.j2 = true;
                    return;
                } else {
                    textView.setText(rf6.M0(2131748872, null));
                    bwe.X(textView, ave.j7, l7bVar.K0);
                    l7bVar.j2 = false;
                    return;
                }
            case 6:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList6 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((gce) obj5).emoticon;
                p7b p7bVar = ((o7b) obj4).a;
                if (str4.equals(p7bVar.V)) {
                    p7bVar.S = 0;
                    if (tLObject4 instanceof lpd) {
                        lpd lpdVar = (lpd) tLObject4;
                        int size2 = arrayList6.size();
                        int size3 = lpdVar.stickers.size();
                        for (int i6 = 0; i6 < size3; i6++) {
                            TLRPC.Document document = lpdVar.stickers.get(i6);
                            if (longSparseArray.indexOfKey(document.id) < 0) {
                                arrayList6.add(document);
                            }
                        }
                        if (size2 != arrayList6.size()) {
                            p7bVar.M.put(arrayList6, p7bVar.V);
                            if (size2 == 0) {
                                p7bVar.N.add(arrayList6);
                            }
                            p7bVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ncb ncbVar = (ncb) obj4;
                TLObject tLObject5 = (TLObject) obj2;
                bke bkeVar = (bke) obj3;
                jxb jxbVar3 = (jxb) obj;
                tcb tcbVar = ncbVar.d0;
                ((bf) obj5).dismiss();
                if (!(tLObject5 instanceof fsd)) {
                    if (jxbVar3 != null) {
                        jy0 jy0Var = tcbVar.c;
                        int i7 = tcb.W1;
                        new j41(jy0Var, tcbVar.K0).f0(jxbVar3, true);
                        return;
                    }
                    return;
                }
                g23[] g23VarArr = new g23[1];
                Context context = ncbVar.getContext();
                int i8 = tcb.W1;
                g23 g23Var = new g23(context, tcbVar.a, bkeVar, (fsd) tLObject5, tcbVar.E1 ? null : new li9(ncbVar, g23VarArr, (byte) 22), new j63());
                g23VarArr[0] = g23Var;
                g23Var.show();
                return;
            case 8:
                ae aeVar = (ae) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                t8d t8dVar = (t8d) obj2;
                elb elbVar = (elb) obj3;
                jxb jxbVar4 = (jxb) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (loa.d(flbVar, tLObject6)) {
                        c41 I = j41.b0(T).I(R.raw.gift, rf6.M0(2131746389, null), rf6.M0(2131746388, null));
                        I.j = 5000;
                        I.j();
                        return;
                    }
                    if (t8dVar != null) {
                        int i9 = t8dVar.flags2;
                        if (elbVar == null) {
                            t8dVar.flags2 = i9 & (-33);
                        } else {
                            t8dVar.flags2 = i9 | 32;
                        }
                        t8dVar.birthday = elbVar;
                        wi7.c0(aeVar.a).r2(t8dVar, false);
                    }
                    if (jxbVar4 == null || (str = jxbVar4.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                        os2.v(null, 2131743292, j41.b0(T), R.raw.error, 36);
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(((r82) aeVar.c).getContext());
                    String M0 = rf6.M0(2131746385, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131746386, null);
                    c50.v(null, 2131747363, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                ((oze) obj4).k((ViewGroup) obj5, (wue) obj2, (nn0) obj3, (beb) obj);
                return;
            case 10:
                z7f z7fVar = (z7f) obj4;
                gg7 gg7Var = (gg7) obj5;
                fyb fybVar = (fyb) obj2;
                wx5 wx5Var = (wx5) obj3;
                wx5 wx5Var2 = (wx5) obj;
                wu1 wu1Var = z7fVar.s;
                if (!gg7Var.t2(z7fVar.f, fybVar.id, null)) {
                    wx5Var.N(wx5Var2);
                    return;
                }
                wx5Var.v();
                vu7.o(z7fVar.e).J(z7fVar.f, fybVar.id, false);
                if (j41.a(wu1Var)) {
                    j41.z(wu1Var, 4, 0, z7fVar.h).j();
                    return;
                }
                return;
            case 11:
                ecf ecfVar = (ecf) obj4;
                z77 z77Var = (z77) obj5;
                String str5 = (String) obj2;
                d31 d31Var = (d31) obj3;
                z77Var.k.originalLanguage = str5;
                ecfVar.getMessagesStorage().e2(d31Var.a, z77Var.k);
                ecfVar.U.remove(d31Var);
                ((hp2) obj).a(str5);
                return;
            case 12:
                ((WalletEngine2) obj4).lambda$emulateSendNFT$22((AtomicBoolean) obj5, (rjf) obj, (TL_wallet.walletTransaction) obj3, (String) obj2);
                return;
            case 13:
                ((WalletEngine2) obj4).lambda$prepareSend$52((tjf) obj5, (coe) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                r6g r6gVar = (r6g) obj3;
                String str6 = (String) obj2;
                nv0 nv0Var = (nv0) obj;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                boolean z2 = n21.a;
                webView.onPause();
                webView.destroy();
                pm.F2(webView);
                pm.F2(r6gVar);
                try {
                    jSONObject = l8i.c(str6);
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
                nv0Var.a(jSONObject);
                return;
        }
    }

    public /* synthetic */ iza(l7b l7bVar, String str, jxb jxbVar, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = l7bVar;
        this.d = str;
        this.c = jxbVar;
        this.e = tLObject;
        this.f = textView;
    }

    public /* synthetic */ iza(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ iza(List list, rjf rjfVar, p7c p7cVar, jyc jycVar, Activity activity) {
        this.a = (byte) 4;
        this.b = list;
        this.f = rjfVar;
        this.c = p7cVar;
        this.d = jycVar;
        this.e = activity;
    }

    public /* synthetic */ iza(l0b l0bVar, jxb jxbVar, rjf rjfVar, TLObject tLObject, u2c u2cVar) {
        this.a = (byte) 2;
        this.b = l0bVar;
        this.c = jxbVar;
        this.f = rjfVar;
        this.d = tLObject;
        this.e = u2cVar;
    }

    public /* synthetic */ iza(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, rjf rjfVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = rjfVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public /* synthetic */ iza(boolean[] zArr, WebView webView, r6g r6gVar, String str, nv0 nv0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = r6gVar;
        this.d = str;
        this.f = nv0Var;
    }
}
