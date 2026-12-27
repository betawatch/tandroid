// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class aq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq6 b;

    public /* synthetic */ aq6(jq6 jq6Var, byte b) {
        this.a = b;
        this.b = jq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        jq6 jq6Var = this.b;
        switch (b) {
            case 0:
                jq6 jq6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = jq6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        iq6 iq6Var = new iq6();
                        iq6Var.a = queryFinalized.longValue(0);
                        iq6Var.b = queryFinalized.intValue(1);
                        iq6Var.c = queryFinalized.intValue(2);
                        iq6Var.d = queryFinalized.intValue(3);
                        iq6Var.f = queryFinalized.intValue(5);
                        iq6Var.e = jq6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            hh7 hh7Var = new hh7(jq6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            iq6Var.h = hh7Var;
                            ms7.d(hh7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(iq6Var);
                        boolean y = cm3.y(iq6Var.a);
                        long j = iq6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-iq6Var.a));
                            }
                        } else if (cm3.D(j) && !arrayList4.contains(Long.valueOf(iq6Var.a))) {
                            arrayList4.add(Long.valueOf(iq6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        jq6Var2.getMessagesStorage().S(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    jq6Var2.getMessagesStorage().n0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    an.h3(new mi5((Object) jq6Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList, (byte) 13));
                    break;
                }
                break;
            case 1:
                jq6Var.M.clear();
                jq6Var.N.b();
                jq6.s();
                q28.e().k(q28.M4, new Object[0]);
                break;
            case 2:
                jq6Var.L = 0L;
                jq6Var.J.clear();
                jq6Var.a.b();
                jq6Var.b.clear();
                jq6Var.s = null;
                jq6Var.r(true);
                break;
            case 3:
                jq6Var.O = Boolean.FALSE;
                try {
                    ((xbf) ((gk3) jq6Var.Q).b).d();
                    jq6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                jq6 f = jq6.f(jq6Var.getAccountInstance().a);
                jq6Var.getNotificationCenter().a(f, 1);
                jq6Var.getNotificationCenter().a(f, 7);
                jq6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = jq6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    iq6 iq6Var2 = (iq6) arrayList6.get(i);
                    s3d s3dVar = new s3d();
                    s3dVar.peer = jq6Var.getMessagesController().n1(iq6Var2.a);
                    s3dVar.id = iq6Var2.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    s3dVar.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    jq6Var.getConnectionsManager().sendRequest(s3dVar, new bq6(jq6Var, b2));
                }
                arrayList6.clear();
                jq6Var.a.b();
                jq6Var.l(null, 2);
                jq6Var.r(true);
                an.h3(new aq6(jq6Var, b3));
                break;
            default:
                jq6Var.a(true);
                break;
        }
    }
}
