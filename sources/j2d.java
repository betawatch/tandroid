// default package

import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class j2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j2d(Object obj, byte b) {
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
        g9d g9dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        byte b2 = 29;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((lj) obj).requestLayout();
                return;
            case 1:
                ((m3d) obj).a0();
                return;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (a4d.a.matcher(str).matches()) {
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
                    lf4.g(th, true);
                    return;
                }
            case 3:
                ((WallpapersListActivity) obj).F0(false);
                return;
            case 4:
                ((z5d) obj).invalidateSelf();
                return;
            case 5:
                f6d f6dVar = (f6d) obj;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length += f6d.f0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length += f6d.f0(file4, null);
                }
                long j = length;
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                am.f3(new e40(f6dVar, j, file5.exists() ? f6d.f0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 6:
                ((g7d) ((ix5) ((ib) obj).b).b).w.c();
                return;
            case 7:
                ((c7d) obj).d(false, true);
                return;
            case 8:
                i7d i7dVar = (i7d) obj;
                am.g3(new h7d(i7dVar.a, i7dVar.b, b3), 500L);
                return;
            case 9:
                j9d.s((g9d) obj);
                return;
            case 10:
                i9d i9dVar = (i9d) obj;
                int i = i9dVar.a;
                long j2 = i9dVar.c;
                for (g9d g9dVar2 : j9d.a.values()) {
                    if (g9dVar2.b == i && !g9dVar2.k && g9dVar2.z != 0) {
                        if (j2 != 0) {
                            g9dVar = (g9dVar2.o && g9dVar2.n == j2) ? g9dVar2 : null;
                        } else if (g9dVar2.l == i9dVar.b && g9dVar2.d > 0) {
                        }
                        if (g9dVar != null) {
                            j9d.F();
                            return;
                        }
                        int i2 = g9dVar.b;
                        if (j2 != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = li7.s1(i2).o1(j2);
                            getprofilewidgetpublicdata.hash = i9dVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = li7.s1(i2).j1(g9dVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = g9dVar.d;
                            tL_messages_getWidgetPublicData2.hash = i9dVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        i9dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new lu9(i9dVar, b2));
                        return;
                    }
                }
                if (g9dVar != null) {
                }
                break;
            case 11:
                n9d n9dVar = (n9d) obj;
                synchronized (n9dVar.E.a) {
                    if (!n9dVar.n && n9dVar.e <= 0) {
                        if (n9dVar.E.s() <= 1) {
                            x xVar = n9dVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        n9dVar.E.p(n9dVar);
                        n9dVar.E.w();
                        return;
                    }
                    return;
                }
            case 12:
                bcd bcdVar = (bcd) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + bcdVar.a.getAction() + " finishing.");
                bcdVar.b.trySetResult(null);
                return;
            default:
                k7d k7dVar = (k7d) obj;
                ((rz9) k7dVar.d).f(new cyb(k7dVar, b2));
                return;
        }
    }
}
