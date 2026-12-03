// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ne4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ pe4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public ne4(pe4 pe4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = pe4Var;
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
    public final void a(zd4 zd4Var, long j, long j2) {
        int i;
        lq5 lq5Var = this.e.F;
        if (lq5Var != null) {
            br5 br5Var = lq5Var.b;
            String str = this.c;
            br5Var.u.put(str, new long[]{j, j2});
            if (!br5Var.h.isEmpty() && (i = zd4Var.J) > 0) {
                long j3 = i;
                if (zd4Var.a0 > j3) {
                    ArrayList arrayList = zd4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((xd4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                ue4.g(th, true);
                            }
                        }
                    }
                    br5Var.s.c(new oh4((Object) lq5Var, (Object) str, (Object) zd4Var, (byte) 25));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = zd4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                zd4Var.L = elapsedRealtime;
                ol.d3(new i40(lq5Var.a, j, j2, str));
            }
        }
    }

    public final void b(zd4 zd4Var, int i) {
        int i2;
        Object obj = this.a;
        pe4 pe4Var = this.e;
        ConcurrentHashMap concurrentHashMap = pe4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        pe4.K.d(new dx2(pe4Var, zd4Var.e1, zd4Var, (byte) 27), 0L);
        lq5 lq5Var = pe4Var.F;
        if (lq5Var != null) {
            lq5Var.b.u.remove(str);
            i2 = i;
            ol.d3(new br1((Object) lq5Var, (Object) str, i2, lq5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof s87) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            ms3 downloadController = pe4Var.getDownloadController();
            s87 s87Var = (s87) obj;
            downloadController.getClass();
            ol.d3(new ej7((Object) downloadController, (Object) s87Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new hs3(downloadController, s87Var, (byte) 0));
        }
    }

    public final void c(zd4 zd4Var, File file) {
        Object obj = this.a;
        pe4 pe4Var = this.e;
        byte b = 27;
        if (!zd4Var.y && zd4Var.z) {
            pe4.K.d(new dx2(pe4Var, zd4Var.e1, zd4Var, b), 0L);
            return;
        }
        ze4 F = pe4.F(obj);
        if (F != null) {
            af4 af4Var = pe4Var.getFileLoader().d;
            af4Var.getClass();
            if (file != null) {
                af4Var.h(new dx2(af4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof s87) {
            s87 s87Var = (s87) obj;
            if (this.b != null && s87Var.P) {
                ms3 downloadController = pe4Var.getDownloadController();
                downloadController.getClass();
                if (s87Var.F0() != null) {
                    ol.d3(new js3(downloadController, s87Var.F0(), s87Var, (byte) 1));
                }
            }
        }
        if (!zd4Var.y) {
            pe4Var.x.remove(this.c);
            lq5 lq5Var = pe4Var.F;
            if (lq5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                lq5Var.b.u.remove(str);
                ol.d3(new l62(lq5Var, file, str, lq5Var.a, obj2, b2));
            }
        }
        pe4.K.d(new dx2(pe4Var, zd4Var.e1, zd4Var, b), 0L);
    }
}
