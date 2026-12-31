// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class sj5 extends View implements wm4 {
    public final wo a;

    public sj5(Activity activity) {
        super(activity);
        wo woVar = new wo(true, true, true);
        this.a = woVar;
        woVar.n(0.35f, 300L, t43.h);
        woVar.u(-1);
        woVar.w(pm.M(14.0f));
        woVar.s(pm.M(1.4f), pm.M(0.4f), 1275068416);
        woVar.b = 1;
        woVar.setCallback(this);
        woVar.N = pm.q.x;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        wo woVar = this.a;
        woVar.setBounds(0, 0, width, height);
        woVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override // wm4
    public void setInvert(float f) {
        this.a.u(en2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
