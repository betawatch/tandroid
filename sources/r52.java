// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;

    public /* synthetic */ r52(c62 c62Var, byte b) {
        this.a = b;
        this.b = c62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
            case 3:
                c62Var.d0();
                break;
            case 1:
                c62Var.q0();
                break;
            case 2:
                double[] dArr = c62Var.d.z4;
                c62Var.v0(dArr[0], dArr[1]);
                break;
            case 4:
                c62Var.getClass();
                pl.e3(new r52(c62Var, (byte) 7));
                break;
            case 5:
                hh6 hh6Var = c62Var.f0;
                c62Var.r0();
                if (!c62Var.C0) {
                    q45 q45Var = c62Var.V;
                    if (q45Var != null && (location = c62Var.A0) != null) {
                        location.setLatitude(((do5) q45Var.d().b).a);
                        c62Var.A0.setLongitude(((do5) c62Var.V.d().b).b);
                    }
                    hh6Var.L(c62Var.A0);
                    hh6Var.H();
                    break;
                } else {
                    c62Var.C0 = false;
                    break;
                }
            case 6:
                View view = c62Var.d0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = c62Var.d0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                c62Var.r0();
                break;
            case 8:
                c62Var.v0(0.0d, 0.0d);
                break;
            default:
                c62Var.d.e.g();
                c62Var.invalidate();
                break;
        }
    }
}
