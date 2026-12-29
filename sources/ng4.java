// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ng4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ pg4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public ng4(pg4 pg4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = pg4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r6 > r8) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ag4 ag4Var, long j, long j2) {
        int i;
        ne neVar = this.e.I;
        if (neVar != null) {
            zt5 zt5Var = (zt5) neVar.c;
            String str = this.c;
            zt5Var.u.put(str, new long[]{j, j2});
            if (!zt5Var.h.isEmpty() && (i = ag4Var.J) > 0) {
                long j3 = i;
                if (ag4Var.Z > j3) {
                    ArrayList arrayList = ag4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((yf4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                ug4.g(th, true);
                            }
                        }
                    }
                    zt5Var.s.b(new oj4((Object) neVar, (Object) str, (Object) ag4Var, (byte) 27));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = ag4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                ag4Var.L = elapsedRealtime;
                nm.h3(new n50(neVar.b, j, j2, str));
            }
        }
    }

    public final void b(ag4 ag4Var, int i) {
        int i2;
        Object obj = this.a;
        pg4 pg4Var = this.e;
        ConcurrentHashMap concurrentHashMap = pg4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        pg4.N.c(new ex2(pg4Var, ag4Var.b1, ag4Var, (byte) 28), 0L);
        ne neVar = pg4Var.I;
        if (neVar != null) {
            ((zt5) neVar.c).u.remove(str);
            i2 = i;
            nm.h3(new kr1((Object) neVar, (Object) str, i2, neVar.b, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof dc7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            bu3 downloadController = pg4Var.getDownloadController();
            dc7 dc7Var = (dc7) obj;
            downloadController.getClass();
            nm.h3(new qm7((Object) downloadController, (Object) dc7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new wt3(downloadController, dc7Var, (byte) 0));
        }
    }

    public final void c(ag4 ag4Var, File file) {
        Object obj = this.a;
        pg4 pg4Var = this.e;
        byte b = 28;
        if (!ag4Var.y && ag4Var.z) {
            pg4.N.c(new ex2(pg4Var, ag4Var.b1, ag4Var, b), 0L);
            return;
        }
        bh4 G = pg4.G(obj);
        if (G != null) {
            ch4 ch4Var = pg4Var.getFileLoader().d;
            ch4Var.getClass();
            if (file != null) {
                ch4Var.i(new ex2(ch4Var, file, G, (byte) 29));
            }
        }
        if (obj instanceof dc7) {
            dc7 dc7Var = (dc7) obj;
            if (this.b != null && dc7Var.P) {
                bu3 downloadController = pg4Var.getDownloadController();
                downloadController.getClass();
                if (dc7Var.I0() != null) {
                    nm.h3(new yt3(downloadController, dc7Var.I0(), dc7Var, (byte) 1));
                }
            }
        }
        if (!ag4Var.y) {
            pg4Var.x.remove(this.c);
            ne neVar = pg4Var.I;
            if (neVar != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                ((zt5) neVar.c).u.remove(str);
                nm.h3(new k62(neVar, file, str, neVar.b, obj2, b2));
            }
        }
        pg4.N.c(new ex2(pg4Var, ag4Var.b1, ag4Var, b), 0L);
    }
}
