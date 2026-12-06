// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class qk5 extends View implements tn4 {
    public final zn a;

    public qk5(Activity activity) {
        super(activity);
        zn znVar = new zn(true, true, true);
        this.a = znVar;
        znVar.n(0.35f, 300L, n63.h);
        znVar.u(-1);
        znVar.w(ul.M(14.0f));
        znVar.s(ul.M(1.4f), ul.M(0.4f), 1275068416);
        znVar.b = 1;
        znVar.setCallback(this);
        znVar.N = ul.q.x;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        zn znVar = this.a;
        znVar.setBounds(0, 0, width, height);
        znVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override // tn4
    public void setInvert(float f) {
        this.a.u(qo2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
