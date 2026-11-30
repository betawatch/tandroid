// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rc4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ tc4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public rc4(tc4 tc4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = tc4Var;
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
    public final void a(dc4 dc4Var, long j, long j2) {
        int i;
        rn5 rn5Var = this.e.F;
        if (rn5Var != null) {
            ho5 ho5Var = rn5Var.b;
            String str = this.c;
            ho5Var.u.put(str, new long[]{j, j2});
            if (!ho5Var.h.isEmpty() && (i = dc4Var.J) > 0) {
                long j3 = i;
                if (dc4Var.a0 > j3) {
                    ArrayList arrayList = dc4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((bc4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                yc4.g(th, true);
                            }
                        }
                    }
                    ho5Var.s.c(new of4((Object) rn5Var, (Object) str, (Object) dc4Var, (byte) 26));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = dc4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                dc4Var.L = elapsedRealtime;
                gl.d3(new l30(rn5Var.a, j, j2, str));
            }
        }
    }

    public final void b(dc4 dc4Var, int i) {
        int i2;
        Object obj = this.a;
        tc4 tc4Var = this.e;
        ConcurrentHashMap concurrentHashMap = tc4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        tc4.K.d(new lv2(tc4Var, dc4Var.e1, dc4Var, (byte) 28), 0L);
        rn5 rn5Var = tc4Var.F;
        if (rn5Var != null) {
            rn5Var.b.u.remove(str);
            i2 = i;
            gl.d3(new cq1((Object) rn5Var, (Object) str, i2, rn5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof y57) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.F(2);
            }
        } else {
            vq3 downloadController = tc4Var.getDownloadController();
            y57 y57Var = (y57) obj;
            downloadController.getClass();
            gl.d3(new ig7((Object) downloadController, (Object) y57Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new qq3(downloadController, y57Var, (byte) 0));
        }
    }

    public final void c(dc4 dc4Var, File file) {
        Object obj = this.a;
        tc4 tc4Var = this.e;
        byte b = 28;
        if (!dc4Var.y && dc4Var.z) {
            tc4.K.d(new lv2(tc4Var, dc4Var.e1, dc4Var, b), 0L);
            return;
        }
        dd4 F = tc4.F(obj);
        if (F != null) {
            ed4 ed4Var = tc4Var.getFileLoader().d;
            ed4Var.getClass();
            if (file != null) {
                ed4Var.h(new lv2(ed4Var, file, F, (byte) 29));
            }
        }
        if (obj instanceof y57) {
            y57 y57Var = (y57) obj;
            if (this.b != null && y57Var.P) {
                vq3 downloadController = tc4Var.getDownloadController();
                downloadController.getClass();
                if (y57Var.F0() != null) {
                    gl.d3(new sq3(downloadController, y57Var.F0(), y57Var, (byte) 1));
                }
            }
        }
        if (!dc4Var.y) {
            tc4Var.x.remove(this.c);
            rn5 rn5Var = tc4Var.F;
            if (rn5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                rn5Var.b.u.remove(str);
                gl.d3(new g52(rn5Var, file, str, rn5Var.a, obj2, b2));
            }
        }
        tc4.K.d(new lv2(tc4Var, dc4Var.e1, dc4Var, b), 0L);
    }
}
