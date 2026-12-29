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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class g6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g6b(WalletEngine2 walletEngine2, pbf pbfVar, bfe bfeVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = pbfVar;
        this.e = bfeVar;
        this.d = str;
        this.f = str2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:163|164|(1:173)(5:166|167|(1:169)|170|171)|172)|160|161) */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x045b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x045c, code lost:
    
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
        psb psbVar = psb.b;
        SQLiteCursor sQLiteCursor = null;
        sQLiteCursor = null;
        JSONObject jSONObject = null;
        m mVar = null;
        r3 = null;
        voc vocVar = null;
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
                ((h7b) obj4).Z((String) obj2, (lyb) obj3, new y95((nbf) obj, (byte) 1));
                return;
            case 1:
                cn7 cn7Var = (cn7) obj4;
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj3;
                w6a w6aVar = (w6a) obj;
                try {
                    try {
                        sQLiteCursor = cn7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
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
                                ug4.g(e, z);
                                j2 = j;
                                i2 = i;
                                nm.h3(new tf(w6aVar, arrayList, i2, j2, arrayList3, arrayList2));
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
                            ukc ukcVar = ((TL_stars.StarGift) obj6).released_by;
                            if (ukcVar != null) {
                                long n = gj3.n(ukcVar);
                                if (n > j5) {
                                    arrayList4.add(Long.valueOf(n));
                                } else if (n < j5) {
                                    arrayList5.add(Long.valueOf(-n));
                                }
                            }
                            j4 = j5;
                        }
                        if (!arrayList5.isEmpty()) {
                            cn7Var.T(TextUtils.join(",", arrayList5), arrayList2);
                        }
                        if (!arrayList4.isEmpty()) {
                            cn7Var.o0(arrayList4, arrayList3, false);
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
                    nm.h3(new tf(w6aVar, arrayList, i2, j2, arrayList3, arrayList2));
                    return;
                } finally {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
            case 2:
                TLObject tLObject = (TLObject) obj2;
                w9c w9cVar = (w9c) obj3;
                ubf ubfVar = (ubf) obj;
                int i5 = ((h7b) obj4).a;
                ((ze) obj5).dismiss();
                if (tLObject instanceof cid) {
                    cid cidVar = (cid) tLObject;
                    mk7.w1(i5).o4(cidVar.users, false);
                    mk7.w1(i5).h4(cidVar.chats, false);
                    while (r5 < cidVar.gifts.size()) {
                        voc vocVar2 = cidVar.gifts.get(r5);
                        if (((w9cVar instanceof z9c) && ((z9c) w9cVar).msg_id == vocVar2.msg_id) || ((w9cVar instanceof x9c) && ((x9c) w9cVar).saved_id == vocVar2.saved_id)) {
                            vocVar = vocVar2;
                        } else {
                            r5++;
                        }
                    }
                }
                ubfVar.a(vocVar);
                return;
            case 3:
                h7b h7bVar = (h7b) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                nbf nbfVar = (nbf) obj;
                TLObject tLObject2 = (TLObject) obj2;
                q7c q7cVar = (q7c) obj3;
                if (tL_error != null) {
                    nbfVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject2 instanceof shd) {
                    shd shdVar = (shd) tLObject2;
                    shdVar.invoice.recurring = true;
                    mk7.w1(h7bVar.a).o4(shdVar.users, false);
                    mVar = new m(shdVar, q7cVar, null);
                } else if (tLObject2 instanceof whd) {
                    mVar = new m((whd) tLObject2);
                }
                if (mVar == null) {
                    nbfVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                    return;
                }
                mVar.d1 = new bi6(nbfVar);
                e R = LaunchActivity.R();
                if (R != null) {
                    if (!nm.w1(R)) {
                        R.presentFragment(mVar);
                        return;
                    }
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    R.showAsSheet(mVar, ai0Var);
                    return;
                }
                return;
            case 4:
                List list = (List) obj4;
                nbf nbfVar2 = (nbf) obj;
                lbc lbcVar = (lbc) obj5;
                mtc mtcVar = (mtc) obj2;
                Activity activity = (Activity) obj3;
                if (list.isEmpty()) {
                    ug4.b("StarsController.buy queryProductDetails done: no products");
                    nm.h3(new r95(nbfVar2, (byte) 5));
                    return;
                }
                zy8 zy8Var = (zy8) list.get(0);
                wy8 a = zy8Var.a();
                if (a == null) {
                    ug4.b("StarsController.buy queryProductDetails done: no details");
                    nm.h3(new r95(nbfVar2, (byte) 6));
                    return;
                }
                lbcVar.currency = a.c;
                lbcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(mtcVar.currency)) * (a.b / 1000000.0d));
                ck0.h().c(zy8Var.c, new px(nbfVar2, (byte) 17));
                ck0.h().h = new r95(nbfVar2, (byte) 7);
                ug4.b("StarsController.buy launchBillingFlow");
                ck0 h = ck0.h();
                j5 a2 = j5.a(t9f.w0);
                gj2 gj2Var = new gj2((byte) 9, (boolean) r5);
                gj2Var.l0((zy8) list.get(0));
                h.k(activity, a2, lbcVar, Collections.singletonList(gj2Var.r()));
                return;
            case 5:
                meb mebVar = (meb) obj4;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject3 = (TLObject) obj3;
                TextView textView = (TextView) obj;
                mebVar.i2 = 0;
                String str3 = mebVar.h2;
                if (str3 == null || !str3.equals(str2)) {
                    return;
                }
                if (tL_error2 == null && mob.d(psbVar, tLObject3)) {
                    textView.setText(fj6.M0(2131748877, null));
                    ane.X(textView, yle.q6, mebVar.K0);
                    mebVar.j2 = true;
                    return;
                } else {
                    textView.setText(fj6.M0(2131748872, null));
                    ane.X(textView, yle.j7, mebVar.K0);
                    mebVar.j2 = false;
                    return;
                }
            case 6:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList6 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((f3e) obj5).emoticon;
                seb sebVar = ((reb) obj4).a;
                if (str4.equals(sebVar.V)) {
                    sebVar.S = 0;
                    if (tLObject4 instanceof ygd) {
                        ygd ygdVar = (ygd) tLObject4;
                        int size2 = arrayList6.size();
                        int size3 = ygdVar.stickers.size();
                        for (int i6 = 0; i6 < size3; i6++) {
                            TLRPC.Document document = ygdVar.stickers.get(i6);
                            if (longSparseArray.indexOfKey(document.id) < 0) {
                                arrayList6.add(document);
                            }
                        }
                        if (size2 != arrayList6.size()) {
                            sebVar.M.put(arrayList6, sebVar.V);
                            if (size2 == 0) {
                                sebVar.N.add(arrayList6);
                            }
                            sebVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                sjb sjbVar = (sjb) obj4;
                TLObject tLObject5 = (TLObject) obj2;
                abe abeVar = (abe) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                xjb xjbVar = sjbVar.d0;
                ((ze) obj5).dismiss();
                if (!(tLObject5 instanceof ljd)) {
                    if (tL_error3 != null) {
                        uy0 uy0Var = xjbVar.c;
                        int i7 = xjb.W1;
                        new v41(uy0Var, xjbVar.K0).g0(tL_error3, true);
                        return;
                    }
                    return;
                }
                u33[] u33VarArr = new u33[1];
                Context context = sjbVar.getContext();
                int i8 = xjb.W1;
                u33 u33Var = new u33(context, xjbVar.a, abeVar, (ljd) tLObject5, xjbVar.E1 ? null : new yn9(sjbVar, u33VarArr, (byte) 22), new y73());
                u33VarArr[0] = u33Var;
                u33Var.show();
                return;
            case 8:
                ipb ipbVar = (ipb) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                l2d l2dVar = (l2d) obj2;
                osb osbVar = (osb) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (mob.d(psbVar, tLObject6)) {
                        o41 I = v41.b0(T).I(R.raw.gift, fj6.M0(2131746389, null), fj6.M0(2131746388, null));
                        I.j = 5000;
                        I.j();
                        return;
                    }
                    if (l2dVar != null) {
                        int i9 = l2dVar.flags2;
                        if (osbVar == null) {
                            l2dVar.flags2 = i9 & (-33);
                        } else {
                            l2dVar.flags2 = i9 | 32;
                        }
                        l2dVar.birthday = osbVar;
                        cn7.c0(ipbVar.a).r2(l2dVar, false);
                    }
                    if (tL_error4 == null || (str = tL_error4.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                        eu2.v(null, 2131743294, v41.b0(T), R.raw.error, 36);
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ipbVar.b.getContext());
                    String M0 = fj6.M0(2131746385, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(2131746386, null);
                    h50.v(null, 2131747363, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                ((rqe) obj4).k((ViewGroup) obj5, (ule) obj2, (tn0) obj3, (flb) obj);
                return;
            case 10:
                rze rzeVar = (rze) obj4;
                mk7 mk7Var = (mk7) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                h16 h16Var = (h16) obj3;
                h16 h16Var2 = (h16) obj;
                yv1 yv1Var = rzeVar.s;
                if (!mk7Var.t2(rzeVar.f, tL_forumTopic.id, null)) {
                    h16Var.N(h16Var2);
                    return;
                }
                h16Var.v();
                dz7.n(rzeVar.e).G(rzeVar.f, tL_forumTopic.id, false);
                if (v41.a(yv1Var)) {
                    v41.z(yv1Var, 4, 0, rzeVar.h).j();
                    return;
                }
                return;
            case 11:
                x3f x3fVar = (x3f) obj4;
                dc7 dc7Var = (dc7) obj5;
                String str5 = (String) obj2;
                p31 p31Var = (p31) obj3;
                dc7Var.k.originalLanguage = str5;
                x3fVar.getMessagesStorage().e2(p31Var.a, dc7Var.k);
                x3fVar.U.remove(p31Var);
                ((wq2) obj).a(str5);
                return;
            case 12:
                ((WalletEngine2) obj4).lambda$emulateSendNFT$22((AtomicBoolean) obj5, (nbf) obj, (TL_wallet.walletTransaction) obj3, (String) obj2);
                return;
            case 13:
                ((WalletEngine2) obj4).lambda$prepareSend$52((pbf) obj5, (bfe) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                zyf zyfVar = (zyf) obj3;
                String str6 = (String) obj2;
                yv0 yv0Var = (yv0) obj;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                boolean z2 = z21.a;
                webView.onPause();
                webView.destroy();
                nm.F2(webView);
                nm.F2(zyfVar);
                try {
                    jSONObject = j0i.c(str6);
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
                yv0Var.a(jSONObject);
                return;
        }
    }

    public /* synthetic */ g6b(meb mebVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = mebVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public /* synthetic */ g6b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ g6b(List list, nbf nbfVar, lbc lbcVar, mtc mtcVar, Activity activity) {
        this.a = (byte) 4;
        this.b = list;
        this.f = nbfVar;
        this.c = lbcVar;
        this.d = mtcVar;
        this.e = activity;
    }

    public /* synthetic */ g6b(h7b h7bVar, TLRPC.TL_error tL_error, nbf nbfVar, TLObject tLObject, q7c q7cVar) {
        this.a = (byte) 3;
        this.b = h7bVar;
        this.c = tL_error;
        this.f = nbfVar;
        this.d = tLObject;
        this.e = q7cVar;
    }

    public /* synthetic */ g6b(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, nbf nbfVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = nbfVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public /* synthetic */ g6b(boolean[] zArr, WebView webView, zyf zyfVar, String str, yv0 yv0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = zyfVar;
        this.d = str;
        this.f = yv0Var;
    }
}
