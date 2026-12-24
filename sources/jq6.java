// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class jq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq6 b;

    public /* synthetic */ jq6(sq6 sq6Var, byte b) {
        this.a = b;
        this.b = sq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        sq6 sq6Var = this.b;
        switch (b) {
            case 0:
                sq6 sq6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = sq6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        rq6 rq6Var = new rq6();
                        rq6Var.a = queryFinalized.longValue(0);
                        rq6Var.b = queryFinalized.intValue(1);
                        rq6Var.c = queryFinalized.intValue(2);
                        rq6Var.d = queryFinalized.intValue(3);
                        rq6Var.f = queryFinalized.intValue(5);
                        rq6Var.e = sq6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            fi7 fi7Var = new fi7(sq6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            rq6Var.h = fi7Var;
                            et7.d(fi7Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(rq6Var);
                        boolean y = km3.y(rq6Var.a);
                        long j = rq6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-rq6Var.a));
                            }
                        } else if (km3.D(j) && !arrayList4.contains(Long.valueOf(rq6Var.a))) {
                            arrayList4.add(Long.valueOf(rq6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        sq6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    sq6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    cn.g3(new xi5((Object) sq6Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList, (byte) 13));
                    break;
                }
                break;
            case 1:
                sq6Var.M.clear();
                sq6Var.N.b();
                sq6.s();
                j38.e().k(j38.M4, new Object[0]);
                break;
            case 2:
                sq6Var.L = 0L;
                sq6Var.J.clear();
                sq6Var.a.b();
                sq6Var.b.clear();
                sq6Var.s = null;
                sq6Var.r(true);
                break;
            case 3:
                sq6Var.O = Boolean.FALSE;
                try {
                    ((nc5) sq6Var.Q).a.d();
                    sq6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                sq6 f = sq6.f(sq6Var.getAccountInstance().a);
                sq6Var.getNotificationCenter().a(f, 1);
                sq6Var.getNotificationCenter().a(f, 7);
                sq6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = sq6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    rq6 rq6Var2 = (rq6) arrayList6.get(i);
                    TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                    tLMethod_messages_editMessage.peer = sq6Var.getMessagesController().m1(rq6Var2.a);
                    tLMethod_messages_editMessage.id = rq6Var2.b;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    sq6Var.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new kq6(sq6Var, b2));
                }
                arrayList6.clear();
                sq6Var.a.b();
                sq6Var.l(null, 2);
                sq6Var.r(true);
                cn.g3(new jq6(sq6Var, b3));
                break;
            default:
                sq6Var.a(true);
                break;
        }
    }
}
