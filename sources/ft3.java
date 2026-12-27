// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft3 implements nt3, r65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt3 b;

    public /* synthetic */ ft3(mt3 mt3Var, byte b) {
        this.a = b;
        this.b = mt3Var;
    }

    public final int a(float f, float f2) {
        mt3 mt3Var = this.b;
        RectF rectF = mt3Var.y;
        if (mt3Var.p(rectF)) {
            return mt3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // r65
    public final void b(Canvas canvas) {
        byte b = this.a;
        mt3 mt3Var = this.b;
        switch (b) {
            case 3:
                e eVar = mt3Var.f;
                eVar.a.e2.getLocationInWindow(new int[2]);
                mt3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar.a(canvas);
                canvas.restore();
                break;
            default:
                e eVar2 = mt3Var.f;
                eVar2.a.e2.getLocationInWindow(new int[2]);
                mt3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
