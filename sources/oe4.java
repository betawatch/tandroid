// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class oe4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ qe4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public oe4(qe4 qe4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = qe4Var;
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
    public final void a(ae4 ae4Var, long j, long j2) {
        int i;
        nq5 nq5Var = this.e.F;
        if (nq5Var != null) {
            dr5 dr5Var = nq5Var.b;
            String str = this.c;
            dr5Var.u.put(str, new long[]{j, j2});
            if (!dr5Var.h.isEmpty() && (i = ae4Var.J) > 0) {
                long j3 = i;
                if (ae4Var.a0 > j3) {
                    ArrayList arrayList = ae4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((yd4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                ve4.g(th, true);
                            }
                        }
                    }
                    dr5Var.s.b(new ph4((Object) nq5Var, (Object) str, (Object) ae4Var, (byte) 25));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = ae4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                ae4Var.L = elapsedRealtime;
                pl.e3(new j40(nq5Var.a, j, j2, str));
            }
        }
    }

    public final void b(ae4 ae4Var, int i) {
        int i2;
        Object obj = this.a;
        qe4 qe4Var = this.e;
        ConcurrentHashMap concurrentHashMap = qe4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        qe4.K.c(new ex2(qe4Var, ae4Var.e1, ae4Var, (byte) 27), 0L);
        nq5 nq5Var = qe4Var.F;
        if (nq5Var != null) {
            nq5Var.b.u.remove(str);
            i2 = i;
            pl.e3(new cr1((Object) nq5Var, (Object) str, i2, nq5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof u87) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            ns3 downloadController = qe4Var.getDownloadController();
            u87 u87Var = (u87) obj;
            downloadController.getClass();
            pl.e3(new fj7((Object) downloadController, (Object) u87Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new is3(downloadController, u87Var, (byte) 0));
        }
    }

    public final void c(ae4 ae4Var, File file) {
        Object obj = this.a;
        qe4 qe4Var = this.e;
        byte b = 27;
        if (!ae4Var.y && ae4Var.z) {
            qe4.K.c(new ex2(qe4Var, ae4Var.e1, ae4Var, b), 0L);
            return;
        }
        bf4 F = qe4.F(obj);
        if (F != null) {
            cf4 cf4Var = qe4Var.getFileLoader().d;
            cf4Var.getClass();
            if (file != null) {
                cf4Var.i(new ex2(cf4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof u87) {
            u87 u87Var = (u87) obj;
            if (this.b != null && u87Var.P) {
                ns3 downloadController = qe4Var.getDownloadController();
                downloadController.getClass();
                if (u87Var.F0() != null) {
                    pl.e3(new ks3(downloadController, u87Var.F0(), u87Var, (byte) 1));
                }
            }
        }
        if (!ae4Var.y) {
            qe4Var.x.remove(this.c);
            nq5 nq5Var = qe4Var.F;
            if (nq5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                nq5Var.b.u.remove(str);
                pl.e3(new m62(nq5Var, file, str, nq5Var.a, obj2, b2));
            }
        }
        qe4.K.c(new ex2(qe4Var, ae4Var.e1, ae4Var, b), 0L);
    }
}
