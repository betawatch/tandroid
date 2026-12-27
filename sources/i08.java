// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i08 extends l69 implements t66 {
    private final Path b;
    public final Matrix c;

    public i08(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // t66
    public final void e(r66 r66Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof eo0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((eo0) getBackground()).m().transform(matrix, this.b);
        r66Var.a(this.b);
    }
}
