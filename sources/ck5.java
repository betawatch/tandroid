// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class ck5 extends View implements jn4 {
    public final un a;

    public ck5(Activity activity) {
        super(activity);
        un unVar = new un(true, true, true);
        this.a = unVar;
        unVar.n(0.35f, 300L, k63.h);
        unVar.u(-1);
        unVar.w(pl.M(14.0f));
        unVar.s(pl.M(1.4f), pl.M(0.4f), 1275068416);
        unVar.b = 1;
        unVar.setCallback(this);
        unVar.N = pl.q.x;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        un unVar = this.a;
        unVar.setBounds(0, 0, width, height);
        unVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.N = getMeasuredWidth();
    }

    @Override // jn4
    public void setInvert(float f) {
        this.a.u(mo2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
