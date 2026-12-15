// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp3 implements aq3, q15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp3 b;

    public /* synthetic */ sp3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    public final int a(float f, float f2) {
        zp3 zp3Var = this.b;
        RectF rectF = zp3Var.y;
        if (zp3Var.p(rectF)) {
            return zp3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // q15
    public final void b(Canvas canvas) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 3:
                d dVar = zp3Var.f;
                dVar.a.b2.getLocationInWindow(new int[2]);
                zp3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar.a(canvas);
                canvas.restore();
                break;
            default:
                d dVar2 = zp3Var.f;
                dVar2.a.b2.getLocationInWindow(new int[2]);
                zp3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
