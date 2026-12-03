// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                ol.d3(new r52(c62Var, (byte) 7));
                break;
            case 5:
                vg6 vg6Var = c62Var.f0;
                c62Var.r0();
                if (!c62Var.C0) {
                    g45 g45Var = c62Var.V;
                    if (g45Var != null && (location = c62Var.A0) != null) {
                        location.setLatitude(((un5) g45Var.d().b).a);
                        c62Var.A0.setLongitude(((un5) c62Var.V.d().b).b);
                    }
                    vg6Var.L(c62Var.A0);
                    vg6Var.H();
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
