// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class s22 extends View {
    public final d55 a;
    public final r22 b;

    public s22(Context context, u22 u22Var, r22 r22Var) {
        super(context);
        this.b = r22Var;
        d55 a = oh0.a(u22Var.e, u22Var.I4, u22Var.J4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        u22Var.g1.add(a);
        setVisibility(4);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + bm.M(5.33f)));
        d55 d55Var = this.a;
        Rect bounds = d55Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            d55Var.setBounds(0, 0, getWidth(), min);
        }
        d55Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        d55 d55Var = this.a;
        if (d55Var.c != i) {
            d55Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
