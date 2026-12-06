// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pr7 extends gy8 implements py5 {
    private final Path b;
    public final Matrix c;

    public pr7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // py5
    public final void f(ny5 ny5Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof lm0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((lm0) getBackground()).m().transform(matrix, this.b);
        ny5Var.a(this.b);
    }
}
