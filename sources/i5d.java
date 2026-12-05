// default package

import android.util.Log;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i5d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r0.l != false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c1  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        q8d q8dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((j5d) obj).invalidateSelf();
                return;
            case 1:
                p5d p5dVar = (p5d) obj;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length += databasePath2.length();
                }
                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file.exists()) {
                    length += p5d.e0(file, Boolean.FALSE);
                }
                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file2.exists()) {
                    length += p5d.e0(file2, null);
                }
                long j = length;
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                pl.e3(new u30(p5dVar, j, file3.exists() ? p5d.e0(file3, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 2:
                ((o6d) ((aw5) ((gb) obj).b).b).w.c();
                return;
            case 3:
                ((k6d) obj).d(false, true);
                return;
            case 4:
                q6d q6dVar = (q6d) obj;
                pl.f3(new p6d(q6dVar.a, q6dVar.b, b3), 500L);
                return;
            case 5:
                t8d.s((q8d) obj);
                return;
            case 6:
                s8d s8dVar = (s8d) obj;
                int i = s8dVar.a;
                long j2 = s8dVar.c;
                for (q8d q8dVar2 : t8d.a.values()) {
                    if (q8dVar2.b == i && !q8dVar2.k && q8dVar2.z != 0) {
                        if (j2 != 0) {
                            q8dVar = (q8dVar2.o && q8dVar2.n == j2) ? q8dVar2 : null;
                        } else if (q8dVar2.l == s8dVar.b && q8dVar2.d > 0) {
                        }
                        if (q8dVar != null) {
                            t8d.F();
                            return;
                        }
                        int i2 = q8dVar.b;
                        if (j2 != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = kh7.s1(i2).o1(j2);
                            getprofilewidgetpublicdata.hash = s8dVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = kh7.s1(i2).j1(q8dVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = q8dVar.d;
                            tL_messages_getWidgetPublicData2.hash = s8dVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        s8dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new o8d(s8dVar, b2));
                        return;
                    }
                }
                if (q8dVar != null) {
                }
                break;
            case 7:
                w8d w8dVar = (w8d) obj;
                synchronized (w8dVar.E.a) {
                    if (!w8dVar.n && w8dVar.e <= 0) {
                        if (w8dVar.E.s() <= 1) {
                            x xVar = w8dVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        w8dVar.E.p(w8dVar);
                        w8dVar.E.w();
                        return;
                    }
                    return;
                }
            case 8:
                kbd kbdVar = (kbd) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + kbdVar.a.getAction() + " finishing.");
                kbdVar.b.trySetResult(null);
                return;
            default:
                ofa ofaVar = (ofa) obj;
                ((uy9) ofaVar.d).f(new t0c(ofaVar, (byte) 27));
                return;
        }
    }
}
