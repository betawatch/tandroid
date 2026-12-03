// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d62 b;

    public /* synthetic */ s52(d62 d62Var, byte b) {
        this.a = b;
        this.b = d62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        d62 d62Var = this.b;
        switch (b) {
            case 0:
            case 3:
                d62Var.d0();
                break;
            case 1:
                d62Var.q0();
                break;
            case 2:
                double[] dArr = d62Var.d.z4;
                d62Var.v0(dArr[0], dArr[1]);
                break;
            case 4:
                d62Var.getClass();
                pl.e3(new s52(d62Var, (byte) 7));
                break;
            case 5:
                xg6 xg6Var = d62Var.f0;
                d62Var.r0();
                if (!d62Var.C0) {
                    i45 i45Var = d62Var.V;
                    if (i45Var != null && (location = d62Var.A0) != null) {
                        location.setLatitude(((wn5) i45Var.d().b).a);
                        d62Var.A0.setLongitude(((wn5) d62Var.V.d().b).b);
                    }
                    xg6Var.L(d62Var.A0);
                    xg6Var.H();
                    break;
                } else {
                    d62Var.C0 = false;
                    break;
                }
            case 6:
                View view = d62Var.d0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = d62Var.d0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                d62Var.r0();
                break;
            case 8:
                d62Var.v0(0.0d, 0.0d);
                break;
            default:
                d62Var.d.e.g();
                d62Var.invalidate();
                break;
        }
    }
}
