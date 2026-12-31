// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class tm4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tm4(xm4 xm4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = xm4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        xm4 xm4Var = this.b;
        switch (b) {
            case 0:
                xm4Var.q.reset();
                xm4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = xm4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + pm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                xm4Var.b(canvas, false);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                this.b.g();
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }
}
