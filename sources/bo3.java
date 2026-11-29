// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo3 implements jo3, qx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io3 b;

    public /* synthetic */ bo3(io3 io3Var, byte b) {
        this.a = b;
        this.b = io3Var;
    }

    public final int a(float f, float f2) {
        io3 io3Var = this.b;
        RectF rectF = io3Var.y;
        if (io3Var.p(rectF)) {
            return io3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // qx4
    public final void b(Canvas canvas) {
        byte b = this.a;
        io3 io3Var = this.b;
        switch (b) {
            case 3:
                d dVar = io3Var.f;
                dVar.a.b2.getLocationInWindow(new int[2]);
                io3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar.a(canvas);
                canvas.restore();
                break;
            default:
                d dVar2 = io3Var.f;
                dVar2.a.b2.getLocationInWindow(new int[2]);
                io3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
