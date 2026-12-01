// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class td4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ vd4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public td4(vd4 vd4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = vd4Var;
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
    public final void a(fd4 fd4Var, long j, long j2) {
        int i;
        sp5 sp5Var = this.e.F;
        if (sp5Var != null) {
            iq5 iq5Var = sp5Var.b;
            String str = this.c;
            iq5Var.u.put(str, new long[]{j, j2});
            if (!iq5Var.h.isEmpty() && (i = fd4Var.J) > 0) {
                long j3 = i;
                if (fd4Var.a0 > j3) {
                    ArrayList arrayList = fd4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((dd4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                ae4.g(th, true);
                            }
                        }
                    }
                    iq5Var.s.c(new ug4((Object) sp5Var, (Object) str, (Object) fd4Var, (byte) 25));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = fd4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                fd4Var.L = elapsedRealtime;
                gl.d3(new v30(sp5Var.a, j, j2, str));
            }
        }
    }

    public final void b(fd4 fd4Var, int i) {
        int i2;
        Object obj = this.a;
        vd4 vd4Var = this.e;
        ConcurrentHashMap concurrentHashMap = vd4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        vd4.K.d(new kw2(vd4Var, fd4Var.e1, fd4Var, (byte) 27), 0L);
        sp5 sp5Var = vd4Var.F;
        if (sp5Var != null) {
            sp5Var.b.u.remove(str);
            i2 = i;
            gl.d3(new oq1((Object) sp5Var, (Object) str, i2, sp5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof a87) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            tr3 downloadController = vd4Var.getDownloadController();
            a87 a87Var = (a87) obj;
            downloadController.getClass();
            gl.d3(new mi7((Object) downloadController, (Object) a87Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new or3(downloadController, a87Var, (byte) 0));
        }
    }

    public final void c(fd4 fd4Var, File file) {
        Object obj = this.a;
        vd4 vd4Var = this.e;
        byte b = 27;
        if (!fd4Var.y && fd4Var.z) {
            vd4.K.d(new kw2(vd4Var, fd4Var.e1, fd4Var, b), 0L);
            return;
        }
        fe4 F = vd4.F(obj);
        if (F != null) {
            ge4 ge4Var = vd4Var.getFileLoader().d;
            ge4Var.getClass();
            if (file != null) {
                ge4Var.h(new kw2(ge4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof a87) {
            a87 a87Var = (a87) obj;
            if (this.b != null && a87Var.P) {
                tr3 downloadController = vd4Var.getDownloadController();
                downloadController.getClass();
                if (a87Var.F0() != null) {
                    gl.d3(new qr3(downloadController, a87Var.F0(), a87Var, (byte) 1));
                }
            }
        }
        if (!fd4Var.y) {
            vd4Var.x.remove(this.c);
            sp5 sp5Var = vd4Var.F;
            if (sp5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                sp5Var.b.u.remove(str);
                gl.d3(new y52(sp5Var, file, str, sp5Var.a, obj2, b2));
            }
        }
        vd4.K.d(new kw2(vd4Var, fd4Var.e1, fd4Var, b), 0L);
    }
}
