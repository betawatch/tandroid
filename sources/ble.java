// default package

import android.graphics.Point;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ble extends crg {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv7 b;

    public /* synthetic */ ble(uv7 uv7Var, byte b) {
        this.a = b;
        this.b = uv7Var;
    }

    @Override // crg
    public final void a() {
        switch (this.a) {
            case 1:
                ((lhf) this.b).w.invalidate();
                break;
        }
    }

    @Override // crg
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = nm.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((ple) this.b).C0.invalidate();
                    break;
                }
                break;
        }
    }
}
