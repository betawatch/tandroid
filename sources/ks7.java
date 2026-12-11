// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ks7 extends dz8 implements rz5 {
    private final Path b;
    public final Matrix c;

    public ks7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // rz5
    public final void d(pz5 pz5Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof rm0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((rm0) getBackground()).m().transform(matrix, this.b);
        pz5Var.a(this.b);
    }
}
