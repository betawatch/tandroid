// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class h22 extends View {
    public final p15 a;
    public final g22 b;

    public h22(Context context, j22 j22Var, g22 g22Var) {
        super(context);
        this.b = g22Var;
        p15 a = pg0.a(j22Var.e, j22Var.I4, j22Var.J4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        j22Var.g1.add(a);
        setVisibility(4);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + gl.M(5.33f)));
        p15 p15Var = this.a;
        Rect bounds = p15Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            p15Var.setBounds(0, 0, getWidth(), min);
        }
        p15Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        p15 p15Var = this.a;
        if (p15Var.c != i) {
            p15Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
