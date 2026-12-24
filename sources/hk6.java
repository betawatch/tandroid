// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class hk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk6 b;

    public /* synthetic */ hk6(qk6 qk6Var, byte b) {
        this.a = b;
        this.b = qk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        qk6 qk6Var = this.b;
        switch (b) {
            case 0:
                qk6 qk6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = qk6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        pk6 pk6Var = new pk6();
                        pk6Var.a = queryFinalized.longValue(0);
                        pk6Var.b = queryFinalized.intValue(1);
                        pk6Var.c = queryFinalized.intValue(2);
                        pk6Var.d = queryFinalized.intValue(3);
                        pk6Var.f = queryFinalized.intValue(5);
                        pk6Var.e = qk6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            fc7 fc7Var = new fc7(qk6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            pk6Var.h = fc7Var;
                            en7.d(fc7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(pk6Var);
                        boolean y = qi3.y(pk6Var.a);
                        long j = pk6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-pk6Var.a));
                            }
                        } else if (qi3.D(j) && !arrayList4.contains(Long.valueOf(pk6Var.a))) {
                            arrayList4.add(Long.valueOf(pk6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        qk6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    qk6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    bm.g3(new hd5((Object) qk6Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList, (byte) 13));
                    break;
                }
                break;
            case 1:
                qk6Var.J.clear();
                qk6Var.K.b();
                qk6.s();
                xw7.e().k(xw7.L4, new Object[0]);
                break;
            case 2:
                qk6Var.I = 0L;
                qk6Var.G.clear();
                qk6Var.a.b();
                qk6Var.b.clear();
                qk6Var.s = null;
                qk6Var.r(true);
                break;
            case 3:
                qk6Var.L = Boolean.FALSE;
                try {
                    ((qkd) ((gm3) qk6Var.N).b).e();
                    qk6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                qk6 f = qk6.f(qk6Var.getAccountInstance().a);
                qk6Var.getNotificationCenter().a(f, 1);
                qk6Var.getNotificationCenter().a(f, 7);
                qk6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = qk6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    pk6 pk6Var2 = (pk6) arrayList6.get(i);
                    TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                    tLMethod_messages_editMessage.peer = qk6Var.getMessagesController().l1(pk6Var2.a);
                    tLMethod_messages_editMessage.id = pk6Var2.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    qk6Var.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new ik6(qk6Var, b2));
                }
                arrayList6.clear();
                qk6Var.a.b();
                qk6Var.l(null, 2);
                qk6Var.r(true);
                bm.g3(new hk6(qk6Var, b3));
                break;
            default:
                qk6Var.a(true);
                break;
        }
    }
}
