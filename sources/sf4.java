// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class sf4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ uf4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public sf4(uf4 uf4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = uf4Var;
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
    public final void a(ef4 ef4Var, long j, long j2) {
        int i;
        pt5 pt5Var = this.e.F;
        if (pt5Var != null) {
            fu5 fu5Var = pt5Var.b;
            String str = this.c;
            fu5Var.u.put(str, new long[]{j, j2});
            if (!fu5Var.h.isEmpty() && (i = ef4Var.K) > 0) {
                long j3 = i;
                if (ef4Var.b0 > j3) {
                    ArrayList arrayList = ef4Var.N;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((cf4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                zf4.g(th, true);
                            }
                        }
                    }
                    fu5Var.s.b(new ui4((Object) pt5Var, (Object) str, (Object) ef4Var, (byte) 25));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = ef4Var.M;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                ef4Var.M = elapsedRealtime;
                bm.g3(new u40(pt5Var.a, j, j2, str));
            }
        }
    }

    public final void b(ef4 ef4Var, int i) {
        int i2;
        Object obj = this.a;
        uf4 uf4Var = this.e;
        ConcurrentHashMap concurrentHashMap = uf4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        uf4.K.c(new n13(uf4Var, ef4Var.f1, ef4Var, (byte) 27), 0L);
        pt5 pt5Var = uf4Var.F;
        if (pt5Var != null) {
            pt5Var.b.u.remove(str);
            i2 = i;
            bm.g3(new cr1((Object) pt5Var, (Object) str, i2, pt5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof fc7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            ot3 downloadController = uf4Var.getDownloadController();
            fc7 fc7Var = (fc7) obj;
            downloadController.getClass();
            bm.g3(new um7((Object) downloadController, (Object) fc7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new jt3(downloadController, fc7Var, (byte) 0));
        }
    }

    public final void c(ef4 ef4Var, File file) {
        Object obj = this.a;
        uf4 uf4Var = this.e;
        byte b = 27;
        if (!ef4Var.z && ef4Var.A) {
            uf4.K.c(new n13(uf4Var, ef4Var.f1, ef4Var, b), 0L);
            return;
        }
        fg4 G = uf4.G(obj);
        if (G != null) {
            gg4 gg4Var = uf4Var.getFileLoader().d;
            gg4Var.getClass();
            if (file != null) {
                gg4Var.i(new n13(gg4Var, file, G, (byte) 28));
            }
        }
        if (obj instanceof fc7) {
            fc7 fc7Var = (fc7) obj;
            if (this.b != null && fc7Var.P) {
                ot3 downloadController = uf4Var.getDownloadController();
                downloadController.getClass();
                if (fc7Var.I0() != null) {
                    bm.g3(new lt3(downloadController, fc7Var.I0(), fc7Var, (byte) 1));
                }
            }
        }
        if (!ef4Var.z) {
            uf4Var.x.remove(this.c);
            pt5 pt5Var = uf4Var.F;
            if (pt5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                pt5Var.b.u.remove(str);
                bm.g3(new l62(pt5Var, file, str, pt5Var.a, obj2, b2));
            }
        }
        uf4.K.c(new n13(uf4Var, ef4Var.f1, ef4Var, b), 0L);
    }
}
