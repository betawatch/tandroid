// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class un4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ un4(yn4 yn4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = yn4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        yn4 yn4Var = this.b;
        switch (b) {
            case 0:
                yn4Var.q.reset();
                yn4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = yn4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + am.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                yn4Var.b(canvas, false);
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
