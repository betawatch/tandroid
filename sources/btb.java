// default package

import android.graphics.Point;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class btb extends vvd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp7 b;

    public /* synthetic */ btb(kp7 kp7Var, byte b) {
        this.a = b;
        this.b = kp7Var;
    }

    @Override // vvd
    public final void a() {
        switch (this.a) {
            case 1:
                ((pnc) this.b).w.invalidate();
                break;
        }
    }

    @Override // vvd
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = hm.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((stb) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
