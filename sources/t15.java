// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class t15 extends jwa {
    public final /* synthetic */ y15 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t15(y15 y15Var, Context context) {
        super(context, null);
        this.U = y15Var;
    }

    @Override // jwa
    public final boolean H() {
        return false;
    }

    @Override // jwa
    public final boolean I() {
        return false;
    }

    @Override // jwa
    public final void N(Drawable drawable) {
        y15 y15Var = this.U;
        y15Var.j1.a = y15Var.i1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        y15 y15Var = this.U;
        b55 b55Var = y15Var.j1.a;
        if (b55Var instanceof f55) {
            f55 f55Var = (f55) b55Var;
            int width = getWidth();
            int height = getHeight();
            f55Var.h = width;
            f55Var.n = height;
        }
        y15Var.j1.J(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // jwa
    public final Drawable getNewDrawable() {
        Drawable drawable = this.U.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // jwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.U.y0();
    }
}
