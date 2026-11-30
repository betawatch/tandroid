// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn3 implements pn3, qx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on3 b;

    public /* synthetic */ hn3(on3 on3Var, byte b) {
        this.a = b;
        this.b = on3Var;
    }

    @Override // qx4
    public final void a(Canvas canvas) {
        byte b = this.a;
        on3 on3Var = this.b;
        switch (b) {
            case 3:
                d dVar = on3Var.f;
                dVar.a.b2.getLocationInWindow(new int[2]);
                on3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar.a(canvas);
                canvas.restore();
                break;
            default:
                d dVar2 = on3Var.f;
                dVar2.a.b2.getLocationInWindow(new int[2]);
                on3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar2.a(canvas);
                canvas.restore();
                break;
        }
    }

    public final int b(float f, float f2) {
        on3 on3Var = this.b;
        RectF rectF = on3Var.y;
        if (on3Var.p(rectF)) {
            return on3Var.x.a(f, f2, rectF);
        }
        return 0;
    }
}
