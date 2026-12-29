// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u22 extends View {
    public final j65 a;
    public final t22 b;

    public u22(Context context, w22 w22Var, t22 t22Var) {
        super(context);
        this.b = t22Var;
        j65 a = di0.a(w22Var.e, w22Var.L4, w22Var.M4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        w22Var.j1.add(a);
        setVisibility(4);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + nm.M(5.33f)));
        j65 j65Var = this.a;
        Rect bounds = j65Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            j65Var.setBounds(0, 0, getWidth(), min);
        }
        j65Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        j65 j65Var = this.a;
        if (j65Var.c != i) {
            j65Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
