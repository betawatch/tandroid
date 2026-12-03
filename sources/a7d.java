// default package

import android.util.Log;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class a7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a7d(Object obj, byte b) {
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
        y6d y6dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                b7d b7dVar = (b7d) obj;
                int i = b7dVar.a;
                long j = b7dVar.c;
                for (y6d y6dVar2 : c7d.a.values()) {
                    if (y6dVar2.b == i && !y6dVar2.k && y6dVar2.z != 0) {
                        if (j != 0) {
                            y6dVar = (y6dVar2.o && y6dVar2.n == j) ? y6dVar2 : null;
                        } else if (y6dVar2.l == b7dVar.b && y6dVar2.d > 0) {
                        }
                        if (y6dVar != null) {
                            c7d.F();
                            return;
                        }
                        int i2 = y6dVar.b;
                        if (j != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = zg7.s1(i2).o1(j);
                            getprofilewidgetpublicdata.hash = b7dVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = zg7.s1(i2).j1(y6dVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = y6dVar.d;
                            tL_messages_getWidgetPublicData2.hash = b7dVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        b7dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new iv9(b7dVar, (byte) 28));
                        return;
                    }
                }
                if (y6dVar != null) {
                }
                break;
            case 1:
                f7d f7dVar = (f7d) obj;
                synchronized (f7dVar.E.a) {
                    if (!f7dVar.n && f7dVar.e <= 0) {
                        if (f7dVar.E.r() <= 1) {
                            x xVar = f7dVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        f7dVar.E.o(f7dVar);
                        f7dVar.E.u();
                        return;
                    }
                    return;
                }
            case 2:
                w9d w9dVar = (w9d) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + w9dVar.a.getAction() + " finishing.");
                w9dVar.b.trySetResult(null);
                return;
            default:
                hea heaVar = (hea) obj;
                ((nx9) heaVar.d).f(new ezb(heaVar, (byte) 27));
                return;
        }
    }
}
