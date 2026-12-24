// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a18 extends p89 implements d76 {
    private final Path b;
    public final Matrix c;

    public a18(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // d76
    public final void e(b76 b76Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof io0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((io0) getBackground()).m().transform(matrix, this.b);
        b76Var.a(this.b);
    }
}
