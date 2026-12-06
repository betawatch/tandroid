// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class qh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh6 b;

    public /* synthetic */ qh6(zh6 zh6Var, byte b) {
        this.a = b;
        this.b = zh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        zh6 zh6Var = this.b;
        switch (b) {
            case 0:
                zh6 zh6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = zh6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        yh6 yh6Var = new yh6();
                        yh6Var.a = queryFinalized.longValue(0);
                        yh6Var.b = queryFinalized.intValue(1);
                        yh6Var.c = queryFinalized.intValue(2);
                        yh6Var.d = queryFinalized.intValue(3);
                        yh6Var.f = queryFinalized.intValue(5);
                        yh6Var.e = zh6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            k97 k97Var = new k97(zh6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            yh6Var.h = k97Var;
                            gk7.d(k97Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(yh6Var);
                        boolean y = ai3.y(yh6Var.a);
                        long j = yh6Var.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-yh6Var.a));
                            }
                        } else if (ai3.D(j) && !arrayList4.contains(Long.valueOf(yh6Var.a))) {
                            arrayList4.add(Long.valueOf(yh6Var.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        zh6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    zh6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    if4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    ul.e3(new oa5(zh6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    break;
                }
                break;
            case 1:
                zh6Var.J.clear();
                zh6Var.K.b();
                zh6.s();
                yt7.e().k(yt7.I4, new Object[0]);
                break;
            case 2:
                zh6Var.I = 0L;
                zh6Var.G.clear();
                zh6Var.a.b();
                zh6Var.b.clear();
                zh6Var.s = null;
                zh6Var.r(true);
                break;
            case 3:
                zh6Var.L = Boolean.FALSE;
                try {
                    ((ped) ((xu4) zh6Var.N).b).d();
                    zh6Var.p();
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                zh6 f = zh6.f(zh6Var.getAccountInstance().a);
                zh6Var.getNotificationCenter().a(f, 1);
                zh6Var.getNotificationCenter().a(f, 7);
                zh6Var.getNotificationCenter().a(f, 52);
                break;
            case 5:
                ArrayList arrayList6 = zh6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    yh6 yh6Var2 = (yh6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = zh6Var.getMessagesController().j1(yh6Var2.a);
                    tL_messages_editMessage.id = yh6Var2.b;
                    tL_messages_editMessage.flags |= TLObject.FLAG_14;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    zh6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new rh6(zh6Var, b2));
                }
                arrayList6.clear();
                zh6Var.a.b();
                zh6Var.l(null, 2);
                zh6Var.r(true);
                ul.e3(new qh6(zh6Var, b3));
                break;
            default:
                zh6Var.a(true);
                break;
        }
    }
}
