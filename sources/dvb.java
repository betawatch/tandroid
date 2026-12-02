// default package

import android.graphics.Point;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
