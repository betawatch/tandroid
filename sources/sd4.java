// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class sd4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ ud4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public sd4(ud4 ud4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = ud4Var;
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
    public final void a(ed4 ed4Var, long j, long j2) {
        int i;
        rp5 rp5Var = this.e.F;
        if (rp5Var != null) {
            hq5 hq5Var = rp5Var.b;
            String str = this.c;
            hq5Var.u.put(str, new long[]{j, j2});
            if (!hq5Var.h.isEmpty() && (i = ed4Var.J) > 0) {
                long j3 = i;
                if (ed4Var.a0 > j3) {
                    ArrayList arrayList = ed4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((cd4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                zd4.g(th, true);
                            }
                        }
                    }
                    hq5Var.s.c(new tg4((Object) rp5Var, (Object) str, (Object) ed4Var, (byte) 25));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = ed4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                ed4Var.L = elapsedRealtime;
                gl.d3(new v30(rp5Var.a, j, j2, str));
            }
        }
    }

    public final void b(ed4 ed4Var, int i) {
        int i2;
        Object obj = this.a;
        ud4 ud4Var = this.e;
        ConcurrentHashMap concurrentHashMap = ud4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        ud4.K.d(new kw2(ud4Var, ed4Var.e1, ed4Var, (byte) 27), 0L);
        rp5 rp5Var = ud4Var.F;
        if (rp5Var != null) {
            rp5Var.b.u.remove(str);
            i2 = i;
            gl.d3(new oq1((Object) rp5Var, (Object) str, i2, rp5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof z77) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            sr3 downloadController = ud4Var.getDownloadController();
            z77 z77Var = (z77) obj;
            downloadController.getClass();
            gl.d3(new li7((Object) downloadController, (Object) z77Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new nr3(downloadController, z77Var, (byte) 0));
        }
    }

    public final void c(ed4 ed4Var, File file) {
        Object obj = this.a;
        ud4 ud4Var = this.e;
        byte b = 27;
        if (!ed4Var.y && ed4Var.z) {
            ud4.K.d(new kw2(ud4Var, ed4Var.e1, ed4Var, b), 0L);
            return;
        }
        ee4 F = ud4.F(obj);
        if (F != null) {
            fe4 fe4Var = ud4Var.getFileLoader().d;
            fe4Var.getClass();
            if (file != null) {
                fe4Var.h(new kw2(fe4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            if (this.b != null && z77Var.P) {
                sr3 downloadController = ud4Var.getDownloadController();
                downloadController.getClass();
                if (z77Var.F0() != null) {
                    gl.d3(new pr3(downloadController, z77Var.F0(), z77Var, (byte) 1));
                }
            }
        }
        if (!ed4Var.y) {
            ud4Var.x.remove(this.c);
            rp5 rp5Var = ud4Var.F;
            if (rp5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                rp5Var.b.u.remove(str);
                gl.d3(new y52(rp5Var, file, str, rp5Var.a, obj2, b2));
            }
        }
        ud4.K.d(new kw2(ud4Var, ed4Var.e1, ed4Var, b), 0L);
    }
}
