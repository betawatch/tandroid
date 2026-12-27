// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ct4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gt4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ct4(gt4 gt4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = gt4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        gt4 gt4Var = this.b;
        switch (b) {
            case 0:
                gt4Var.q.reset();
                gt4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = gt4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + an.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                gt4Var.b(canvas, false);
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
