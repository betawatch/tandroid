// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class oo9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bp9 b;
    public final /* synthetic */ yo9 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ File e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int h;
    public final /* synthetic */ int n;
    public final /* synthetic */ xad r;

    public /* synthetic */ oo9(bp9 bp9Var, yo9 yo9Var, long j, File file, boolean z, int i, int i2, xad xadVar) {
        this.b = bp9Var;
        this.c = yo9Var;
        this.d = j;
        this.e = file;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = xadVar;
    }

    private final void a() {
        bp9 bp9Var = this.b;
        yo9 yo9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        int i = this.h;
        int i2 = this.n;
        xad xadVar = this.r;
        synchronized (bp9Var.g) {
            if (bp9Var.M || yo9Var.d || yo9Var.e) {
                return;
            }
            yo9Var.e = true;
            bp9Var.e.b(yo9Var.a, file.length(), file);
            bp9Var.i.post(new oo9(bp9Var, yo9Var, j, file, z, i, i2, xadVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        xad xadVar;
        bp9 bp9Var;
        w80 w80Var;
        w80 w80Var2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                bp9 bp9Var2 = this.b;
                yo9 yo9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                xad xadVar2 = this.r;
                int i3 = bp9Var2.l0;
                if (i3 == 10 || i3 == 9) {
                    return;
                }
                bp9Var2.F(8);
                fn9 fn9Var = bp9Var2.o;
                StringBuilder sb = new StringBuilder("output completed: generation=");
                sb.append(yo9Var.a);
                sb.append(", durationMs=");
                sb.append(j);
                sb.append(", size=");
                sb.append(file.length());
                String str = ", hasAudio=";
                sb.append(", hasAudio=");
                sb.append(z);
                fn9Var.b(sb.toString());
                bp9Var2.t("completed");
                ya3 ya3Var = bp9Var2.d;
                long j2 = yo9Var.a;
                s sVar = (s) ya3Var.b;
                ns5 ns5Var = sVar.f0;
                if (ns5Var == null) {
                    bp9Var = bp9Var2;
                } else {
                    sVar.f0 = null;
                    sVar.o0 = true;
                    jre jreVar = sVar.d0;
                    if (jreVar == 0) {
                        xadVar = xadVar2;
                        bp9Var = bp9Var2;
                        w80Var2 = null;
                    } else {
                        synchronized (jreVar) {
                            try {
                                try {
                                    ire ireVar = (ire) jreVar.c.get(Long.valueOf(j2));
                                    if (ireVar != null) {
                                        if (!ireVar.e) {
                                            xadVar = xadVar2;
                                            bp9Var = bp9Var2;
                                            w80Var = new w80(Math.max(ireVar.c, file.length()), ireVar.f, ireVar.g, ireVar.h, ireVar.i);
                                        }
                                    }
                                    xadVar = xadVar2;
                                    bp9Var = bp9Var2;
                                    w80Var = new w80(file.length(), (qzb) null, (kzb) null, (byte[]) null, (byte[]) null);
                                } catch (Throwable th) {
                                    th = th;
                                    str = jreVar;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        w80Var2 = w80Var;
                    }
                    bmf o = sVar.o(file, j, w80Var2);
                    o.u = !z;
                    o.h = i;
                    o.k = i;
                    o.i = i2;
                    o.l = i2;
                    o.t = xadVar;
                    vp6 vp6Var = new vp6(0, file.getAbsolutePath(), 0, true, 0, 0);
                    vp6Var.x = ns5Var.c;
                    vp6Var.y = ns5Var.d;
                    sVar.f.L(vp6Var, o, ns5Var.a, ns5Var.b, false, ns5Var.e);
                    jre jreVar2 = sVar.d0;
                    if (jreVar2 != null) {
                        jreVar2.d(false);
                    }
                    sVar.d0 = null;
                    MediaController.x().W(false);
                    if (sVar.h0) {
                        sVar.h0 = false;
                        sVar.W = null;
                    }
                }
                if (bp9Var.L) {
                    bp9Var.A();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ oo9(bp9 bp9Var, yo9 yo9Var, File file, long j, boolean z, int i, int i2, xad xadVar) {
        this.b = bp9Var;
        this.c = yo9Var;
        this.e = file;
        this.d = j;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = xadVar;
    }
}
