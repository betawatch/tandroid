// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class lm4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lm4(pm4 pm4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pm4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        pm4 pm4Var = this.b;
        switch (b) {
            case 0:
                pm4Var.q.reset();
                pm4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = pm4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + gl.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                pm4Var.b(canvas, false);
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
