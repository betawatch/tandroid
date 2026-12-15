// default package

import android.graphics.Point;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f0c extends r3e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv7 b;

    public /* synthetic */ f0c(nv7 nv7Var, byte b) {
        this.a = b;
        this.b = nv7Var;
    }

    @Override // r3e
    public final void a() {
        switch (this.a) {
            case 1:
                ((wuc) this.b).w.invalidate();
                break;
        }
    }

    @Override // r3e
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = bm.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((w0c) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
