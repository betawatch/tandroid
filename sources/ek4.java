// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ek4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ gk4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public ek4(gk4 gk4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = gk4Var;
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
    public final void a(qj4 qj4Var, long j, long j2) {
        int i;
        vy5 vy5Var = this.e.I;
        if (vy5Var != null) {
            lz5 lz5Var = vy5Var.b;
            String str = this.c;
            lz5Var.u.put(str, new long[]{j, j2});
            if (!lz5Var.h.isEmpty() && (i = qj4Var.K) > 0) {
                long j3 = i;
                if (qj4Var.b0 > j3) {
                    ArrayList arrayList = qj4Var.N;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((oj4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                lk4.g(th, true);
                            }
                        }
                    }
                    lz5Var.s.b(new in4((Object) vy5Var, (Object) str, (Object) qj4Var, (byte) 26));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = qj4Var.M;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                qj4Var.M = elapsedRealtime;
                an.h3(new c60(vy5Var.a, j, j2, str));
            }
        }
    }

    public final void b(qj4 qj4Var, int i) {
        int i2;
        Object obj = this.a;
        gk4 gk4Var = this.e;
        ConcurrentHashMap concurrentHashMap = gk4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        gk4.N.c(new o33(gk4Var, qj4Var.f1, qj4Var, (byte) 27), 0L);
        vy5 vy5Var = gk4Var.I;
        if (vy5Var != null) {
            vy5Var.b.u.remove(str);
            i2 = i;
            an.h3(new ts1((Object) vy5Var, (Object) str, i2, vy5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof hh7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            bx3 downloadController = gk4Var.getDownloadController();
            hh7 hh7Var = (hh7) obj;
            downloadController.getClass();
            an.h3(new bs7((Object) downloadController, (Object) hh7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new ww3(downloadController, hh7Var, (byte) 0));
        }
    }

    public final void c(qj4 qj4Var, File file) {
        Object obj = this.a;
        gk4 gk4Var = this.e;
        byte b = 27;
        if (!qj4Var.z && qj4Var.A) {
            gk4.N.c(new o33(gk4Var, qj4Var.f1, qj4Var, b), 0L);
            return;
        }
        sk4 G = gk4.G(obj);
        if (G != null) {
            tk4 tk4Var = gk4Var.getFileLoader().d;
            tk4Var.getClass();
            if (file != null) {
                tk4Var.i(new o33(tk4Var, file, G, (byte) 28));
            }
        }
        if (obj instanceof hh7) {
            hh7 hh7Var = (hh7) obj;
            if (this.b != null && hh7Var.P) {
                bx3 downloadController = gk4Var.getDownloadController();
                downloadController.getClass();
                if (hh7Var.I0() != null) {
                    an.h3(new yw3(downloadController, hh7Var.I0(), hh7Var, (byte) 1));
                }
            }
        }
        if (!qj4Var.z) {
            gk4Var.x.remove(this.c);
            vy5 vy5Var = gk4Var.I;
            if (vy5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                vy5Var.b.u.remove(str);
                an.h3(new i82(vy5Var, file, str, vy5Var.a, obj2, b2));
            }
        }
        gk4.N.c(new o33(gk4Var, qj4Var.f1, qj4Var, b), 0L);
    }
}
