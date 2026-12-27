// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bt4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ft4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt4(ft4 ft4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ft4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        ft4 ft4Var = this.b;
        switch (b) {
            case 0:
                ft4Var.q.reset();
                ft4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = ft4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + an.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                ft4Var.b(canvas, false);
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
