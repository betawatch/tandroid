// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p52 b;

    public /* synthetic */ e52(p52 p52Var, byte b) {
        this.a = b;
        this.b = p52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
            case 3:
                p52Var.d0();
                break;
            case 1:
                p52Var.q0();
                break;
            case 2:
                double[] dArr = p52Var.d.z4;
                p52Var.v0(dArr[0], dArr[1]);
                break;
            case 4:
                p52Var.getClass();
                gl.d3(new e52(p52Var, (byte) 7));
                break;
            case 5:
                bg6 bg6Var = p52Var.f0;
                p52Var.r0();
                if (!p52Var.C0) {
                    m35 m35Var = p52Var.V;
                    if (m35Var != null && (location = p52Var.A0) != null) {
                        location.setLatitude(((an5) m35Var.d().b).a);
                        p52Var.A0.setLongitude(((an5) p52Var.V.d().b).b);
                    }
                    bg6Var.L(p52Var.A0);
                    bg6Var.H();
                    break;
                } else {
                    p52Var.C0 = false;
                    break;
                }
            case 6:
                View view = p52Var.d0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = p52Var.d0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                p52Var.r0();
                break;
            case 8:
                p52Var.v0(0.0d, 0.0d);
                break;
            default:
                p52Var.d.e.g();
                p52Var.invalidate();
                break;
        }
    }
}
