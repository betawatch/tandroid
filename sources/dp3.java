// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp3 implements lp3, v05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp3 b;

    public /* synthetic */ dp3(kp3 kp3Var, byte b) {
        this.a = b;
        this.b = kp3Var;
    }

    public final int a(float f, float f2) {
        kp3 kp3Var = this.b;
        RectF rectF = kp3Var.y;
        if (kp3Var.p(rectF)) {
            return kp3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // v05
    public final void b(Canvas canvas) {
        byte b = this.a;
        kp3 kp3Var = this.b;
        switch (b) {
            case 3:
                d dVar = kp3Var.f;
                dVar.a.b2.getLocationInWindow(new int[2]);
                kp3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar.a(canvas);
                canvas.restore();
                break;
            default:
                d dVar2 = kp3Var.f;
                dVar2.a.b2.getLocationInWindow(new int[2]);
                kp3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
