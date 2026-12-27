// default package

import android.graphics.Point;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jsd extends zyf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m28 b;

    public /* synthetic */ jsd(m28 m28Var, byte b) {
        this.a = b;
        this.b = m28Var;
    }

    @Override // zyf
    public final void a() {
        switch (this.a) {
            case 1:
                ((jpe) this.b).w.invalidate();
                break;
        }
    }

    @Override // zyf
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = an.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((atd) this.b).C0.invalidate();
                    break;
                }
                break;
        }
    }
}
