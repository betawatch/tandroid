// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class p52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b62 b;

    public /* synthetic */ p52(b62 b62Var, byte b) {
        this.a = b;
        this.b = b62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        b62 b62Var = this.b;
        switch (b) {
            case 0:
            case 3:
                b62Var.e0();
                break;
            case 1:
                b62Var.r0();
                break;
            case 2:
                double[] dArr = b62Var.d.C4;
                b62Var.w0(dArr[0], dArr[1]);
                break;
            case 4:
                b62Var.getClass();
                nm.h3(new p52(b62Var, (byte) 7));
                break;
            case 5:
                mk6 mk6Var = b62Var.i0;
                b62Var.s0();
                if (!b62Var.F0) {
                    k85 k85Var = b62Var.b0;
                    if (k85Var != null && (location = b62Var.D0) != null) {
                        location.setLatitude(((pq5) k85Var.d().b).a);
                        b62Var.D0.setLongitude(((pq5) b62Var.b0.d().b).b);
                    }
                    mk6Var.L(b62Var.D0);
                    mk6Var.H();
                    break;
                } else {
                    b62Var.F0 = false;
                    break;
                }
                break;
            case 6:
                View view = b62Var.g0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = b62Var.g0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                b62Var.s0();
                break;
            case 8:
                b62Var.w0(0.0d, 0.0d);
                break;
            default:
                b62Var.o();
                b62Var.invalidate();
                break;
        }
    }
}
