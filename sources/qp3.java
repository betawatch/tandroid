// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp3 implements yp3, l15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp3 b;

    public /* synthetic */ qp3(xp3 xp3Var, byte b) {
        this.a = b;
        this.b = xp3Var;
    }

    public final int a(float f, float f2) {
        xp3 xp3Var = this.b;
        RectF rectF = xp3Var.y;
        if (xp3Var.p(rectF)) {
            return xp3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // l15
    public final void b(Canvas canvas) {
        byte b = this.a;
        xp3 xp3Var = this.b;
        switch (b) {
            case 3:
                d dVar = xp3Var.f;
                dVar.a.b2.getLocationInWindow(new int[2]);
                xp3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar.a(canvas);
                canvas.restore();
                break;
            default:
                d dVar2 = xp3Var.f;
                dVar2.a.b2.getLocationInWindow(new int[2]);
                xp3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
