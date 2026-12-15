// default package

import android.graphics.Point;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h0c extends t3e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov7 b;

    public /* synthetic */ h0c(ov7 ov7Var, byte b) {
        this.a = b;
        this.b = ov7Var;
    }

    @Override // t3e
    public final void a() {
        switch (this.a) {
            case 1:
                ((yuc) this.b).w.invalidate();
                break;
        }
    }

    @Override // t3e
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = bm.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((y0c) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
