// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l5a implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ y5a b;
    public final /* synthetic */ u5a c;
    public final /* synthetic */ long d;
    public final /* synthetic */ File e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int h;
    public final /* synthetic */ int n;
    public final /* synthetic */ vec r;

    public /* synthetic */ l5a(y5a y5aVar, u5a u5aVar, long j, File file, boolean z, int i, int i2, vec vecVar) {
        this.b = y5aVar;
        this.c = u5aVar;
        this.d = j;
        this.e = file;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = vecVar;
    }

    private final void a() {
        y5a y5aVar = this.b;
        u5a u5aVar = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        int i = this.h;
        int i2 = this.n;
        vec vecVar = this.r;
        synchronized (y5aVar.g) {
            if (y5aVar.M || u5aVar.d || u5aVar.e) {
                return;
            }
            u5aVar.e = true;
            ((lmd) y5aVar.e).b(u5aVar.a, file.length(), file);
            y5aVar.i.post(new l5a(y5aVar, u5aVar, j, file, z, i, i2, vecVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        vec vecVar;
        y5a y5aVar;
        kmd kmdVar;
        kmd kmdVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                y5a y5aVar2 = this.b;
                u5a u5aVar = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                vec vecVar2 = this.r;
                int i3 = y5aVar2.l0;
                if (i3 == 10 || i3 == 9) {
                    return;
                }
                y5aVar2.F(8);
                a4a a4aVar = y5aVar2.o;
                StringBuilder sb = new StringBuilder("output completed: generation=");
                sb.append(u5aVar.a);
                sb.append(", durationMs=");
                sb.append(j);
                sb.append(", size=");
                sb.append(file.length());
                String str = ", hasAudio=";
                sb.append(", hasAudio=");
                sb.append(z);
                a4aVar.b(sb.toString());
                y5aVar2.t("completed");
                gk3 gk3Var = y5aVar2.d;
                long j2 = u5aVar.a;
                s sVar = (s) gk3Var.b;
                h36 h36Var = sVar.e0;
                if (h36Var == null) {
                    y5aVar = y5aVar2;
                } else {
                    sVar.e0 = null;
                    sVar.n0 = true;
                    lmd lmdVar = sVar.c0;
                    if (lmdVar == 0) {
                        vecVar = vecVar2;
                        y5aVar = y5aVar2;
                        kmdVar2 = null;
                    } else {
                        synchronized (lmdVar) {
                            try {
                                try {
                                    jmd jmdVar = (jmd) lmdVar.c.get(Long.valueOf(j2));
                                    if (jmdVar != null) {
                                        if (!jmdVar.e) {
                                            vecVar = vecVar2;
                                            y5aVar = y5aVar2;
                                            kmdVar = new kmd(Math.max(jmdVar.c, file.length()), jmdVar.f, jmdVar.g, jmdVar.h, jmdVar.i);
                                        }
                                    }
                                    vecVar = vecVar2;
                                    y5aVar = y5aVar2;
                                    kmdVar = new kmd(file.length(), null, null, null, null);
                                } catch (Throwable th) {
                                    th = th;
                                    str = lmdVar;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        kmdVar2 = kmdVar;
                    }
                    die o = sVar.o(file, j, kmdVar2);
                    o.u = !z;
                    o.h = i;
                    o.k = i;
                    o.i = i2;
                    o.l = i2;
                    o.t = vecVar;
                    f17 f17Var = new f17(0, file.getAbsolutePath(), 0, true, 0, 0);
                    f17Var.x = h36Var.c;
                    f17Var.y = h36Var.d;
                    sVar.f.K(f17Var, o, h36Var.a, h36Var.b, false, h36Var.e);
                    lmd lmdVar2 = sVar.c0;
                    if (lmdVar2 != null) {
                        lmdVar2.d(false);
                    }
                    sVar.c0 = null;
                    MediaController.x().W(false);
                    if (sVar.g0) {
                        sVar.g0 = false;
                        sVar.V = null;
                    }
                }
                if (y5aVar.L) {
                    y5aVar.A();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ l5a(y5a y5aVar, u5a u5aVar, File file, long j, boolean z, int i, int i2, vec vecVar) {
        this.b = y5aVar;
        this.c = u5aVar;
        this.e = file;
        this.d = j;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = vecVar;
    }
}
