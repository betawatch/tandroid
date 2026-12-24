// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ss5 extends View implements mt4 {
    public final jp a;

    public ss5(Activity activity) {
        super(activity);
        jp jpVar = new jp(true, true, true);
        this.a = jpVar;
        jpVar.n(0.35f, 300L, m93.h);
        jpVar.u(-1);
        jpVar.w(cn.M(14.0f));
        jpVar.s(cn.M(1.4f), cn.M(0.4f), 1275068416);
        jpVar.b = 1;
        jpVar.setCallback(this);
        jpVar.N = cn.q.x;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        jp jpVar = this.a;
        jpVar.setBounds(0, 0, width, height);
        jpVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override // mt4
    public void setInvert(float f) {
        this.a.u(or2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
