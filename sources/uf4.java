// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uf4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ wf4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public uf4(wf4 wf4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = wf4Var;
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
    public final void a(gf4 gf4Var, long j, long j2) {
        int i;
        bt5 bt5Var = this.e.F;
        if (bt5Var != null) {
            rt5 rt5Var = bt5Var.b;
            String str = this.c;
            rt5Var.u.put(str, new long[]{j, j2});
            if (!rt5Var.h.isEmpty() && (i = gf4Var.J) > 0) {
                long j3 = i;
                if (gf4Var.a0 > j3) {
                    ArrayList arrayList = gf4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((ef4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                bg4.g(th, true);
                            }
                        }
                    }
                    rt5Var.s.b(new oj4((Object) bt5Var, (Object) str, (Object) gf4Var, (byte) 23));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = gf4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                gf4Var.L = elapsedRealtime;
                bm.f3(new u40(bt5Var.a, j, j2, str));
            }
        }
    }

    public final void b(gf4 gf4Var, int i) {
        int i2;
        Object obj = this.a;
        wf4 wf4Var = this.e;
        ConcurrentHashMap concurrentHashMap = wf4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        wf4.K.c(new g33(wf4Var, gf4Var.e1, gf4Var, (byte) 25), 0L);
        bt5 bt5Var = wf4Var.F;
        if (bt5Var != null) {
            bt5Var.b.u.remove(str);
            i2 = i;
            bm.f3(new ir1((Object) bt5Var, (Object) str, i2, bt5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof ab7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            kt3 downloadController = wf4Var.getDownloadController();
            ab7 ab7Var = (ab7) obj;
            downloadController.getClass();
            bm.f3(new pl7((Object) downloadController, (Object) ab7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new ft3(downloadController, ab7Var, (byte) 0));
        }
    }

    public final void c(gf4 gf4Var, File file) {
        Object obj = this.a;
        wf4 wf4Var = this.e;
        byte b = 25;
        if (!gf4Var.y && gf4Var.z) {
            wf4.K.c(new g33(wf4Var, gf4Var.e1, gf4Var, b), 0L);
            return;
        }
        hg4 F = wf4.F(obj);
        if (F != null) {
            ig4 ig4Var = wf4Var.getFileLoader().d;
            ig4Var.getClass();
            if (file != null) {
                ig4Var.i(new g33(ig4Var, file, F, (byte) 26));
            }
        }
        if (obj instanceof ab7) {
            ab7 ab7Var = (ab7) obj;
            if (this.b != null && ab7Var.P) {
                kt3 downloadController = wf4Var.getDownloadController();
                downloadController.getClass();
                if (ab7Var.F0() != null) {
                    bm.f3(new ht3(downloadController, ab7Var.F0(), ab7Var, (byte) 1));
                }
            }
        }
        if (!gf4Var.y) {
            wf4Var.x.remove(this.c);
            bt5 bt5Var = wf4Var.F;
            if (bt5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                bt5Var.b.u.remove(str);
                bm.f3(new r62(bt5Var, file, str, bt5Var.a, obj2, b2));
            }
        }
        wf4.K.c(new g33(wf4Var, gf4Var.e1, gf4Var, b), 0L);
    }
}
