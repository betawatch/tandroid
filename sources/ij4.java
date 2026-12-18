// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ij4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ kj4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public ij4(kj4 kj4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = kj4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r6 > r8) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ui4 ui4Var, long j, long j2) {
        int i;
        zx5 zx5Var = this.e.I;
        if (zx5Var != null) {
            py5 py5Var = zx5Var.b;
            String str = this.c;
            py5Var.u.put(str, new long[]{j, j2});
            if (!py5Var.h.isEmpty() && (i = ui4Var.J) > 0) {
                long j3 = i;
                if (ui4Var.a0 > j3) {
                    ArrayList arrayList = ui4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((si4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                pj4.g(th, true);
                            }
                        }
                    }
                    py5Var.s.b(new dn4((Object) zx5Var, (Object) str, (Object) ui4Var, (byte) 24));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = ui4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                ui4Var.L = elapsedRealtime;
                cm.f3(new e50(zx5Var.a, j, j2, str));
            }
        }
    }

    public final void b(ui4 ui4Var, int i) {
        int i2;
        Object obj = this.a;
        kj4 kj4Var = this.e;
        ConcurrentHashMap concurrentHashMap = kj4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        kj4.N.c(new l43(kj4Var, ui4Var.e1, ui4Var, (byte) 25), 0L);
        zx5 zx5Var = kj4Var.I;
        if (zx5Var != null) {
            zx5Var.b.u.remove(str);
            i2 = i;
            cm.f3(new cs1((Object) zx5Var, (Object) str, i2, zx5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof ug7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            bw3 downloadController = kj4Var.getDownloadController();
            ug7 ug7Var = (ug7) obj;
            downloadController.getClass();
            cm.f3(new ir7((Object) downloadController, (Object) ug7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new wv3(downloadController, ug7Var, (byte) 0));
        }
    }

    public final void c(ui4 ui4Var, File file) {
        Object obj = this.a;
        kj4 kj4Var = this.e;
        byte b = 25;
        if (!ui4Var.y && ui4Var.z) {
            kj4.N.c(new l43(kj4Var, ui4Var.e1, ui4Var, b), 0L);
            return;
        }
        wj4 F = kj4.F(obj);
        if (F != null) {
            xj4 xj4Var = kj4Var.getFileLoader().d;
            xj4Var.getClass();
            if (file != null) {
                xj4Var.i(new l43(xj4Var, file, F, (byte) 26));
            }
        }
        if (obj instanceof ug7) {
            ug7 ug7Var = (ug7) obj;
            if (this.b != null && ug7Var.P) {
                bw3 downloadController = kj4Var.getDownloadController();
                downloadController.getClass();
                if (ug7Var.F0() != null) {
                    cm.f3(new yv3(downloadController, ug7Var.F0(), ug7Var, (byte) 1));
                }
            }
        }
        if (!ui4Var.y) {
            kj4Var.x.remove(this.c);
            zx5 zx5Var = kj4Var.I;
            if (zx5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                zx5Var.b.u.remove(str);
                cm.f3(new t72(zx5Var, file, str, zx5Var.a, obj2, b2));
            }
        }
        kj4.N.c(new l43(kj4Var, ui4Var.e1, ui4Var, b), 0L);
    }
}
