// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hs5 extends View implements et4 {
    public final hp a;

    public hs5(Activity activity) {
        super(activity);
        hp hpVar = new hp(true, true, true);
        this.a = hpVar;
        hpVar.n(0.35f, 300L, c93.h);
        hpVar.u(-1);
        hpVar.w(an.M(14.0f));
        hpVar.s(an.M(1.4f), an.M(0.4f), 1275068416);
        hpVar.b = 1;
        hpVar.setCallback(this);
        hpVar.N = an.q.x;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        hp hpVar = this.a;
        hpVar.setBounds(0, 0, width, height);
        hpVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override // et4
    public void setInvert(float f) {
        this.a.u(fr2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
