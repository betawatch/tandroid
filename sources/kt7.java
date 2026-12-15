// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kt7 extends j09 implements p06 {
    private final Path b;
    public final Matrix c;

    public kt7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // p06
    public final void d(n06 n06Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof rm0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((rm0) getBackground()).m().transform(matrix, this.b);
        n06Var.a(this.b);
    }
}
