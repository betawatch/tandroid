// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qt7 extends am8 implements d16 {
    private final Path b;
    public final Matrix c;

    public qt7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // d16
    public final void e(b16 b16Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof in0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((in0) getBackground()).m().transform(matrix, this.b);
        b16Var.a(this.b);
    }
}
