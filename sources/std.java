// default package

import android.graphics.Point;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class std extends k0g {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a38 b;

    public /* synthetic */ std(a38 a38Var, byte b) {
        this.a = b;
        this.b = a38Var;
    }

    @Override // k0g
    public final void a() {
        switch (this.a) {
            case 1:
                ((yqe) this.b).w.invalidate();
                break;
        }
    }

    @Override // k0g
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = an.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((jud) this.b).C0.invalidate();
                    break;
                }
                break;
        }
    }
}
