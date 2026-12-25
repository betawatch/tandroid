// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ht4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ht4(lt4 lt4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = lt4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        lt4 lt4Var = this.b;
        switch (b) {
            case 0:
                lt4Var.q.reset();
                lt4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = lt4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + cn.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                lt4Var.b(canvas, false);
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
