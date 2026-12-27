// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fk4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ hk4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public fk4(hk4 hk4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = hk4Var;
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
    public final void a(rj4 rj4Var, long j, long j2) {
        int i;
        xy5 xy5Var = this.e.I;
        if (xy5Var != null) {
            nz5 nz5Var = xy5Var.b;
            String str = this.c;
            nz5Var.u.put(str, new long[]{j, j2});
            if (!nz5Var.h.isEmpty() && (i = rj4Var.K) > 0) {
                long j3 = i;
                if (rj4Var.b0 > j3) {
                    ArrayList arrayList = rj4Var.N;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((pj4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                mk4.g(th, true);
                            }
                        }
                    }
                    nz5Var.s.b(new jn4((Object) xy5Var, (Object) str, (Object) rj4Var, (byte) 26));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = rj4Var.M;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                rj4Var.M = elapsedRealtime;
                an.h3(new c60(xy5Var.a, j, j2, str));
            }
        }
    }

    public final void b(rj4 rj4Var, int i) {
        int i2;
        Object obj = this.a;
        hk4 hk4Var = this.e;
        ConcurrentHashMap concurrentHashMap = hk4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        hk4.N.c(new p33(hk4Var, rj4Var.f1, rj4Var, (byte) 27), 0L);
        xy5 xy5Var = hk4Var.I;
        if (xy5Var != null) {
            xy5Var.b.u.remove(str);
            i2 = i;
            an.h3(new us1((Object) xy5Var, (Object) str, i2, xy5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof vh7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            cx3 downloadController = hk4Var.getDownloadController();
            vh7 vh7Var = (vh7) obj;
            downloadController.getClass();
            an.h3(new ps7((Object) downloadController, (Object) vh7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new xw3(downloadController, vh7Var, (byte) 0));
        }
    }

    public final void c(rj4 rj4Var, File file) {
        Object obj = this.a;
        hk4 hk4Var = this.e;
        byte b = 27;
        if (!rj4Var.z && rj4Var.A) {
            hk4.N.c(new p33(hk4Var, rj4Var.f1, rj4Var, b), 0L);
            return;
        }
        tk4 G = hk4.G(obj);
        if (G != null) {
            uk4 uk4Var = hk4Var.getFileLoader().d;
            uk4Var.getClass();
            if (file != null) {
                uk4Var.i(new p33(uk4Var, file, G, (byte) 28));
            }
        }
        if (obj instanceof vh7) {
            vh7 vh7Var = (vh7) obj;
            if (this.b != null && vh7Var.P) {
                cx3 downloadController = hk4Var.getDownloadController();
                downloadController.getClass();
                if (vh7Var.I0() != null) {
                    an.h3(new zw3(downloadController, vh7Var.I0(), vh7Var, (byte) 1));
                }
            }
        }
        if (!rj4Var.z) {
            hk4Var.x.remove(this.c);
            xy5 xy5Var = hk4Var.I;
            if (xy5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                xy5Var.b.u.remove(str);
                an.h3(new j82(xy5Var, file, str, xy5Var.a, obj2, b2));
            }
        }
        hk4.N.c(new p33(hk4Var, rj4Var.f1, rj4Var, b), 0L);
    }
}
