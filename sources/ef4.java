// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ef4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ gf4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public ef4(gf4 gf4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = gf4Var;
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
    public final void a(qe4 qe4Var, long j, long j2) {
        int i;
        es5 es5Var = this.e.F;
        if (es5Var != null) {
            us5 us5Var = es5Var.b;
            String str = this.c;
            us5Var.u.put(str, new long[]{j, j2});
            if (!us5Var.h.isEmpty() && (i = qe4Var.J) > 0) {
                long j3 = i;
                if (qe4Var.a0 > j3) {
                    ArrayList arrayList = qe4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((oe4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                lf4.g(th, true);
                            }
                        }
                    }
                    us5Var.s.b(new qi4((Object) es5Var, (Object) str, (Object) qe4Var, (byte) 23));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = qe4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                qe4Var.L = elapsedRealtime;
                am.f3(new t40(es5Var.a, j, j2, str));
            }
        }
    }

    public final void b(qe4 qe4Var, int i) {
        int i2;
        Object obj = this.a;
        gf4 gf4Var = this.e;
        ConcurrentHashMap concurrentHashMap = gf4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        gf4.K.c(new d13(gf4Var, qe4Var.e1, qe4Var, (byte) 26), 0L);
        es5 es5Var = gf4Var.F;
        if (es5Var != null) {
            es5Var.b.u.remove(str);
            i2 = i;
            am.f3(new kr1((Object) es5Var, (Object) str, i2, es5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof ca7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            us3 downloadController = gf4Var.getDownloadController();
            ca7 ca7Var = (ca7) obj;
            downloadController.getClass();
            am.f3(new pk7((Object) downloadController, (Object) ca7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new ps3(downloadController, ca7Var, (byte) 0));
        }
    }

    public final void c(qe4 qe4Var, File file) {
        Object obj = this.a;
        gf4 gf4Var = this.e;
        byte b = 26;
        if (!qe4Var.y && qe4Var.z) {
            gf4.K.c(new d13(gf4Var, qe4Var.e1, qe4Var, b), 0L);
            return;
        }
        rf4 F = gf4.F(obj);
        if (F != null) {
            sf4 sf4Var = gf4Var.getFileLoader().d;
            sf4Var.getClass();
            if (file != null) {
                sf4Var.i(new d13(sf4Var, file, F, (byte) 27));
            }
        }
        if (obj instanceof ca7) {
            ca7 ca7Var = (ca7) obj;
            if (this.b != null && ca7Var.P) {
                us3 downloadController = gf4Var.getDownloadController();
                downloadController.getClass();
                if (ca7Var.F0() != null) {
                    am.f3(new rs3(downloadController, ca7Var.F0(), ca7Var, (byte) 1));
                }
            }
        }
        if (!qe4Var.y) {
            gf4Var.x.remove(this.c);
            es5 es5Var = gf4Var.F;
            if (es5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                es5Var.b.u.remove(str);
                am.f3(new r62(es5Var, file, str, es5Var.a, obj2, b2));
            }
        }
        gf4.K.c(new d13(gf4Var, qe4Var.e1, qe4Var, b), 0L);
    }
}
