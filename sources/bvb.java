// default package

import android.graphics.Point;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bvb extends jyd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr7 b;

    public /* synthetic */ bvb(jr7 jr7Var, byte b) {
        this.a = b;
        this.b = jr7Var;
    }

    @Override // jyd
    public final void a() {
        switch (this.a) {
            case 1:
                ((spc) this.b).w.invalidate();
                break;
        }
    }

    @Override // jyd
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = gl.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((svb) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
