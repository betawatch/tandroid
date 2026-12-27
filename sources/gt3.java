// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt3 implements ot3, s65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt3 b;

    public /* synthetic */ gt3(nt3 nt3Var, byte b) {
        this.a = b;
        this.b = nt3Var;
    }

    public final int a(float f, float f2) {
        nt3 nt3Var = this.b;
        RectF rectF = nt3Var.y;
        if (nt3Var.p(rectF)) {
            return nt3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // s65
    public final void b(Canvas canvas) {
        byte b = this.a;
        nt3 nt3Var = this.b;
        switch (b) {
            case 3:
                e eVar = nt3Var.f;
                eVar.a.e2.getLocationInWindow(new int[2]);
                nt3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar.a(canvas);
                canvas.restore();
                break;
            default:
                e eVar2 = nt3Var.f;
                eVar2.a.e2.getLocationInWindow(new int[2]);
                nt3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
