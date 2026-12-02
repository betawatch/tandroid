// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class n79 extends Drawable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ o79 c;

    /* JADX WARN: Multi-variable type inference failed */
    public n79(o79 o79Var, int i, int i2) {
        this.c = o79Var;
        this.a = i;
        this.b = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = ol.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (ol.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (ol.M(f2) / 2), (ol.M(f) / 2) + getBounds().centerX(), (ol.M(f2) / 2) + getBounds().centerY());
        o79 o79Var = this.c;
        o79Var.c.j0(rect);
        o79Var.c.h(canvas, null);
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
