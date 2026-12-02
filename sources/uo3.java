// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo3 implements dp3, hz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp3 b;

    public /* synthetic */ uo3(cp3 cp3Var, byte b) {
        this.a = b;
        this.b = cp3Var;
    }

    @Override // hz4
    public final void a(Canvas canvas) {
        byte b = this.a;
        cp3 cp3Var = this.b;
        switch (b) {
            case 3:
                d dVar = cp3Var.f;
                dVar.a.b2.getLocationInWindow(new int[2]);
                cp3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar.a(canvas);
                canvas.restore();
                break;
            default:
                d dVar2 = cp3Var.f;
                dVar2.a.b2.getLocationInWindow(new int[2]);
                cp3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                dVar2.a(canvas);
                canvas.restore();
                break;
        }
    }

    public final int b(float f, float f2) {
        cp3 cp3Var = this.b;
        RectF rectF = cp3Var.y;
        if (cp3Var.p(rectF)) {
            return cp3Var.x.a(f, f2, rectF);
        }
        return 0;
    }
}
