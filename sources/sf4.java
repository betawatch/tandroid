// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sf4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ uf4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public sf4(uf4 uf4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = uf4Var;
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
    public final void a(ef4 ef4Var, long j, long j2) {
        int i;
        zs5 zs5Var = this.e.F;
        if (zs5Var != null) {
            pt5 pt5Var = zs5Var.b;
            String str = this.c;
            pt5Var.u.put(str, new long[]{j, j2});
            if (!pt5Var.h.isEmpty() && (i = ef4Var.J) > 0) {
                long j3 = i;
                if (ef4Var.a0 > j3) {
                    ArrayList arrayList = ef4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((cf4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                zf4.g(th, true);
                            }
                        }
                    }
                    pt5Var.s.b(new mj4((Object) zs5Var, (Object) str, (Object) ef4Var, (byte) 23));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = ef4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                ef4Var.L = elapsedRealtime;
                bm.f3(new u40(zs5Var.a, j, j2, str));
            }
        }
    }

    public final void b(ef4 ef4Var, int i) {
        int i2;
        Object obj = this.a;
        uf4 uf4Var = this.e;
        ConcurrentHashMap concurrentHashMap = uf4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        uf4.K.c(new g33(uf4Var, ef4Var.e1, ef4Var, (byte) 25), 0L);
        zs5 zs5Var = uf4Var.F;
        if (zs5Var != null) {
            zs5Var.b.u.remove(str);
            i2 = i;
            bm.f3(new ir1((Object) zs5Var, (Object) str, i2, zs5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof xa7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            it3 downloadController = uf4Var.getDownloadController();
            xa7 xa7Var = (xa7) obj;
            downloadController.getClass();
            bm.f3(new ml7((Object) downloadController, (Object) xa7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new dt3(downloadController, xa7Var, (byte) 0));
        }
    }

    public final void c(ef4 ef4Var, File file) {
        Object obj = this.a;
        uf4 uf4Var = this.e;
        byte b = 25;
        if (!ef4Var.y && ef4Var.z) {
            uf4.K.c(new g33(uf4Var, ef4Var.e1, ef4Var, b), 0L);
            return;
        }
        fg4 F = uf4.F(obj);
        if (F != null) {
            gg4 gg4Var = uf4Var.getFileLoader().d;
            gg4Var.getClass();
            if (file != null) {
                gg4Var.i(new g33(gg4Var, file, F, (byte) 26));
            }
        }
        if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            if (this.b != null && xa7Var.P) {
                it3 downloadController = uf4Var.getDownloadController();
                downloadController.getClass();
                if (xa7Var.F0() != null) {
                    bm.f3(new ft3(downloadController, xa7Var.F0(), xa7Var, (byte) 1));
                }
            }
        }
        if (!ef4Var.y) {
            uf4Var.x.remove(this.c);
            zs5 zs5Var = uf4Var.F;
            if (zs5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                zs5Var.b.u.remove(str);
                bm.f3(new r62(zs5Var, file, str, zs5Var.a, obj2, b2));
            }
        }
        uf4.K.c(new g33(uf4Var, ef4Var.e1, ef4Var, b), 0L);
    }
}
