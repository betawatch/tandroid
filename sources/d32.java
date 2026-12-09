// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d32 extends View {
    public final e45 a;
    public final c32 b;

    public d32(Context context, f32 f32Var, c32 c32Var) {
        super(context);
        this.b = c32Var;
        e45 a = nh0.a(f32Var.e, f32Var.I4, f32Var.J4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        f32Var.g1.add(a);
        setVisibility(4);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + bm.M(5.33f)));
        e45 e45Var = this.a;
        Rect bounds = e45Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            e45Var.setBounds(0, 0, getWidth(), min);
        }
        e45Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        e45 e45Var = this.a;
        if (e45Var.c != i) {
            e45Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
