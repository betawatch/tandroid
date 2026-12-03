// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class gn4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gn4(kn4 kn4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = kn4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        kn4 kn4Var = this.b;
        switch (b) {
            case 0:
                kn4Var.q.reset();
                kn4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = kn4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + pl.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                kn4Var.b(canvas, false);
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
