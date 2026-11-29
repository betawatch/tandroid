// default package

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qr9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bs9 b;
    public final /* synthetic */ xr9 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ File e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ qr9(bs9 bs9Var, xr9 xr9Var, long j, File file, boolean z) {
        this.b = bs9Var;
        this.c = xr9Var;
        this.d = j;
        this.e = file;
        this.f = z;
    }

    private final void a() {
        bs9 bs9Var = this.b;
        xr9 xr9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        synchronized (bs9Var.g) {
            if (bs9Var.I || xr9Var.d || xr9Var.e) {
                return;
            }
            xr9Var.e = true;
            ((inb) bs9Var.e).b(xr9Var.a, file.length(), file);
            bs9Var.i.post(new qr9(bs9Var, xr9Var, j, file, z));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        hnb hnbVar;
        hnb hnbVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                bs9 bs9Var = this.b;
                xr9 xr9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = bs9Var.b0;
                if (i == 10 || i == 9) {
                    return;
                }
                bs9Var.x(8);
                bs9Var.m.b("output completed: generation=" + xr9Var.a + ", durationMs=" + j + ", size=" + file.length() + ", hasAudio=" + z);
                bs9Var.m("completed");
                dj4 dj4Var = bs9Var.d;
                long j2 = xr9Var.a;
                r rVar = (r) dj4Var.b;
                rs5 rs5Var = rVar.W;
                if (rs5Var != null) {
                    rVar.W = null;
                    rVar.m0 = true;
                    inb inbVar = rVar.U;
                    if (inbVar == null) {
                        hnbVar2 = null;
                    } else {
                        synchronized (inbVar) {
                            gnb gnbVar = (gnb) inbVar.c.get(Long.valueOf(j2));
                            if (gnbVar == null || gnbVar.e) {
                                hnbVar = new hnb(file.length(), null, null, null, null);
                            } else {
                                hnbVar = new hnb(Math.max(gnbVar.c, file.length()), gnbVar.f, gnbVar.g, gnbVar.h, gnbVar.i);
                            }
                        }
                        hnbVar2 = hnbVar;
                    }
                    qhc i2 = rVar.i(file, j, hnbVar2);
                    i2.t = !z;
                    lq6 lq6Var = new lq6(0, file.getAbsolutePath(), 0, true, 0, 0);
                    lq6Var.x = rs5Var.c;
                    lq6Var.y = rs5Var.d;
                    rVar.f.G(lq6Var, i2, rs5Var.a, rs5Var.b, false, rs5Var.e);
                    inb inbVar2 = rVar.U;
                    if (inbVar2 != null) {
                        inbVar2.d(false);
                    }
                    rVar.U = null;
                    MediaController.z().b0(false);
                    if (rVar.b0) {
                        rVar.b0 = false;
                        rVar.Q = null;
                    }
                }
                if (bs9Var.H) {
                    bs9Var.s();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ qr9(bs9 bs9Var, xr9 xr9Var, File file, long j, boolean z) {
        this.b = bs9Var;
        this.c = xr9Var;
        this.e = file;
        this.d = j;
        this.f = z;
    }
}
