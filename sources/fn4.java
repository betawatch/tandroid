// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class fn4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fn4(jn4 jn4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = jn4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        jn4 jn4Var = this.b;
        switch (b) {
            case 0:
                jn4Var.q.reset();
                jn4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = jn4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + ol.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                jn4Var.b(canvas, false);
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
