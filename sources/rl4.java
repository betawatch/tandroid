// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class rl4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vl4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rl4(vl4 vl4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = vl4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        vl4 vl4Var = this.b;
        switch (b) {
            case 0:
                vl4Var.q.reset();
                vl4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = vl4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + hm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                vl4Var.b(canvas, false);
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
