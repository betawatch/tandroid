// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class en4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ en4(in4 in4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = in4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        in4 in4Var = this.b;
        switch (b) {
            case 0:
                in4Var.q.reset();
                in4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = in4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + ol.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                in4Var.b(canvas, false);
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
