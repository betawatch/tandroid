// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class tl5 extends View implements xn4 {
    public final ho a;

    public tl5(Activity activity) {
        super(activity);
        ho hoVar = new ho(true, true, true);
        this.a = hoVar;
        hoVar.n(0.35f, 300L, r63.h);
        hoVar.u(-1);
        hoVar.w(am.M(14.0f));
        hoVar.s(am.M(1.4f), am.M(0.4f), 1275068416);
        hoVar.b = 1;
        hoVar.setCallback(this);
        hoVar.N = am.q.x;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        ho hoVar = this.a;
        hoVar.setBounds(0, 0, width, height);
        hoVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override // xn4
    public void setInvert(float f) {
        this.a.u(vo2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
