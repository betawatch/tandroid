// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ds4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ds4(hs4 hs4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = hs4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        hs4 hs4Var = this.b;
        switch (b) {
            case 0:
                hs4Var.q.reset();
                hs4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = hs4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + cm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                hs4Var.b(canvas, false);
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
