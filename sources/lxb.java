// default package

import android.graphics.Point;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lxb extends z0e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt7 b;

    public /* synthetic */ lxb(nt7 nt7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
    }

    @Override // z0e
    public final void a() {
        switch (this.a) {
            case 1:
                ((esc) this.b).w.invalidate();
                break;
        }
    }

    @Override // z0e
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = pl.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((cyb) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
