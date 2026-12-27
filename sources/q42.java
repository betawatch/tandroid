// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q42 extends View {
    public final ja5 a;
    public final p42 b;

    public q42(Context context, s42 s42Var, p42 p42Var) {
        super(context);
        this.b = p42Var;
        ja5 a = wi0.a(s42Var.e, s42Var.L4, s42Var.M4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        s42Var.j1.add(a);
        setVisibility(4);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + an.M(5.33f)));
        ja5 ja5Var = this.a;
        Rect bounds = ja5Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            ja5Var.setBounds(0, 0, getWidth(), min);
        }
        ja5Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        ja5 ja5Var = this.a;
        if (ja5Var.c != i) {
            ja5Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
