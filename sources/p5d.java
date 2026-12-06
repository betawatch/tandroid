// default package

import android.util.Log;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class p5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p5d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        if (r0.l != false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        w8d w8dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((q5d) obj).invalidateSelf();
                return;
            case 1:
                w5d w5dVar = (w5d) obj;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length += databasePath2.length();
                }
                File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file.exists()) {
                    length += w5d.e0(file, Boolean.FALSE);
                }
                File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file2.exists()) {
                    length += w5d.e0(file2, null);
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                ul.e3(new z30(w5dVar, length, file3.exists() ? w5d.e0(file3, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 2:
                ((v6d) ((fw5) ((ib) obj).b).b).w.c();
                return;
            case 3:
                ((r6d) obj).d(false, true);
                return;
            case 4:
                x6d x6dVar = (x6d) obj;
                ul.f3(new w6d(x6dVar.a, x6dVar.b, b2), 500L);
                return;
            case 5:
                z8d.s((w8d) obj);
                return;
            case 6:
                y8d y8dVar = (y8d) obj;
                int i = y8dVar.a;
                long j = y8dVar.c;
                for (w8d w8dVar2 : z8d.a.values()) {
                    if (w8dVar2.b == i && !w8dVar2.k && w8dVar2.z != 0) {
                        if (j != 0) {
                            w8dVar = (w8dVar2.o && w8dVar2.n == j) ? w8dVar2 : null;
                        } else if (w8dVar2.l == y8dVar.b && w8dVar2.d > 0) {
                        }
                        if (w8dVar != null) {
                            z8d.F();
                            return;
                        }
                        int i2 = w8dVar.b;
                        if (j != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = qh7.s1(i2).o1(j);
                            getprofilewidgetpublicdata.hash = y8dVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = qh7.s1(i2).j1(w8dVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = w8dVar.d;
                            tL_messages_getWidgetPublicData2.hash = y8dVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        y8dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new yt9(y8dVar, (byte) 29));
                        return;
                    }
                }
                if (w8dVar != null) {
                }
                break;
            case 7:
                c9d c9dVar = (c9d) obj;
                synchronized (c9dVar.E.a) {
                    if (!c9dVar.n && c9dVar.e <= 0) {
                        if (c9dVar.E.s() <= 1) {
                            x xVar = c9dVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        c9dVar.E.p(c9dVar);
                        c9dVar.E.w();
                        return;
                    }
                    return;
                }
            case 8:
                qbd qbdVar = (qbd) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + qbdVar.a.getAction() + " finishing.");
                qbdVar.b.trySetResult(null);
                return;
            default:
                zfa zfaVar = (zfa) obj;
                ((fz9) zfaVar.d).f(new a1c(zfaVar, (byte) 27));
                return;
        }
    }
}
