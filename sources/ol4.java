// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ol4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ol4(sl4 sl4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = sl4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        sl4 sl4Var = this.b;
        switch (b) {
            case 0:
                sl4Var.q.reset();
                sl4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = sl4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + hl.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                sl4Var.b(canvas, false);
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
