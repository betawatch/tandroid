// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ry4 extends vra {
    public final /* synthetic */ wy4 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry4(wy4 wy4Var, Context context) {
        super(context, null);
        this.m0 = wy4Var;
    }

    @Override // vra
    public final boolean O() {
        return false;
    }

    @Override // vra
    public final boolean P() {
        return false;
    }

    @Override // vra
    public final void T(Drawable drawable) {
        if (drawable instanceof tk7) {
            ((tk7) drawable).o();
        }
        wy4 wy4Var = this.m0;
        wy4Var.j1.a = wy4Var.i1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        wy4 wy4Var = this.m0;
        c25 c25Var = wy4Var.j1.a;
        if (c25Var instanceof d25) {
            ((d25) c25Var).b(getWidth(), getHeight());
        }
        wy4Var.j1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // vra
    public final Drawable getNewDrawable() {
        Drawable drawable = this.m0.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // vra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.m0.y0();
    }
}
