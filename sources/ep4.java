// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ep4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ep4(ip4 ip4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = ip4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        ip4 ip4Var = this.b;
        switch (b) {
            case 0:
                ip4Var.q.reset();
                ip4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = ip4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + nm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                ip4Var.b(canvas, false);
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
