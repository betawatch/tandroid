// default package

import android.graphics.Point;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class myb extends w1e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu7 b;

    public /* synthetic */ myb(zu7 zu7Var, byte b) {
        this.a = b;
        this.b = zu7Var;
    }

    @Override // w1e
    public final void a() {
        switch (this.a) {
            case 1:
                ((etc) this.b).w.invalidate();
                break;
        }
    }

    @Override // w1e
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = bm.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((dzb) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
