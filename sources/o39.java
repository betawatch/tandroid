// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o39 extends Drawable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ p39 c;

    /* JADX WARN: Multi-variable type inference failed */
    public o39(p39 p39Var, int i, int i2) {
        this.c = p39Var;
        this.a = i;
        this.b = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = pm.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (pm.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (pm.M(f2) / 2), (pm.M(f) / 2) + getBounds().centerX(), (pm.M(f2) / 2) + getBounds().centerY());
        p39 p39Var = this.c;
        p39Var.c.h0(rect);
        p39Var.c.g(canvas);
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
        this.c.c.r1 = colorFilter;
    }
}
