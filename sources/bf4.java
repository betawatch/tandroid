// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bf4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ df4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public bf4(df4 df4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = df4Var;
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
    public final void a(ne4 ne4Var, long j, long j2) {
        int i;
        br5 br5Var = this.e.F;
        if (br5Var != null) {
            rr5 rr5Var = br5Var.b;
            String str = this.c;
            rr5Var.u.put(str, new long[]{j, j2});
            if (!rr5Var.h.isEmpty() && (i = ne4Var.J) > 0) {
                long j3 = i;
                if (ne4Var.a0 > j3) {
                    ArrayList arrayList = ne4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((le4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                if4.g(th, true);
                            }
                        }
                    }
                    rr5Var.s.b(new ei4((Object) br5Var, (Object) str, (Object) ne4Var, (byte) 25));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = ne4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                ne4Var.L = elapsedRealtime;
                ul.e3(new o40(br5Var.a, j, j2, str));
            }
        }
    }

    public final void b(ne4 ne4Var, int i) {
        int i2;
        Object obj = this.a;
        df4 df4Var = this.e;
        ConcurrentHashMap concurrentHashMap = df4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        df4.K.c(new ix2(df4Var, ne4Var.e1, ne4Var, (byte) 27), 0L);
        br5 br5Var = df4Var.F;
        if (br5Var != null) {
            br5Var.b.u.remove(str);
            i2 = i;
            ul.e3(new hr1((Object) br5Var, (Object) str, i2, br5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof k97) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            ss3 downloadController = df4Var.getDownloadController();
            k97 k97Var = (k97) obj;
            downloadController.getClass();
            ul.e3(new wj7((Object) downloadController, (Object) k97Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new ns3(downloadController, k97Var, (byte) 0));
        }
    }

    public final void c(ne4 ne4Var, File file) {
        Object obj = this.a;
        df4 df4Var = this.e;
        byte b = 27;
        if (!ne4Var.y && ne4Var.z) {
            df4.K.c(new ix2(df4Var, ne4Var.e1, ne4Var, b), 0L);
            return;
        }
        of4 F = df4.F(obj);
        if (F != null) {
            pf4 pf4Var = df4Var.getFileLoader().d;
            pf4Var.getClass();
            if (file != null) {
                pf4Var.i(new ix2(pf4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof k97) {
            k97 k97Var = (k97) obj;
            if (this.b != null && k97Var.P) {
                ss3 downloadController = df4Var.getDownloadController();
                downloadController.getClass();
                if (k97Var.F0() != null) {
                    ul.e3(new ps3(downloadController, k97Var.F0(), k97Var, (byte) 1));
                }
            }
        }
        if (!ne4Var.y) {
            df4Var.x.remove(this.c);
            br5 br5Var = df4Var.F;
            if (br5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                br5Var.b.u.remove(str);
                ul.e3(new q62(br5Var, file, str, br5Var.a, obj2, b2));
            }
        }
        df4.K.c(new ix2(df4Var, ne4Var.e1, ne4Var, b), 0L);
    }
}
