// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mg4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ og4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public mg4(og4 og4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = og4Var;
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
    public final void a(zf4 zf4Var, long j, long j2) {
        int i;
        ne neVar = this.e.I;
        if (neVar != null) {
            xt5 xt5Var = (xt5) neVar.c;
            String str = this.c;
            xt5Var.u.put(str, new long[]{j, j2});
            if (!xt5Var.h.isEmpty() && (i = zf4Var.J) > 0) {
                long j3 = i;
                if (zf4Var.Z > j3) {
                    ArrayList arrayList = zf4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((xf4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                tg4.g(th, true);
                            }
                        }
                    }
                    xt5Var.s.b(new rj4((Object) neVar, (Object) str, (Object) zf4Var, (byte) 26));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = zf4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                zf4Var.L = elapsedRealtime;
                nm.h3(new n50(neVar.b, j, j2, str));
            }
        }
    }

    public final void b(zf4 zf4Var, int i) {
        int i2;
        Object obj = this.a;
        og4 og4Var = this.e;
        ConcurrentHashMap concurrentHashMap = og4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        og4.N.c(new u03(og4Var, zf4Var.b1, zf4Var, (byte) 27), 0L);
        ne neVar = og4Var.I;
        if (neVar != null) {
            ((xt5) neVar.c).u.remove(str);
            i2 = i;
            nm.h3(new ir1((Object) neVar, (Object) str, i2, neVar.b, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof xa7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            au3 downloadController = og4Var.getDownloadController();
            xa7 xa7Var = (xa7) obj;
            downloadController.getClass();
            nm.h3(new ll7((Object) downloadController, (Object) xa7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new vt3(downloadController, xa7Var, (byte) 0));
        }
    }

    public final void c(zf4 zf4Var, File file) {
        Object obj = this.a;
        og4 og4Var = this.e;
        byte b = 27;
        if (!zf4Var.y && zf4Var.z) {
            og4.N.c(new u03(og4Var, zf4Var.b1, zf4Var, b), 0L);
            return;
        }
        ah4 G = og4.G(obj);
        if (G != null) {
            bh4 bh4Var = og4Var.getFileLoader().d;
            bh4Var.getClass();
            if (file != null) {
                bh4Var.i(new u03(bh4Var, file, G, (byte) 28));
            }
        }
        if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            if (this.b != null && xa7Var.P) {
                au3 downloadController = og4Var.getDownloadController();
                downloadController.getClass();
                if (xa7Var.I0() != null) {
                    nm.h3(new xt3(downloadController, xa7Var.I0(), xa7Var, (byte) 1));
                }
            }
        }
        if (!zf4Var.y) {
            og4Var.x.remove(this.c);
            ne neVar = og4Var.I;
            if (neVar != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                ((xt5) neVar.c).u.remove(str);
                nm.h3(new j62(neVar, file, str, neVar.b, obj2, b2));
            }
        }
        og4.N.c(new u03(og4Var, zf4Var.b1, zf4Var, b), 0L);
    }
}
