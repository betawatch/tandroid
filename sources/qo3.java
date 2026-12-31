// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo3 implements yo3, c05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo3 b;

    public /* synthetic */ qo3(xo3 xo3Var, byte b) {
        this.a = b;
        this.b = xo3Var;
    }

    public final int a(float f, float f2) {
        xo3 xo3Var = this.b;
        RectF rectF = xo3Var.y;
        if (xo3Var.p(rectF)) {
            return xo3Var.x.a(f, f2, rectF);
        }
        return 0;
    }

    @Override // c05
    public final void b(Canvas canvas) {
        byte b = this.a;
        xo3 xo3Var = this.b;
        switch (b) {
            case 3:
                e eVar = xo3Var.f;
                eVar.a.e2.getLocationInWindow(new int[2]);
                xo3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar.a(canvas);
                canvas.restore();
                break;
            default:
                e eVar2 = xo3Var.f;
                eVar2.a.e2.getLocationInWindow(new int[2]);
                xo3Var.w.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r0[0] - r3[0], r0[1] - r3[1]);
                eVar2.a(canvas);
                canvas.restore();
                break;
        }
    }
}
