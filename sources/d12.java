// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d12 extends View {
    public final t15 a;
    public final c12 b;

    public d12(Context context, f12 f12Var, c12 c12Var) {
        super(context);
        this.b = c12Var;
        t15 a = wh0.a(f12Var.e, f12Var.L4, f12Var.M4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        f12Var.j1.add(a);
        setVisibility(4);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + pm.M(5.33f)));
        t15 t15Var = this.a;
        Rect bounds = t15Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            t15Var.setBounds(0, 0, getWidth(), min);
        }
        t15Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        t15 t15Var = this.a;
        if (t15Var.c != i) {
            t15Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
