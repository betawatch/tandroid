// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck6 b;

    public /* synthetic */ tj6(ck6 ck6Var, byte b) {
        this.a = b;
        this.b = ck6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                ck6 ck6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = ck6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        bk6 bk6Var = new bk6();
                        bk6Var.a = queryFinalized.longValue(0);
                        bk6Var.b = queryFinalized.intValue(1);
                        bk6Var.c = queryFinalized.intValue(2);
                        bk6Var.d = queryFinalized.intValue(3);
                        bk6Var.f = queryFinalized.intValue(5);
                        bk6Var.e = ck6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            bb7 bb7Var = new bb7(ck6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            bk6Var.h = bb7Var;
                            am7.d(bb7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(bk6Var);
                        boolean y = si3.y(bk6Var.a);
                        long j = bk6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-bk6Var.a));
                            }
                        } else if (si3.D(j) && !arrayList4.contains(Long.valueOf(bk6Var.a))) {
                            arrayList4.add(Long.valueOf(bk6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        ck6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    ck6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    bm.f3(new hb5(ck6Var2, arrayList2, arrayList3, arrayList, (byte) 15));
                    break;
                }
                break;
            case 1:
                ck6Var.J.clear();
                ck6Var.K.b();
                ck6.s();
                sv7.e().k(sv7.I4, new Object[0]);
                break;
            case 2:
                ck6Var.I = 0L;
                ck6Var.G.clear();
                ck6Var.a.b();
                ck6Var.b.clear();
                ck6Var.s = null;
                ck6Var.r(true);
                break;
            case 3:
                ck6Var.L = Boolean.FALSE;
                try {
                    ((ehd) ((yl4) ck6Var.N).b).g();
                    ck6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                ck6 f = ck6.f(ck6Var.getAccountInstance().a);
                ck6Var.getNotificationCenter().a(f, 1);
                ck6Var.getNotificationCenter().a(f, 7);
                ck6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = ck6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    bk6 bk6Var2 = (bk6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = ck6Var.getMessagesController().j1(bk6Var2.a);
                    tL_messages_editMessage.id = bk6Var2.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    ck6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new uj6(ck6Var, b2));
                }
                arrayList6.clear();
                ck6Var.a.b();
                ck6Var.l(null, 2);
                ck6Var.r(true);
                bm.f3(new tj6(ck6Var, b3));
                break;
            default:
                ck6Var.a(true);
                break;
        }
    }
}
