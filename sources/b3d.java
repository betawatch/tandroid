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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b3d(Object obj, byte b) {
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
        mbd mbdVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WalletEngine2) obj).lambda$close$56();
                return;
            case 1:
                b4d b4dVar = (b4d) obj;
                boolean z = b4dVar.h != -1;
                if (!z && !b4dVar.s) {
                    b4dVar.c = b4dVar.c();
                    b4dVar.d = 0.0f;
                }
                boolean z2 = z || b4dVar.s || b4dVar.e > 1.001f;
                nzc nzcVar = b4dVar.b;
                float f = b4dVar.c;
                float f2 = b4dVar.d;
                nzcVar.r = f;
                nzcVar.s = f2;
                nzcVar.w = z2;
                nzcVar.x = z2;
                return;
            case 2:
                g4d g4dVar = (g4d) obj;
                g4dVar.removeSelfFromStack();
                Runnable runnable = g4dVar.f;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                ((mj) obj).requestLayout();
                return;
            case 4:
                ((r5d) obj).a0();
                return;
            case 5:
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (f6d.a.matcher(str).matches()) {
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
            case 6:
                ((WallpapersListActivity) obj).F0(false);
                return;
            case 7:
                ((f8d) obj).invalidateSelf();
                return;
            case 8:
                m8d m8dVar = (m8d) obj;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length += m8d.f0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length += m8d.f0(file4, null);
                }
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                bm.f3(new e40(m8dVar, length, file5.exists() ? m8d.f0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 9:
                ((m9d) ((hy5) ((jb) obj).b).b).w.c();
                return;
            case 10:
                ((i9d) obj).d(false, true);
                return;
            case 11:
                o9d o9dVar = (o9d) obj;
                bm.g3(new n9d(o9dVar.a, o9dVar.b, b2), 500L);
                return;
            case 12:
                pbd.s((mbd) obj);
                return;
            case 13:
                obd obdVar = (obd) obj;
                int i = obdVar.a;
                long j = obdVar.c;
                for (mbd mbdVar2 : pbd.a.values()) {
                    if (mbdVar2.b == i && !mbdVar2.k && mbdVar2.z != 0) {
                        if (j != 0) {
                            mbdVar = (mbdVar2.o && mbdVar2.n == j) ? mbdVar2 : null;
                        } else if (mbdVar2.l == obdVar.b && mbdVar2.d > 0) {
                        }
                        if (mbdVar != null) {
                            pbd.F();
                            return;
                        }
                        int i2 = mbdVar.b;
                        if (j != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = mj7.s1(i2).o1(j);
                            getprofilewidgetpublicdata.hash = obdVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = mj7.s1(i2).j1(mbdVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = mbdVar.d;
                            tL_messages_getWidgetPublicData2.hash = obdVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        obdVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new vv9(obdVar, (byte) 29));
                        return;
                    }
                }
                if (mbdVar != null) {
                }
                break;
            case 14:
                sbd sbdVar = (sbd) obj;
                synchronized (sbdVar.E.a) {
                    if (!sbdVar.n && sbdVar.e <= 0) {
                        if (sbdVar.E.s() <= 1) {
                            x xVar = sbdVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        sbdVar.E.p(sbdVar);
                        sbdVar.E.w();
                        return;
                    }
                    return;
                }
            case 15:
                fed fedVar = (fed) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + fedVar.a.getAction() + " finishing.");
                fedVar.b.trySetResult(null);
                return;
            default:
                q9d q9dVar = (q9d) obj;
                ((b1a) q9dVar.d).f(new f3c(q9dVar, (byte) 28));
                return;
        }
    }
}
