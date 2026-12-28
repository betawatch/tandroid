// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class um5 extends View implements hp4 {
    public final uo a;

    public um5(Activity activity) {
        super(activity);
        uo uoVar = new uo(true, true, true);
        this.a = uoVar;
        uoVar.n(0.35f, 300L, h63.h);
        uoVar.u(-1);
        uoVar.w(nm.M(14.0f));
        uoVar.s(nm.M(1.4f), nm.M(0.4f), 1275068416);
        uoVar.b = 1;
        uoVar.setCallback(this);
        uoVar.N = nm.q.x;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        uo uoVar = this.a;
        uoVar.setBounds(0, 0, width, height);
        uoVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override // hp4
    public void setInvert(float f) {
        this.a.u(ro2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
