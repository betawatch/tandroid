// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class fp4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fp4(jp4 jp4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = jp4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        jp4 jp4Var = this.b;
        switch (b) {
            case 0:
                jp4Var.q.reset();
                jp4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = jp4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + nm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                jp4Var.b(canvas, false);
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
