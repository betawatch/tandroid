// default package

import android.graphics.Point;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sxb extends d1e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut7 b;

    public /* synthetic */ sxb(ut7 ut7Var, byte b) {
        this.a = b;
        this.b = ut7Var;
    }

    @Override // d1e
    public final void a() {
        switch (this.a) {
            case 1:
                ((msc) this.b).w.invalidate();
                break;
        }
    }

    @Override // d1e
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = ul.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((jyb) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
