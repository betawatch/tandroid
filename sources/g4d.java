// default package

import android.util.Log;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g4d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g4d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r1.l != false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bf  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        b6d b6dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                c4d c4dVar = (c4d) obj;
                gl.e3(new b4d(c4dVar.a, c4dVar.b, b2), 500L);
                return;
            case 1:
                e6d.s((b6d) obj);
                return;
            case 2:
                d6d d6dVar = (d6d) obj;
                int i = d6dVar.a;
                long j = d6dVar.c;
                for (b6d b6dVar2 : e6d.a.values()) {
                    if (b6dVar2.b == i && !b6dVar2.k && b6dVar2.z != 0) {
                        if (j != 0) {
                            b6dVar = (b6dVar2.o && b6dVar2.n == j) ? b6dVar2 : null;
                        } else if (b6dVar2.l == d6dVar.b && b6dVar2.d > 0) {
                        }
                        if (b6dVar != null) {
                            e6d.F();
                            return;
                        }
                        int i2 = b6dVar.b;
                        if (j != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = fg7.s1(i2).o1(j);
                            getprofilewidgetpublicdata.hash = d6dVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = fg7.s1(i2).j1(b6dVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = b6dVar.d;
                            tL_messages_getWidgetPublicData2.hash = d6dVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        d6dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new su9(d6dVar, (byte) 28));
                        return;
                    }
                }
                if (b6dVar != null) {
                }
                break;
            case 3:
                h6d h6dVar = (h6d) obj;
                synchronized (h6dVar.E.a) {
                    if (!h6dVar.n && h6dVar.e <= 0) {
                        if (h6dVar.E.r() <= 1) {
                            x xVar = h6dVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        h6dVar.E.o(h6dVar);
                        h6dVar.E.u();
                        return;
                    }
                    return;
                }
            case 4:
                x8d x8dVar = (x8d) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + x8dVar.a.getAction() + " finishing.");
                x8dVar.b.trySetResult(null);
                return;
            default:
                sda sdaVar = (sda) obj;
                ((xw9) sdaVar.d).f(new lyb(sdaVar, (byte) 27));
                return;
        }
    }
}
