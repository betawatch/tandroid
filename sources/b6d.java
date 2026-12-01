// default package

import android.util.Log;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b6d(Object obj, byte b) {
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
        z5d z5dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        byte b2 = 28;
        Object obj = this.b;
        switch (b) {
            case 0:
                c6d c6dVar = (c6d) obj;
                int i = c6dVar.a;
                long j = c6dVar.c;
                for (z5d z5dVar2 : d6d.a.values()) {
                    if (z5dVar2.b == i && !z5dVar2.k && z5dVar2.z != 0) {
                        if (j != 0) {
                            z5dVar = (z5dVar2.o && z5dVar2.n == j) ? z5dVar2 : null;
                        } else if (z5dVar2.l == c6dVar.b && z5dVar2.d > 0) {
                        }
                        if (z5dVar != null) {
                            d6d.F();
                            return;
                        }
                        int i2 = z5dVar.b;
                        if (j != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = fg7.s1(i2).o1(j);
                            getprofilewidgetpublicdata.hash = c6dVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = fg7.s1(i2).j1(z5dVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = z5dVar.d;
                            tL_messages_getWidgetPublicData2.hash = c6dVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        c6dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new ru9(c6dVar, b2));
                        return;
                    }
                }
                if (z5dVar != null) {
                }
                break;
            case 1:
                g6d g6dVar = (g6d) obj;
                synchronized (g6dVar.E.a) {
                    if (!g6dVar.n && g6dVar.e <= 0) {
                        if (g6dVar.E.r() <= 1) {
                            x xVar = g6dVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        g6dVar.E.o(g6dVar);
                        g6dVar.E.u();
                        return;
                    }
                    return;
                }
            case 2:
                w8d w8dVar = (w8d) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + w8dVar.a.getAction() + " finishing.");
                w8dVar.b.trySetResult(null);
                return;
            default:
                rda rdaVar = (rda) obj;
                ((ww9) rdaVar.d).f(new yxb(rdaVar, b2));
                return;
        }
    }
}
