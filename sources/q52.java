// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;

    public /* synthetic */ q52(c62 c62Var, byte b) {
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
                c62Var.r0();
                break;
            case 2:
                double[] dArr = c62Var.d.z4;
                c62Var.w0(dArr[0], dArr[1]);
                break;
            case 4:
                c62Var.getClass();
                bm.g3(new q52(c62Var, (byte) 7));
                break;
            case 5:
                dk6 dk6Var = c62Var.f0;
                c62Var.s0();
                if (!c62Var.C0) {
                    d75 d75Var = c62Var.V;
                    if (d75Var != null && (location = c62Var.A0) != null) {
                        location.setLatitude(((xq5) d75Var.d().b).a);
                        c62Var.A0.setLongitude(((xq5) c62Var.V.d().b).b);
                    }
                    dk6Var.L(c62Var.A0);
                    dk6Var.H();
                    break;
                } else {
                    c62Var.C0 = false;
                    break;
                }
                break;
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
                c62Var.s0();
                break;
            case 8:
                c62Var.w0(0.0d, 0.0d);
                break;
            default:
                c62Var.o();
                c62Var.invalidate();
                break;
        }
    }
}
