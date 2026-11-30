// default package

import android.graphics.Point;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class osb extends hvd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap7 b;

    public /* synthetic */ osb(ap7 ap7Var, byte b) {
        this.a = b;
        this.b = ap7Var;
    }

    @Override // hvd
    public final void a() {
        switch (this.a) {
            case 1:
                ((enc) this.b).w.invalidate();
                break;
        }
    }

    @Override // hvd
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = gl.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((ftb) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
