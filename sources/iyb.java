// default package

import android.graphics.Point;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class iyb extends p1e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu7 b;

    public /* synthetic */ iyb(nu7 nu7Var, byte b) {
        this.a = b;
        this.b = nu7Var;
    }

    @Override // p1e
    public final void a() {
        switch (this.a) {
            case 1:
                ((vsc) this.b).w.invalidate();
                break;
        }
    }

    @Override // p1e
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = am.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((zyb) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
