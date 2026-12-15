// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class sj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk6 b;

    public /* synthetic */ sj6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                bk6 bk6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = bk6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ak6 ak6Var = new ak6();
                        ak6Var.a = queryFinalized.longValue(0);
                        ak6Var.b = queryFinalized.intValue(1);
                        ak6Var.c = queryFinalized.intValue(2);
                        ak6Var.d = queryFinalized.intValue(3);
                        ak6Var.f = queryFinalized.intValue(5);
                        ak6Var.e = bk6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            ab7 ab7Var = new ab7(bk6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            ak6Var.h = ab7Var;
                            zl7.d(ab7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(ak6Var);
                        boolean y = si3.y(ak6Var.a);
                        long j = ak6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-ak6Var.a));
                            }
                        } else if (si3.D(j) && !arrayList4.contains(Long.valueOf(ak6Var.a))) {
                            arrayList4.add(Long.valueOf(ak6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        bk6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    bk6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    bm.f3(new gb5(bk6Var2, arrayList2, arrayList3, arrayList, (byte) 15));
                    break;
                }
                break;
            case 1:
                bk6Var.J.clear();
                bk6Var.K.b();
                bk6.s();
                rv7.e().k(rv7.I4, new Object[0]);
                break;
            case 2:
                bk6Var.I = 0L;
                bk6Var.G.clear();
                bk6Var.a.b();
                bk6Var.b.clear();
                bk6Var.s = null;
                bk6Var.r(true);
                break;
            case 3:
                bk6Var.L = Boolean.FALSE;
                try {
                    ((chd) ((xl4) bk6Var.N).b).g();
                    bk6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                bk6 f = bk6.f(bk6Var.getAccountInstance().a);
                bk6Var.getNotificationCenter().a(f, 1);
                bk6Var.getNotificationCenter().a(f, 7);
                bk6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = bk6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    ak6 ak6Var2 = (ak6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = bk6Var.getMessagesController().j1(ak6Var2.a);
                    tL_messages_editMessage.id = ak6Var2.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    bk6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new tj6(bk6Var, b2));
                }
                arrayList6.clear();
                bk6Var.a.b();
                bk6Var.l(null, 2);
                bk6Var.r(true);
                bm.f3(new sj6(bk6Var, b3));
                break;
            default:
                bk6Var.a(true);
                break;
        }
    }
}
