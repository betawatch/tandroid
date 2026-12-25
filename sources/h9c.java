// default package

import android.graphics.Point;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h9c extends vfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r28 b;

    public /* synthetic */ h9c(r28 r28Var, byte b) {
        this.a = b;
        this.b = r28Var;
    }

    @Override // vfe
    public final void a() {
        switch (this.a) {
            case 1:
                ((h6d) this.b).w.invalidate();
                break;
        }
    }

    @Override // vfe
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = cn.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((y9c) this.b).C0.invalidate();
                    break;
                }
                break;
        }
    }
}
