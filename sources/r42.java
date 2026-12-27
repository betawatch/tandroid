// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r42 extends View {
    public final ka5 a;
    public final q42 b;

    public r42(Context context, t42 t42Var, q42 q42Var) {
        super(context);
        this.b = q42Var;
        ka5 a = wi0.a(t42Var.e, t42Var.L4, t42Var.M4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        t42Var.j1.add(a);
        setVisibility(4);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + an.M(5.33f)));
        ka5 ka5Var = this.a;
        Rect bounds = ka5Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            ka5Var.setBounds(0, 0, getWidth(), min);
        }
        ka5Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        ka5 ka5Var = this.a;
        if (ka5Var.c != i) {
            ka5Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
