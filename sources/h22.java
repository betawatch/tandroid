// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class h22 extends View {
    public final q15 a;
    public final g22 b;

    public h22(Context context, j22 j22Var, g22 g22Var) {
        super(context);
        this.b = g22Var;
        q15 a = pg0.a(j22Var.e, j22Var.I4, j22Var.J4, this);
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
        q15 q15Var = this.a;
        Rect bounds = q15Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            q15Var.setBounds(0, 0, getWidth(), min);
        }
        q15Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        q15 q15Var = this.a;
        if (q15Var.c != i) {
            q15Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
