// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fb9 extends Drawable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ gb9 c;

    /* JADX WARN: Multi-variable type inference failed */
    public fb9(gb9 gb9Var, int i, int i2) {
        this.c = gb9Var;
        this.a = i;
        this.b = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = bm.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (bm.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (bm.M(f2) / 2), (bm.M(f) / 2) + getBounds().centerX(), (bm.M(f2) / 2) + getBounds().centerY());
        gb9 gb9Var = this.c;
        gb9Var.c.j0(rect);
        gb9Var.c.h(canvas, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.c.c.setAlpha(i / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.c.p1 = colorFilter;
    }
}
