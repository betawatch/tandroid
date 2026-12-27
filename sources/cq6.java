// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class cq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq6 b;

    public /* synthetic */ cq6(lq6 lq6Var, byte b) {
        this.a = b;
        this.b = lq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                lq6 lq6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = lq6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        kq6 kq6Var = new kq6();
                        kq6Var.a = queryFinalized.longValue(0);
                        kq6Var.b = queryFinalized.intValue(1);
                        kq6Var.c = queryFinalized.intValue(2);
                        kq6Var.d = queryFinalized.intValue(3);
                        kq6Var.f = queryFinalized.intValue(5);
                        kq6Var.e = lq6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            vh7 vh7Var = new vh7(lq6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            kq6Var.h = vh7Var;
                            at7.d(vh7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(kq6Var);
                        boolean y = dm3.y(kq6Var.a);
                        long j = kq6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-kq6Var.a));
                            }
                        } else if (dm3.D(j) && !arrayList4.contains(Long.valueOf(kq6Var.a))) {
                            arrayList4.add(Long.valueOf(kq6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        lq6Var2.getMessagesStorage().S(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    lq6Var2.getMessagesStorage().n0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    an.h3(new oi5((Object) lq6Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList, (byte) 13));
                    break;
                }
                break;
            case 1:
                lq6Var.M.clear();
                lq6Var.N.b();
                lq6.s();
                e38.e().k(e38.M4, new Object[0]);
                break;
            case 2:
                lq6Var.L = 0L;
                lq6Var.J.clear();
                lq6Var.a.b();
                lq6Var.b.clear();
                lq6Var.s = null;
                lq6Var.r(true);
                break;
            case 3:
                lq6Var.O = Boolean.FALSE;
                try {
                    ((mdf) ((hk3) lq6Var.Q).b).d();
                    lq6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                lq6 f = lq6.f(lq6Var.getAccountInstance().a);
                lq6Var.getNotificationCenter().a(f, 1);
                lq6Var.getNotificationCenter().a(f, 7);
                lq6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = lq6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    kq6 kq6Var2 = (kq6) arrayList6.get(i);
                    a5d a5dVar = new a5d();
                    a5dVar.peer = lq6Var.getMessagesController().n1(kq6Var2.a);
                    a5dVar.id = kq6Var2.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    a5dVar.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    lq6Var.getConnectionsManager().sendRequest(a5dVar, new dq6(lq6Var, b2));
                }
                arrayList6.clear();
                lq6Var.a.b();
                lq6Var.l(null, 2);
                lq6Var.r(true);
                an.h3(new cq6(lq6Var, b3));
                break;
            default:
                lq6Var.a(true);
                break;
        }
    }
}
