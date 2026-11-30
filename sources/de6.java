// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class de6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me6 b;

    public /* synthetic */ de6(me6 me6Var, byte b) {
        this.a = b;
        this.b = me6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        me6 me6Var = this.b;
        switch (b) {
            case 0:
                me6 me6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = me6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        le6 le6Var = new le6();
                        le6Var.a = queryFinalized.longValue(0);
                        le6Var.b = queryFinalized.intValue(1);
                        le6Var.c = queryFinalized.intValue(2);
                        le6Var.d = queryFinalized.intValue(3);
                        le6Var.f = queryFinalized.intValue(5);
                        le6Var.e = me6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            y57 y57Var = new y57(me6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            le6Var.h = y57Var;
                            rg7.d(y57Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(le6Var);
                        boolean y = fg3.y(le6Var.a);
                        long j = le6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-le6Var.a));
                            }
                        } else if (fg3.D(j) && !arrayList4.contains(Long.valueOf(le6Var.a))) {
                            arrayList4.add(Long.valueOf(le6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        me6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    me6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    gl.d3(new d75(me6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    break;
                }
                break;
            case 1:
                me6Var.J.clear();
                me6Var.K.b();
                me6.s();
                ep7.e().k(ep7.G4, new Object[0]);
                break;
            case 2:
                me6Var.I = 0L;
                me6Var.G.clear();
                me6Var.a.b();
                me6Var.b.clear();
                me6Var.s = null;
                me6Var.r(true);
                break;
            case 3:
                me6Var.L = Boolean.FALSE;
                try {
                    ((a9d) ((jj3) me6Var.N).b).d();
                    me6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                me6 f = me6.f(me6Var.getAccountInstance().a);
                me6Var.getNotificationCenter().a(f, 1);
                me6Var.getNotificationCenter().a(f, 7);
                me6Var.getNotificationCenter().a(f, 50);
                break;
            case 5:
                ArrayList arrayList6 = me6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    le6 le6Var2 = (le6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = me6Var.getMessagesController().j1(le6Var2.a);
                    tL_messages_editMessage.id = le6Var2.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    me6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new ee6(me6Var, b2));
                }
                arrayList6.clear();
                me6Var.a.b();
                me6Var.l(null, 2);
                me6Var.r(true);
                gl.d3(new de6(me6Var, b3));
                break;
            default:
                me6Var.a(true);
                break;
        }
    }
}
