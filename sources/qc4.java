// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qc4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ dsb b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ sc4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public qc4(sc4 sc4Var, Object obj, dsb dsbVar, String str, int i) {
        this.e = sc4Var;
        this.a = obj;
        this.b = dsbVar;
        this.c = str;
        this.d = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r6 > r8) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(dc4 dc4Var, long j, long j2) {
        int i;
        pe peVar = this.e.I;
        if (peVar != null) {
            uo5 uo5Var = (uo5) peVar.c;
            String str = this.c;
            uo5Var.u.put(str, new long[]{j, j2});
            if (!uo5Var.h.isEmpty() && (i = dc4Var.J) > 0) {
                long j3 = i;
                if (dc4Var.Z > j3) {
                    ArrayList arrayList = dc4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((bc4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                xc4.g(th, true);
                            }
                        }
                    }
                    uo5Var.s.b(new pf4((Object) peVar, (Object) str, (Object) dc4Var, (byte) 27));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = dc4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                dc4Var.L = elapsedRealtime;
                pm.h3(new h50(peVar.b, j, j2, str));
            }
        }
    }

    public final void b(dc4 dc4Var, int i) {
        int i2;
        Object obj = this.a;
        sc4 sc4Var = this.e;
        ConcurrentHashMap concurrentHashMap = sc4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        sc4.N.c(new qu2(sc4Var, dc4Var.b1, dc4Var, (byte) 28), 0L);
        pe peVar = sc4Var.I;
        if (peVar != null) {
            ((uo5) peVar.c).u.remove(str);
            i2 = i;
            pm.h3(new kq1((Object) peVar, (Object) str, i2, peVar.b, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof n57) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            cr3 downloadController = sc4Var.getDownloadController();
            n57 n57Var = (n57) obj;
            downloadController.getClass();
            pm.h3(new ce7((Object) downloadController, (Object) n57Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new wq3(downloadController, n57Var, (byte) 0));
        }
    }

    public final void c(dc4 dc4Var, File file) {
        Object obj = this.a;
        sc4 sc4Var = this.e;
        byte b = 28;
        if (!dc4Var.y && dc4Var.z) {
            sc4.N.c(new qu2(sc4Var, dc4Var.b1, dc4Var, b), 0L);
            return;
        }
        ed4 G = sc4.G(obj);
        if (G != null) {
            fd4 fd4Var = sc4Var.getFileLoader().d;
            fd4Var.getClass();
            if (file != null) {
                fd4Var.i(new qu2(fd4Var, file, G, (byte) 29));
            }
        }
        if (obj instanceof n57) {
            n57 n57Var = (n57) obj;
            if (this.b != null && n57Var.P) {
                cr3 downloadController = sc4Var.getDownloadController();
                downloadController.getClass();
                if (n57Var.I0() != null) {
                    pm.h3(new yq3(downloadController, n57Var.I0(), n57Var, (byte) 1));
                }
            }
        }
        if (!dc4Var.y) {
            sc4Var.x.remove(this.c);
            pe peVar = sc4Var.I;
            if (peVar != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                ((uo5) peVar.c).u.remove(str);
                pm.h3(new t42(peVar, file, str, peVar.b, obj2, b2));
            }
        }
        sc4.N.c(new qu2(sc4Var, dc4Var.b1, dc4Var, b), 0L);
    }
}
