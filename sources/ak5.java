// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ak5 extends View implements hn4 {
    public final tn a;

    public ak5(Activity activity) {
        super(activity);
        tn tnVar = new tn(true, true, true);
        this.a = tnVar;
        tnVar.n(0.35f, 300L, j63.h);
        tnVar.u(-1);
        tnVar.w(ol.M(14.0f));
        tnVar.s(ol.M(1.4f), ol.M(0.4f), 1275068416);
        tnVar.b = 1;
        tnVar.setCallback(this);
        tnVar.N = ol.q.x;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        tn tnVar = this.a;
        tnVar.setBounds(0, 0, width, height);
        tnVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override // hn4
    public void setInvert(float f) {
        this.a.u(lo2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
