// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class rm5 extends View implements oo4 {
    public final io a;

    public rm5(Activity activity) {
        super(activity);
        io ioVar = new io(true, true, true);
        this.a = ioVar;
        ioVar.n(0.35f, 300L, f73.h);
        ioVar.u(-1);
        ioVar.w(bm.M(14.0f));
        ioVar.s(bm.M(1.4f), bm.M(0.4f), 1275068416);
        ioVar.b = 1;
        ioVar.setCallback(this);
        ioVar.N = bm.q.x;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        io ioVar = this.a;
        ioVar.setBounds(0, 0, width, height);
        ioVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override // oo4
    public void setInvert(float f) {
        this.a.u(hp2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
