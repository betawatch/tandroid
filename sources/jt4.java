// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jt4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jt4(nt4 nt4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = nt4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        nt4 nt4Var = this.b;
        switch (b) {
            case 0:
                nt4Var.q.reset();
                nt4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = nt4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + cn.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                nt4Var.b(canvas, false);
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
