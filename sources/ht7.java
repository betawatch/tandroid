// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ht7 extends e09 implements n06 {
    private final Path b;
    public final Matrix c;

    public ht7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // n06
    public final void d(l06 l06Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof rm0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((rm0) getBackground()).m().transform(matrix, this.b);
        l06Var.a(this.b);
    }
}
