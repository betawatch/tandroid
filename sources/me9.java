// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class me9 extends Drawable {
    public int a = dv7.d4;
    public final /* synthetic */ View b;
    public final /* synthetic */ elc c;
    public final /* synthetic */ RectF d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;

    public me9(View view, elc elcVar, RectF rectF, float f, float f2) {
        this.b = view;
        this.c = elcVar;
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
