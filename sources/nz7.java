// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nz7 extends d79 implements v56 {
    private final Path b;
    public final Matrix c;

    public nz7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // v56
    public final void d(t56 t56Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof hn0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((hn0) getBackground()).m().transform(matrix, this.b);
        t56Var.a(this.b);
    }
}
