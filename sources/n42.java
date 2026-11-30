// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x42 b;

    public /* synthetic */ n42(x42 x42Var, byte b) {
        this.a = b;
        this.b = x42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
            case 3:
                x42Var.O();
                break;
            case 1:
                x42Var.c0();
                break;
            case 2:
                double[] dArr = x42Var.b.x4;
                x42Var.g0(dArr[0], dArr[1]);
                break;
            case 4:
                x42Var.getClass();
                hl.d3(new n42(x42Var, (byte) 7));
                break;
            case 5:
                ef6 ef6Var = x42Var.L;
                if (!x42Var.l0) {
                    p25 p25Var = x42Var.E;
                    if (p25Var != null && (location = x42Var.j0) != null) {
                        location.setLatitude(((dm5) p25Var.d().b).a);
                        x42Var.j0.setLongitude(((dm5) x42Var.E.d().b).b);
                    }
                    ef6Var.L(x42Var.j0);
                    ef6Var.H();
                    break;
                } else {
                    x42Var.l0 = false;
                    break;
                }
            case 6:
                View view = x42Var.J;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = x42Var.J;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                break;
            default:
                x42Var.g0(0.0d, 0.0d);
                break;
        }
    }
}
