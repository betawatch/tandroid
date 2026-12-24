// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class jo4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jo4(no4 no4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = no4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        no4 no4Var = this.b;
        switch (b) {
            case 0:
                no4Var.q.reset();
                no4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = no4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + bm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                no4Var.b(canvas, false);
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
