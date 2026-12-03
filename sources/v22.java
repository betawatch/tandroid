// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class v22 extends View {
    public final l25 a;
    public final u22 b;

    public v22(Context context, x22 x22Var, u22 u22Var) {
        super(context);
        this.b = u22Var;
        l25 a = dh0.a(x22Var.e, x22Var.I4, x22Var.J4, this);
        this.a = a;
        a.setCallback(this);
        a.setAlpha(0);
        x22Var.g1.add(a);
        setVisibility(4);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int min = Math.min(getHeight(), (int) Math.ceil(this.b.get() + pl.M(5.33f)));
        l25 l25Var = this.a;
        Rect bounds = l25Var.getBounds();
        if (bounds.right != getWidth() || bounds.bottom != min || bounds.left != 0 || bounds.top != 0) {
            l25Var.setBounds(0, 0, getWidth(), min);
        }
        l25Var.draw(canvas);
    }

    public void setFadeAlpha(float f) {
        int i = (int) (f * 255.0f);
        l25 l25Var = this.a;
        if (l25Var.c != i) {
            l25Var.setAlpha(i);
        }
        setVisibility(i > 0 ? 0 : 4);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
