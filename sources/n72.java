// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z72 b;

    public /* synthetic */ n72(z72 z72Var, byte b) {
        this.a = b;
        this.b = z72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        z72 z72Var = this.b;
        switch (b) {
            case 0:
            case 3:
                z72Var.d0();
                break;
            case 1:
                z72Var.r0();
                break;
            case 2:
                double[] dArr = z72Var.d.C4;
                z72Var.w0(dArr[0], dArr[1]);
                break;
            case 4:
                z72Var.getClass();
                an.h3(new n72(z72Var, (byte) 7));
                break;
            case 5:
                wp6 wp6Var = z72Var.i0;
                z72Var.s0();
                if (!z72Var.F0) {
                    lc5 lc5Var = z72Var.b0;
                    if (lc5Var != null && (location = z72Var.D0) != null) {
                        location.setLatitude(((aw5) lc5Var.d().b).a);
                        z72Var.D0.setLongitude(((aw5) z72Var.b0.d().b).b);
                    }
                    wp6Var.L(z72Var.D0);
                    wp6Var.H();
                    break;
                } else {
                    z72Var.F0 = false;
                    break;
                }
                break;
            case 6:
                View view = z72Var.g0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = z72Var.g0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                z72Var.s0();
                break;
            case 8:
                z72Var.w0(0.0d, 0.0d);
                break;
            default:
                z72Var.o();
                z72Var.invalidate();
                break;
        }
    }
}
