// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en3 implements mn3, vw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln3 b;

    public /* synthetic */ en3(ln3 ln3Var, byte b) {
        this.a = b;
        this.b = ln3Var;
    }

    public final int a(float f, float f2) {
        ln3 ln3Var = this.b;
        RectF rectF = ln3Var.y;
        if (ln3Var.p(rectF)) {
            return ln3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // vw4
    public final void b(Canvas canvas) {
        byte b = this.a;
        ln3 ln3Var = this.b;
        switch (b) {
            case 3:
                d dVar = ln3Var.f;
                dVar.a.b2.getLocationInWindow(new int[2]);
                ln3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar.a(canvas);
                canvas.restore();
                break;
            default:
                d dVar2 = ln3Var.f;
                dVar2.a.b2.getLocationInWindow(new int[2]);
                ln3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
