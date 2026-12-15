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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q2d(Object obj, byte b) {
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
        bbd bbdVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WalletEngine2) obj).lambda$close$56();
                return;
            case 1:
                p3d p3dVar = (p3d) obj;
                boolean z = p3dVar.h != -1;
                if (!z && !p3dVar.s) {
                    p3dVar.c = p3dVar.c();
                    p3dVar.d = 0.0f;
                }
                boolean z2 = z || p3dVar.s || p3dVar.e > 1.001f;
                czc czcVar = p3dVar.b;
                float f = p3dVar.c;
                float f2 = p3dVar.d;
                czcVar.r = f;
                czcVar.s = f2;
                czcVar.w = z2;
                czcVar.x = z2;
                return;
            case 2:
                u3d u3dVar = (u3d) obj;
                u3dVar.removeSelfFromStack();
                Runnable runnable = u3dVar.f;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                ((mj) obj).requestLayout();
                return;
            case 4:
                ((f5d) obj).a0();
                return;
            case 5:
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (t5d.a.matcher(str).matches()) {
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
                    zf4.g(th, true);
                    return;
                }
            case 6:
                ((WallpapersListActivity) obj).F0(false);
                return;
            case 7:
                ((t7d) obj).invalidateSelf();
                return;
            case 8:
                a8d a8dVar = (a8d) obj;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length += a8d.f0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length += a8d.f0(file4, null);
                }
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                bm.f3(new e40(a8dVar, length, file5.exists() ? a8d.f0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 9:
                ((b9d) ((ey5) ((jb) obj).b).b).w.c();
                return;
            case 10:
                ((x8d) obj).d(false, true);
                return;
            case 11:
                d9d d9dVar = (d9d) obj;
                bm.g3(new c9d(d9dVar.a, d9dVar.b, b2), 500L);
                return;
            case 12:
                ebd.s((bbd) obj);
                return;
            case 13:
                dbd dbdVar = (dbd) obj;
                int i = dbdVar.a;
                long j = dbdVar.c;
                for (bbd bbdVar2 : ebd.a.values()) {
                    if (bbdVar2.b == i && !bbdVar2.k && bbdVar2.z != 0) {
                        if (j != 0) {
                            bbdVar = (bbdVar2.o && bbdVar2.n == j) ? bbdVar2 : null;
                        } else if (bbdVar2.l == dbdVar.b && bbdVar2.d > 0) {
                        }
                        if (bbdVar != null) {
                            ebd.F();
                            return;
                        }
                        int i2 = bbdVar.b;
                        if (j != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = ij7.s1(i2).o1(j);
                            getprofilewidgetpublicdata.hash = dbdVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = ij7.s1(i2).j1(bbdVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = bbdVar.d;
                            tL_messages_getWidgetPublicData2.hash = dbdVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        dbdVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new rv9(dbdVar, (byte) 29));
                        return;
                    }
                }
                if (bbdVar != null) {
                }
                break;
            case 14:
                hbd hbdVar = (hbd) obj;
                synchronized (hbdVar.E.a) {
                    if (!hbdVar.n && hbdVar.e <= 0) {
                        if (hbdVar.E.s() <= 1) {
                            x xVar = hbdVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        hbdVar.E.p(hbdVar);
                        hbdVar.E.w();
                        return;
                    }
                    return;
                }
            case 15:
                udd uddVar = (udd) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + uddVar.a.getAction() + " finishing.");
                uddVar.b.trySetResult(null);
                return;
            default:
                f9d f9dVar = (f9d) obj;
                ((x0a) f9dVar.d).f(new v2c(f9dVar, (byte) 28));
                return;
        }
    }
}
