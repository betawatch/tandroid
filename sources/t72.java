// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class t72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f82 b;

    public /* synthetic */ t72(f82 f82Var, byte b) {
        this.a = b;
        this.b = f82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        f82 f82Var = this.b;
        switch (b) {
            case 0:
            case 3:
                f82Var.d0();
                break;
            case 1:
                f82Var.q0();
                break;
            case 2:
                double[] dArr = f82Var.d.C4;
                f82Var.w0(dArr[0], dArr[1]);
                break;
            case 4:
                f82Var.getClass();
                cn.g3(new t72(f82Var, (byte) 7));
                break;
            case 5:
                cq6 cq6Var = f82Var.i0;
                f82Var.r0();
                if (!f82Var.F0) {
                    pc5 pc5Var = f82Var.b0;
                    if (pc5Var != null && (location = f82Var.D0) != null) {
                        location.setLatitude(((hw5) pc5Var.d().b).a);
                        f82Var.D0.setLongitude(((hw5) f82Var.b0.d().b).b);
                    }
                    cq6Var.L(f82Var.D0);
                    cq6Var.H();
                    break;
                } else {
                    f82Var.F0 = false;
                    break;
                }
                break;
            case 6:
                View view = f82Var.g0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = f82Var.g0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                f82Var.r0();
                break;
            case 8:
                f82Var.w0(0.0d, 0.0d);
                break;
            default:
                f82Var.o();
                f82Var.invalidate();
                break;
        }
    }
}
