// default package

import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i2d(Object obj, byte b) {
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
        obd obdVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                l2d l2dVar = (l2d) obj;
                m2d m2dVar = l2dVar.a;
                if (m2dVar.e == l2dVar) {
                    m2dVar.n = false;
                    m2dVar.a();
                    return;
                }
                return;
            case 1:
                ((WalletEngine2) obj).lambda$close$56();
                return;
            case 2:
                d4d d4dVar = (d4d) obj;
                boolean z = d4dVar.h != -1;
                if (!z && !d4dVar.s) {
                    d4dVar.c = d4dVar.c();
                    d4dVar.d = 0.0f;
                }
                boolean z2 = z || d4dVar.s || d4dVar.e > 1.001f;
                pzc pzcVar = d4dVar.b;
                float f = d4dVar.c;
                float f2 = d4dVar.d;
                pzcVar.r = f;
                pzcVar.s = f2;
                pzcVar.w = z2;
                pzcVar.x = z2;
                return;
            case 3:
                i4d i4dVar = (i4d) obj;
                i4dVar.removeSelfFromStack();
                Runnable runnable = i4dVar.f;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                ((mj) obj).requestLayout();
                return;
            case 5:
                ((t5d) obj).a0();
                return;
            case 6:
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (h6d.a.matcher(str).matches()) {
                                new File(h, str).delete();
                            }
                        }
                    }
                    File file = new File(h, "rasterized/wallpaper");
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        for (File file2 : listFiles) {
                            file2.delete();
                        }
                    }
                    file.delete();
                    sharedPreferences.edit().putInt("wallpaperFilesCleanup", 1).apply();
                    return;
                } catch (Throwable th) {
                    cg4.g(th, true);
                    return;
                }
            case 7:
                ((WallpapersListActivity) obj).F0(false);
                return;
            case 8:
                ((h8d) obj).invalidateSelf();
                return;
            case 9:
                o8d o8dVar = (o8d) obj;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length += o8d.f0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length += o8d.f0(file4, null);
                }
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                bm.f3(new e40(o8dVar, length, file5.exists() ? o8d.f0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 10:
                ((o9d) ((jy5) ((jb) obj).b).b).w.c();
                return;
            case 11:
                ((k9d) obj).d(false, true);
                return;
            case 12:
                q9d q9dVar = (q9d) obj;
                bm.g3(new p9d(q9dVar.a, q9dVar.b, b2), 500L);
                return;
            case 13:
                rbd.s((obd) obj);
                return;
            case 14:
                qbd qbdVar = (qbd) obj;
                int i = qbdVar.a;
                long j = qbdVar.c;
                for (obd obdVar2 : rbd.a.values()) {
                    if (obdVar2.b == i && !obdVar2.k && obdVar2.z != 0) {
                        if (j != 0) {
                            obdVar = (obdVar2.o && obdVar2.n == j) ? obdVar2 : null;
                        } else if (obdVar2.l == qbdVar.b && obdVar2.d > 0) {
                        }
                        if (obdVar != null) {
                            rbd.F();
                            return;
                        }
                        int i2 = obdVar.b;
                        if (j != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = oj7.s1(i2).o1(j);
                            getprofilewidgetpublicdata.hash = qbdVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = oj7.s1(i2).j1(obdVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = obdVar.d;
                            tL_messages_getWidgetPublicData2.hash = qbdVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        qbdVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new xv9(qbdVar, (byte) 29));
                        return;
                    }
                }
                if (obdVar != null) {
                }
                break;
            case 15:
                ubd ubdVar = (ubd) obj;
                synchronized (ubdVar.E.a) {
                    if (!ubdVar.n && ubdVar.e <= 0) {
                        if (ubdVar.E.s() <= 1) {
                            x xVar = ubdVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        ubdVar.E.p(ubdVar);
                        ubdVar.E.w();
                        return;
                    }
                    return;
                }
            case 16:
                hed hedVar = (hed) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + hedVar.a.getAction() + " finishing.");
                hedVar.b.trySetResult(null);
                return;
            default:
                s9d s9dVar = (s9d) obj;
                ((d1a) s9dVar.d).f(new h3c(s9dVar, (byte) 28));
                return;
        }
    }
}
