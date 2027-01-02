// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class uh5 extends View implements cl4 {
    public final wo a;

    public uh5(Activity activity) {
        super(activity);
        wo woVar = new wo(true, true, true);
        this.a = woVar;
        woVar.n(0.35f, 300L, q33.h);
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

    @Override // cl4
    public void setInvert(float f) {
        this.a.u(im2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
