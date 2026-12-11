// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class de9 extends Drawable {
    public int a = ru7.d4;
    public final /* synthetic */ View b;
    public final /* synthetic */ vkc c;
    public final /* synthetic */ RectF d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;

    public de9(View view, vkc vkcVar, RectF rectF, float f, float f2) {
        this.b = view;
        this.c = vkcVar;
        this.d = rectF;
        this.e = f;
        this.f = f2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        View view = this.b;
        canvas.translate(-view.getX(), -view.getY());
        this.c.i(canvas, this.d, Float.valueOf(this.e), Float.valueOf(this.f), Float.valueOf(this.a / 255.0f));
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
