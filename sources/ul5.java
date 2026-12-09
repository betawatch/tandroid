// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ul5 extends View implements yn4 {
    public final ho a;

    public ul5(Activity activity) {
        super(activity);
        ho hoVar = new ho(true, true, true);
        this.a = hoVar;
        hoVar.n(0.35f, 300L, t63.h);
        hoVar.u(-1);
        hoVar.w(bm.M(14.0f));
        hoVar.s(bm.M(1.4f), bm.M(0.4f), 1275068416);
        hoVar.b = 1;
        hoVar.setCallback(this);
        hoVar.N = bm.q.x;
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

    @Override // yn4
    public void setInvert(float f) {
        this.a.u(vo2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
