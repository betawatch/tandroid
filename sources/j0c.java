// default package

import android.graphics.Point;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j0c extends v3e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv7 b;

    public /* synthetic */ j0c(qv7 qv7Var, byte b) {
        this.a = b;
        this.b = qv7Var;
    }

    @Override // v3e
    public final void a() {
        switch (this.a) {
            case 1:
                ((avc) this.b).w.invalidate();
                break;
        }
    }

    @Override // v3e
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = bm.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((a1c) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
