// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class v15 extends mwa {
    public final /* synthetic */ a25 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v15(a25 a25Var, Context context) {
        super(context, null);
        this.U = a25Var;
    }

    @Override // mwa
    public final boolean H() {
        return false;
    }

    @Override // mwa
    public final boolean I() {
        return false;
    }

    @Override // mwa
    public final void N(Drawable drawable) {
        a25 a25Var = this.U;
        a25Var.j1.a = a25Var.i1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        a25 a25Var = this.U;
        d55 d55Var = a25Var.j1.a;
        if (d55Var instanceof h55) {
            h55 h55Var = (h55) d55Var;
            int width = getWidth();
            int height = getHeight();
            h55Var.h = width;
            h55Var.n = height;
        }
        a25Var.j1.J(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // mwa
    public final Drawable getNewDrawable() {
        Drawable drawable = this.U.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // mwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.U.y0();
    }
}
