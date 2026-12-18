// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ap6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp6 b;

    public /* synthetic */ ap6(jp6 jp6Var, byte b) {
        this.a = b;
        this.b = jp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                jp6 jp6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = jp6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ip6 ip6Var = new ip6();
                        ip6Var.a = queryFinalized.longValue(0);
                        ip6Var.b = queryFinalized.intValue(1);
                        ip6Var.c = queryFinalized.intValue(2);
                        ip6Var.d = queryFinalized.intValue(3);
                        ip6Var.f = queryFinalized.intValue(5);
                        ip6Var.e = jp6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            ug7 ug7Var = new ug7(jp6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            ip6Var.h = ug7Var;
                            sr7.d(ug7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(ip6Var);
                        boolean y = gl3.y(ip6Var.a);
                        long j = ip6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-ip6Var.a));
                            }
                        } else if (gl3.D(j) && !arrayList4.contains(Long.valueOf(ip6Var.a))) {
                            arrayList4.add(Long.valueOf(ip6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        jp6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    jp6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    cm.f3(new yf5(jp6Var2, arrayList2, arrayList3, arrayList, (byte) 15));
                    break;
                }
                break;
            case 1:
                jp6Var.M.clear();
                jp6Var.N.b();
                jp6.s();
                v18.e().k(v18.I4, new Object[0]);
                break;
            case 2:
                jp6Var.L = 0L;
                jp6Var.J.clear();
                jp6Var.a.b();
                jp6Var.b.clear();
                jp6Var.s = null;
                jp6Var.r(true);
                break;
            case 3:
                jp6Var.O = Boolean.FALSE;
                try {
                    ((trd) ((kn4) jp6Var.Q).a).d();
                    jp6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                jp6 f = jp6.f(jp6Var.getAccountInstance().a);
                jp6Var.getNotificationCenter().a(f, 1);
                jp6Var.getNotificationCenter().a(f, 7);
                jp6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = jp6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    ip6 ip6Var2 = (ip6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = jp6Var.getMessagesController().j1(ip6Var2.a);
                    tL_messages_editMessage.id = ip6Var2.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    jp6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new bp6(jp6Var, b2));
                }
                arrayList6.clear();
                jp6Var.a.b();
                jp6Var.l(null, 2);
                jp6Var.r(true);
                cm.f3(new ap6(jp6Var, b3));
                break;
            default:
                jp6Var.a(true);
                break;
        }
    }
}
