// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class gg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg6 b;

    public /* synthetic */ gg6(pg6 pg6Var, byte b) {
        this.a = b;
        this.b = pg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                pg6 pg6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = pg6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        og6 og6Var = new og6();
                        og6Var.a = queryFinalized.longValue(0);
                        og6Var.b = queryFinalized.intValue(1);
                        og6Var.c = queryFinalized.intValue(2);
                        og6Var.d = queryFinalized.intValue(3);
                        og6Var.f = queryFinalized.intValue(5);
                        og6Var.e = pg6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            a87 a87Var = new a87(pg6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            og6Var.h = a87Var;
                            vi7.d(a87Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(og6Var);
                        boolean y = bh3.y(og6Var.a);
                        long j = og6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-og6Var.a));
                            }
                        } else if (bh3.D(j) && !arrayList4.contains(Long.valueOf(og6Var.a))) {
                            arrayList4.add(Long.valueOf(og6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        pg6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    pg6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    gl.d3(new f95(pg6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    break;
                }
                break;
            case 1:
                pg6Var.J.clear();
                pg6Var.K.b();
                pg6.s();
                nr7.e().k(nr7.G4, new Object[0]);
                break;
            case 2:
                pg6Var.I = 0L;
                pg6Var.G.clear();
                pg6Var.a.b();
                pg6Var.b.clear();
                pg6Var.s = null;
                pg6Var.r(true);
                break;
            case 3:
                pg6Var.L = Boolean.FALSE;
                try {
                    ((vbd) ((mi4) pg6Var.N).b).d();
                    pg6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                pg6 f = pg6.f(pg6Var.getAccountInstance().a);
                pg6Var.getNotificationCenter().a(f, 1);
                pg6Var.getNotificationCenter().a(f, 7);
                pg6Var.getNotificationCenter().a(f, 50);
                break;
            case 5:
                ArrayList arrayList6 = pg6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    og6 og6Var2 = (og6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = pg6Var.getMessagesController().j1(og6Var2.a);
                    tL_messages_editMessage.id = og6Var2.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    pg6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new hg6(pg6Var, b2));
                }
                arrayList6.clear();
                pg6Var.a.b();
                pg6Var.l(null, 2);
                pg6Var.r(true);
                gl.d3(new gg6(pg6Var, b3));
                break;
            default:
                pg6Var.a(true);
                break;
        }
    }
}
