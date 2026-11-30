// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ux4 extends rqa {
    public final /* synthetic */ zx4 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux4(zx4 zx4Var, Context context) {
        super(context, null);
        this.m0 = zx4Var;
    }

    @Override // rqa
    public final boolean O() {
        return false;
    }

    @Override // rqa
    public final boolean P() {
        return false;
    }

    @Override // rqa
    public final void T(Drawable drawable) {
        if (drawable instanceof sj7) {
            ((sj7) drawable).o();
        }
        zx4 zx4Var = this.m0;
        zx4Var.n1.a = zx4Var.m1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        zx4 zx4Var = this.m0;
        e15 e15Var = zx4Var.n1.a;
        if (e15Var instanceof f15) {
            ((f15) e15Var).b(getWidth(), getHeight());
        }
        zx4Var.n1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // rqa
    public final Drawable getNewDrawable() {
        Drawable drawable = this.m0.x1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // rqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.m0.E0();
    }
}
