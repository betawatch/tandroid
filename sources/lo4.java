// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class lo4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lo4(po4 po4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = po4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        po4 po4Var = this.b;
        switch (b) {
            case 0:
                po4Var.q.reset();
                po4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = po4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + bm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                po4Var.b(canvas, false);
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
