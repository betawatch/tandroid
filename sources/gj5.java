// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class gj5 extends View implements om4 {
    public final gn a;

    public gj5(Activity activity) {
        super(activity);
        gn gnVar = new gn(true, true, true);
        this.a = gnVar;
        gnVar.n(0.35f, 300L, q53.h);
        gnVar.u(-1);
        gnVar.w(gl.M(14.0f));
        gnVar.s(gl.M(1.4f), gl.M(0.4f), 1275068416);
        gnVar.b = 1;
        gnVar.setCallback(this);
        gnVar.N = gl.q.x;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        gn gnVar = this.a;
        gnVar.setBounds(0, 0, width, height);
        gnVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override // om4
    public void setInvert(float f) {
        this.a.u(yn2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
