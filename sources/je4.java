// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class je4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ le4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public je4(le4 le4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = le4Var;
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
    public final void a(wd4 wd4Var, long j, long j2) {
        int i;
        pe peVar = this.e.I;
        if (peVar != null) {
            sq5 sq5Var = (sq5) peVar.c;
            String str = this.c;
            sq5Var.u.put(str, new long[]{j, j2});
            if (!sq5Var.h.isEmpty() && (i = wd4Var.J) > 0) {
                long j3 = i;
                if (wd4Var.Z > j3) {
                    ArrayList arrayList = wd4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((ud4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                qe4.g(th, true);
                            }
                        }
                    }
                    sq5Var.s.b(new ih4((Object) peVar, (Object) str, (Object) wd4Var, (byte) 27));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = wd4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                wd4Var.L = elapsedRealtime;
                pm.h3(new i50(peVar.b, j, j2, str));
            }
        }
    }

    public final void b(wd4 wd4Var, int i) {
        int i2;
        Object obj = this.a;
        le4 le4Var = this.e;
        ConcurrentHashMap concurrentHashMap = le4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        le4.N.c(new ov2(le4Var, wd4Var.b1, wd4Var, (byte) 28), 0L);
        pe peVar = le4Var.I;
        if (peVar != null) {
            ((sq5) peVar.c).u.remove(str);
            i2 = i;
            pm.h3(new rq1((Object) peVar, (Object) str, i2, peVar.b, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof z77) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            ls3 downloadController = le4Var.getDownloadController();
            z77 z77Var = (z77) obj;
            downloadController.getClass();
            pm.h3(new rg7((Object) downloadController, (Object) z77Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new gs3(downloadController, z77Var, (byte) 0));
        }
    }

    public final void c(wd4 wd4Var, File file) {
        Object obj = this.a;
        le4 le4Var = this.e;
        byte b = 28;
        if (!wd4Var.y && wd4Var.z) {
            le4.N.c(new ov2(le4Var, wd4Var.b1, wd4Var, b), 0L);
            return;
        }
        xe4 G = le4.G(obj);
        if (G != null) {
            ye4 ye4Var = le4Var.getFileLoader().d;
            ye4Var.getClass();
            if (file != null) {
                ye4Var.i(new ov2(ye4Var, file, G, (byte) 29));
            }
        }
        if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            if (this.b != null && z77Var.P) {
                ls3 downloadController = le4Var.getDownloadController();
                downloadController.getClass();
                if (z77Var.I0() != null) {
                    pm.h3(new is3(downloadController, z77Var.I0(), z77Var, (byte) 1));
                }
            }
        }
        if (!wd4Var.y) {
            le4Var.x.remove(this.c);
            pe peVar = le4Var.I;
            if (peVar != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                ((sq5) peVar.c).u.remove(str);
                pm.h3(new g52(peVar, file, str, peVar.b, obj2, b2));
            }
        }
        le4.N.c(new ov2(le4Var, wd4Var.b1, wd4Var, b), 0L);
    }
}
