// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class bk5 extends View implements in4 {
    public final tn a;

    public bk5(Activity activity) {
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

    @Override // in4
    public void setInvert(float f) {
        this.a.u(lo2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
