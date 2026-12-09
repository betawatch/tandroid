// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l62 b;

    public /* synthetic */ a62(l62 l62Var, byte b) {
        this.a = b;
        this.b = l62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        l62 l62Var = this.b;
        switch (b) {
            case 0:
            case 3:
                l62Var.d0();
                break;
            case 1:
                l62Var.q0();
                break;
            case 2:
                double[] dArr = l62Var.d.z4;
                l62Var.v0(dArr[0], dArr[1]);
                break;
            case 4:
                l62Var.getClass();
                bm.f3(new a62(l62Var, (byte) 7));
                break;
            case 5:
                ri6 ri6Var = l62Var.f0;
                l62Var.r0();
                if (!l62Var.C0) {
                    a65 a65Var = l62Var.V;
                    if (a65Var != null && (location = l62Var.A0) != null) {
                        location.setLatitude(((np5) a65Var.d().b).a);
                        l62Var.A0.setLongitude(((np5) l62Var.V.d().b).b);
                    }
                    ri6Var.L(l62Var.A0);
                    ri6Var.H();
                    break;
                } else {
                    l62Var.C0 = false;
                    break;
                }
            case 6:
                View view = l62Var.d0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = l62Var.d0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                l62Var.r0();
                break;
            case 8:
                l62Var.v0(0.0d, 0.0d);
                break;
            default:
                l62Var.d.e.g();
                l62Var.invalidate();
                break;
        }
    }
}
