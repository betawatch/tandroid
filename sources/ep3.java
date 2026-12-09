// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep3 implements mp3, v05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lp3 b;

    public /* synthetic */ ep3(lp3 lp3Var, byte b) {
        this.a = b;
        this.b = lp3Var;
    }

    public final int a(float f, float f2) {
        lp3 lp3Var = this.b;
        RectF rectF = lp3Var.y;
        if (lp3Var.p(rectF)) {
            return lp3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // v05
    public final void b(Canvas canvas) {
        byte b = this.a;
        lp3 lp3Var = this.b;
        switch (b) {
            case 3:
                d dVar = lp3Var.f;
                dVar.a.b2.getLocationInWindow(new int[2]);
                lp3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar.a(canvas);
                canvas.restore();
                break;
            default:
                d dVar2 = lp3Var.f;
                dVar2.a.b2.getLocationInWindow(new int[2]);
                lp3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
