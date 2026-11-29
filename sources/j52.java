// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t52 b;

    public /* synthetic */ j52(t52 t52Var, byte b) {
        this.a = b;
        this.b = t52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        t52 t52Var = this.b;
        switch (b) {
            case 0:
            case 3:
                t52Var.O();
                break;
            case 1:
                t52Var.c0();
                break;
            case 2:
                double[] dArr = t52Var.b.x4;
                t52Var.g0(dArr[0], dArr[1]);
                break;
            case 4:
                t52Var.getClass();
                hm.c3(new j52(t52Var, (byte) 7));
                break;
            case 5:
                ue6 ue6Var = t52Var.L;
                if (!t52Var.l0) {
                    p25 p25Var = t52Var.E;
                    if (p25Var != null && (location = t52Var.j0) != null) {
                        location.setLatitude(((ul5) p25Var.d().b).a);
                        t52Var.j0.setLongitude(((ul5) t52Var.E.d().b).b);
                    }
                    ue6Var.L(t52Var.j0);
                    ue6Var.H();
                    break;
                } else {
                    t52Var.l0 = false;
                    break;
                }
            case 6:
                View view = t52Var.J;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = t52Var.J;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                break;
            default:
                t52Var.g0(0.0d, 0.0d);
                break;
        }
    }
}
