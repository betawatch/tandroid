// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kk4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ mk4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public kk4(mk4 mk4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = mk4Var;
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
    public final void a(wj4 wj4Var, long j, long j2) {
        int i;
        cz5 cz5Var = this.e.I;
        if (cz5Var != null) {
            sz5 sz5Var = cz5Var.b;
            String str = this.c;
            sz5Var.u.put(str, new long[]{j, j2});
            if (!sz5Var.h.isEmpty() && (i = wj4Var.K) > 0) {
                long j3 = i;
                if (wj4Var.b0 > j3) {
                    ArrayList arrayList = wj4Var.N;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((uj4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                rk4.g(th, true);
                            }
                        }
                    }
                    sz5Var.s.b(new on4((Object) cz5Var, (Object) str, (Object) wj4Var, (byte) 26));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = wj4Var.M;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                wj4Var.M = elapsedRealtime;
                cn.g3(new e60(cz5Var.a, j, j2, str));
            }
        }
    }

    public final void b(wj4 wj4Var, int i) {
        int i2;
        Object obj = this.a;
        mk4 mk4Var = this.e;
        ConcurrentHashMap concurrentHashMap = mk4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        mk4.N.c(new v33(mk4Var, wj4Var.f1, wj4Var, (byte) 27), 0L);
        cz5 cz5Var = mk4Var.I;
        if (cz5Var != null) {
            cz5Var.b.u.remove(str);
            i2 = i;
            cn.g3(new ys1((Object) cz5Var, (Object) str, i2, cz5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof qh7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            gx3 downloadController = mk4Var.getDownloadController();
            qh7 qh7Var = (qh7) obj;
            downloadController.getClass();
            cn.g3(new gs7((Object) downloadController, (Object) qh7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new bx3(downloadController, qh7Var, (byte) 0));
        }
    }

    public final void c(wj4 wj4Var, File file) {
        Object obj = this.a;
        mk4 mk4Var = this.e;
        byte b = 27;
        if (!wj4Var.z && wj4Var.A) {
            mk4.N.c(new v33(mk4Var, wj4Var.f1, wj4Var, b), 0L);
            return;
        }
        yk4 G = mk4.G(obj);
        if (G != null) {
            zk4 zk4Var = mk4Var.getFileLoader().d;
            zk4Var.getClass();
            if (file != null) {
                zk4Var.i(new v33(zk4Var, file, G, (byte) 28));
            }
        }
        if (obj instanceof qh7) {
            qh7 qh7Var = (qh7) obj;
            if (this.b != null && qh7Var.P) {
                gx3 downloadController = mk4Var.getDownloadController();
                downloadController.getClass();
                if (qh7Var.I0() != null) {
                    cn.g3(new dx3(downloadController, qh7Var.I0(), qh7Var, (byte) 1));
                }
            }
        }
        if (!wj4Var.z) {
            mk4Var.x.remove(this.c);
            cz5 cz5Var = mk4Var.I;
            if (cz5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                cz5Var.b.u.remove(str);
                cn.g3(new o82(cz5Var, file, str, cz5Var.a, obj2, b2));
            }
        }
        mk4.N.c(new v33(mk4Var, wj4Var.f1, wj4Var, b), 0L);
    }
}
