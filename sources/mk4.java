// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mk4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ ok4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public mk4(ok4 ok4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = ok4Var;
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
    public final void a(yj4 yj4Var, long j, long j2) {
        int i;
        gz5 gz5Var = this.e.I;
        if (gz5Var != null) {
            wz5 wz5Var = gz5Var.b;
            String str = this.c;
            wz5Var.u.put(str, new long[]{j, j2});
            if (!wz5Var.h.isEmpty() && (i = yj4Var.K) > 0) {
                long j3 = i;
                if (yj4Var.b0 > j3) {
                    ArrayList arrayList = yj4Var.N;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((wj4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                tk4.g(th, true);
                            }
                        }
                    }
                    wz5Var.s.b(new qn4((Object) gz5Var, (Object) str, (Object) yj4Var, (byte) 26));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = yj4Var.M;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                yj4Var.M = elapsedRealtime;
                cn.g3(new e60(gz5Var.a, j, j2, str));
            }
        }
    }

    public final void b(yj4 yj4Var, int i) {
        int i2;
        Object obj = this.a;
        ok4 ok4Var = this.e;
        ConcurrentHashMap concurrentHashMap = ok4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        ok4.N.c(new x33(ok4Var, yj4Var.f1, yj4Var, (byte) 27), 0L);
        gz5 gz5Var = ok4Var.I;
        if (gz5Var != null) {
            gz5Var.b.u.remove(str);
            i2 = i;
            cn.g3(new at1((Object) gz5Var, (Object) str, i2, gz5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof fi7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            ix3 downloadController = ok4Var.getDownloadController();
            fi7 fi7Var = (fi7) obj;
            downloadController.getClass();
            cn.g3(new us7((Object) downloadController, (Object) fi7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new dx3(downloadController, fi7Var, (byte) 0));
        }
    }

    public final void c(yj4 yj4Var, File file) {
        Object obj = this.a;
        ok4 ok4Var = this.e;
        byte b = 27;
        if (!yj4Var.z && yj4Var.A) {
            ok4.N.c(new x33(ok4Var, yj4Var.f1, yj4Var, b), 0L);
            return;
        }
        al4 G = ok4.G(obj);
        if (G != null) {
            bl4 bl4Var = ok4Var.getFileLoader().d;
            bl4Var.getClass();
            if (file != null) {
                bl4Var.i(new x33(bl4Var, file, G, (byte) 28));
            }
        }
        if (obj instanceof fi7) {
            fi7 fi7Var = (fi7) obj;
            if (this.b != null && fi7Var.P) {
                ix3 downloadController = ok4Var.getDownloadController();
                downloadController.getClass();
                if (fi7Var.I0() != null) {
                    cn.g3(new fx3(downloadController, fi7Var.I0(), fi7Var, (byte) 1));
                }
            }
        }
        if (!yj4Var.z) {
            ok4Var.x.remove(this.c);
            gz5 gz5Var = ok4Var.I;
            if (gz5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                gz5Var.b.u.remove(str);
                cn.g3(new q82(gz5Var, file, str, gz5Var.a, obj2, b2));
            }
        }
        ok4.N.c(new x33(ok4Var, yj4Var.f1, yj4Var, b), 0L);
    }
}
