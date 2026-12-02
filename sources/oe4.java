// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        mq5 mq5Var = this.e.F;
        if (mq5Var != null) {
            cr5 cr5Var = mq5Var.b;
            String str = this.c;
            cr5Var.u.put(str, new long[]{j, j2});
            if (!cr5Var.h.isEmpty() && (i = ae4Var.J) > 0) {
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
                    cr5Var.s.c(new ph4((Object) mq5Var, (Object) str, (Object) ae4Var, (byte) 25));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = ae4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                ae4Var.L = elapsedRealtime;
                ol.d3(new i40(mq5Var.a, j, j2, str));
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
        qe4.K.d(new dx2(qe4Var, ae4Var.e1, ae4Var, (byte) 27), 0L);
        mq5 mq5Var = qe4Var.F;
        if (mq5Var != null) {
            mq5Var.b.u.remove(str);
            i2 = i;
            ol.d3(new br1((Object) mq5Var, (Object) str, i2, mq5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof t87) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            ms3 downloadController = qe4Var.getDownloadController();
            t87 t87Var = (t87) obj;
            downloadController.getClass();
            ol.d3(new fj7((Object) downloadController, (Object) t87Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new hs3(downloadController, t87Var, (byte) 0));
        }
    }

    public final void c(ae4 ae4Var, File file) {
        Object obj = this.a;
        qe4 qe4Var = this.e;
        byte b = 27;
        if (!ae4Var.y && ae4Var.z) {
            qe4.K.d(new dx2(qe4Var, ae4Var.e1, ae4Var, b), 0L);
            return;
        }
        af4 F = qe4.F(obj);
        if (F != null) {
            bf4 bf4Var = qe4Var.getFileLoader().d;
            bf4Var.getClass();
            if (file != null) {
                bf4Var.h(new dx2(bf4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof t87) {
            t87 t87Var = (t87) obj;
            if (this.b != null && t87Var.P) {
                ms3 downloadController = qe4Var.getDownloadController();
                downloadController.getClass();
                if (t87Var.F0() != null) {
                    ol.d3(new js3(downloadController, t87Var.F0(), t87Var, (byte) 1));
                }
            }
        }
        if (!ae4Var.y) {
            qe4Var.x.remove(this.c);
            mq5 mq5Var = qe4Var.F;
            if (mq5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                mq5Var.b.u.remove(str);
                ol.d3(new l62(mq5Var, file, str, mq5Var.a, obj2, b2));
            }
        }
        qe4.K.d(new dx2(qe4Var, ae4Var.e1, ae4Var, b), 0L);
    }
}
