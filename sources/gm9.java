// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im9 b;

    public /* synthetic */ gm9(im9 im9Var, byte b) {
        this.a = b;
        this.b = im9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        im9 im9Var = this.b;
        switch (b) {
            case 0:
                im9Var.v0 = false;
                im9Var.D0 = false;
                im9Var.z0 = SystemClock.elapsedRealtime();
                im9Var.y0 = true;
                im9Var.A0 = false;
                im9Var.N.c(false);
                im9Var.O.c(false);
                im9Var.P.c(false);
                ((mtb) im9Var.a).e(true);
                break;
            case 1:
                im9Var.U = System.currentTimeMillis();
                im9Var.V = 0L;
                im9Var.v0 = true;
                ((mtb) im9Var.a).a.N0.a(0L, true);
                break;
            case 2:
                if (!im9Var.v0 && !im9Var.b()) {
                    if (!((mtb) im9Var.a).a.Z()) {
                        im9Var.A0 = false;
                        im9Var.N.c(false);
                        im9Var.O.c(false);
                        im9Var.P.c(false);
                        break;
                    } else {
                        im9Var.D0 = true;
                        im9Var.E0 = true;
                        ((mtb) im9Var.a).f(new gm9(im9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!im9Var.v0 && !im9Var.b()) {
                    stb stbVar = ((mtb) im9Var.a).a.F0;
                    if (stbVar != null) {
                        stbVar.toggleDual();
                    }
                    im9Var.d(360.0f);
                    im9Var.A0 = false;
                    im9Var.N.c(false);
                    im9Var.O.c(false);
                    im9Var.P.c(false);
                    break;
                }
                break;
            default:
                im9Var.U = System.currentTimeMillis();
                im9Var.v0 = true;
                hm9 hm9Var = im9Var.a;
                im9Var.V = 0L;
                ((mtb) hm9Var).a.N0.a(0L, true);
                break;
        }
    }
}
