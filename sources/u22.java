// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class u22 extends View {
    public final k25 a;
    public final t22 b;

    public u22(Context context, w22 w22Var, t22 t22Var) {
        super(context);
        this.b = t22Var;
        k25 a = ch0.a(w22Var.e, w22Var.I4, w22Var.J4, this);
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
        k25 k25Var = this.a;
        Rect bounds = k25Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            k25Var.setBounds(0, 0, getWidth(), min);
        }
        k25Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        k25 k25Var = this.a;
        if (k25Var.c != i) {
            k25Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
