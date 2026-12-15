// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nt7 extends m09 implements s06 {
    private final Path b;
    public final Matrix c;

    public nt7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // s06
    public final void d(q06 q06Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof rm0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((rm0) getBackground()).m().transform(matrix, this.b);
        q06Var.a(this.b);
    }
}
