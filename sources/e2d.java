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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e2d(Object obj, byte b) {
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
        p9d p9dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                f2d f2dVar = (f2d) obj;
                boolean z = f2dVar.h != -1;
                if (!z && !f2dVar.s) {
                    f2dVar.c = f2dVar.c();
                    f2dVar.d = 0.0f;
                }
                boolean z2 = z || f2dVar.s || f2dVar.e > 1.001f;
                sxc sxcVar = f2dVar.b;
                float f = f2dVar.c;
                float f2 = f2dVar.d;
                sxcVar.r = f;
                sxcVar.s = f2;
                sxcVar.w = z2;
                sxcVar.x = z2;
                return;
            case 1:
                k2d k2dVar = (k2d) obj;
                k2dVar.removeSelfFromStack();
                Runnable runnable = k2dVar.f;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 2:
                ((mj) obj).requestLayout();
                return;
            case 3:
                ((w3d) obj).Z();
                return;
            case 4:
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (k4d.a.matcher(str).matches()) {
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
                    mf4.g(th, true);
                    return;
                }
            case 5:
                ((WallpapersListActivity) obj).E0(false);
                return;
            case 6:
                ((j6d) obj).invalidateSelf();
                return;
            case 7:
                p6d p6dVar = (p6d) obj;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length += p6d.e0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length += p6d.e0(file4, null);
                }
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                bm.f3(new e40(p6dVar, length, file5.exists() ? p6d.e0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 8:
                ((p7d) ((kx5) ((jb) obj).b).b).w.c();
                return;
            case 9:
                ((l7d) obj).d(false, true);
                return;
            case 10:
                r7d r7dVar = (r7d) obj;
                bm.g3(new q7d(r7dVar.a, r7dVar.b, b2), 500L);
                return;
            case 11:
                s9d.s((p9d) obj);
                return;
            case 12:
                r9d r9dVar = (r9d) obj;
                int i = r9dVar.a;
                long j = r9dVar.c;
                for (p9d p9dVar2 : s9d.a.values()) {
                    if (p9dVar2.b == i && !p9dVar2.k && p9dVar2.z != 0) {
                        if (j != 0) {
                            p9dVar = (p9dVar2.o && p9dVar2.n == j) ? p9dVar2 : null;
                        } else if (p9dVar2.l == r9dVar.b && p9dVar2.d > 0) {
                        }
                        if (p9dVar != null) {
                            s9d.F();
                            return;
                        }
                        int i2 = p9dVar.b;
                        if (j != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = xi7.s1(i2).o1(j);
                            getprofilewidgetpublicdata.hash = r9dVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = xi7.s1(i2).j1(p9dVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = p9dVar.d;
                            tL_messages_getWidgetPublicData2.hash = r9dVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        r9dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new uu9(r9dVar, (byte) 29));
                        return;
                    }
                }
                if (p9dVar != null) {
                }
                break;
            case 13:
                v9d v9dVar = (v9d) obj;
                synchronized (v9dVar.E.a) {
                    if (!v9dVar.n && v9dVar.e <= 0) {
                        if (v9dVar.E.s() <= 1) {
                            x xVar = v9dVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        v9dVar.E.p(v9dVar);
                        v9dVar.E.w();
                        return;
                    }
                    return;
                }
            case 14:
                jcd jcdVar = (jcd) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + jcdVar.a.getAction() + " finishing.");
                jcdVar.b.trySetResult(null);
                return;
            default:
                t7d t7dVar = (t7d) obj;
                ((a0a) t7dVar.d).f(new j1c(t7dVar, (byte) 28));
                return;
        }
    }
}
