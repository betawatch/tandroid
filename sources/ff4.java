// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ff4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ hf4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public ff4(hf4 hf4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = hf4Var;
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
    public final void a(re4 re4Var, long j, long j2) {
        int i;
        fs5 fs5Var = this.e.F;
        if (fs5Var != null) {
            vs5 vs5Var = fs5Var.b;
            String str = this.c;
            vs5Var.u.put(str, new long[]{j, j2});
            if (!vs5Var.h.isEmpty() && (i = re4Var.J) > 0) {
                long j3 = i;
                if (re4Var.a0 > j3) {
                    ArrayList arrayList = re4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((pe4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                mf4.g(th, true);
                            }
                        }
                    }
                    vs5Var.s.b(new ii4((Object) fs5Var, (Object) str, (Object) re4Var, (byte) 24));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = re4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                re4Var.L = elapsedRealtime;
                bm.f3(new t40(fs5Var.a, j, j2, str));
            }
        }
    }

    public final void b(re4 re4Var, int i) {
        int i2;
        Object obj = this.a;
        hf4 hf4Var = this.e;
        ConcurrentHashMap concurrentHashMap = hf4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        hf4.K.c(new nx2(hf4Var, re4Var.e1, re4Var, (byte) 27), 0L);
        fs5 fs5Var = hf4Var.F;
        if (fs5Var != null) {
            fs5Var.b.u.remove(str);
            i2 = i;
            bm.f3(new mr1((Object) fs5Var, (Object) str, i2, fs5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof pa7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            ws3 downloadController = hf4Var.getDownloadController();
            pa7 pa7Var = (pa7) obj;
            downloadController.getClass();
            bm.f3(new cl7((Object) downloadController, (Object) pa7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new rs3(downloadController, pa7Var, (byte) 0));
        }
    }

    public final void c(re4 re4Var, File file) {
        Object obj = this.a;
        hf4 hf4Var = this.e;
        byte b = 27;
        if (!re4Var.y && re4Var.z) {
            hf4.K.c(new nx2(hf4Var, re4Var.e1, re4Var, b), 0L);
            return;
        }
        sf4 F = hf4.F(obj);
        if (F != null) {
            tf4 tf4Var = hf4Var.getFileLoader().d;
            tf4Var.getClass();
            if (file != null) {
                tf4Var.i(new nx2(tf4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof pa7) {
            pa7 pa7Var = (pa7) obj;
            if (this.b != null && pa7Var.P) {
                ws3 downloadController = hf4Var.getDownloadController();
                downloadController.getClass();
                if (pa7Var.F0() != null) {
                    bm.f3(new ts3(downloadController, pa7Var.F0(), pa7Var, (byte) 1));
                }
            }
        }
        if (!re4Var.y) {
            hf4Var.x.remove(this.c);
            fs5 fs5Var = hf4Var.F;
            if (fs5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                fs5Var.b.u.remove(str);
                bm.f3(new u62(fs5Var, file, str, fs5Var.a, obj2, b2));
            }
        }
        hf4.K.c(new nx2(hf4Var, re4Var.e1, re4Var, b), 0L);
    }
}
