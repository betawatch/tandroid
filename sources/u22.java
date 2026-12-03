// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u22 extends View {
    public final j25 a;
    public final t22 b;

    public u22(Context context, w22 w22Var, t22 t22Var) {
        super(context);
        this.b = t22Var;
        j25 a = ch0.a(w22Var.e, w22Var.I4, w22Var.J4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        w22Var.g1.add(a);
        setVisibility(4);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + ol.M(5.33f)));
        j25 j25Var = this.a;
        Rect bounds = j25Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            j25Var.setBounds(0, 0, getWidth(), min);
        }
        j25Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        j25 j25Var = this.a;
        if (j25Var.c != i) {
            j25Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
