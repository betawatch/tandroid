// default package

import android.graphics.Point;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qac extends dhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f38 b;

    public /* synthetic */ qac(f38 f38Var, byte b) {
        this.a = b;
        this.b = f38Var;
    }

    @Override // dhe
    public final void a() {
        switch (this.a) {
            case 1:
                ((r7d) this.b).w.invalidate();
                break;
        }
    }

    @Override // dhe
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = cn.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((hbc) this.b).C0.invalidate();
                    break;
                }
                break;
        }
    }
}
