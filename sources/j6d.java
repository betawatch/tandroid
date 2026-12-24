// default package

import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_bots_getProfileWidgetPublicData;
import org.telegram.tlgen.TLMethod_messages_getWidgetPublicData;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j6d(Object obj, byte b) {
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
        EditTextBoldCursor editTextBoldCursor;
        wed wedVar;
        TLMethod_messages_getWidgetPublicData tLMethod_messages_getWidgetPublicData;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WalletEngine2) obj).lambda$close$56();
                return;
            case 1:
                j7d j7dVar = (j7d) obj;
                boolean z = j7dVar.h != -1;
                if (!z && !j7dVar.s) {
                    j7dVar.c = j7dVar.c();
                    j7dVar.d = 0.0f;
                }
                boolean z2 = z || j7dVar.s || j7dVar.e > 1.001f;
                w2d w2dVar = j7dVar.b;
                float f = j7dVar.c;
                float f2 = j7dVar.d;
                w2dVar.r = f;
                w2dVar.s = f2;
                w2dVar.w = z2;
                w2dVar.x = z2;
                return;
            case 2:
                o7d o7dVar = (o7d) obj;
                o7dVar.removeSelfFromStack();
                Runnable runnable = o7dVar.f;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                ((mj) obj).requestLayout();
                return;
            case 4:
                u8d u8dVar = (u8d) obj;
                if (u8dVar.U && (editTextBoldCursor = u8dVar.h) != null && editTextBoldCursor.isAttachedToWindow() && u8dVar.h.hasWindowFocus()) {
                    u8dVar.h.requestFocus();
                    if (bm.I3(u8dVar.h)) {
                        u8dVar.U = false;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((a9d) obj).Z();
                return;
            case 6:
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (o9d.a.matcher(str).matches()) {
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
            case 7:
                ((WallpapersListActivity) obj).F0(false);
                return;
            case 8:
                ((obd) obj).invalidateSelf();
                return;
            case 9:
                ubd ubdVar = (ubd) obj;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length += ubd.e0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length += ubd.e0(file4, null);
                }
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                bm.g3(new e40(ubdVar, length, file5.exists() ? ubd.e0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 10:
                ((tcd) ((uy5) ((jb) obj).b).b).w.c();
                return;
            case 11:
                ((pcd) obj).d(false, true);
                return;
            case 12:
                vcd vcdVar = (vcd) obj;
                bm.h3(new ucd(vcdVar.a, vcdVar.b, b2), 500L);
                return;
            case 13:
                zed.s((wed) obj);
                return;
            case 14:
                yed yedVar = (yed) obj;
                int i = yedVar.a;
                long j = yedVar.c;
                for (wed wedVar2 : zed.a.values()) {
                    if (wedVar2.b == i && !wedVar2.k && wedVar2.z != 0) {
                        if (j != 0) {
                            wedVar = (wedVar2.o && wedVar2.n == j) ? wedVar2 : null;
                        } else if (wedVar2.l == yedVar.b && wedVar2.d > 0) {
                        }
                        if (wedVar != null) {
                            zed.E();
                            return;
                        }
                        int i2 = wedVar.b;
                        if (j != 0) {
                            TLMethod_bots_getProfileWidgetPublicData tLMethod_bots_getProfileWidgetPublicData = new TLMethod_bots_getProfileWidgetPublicData();
                            tLMethod_bots_getProfileWidgetPublicData.bot = pk7.u1(i2).q1(j);
                            tLMethod_bots_getProfileWidgetPublicData.hash = yedVar.d;
                            tLMethod_messages_getWidgetPublicData = tLMethod_bots_getProfileWidgetPublicData;
                        } else {
                            TLMethod_messages_getWidgetPublicData tLMethod_messages_getWidgetPublicData2 = new TLMethod_messages_getWidgetPublicData();
                            tLMethod_messages_getWidgetPublicData2.peer = pk7.u1(i2).l1(wedVar.c);
                            tLMethod_messages_getWidgetPublicData2.msg_id = wedVar.d;
                            tLMethod_messages_getWidgetPublicData2.hash = yedVar.d;
                            tLMethod_messages_getWidgetPublicData = tLMethod_messages_getWidgetPublicData2;
                        }
                        yedVar.f = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getWidgetPublicData, new mca(yedVar, (byte) 29));
                        return;
                    }
                }
                if (wedVar != null) {
                }
                break;
            case 15:
                cfd cfdVar = (cfd) obj;
                synchronized (cfdVar.E.a) {
                    if (!cfdVar.n && cfdVar.e <= 0) {
                        if (cfdVar.E.s() <= 1) {
                            x xVar = cfdVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        cfdVar.E.p(cfdVar);
                        cfdVar.E.w();
                        return;
                    }
                    return;
                }
            case 16:
                rhd rhdVar = (rhd) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + rhdVar.a.getAction() + " finishing.");
                rhdVar.b.trySetResult(null);
                return;
            default:
                xcd xcdVar = (xcd) obj;
                ((w2a) xcdVar.d).g(new oed(xcdVar, (byte) 6));
                return;
        }
    }
}
