// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class qj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj6 b;

    public /* synthetic */ qj6(zj6 zj6Var, byte b) {
        this.a = b;
        this.b = zj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        zj6 zj6Var = this.b;
        switch (b) {
            case 0:
                zj6 zj6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = zj6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        yj6 yj6Var = new yj6();
                        yj6Var.a = queryFinalized.longValue(0);
                        yj6Var.b = queryFinalized.intValue(1);
                        yj6Var.c = queryFinalized.intValue(2);
                        yj6Var.d = queryFinalized.intValue(3);
                        yj6Var.f = queryFinalized.intValue(5);
                        yj6Var.e = zj6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            xa7 xa7Var = new xa7(zj6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            yj6Var.h = xa7Var;
                            wl7.d(xa7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(yj6Var);
                        boolean y = ri3.y(yj6Var.a);
                        long j = yj6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-yj6Var.a));
                            }
                        } else if (ri3.D(j) && !arrayList4.contains(Long.valueOf(yj6Var.a))) {
                            arrayList4.add(Long.valueOf(yj6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        zj6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    zj6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    bm.f3(new eb5(zj6Var2, arrayList2, arrayList3, arrayList, (byte) 15));
                    break;
                }
                break;
            case 1:
                zj6Var.J.clear();
                zj6Var.K.b();
                zj6.s();
                ov7.e().k(ov7.I4, new Object[0]);
                break;
            case 2:
                zj6Var.I = 0L;
                zj6Var.G.clear();
                zj6Var.a.b();
                zj6Var.b.clear();
                zj6Var.s = null;
                zj6Var.r(true);
                break;
            case 3:
                zj6Var.L = Boolean.FALSE;
                try {
                    ((tgd) ((vl4) zj6Var.N).b).g();
                    zj6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                zj6 f = zj6.f(zj6Var.getAccountInstance().a);
                zj6Var.getNotificationCenter().a(f, 1);
                zj6Var.getNotificationCenter().a(f, 7);
                zj6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = zj6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    yj6 yj6Var2 = (yj6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = zj6Var.getMessagesController().j1(yj6Var2.a);
                    tL_messages_editMessage.id = yj6Var2.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    zj6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new rj6(zj6Var, b2));
                }
                arrayList6.clear();
                zj6Var.a.b();
                zj6Var.l(null, 2);
                zj6Var.r(true);
                bm.f3(new qj6(zj6Var, b3));
                break;
            default:
                zj6Var.a(true);
                break;
        }
    }
}
