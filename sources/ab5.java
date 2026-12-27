// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ab5 implements db5 {
    public final Paint a = new Paint(1);
    public int b;

    public final void a(int i) {
        if (this.b != i) {
            this.b = i;
            this.a.setColor(i);
        }
    }

    @Override // db5
    public final void e(Paint paint, float f, float f2, float f3, float f4, float f5) {
        paint.setShader(null);
        paint.setColor(this.b);
        paint.setAlpha(jl4.f(f5, Color.alpha(this.b)));
    }

    @Override // va5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.drawRect(f, f2, f3, f4, this.a);
    }
}
