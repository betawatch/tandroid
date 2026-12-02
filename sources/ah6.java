// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ah6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh6 b;

    public /* synthetic */ ah6(jh6 jh6Var, byte b) {
        this.a = b;
        this.b = jh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                jh6 jh6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = jh6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ih6 ih6Var = new ih6();
                        ih6Var.a = queryFinalized.longValue(0);
                        ih6Var.b = queryFinalized.intValue(1);
                        ih6Var.c = queryFinalized.intValue(2);
                        ih6Var.d = queryFinalized.intValue(3);
                        ih6Var.f = queryFinalized.intValue(5);
                        ih6Var.e = jh6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            t87 t87Var = new t87(jh6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            ih6Var.h = t87Var;
                            pj7.d(t87Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(ih6Var);
                        boolean y = uh3.y(ih6Var.a);
                        long j = ih6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-ih6Var.a));
                            }
                        } else if (uh3.D(j) && !arrayList4.contains(Long.valueOf(ih6Var.a))) {
                            arrayList4.add(Long.valueOf(ih6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        jh6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    jh6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    ol.d3(new z95(jh6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    break;
                }
                break;
            case 1:
                jh6Var.J.clear();
                jh6Var.K.b();
                jh6.s();
                es7.e().k(es7.G4, new Object[0]);
                break;
            case 2:
                jh6Var.I = 0L;
                jh6Var.G.clear();
                jh6Var.a.b();
                jh6Var.b.clear();
                jh6Var.s = null;
                jh6Var.r(true);
                break;
            case 3:
                jh6Var.L = Boolean.FALSE;
                try {
                    ((vcd) ((gj4) jh6Var.N).b).d();
                    jh6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                jh6 f = jh6.f(jh6Var.getAccountInstance().a);
                jh6Var.getNotificationCenter().a(f, 1);
                jh6Var.getNotificationCenter().a(f, 7);
                jh6Var.getNotificationCenter().a(f, 50);
                break;
            case 5:
                ArrayList arrayList6 = jh6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    ih6 ih6Var2 = (ih6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = jh6Var.getMessagesController().j1(ih6Var2.a);
                    tL_messages_editMessage.id = ih6Var2.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    jh6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new bh6(jh6Var, b2));
                }
                arrayList6.clear();
                jh6Var.a.b();
                jh6Var.l(null, 2);
                jh6Var.r(true);
                ol.d3(new ah6(jh6Var, b3));
                break;
            default:
                jh6Var.a(true);
                break;
        }
    }
}
