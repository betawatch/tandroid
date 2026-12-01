// default package

import android.graphics.Point;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class dvb extends kyd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr7 b;

    public /* synthetic */ dvb(kr7 kr7Var, byte b) {
        this.a = b;
        this.b = kr7Var;
    }

    @Override // kyd
    public final void a() {
        switch (this.a) {
            case 1:
                ((vpc) this.b).w.invalidate();
                break;
        }
    }

    @Override // kyd
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = gl.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((uvb) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
