// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class f25 extends oya {
    public final /* synthetic */ k25 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f25(k25 k25Var, Context context) {
        super(context, null);
        this.U = k25Var;
    }

    @Override // oya
    public final boolean H() {
        return false;
    }

    @Override // oya
    public final boolean I() {
        return false;
    }

    @Override // oya
    public final void N(Drawable drawable) {
        k25 k25Var = this.U;
        k25Var.j1.a = k25Var.i1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        k25 k25Var = this.U;
        p55 p55Var = k25Var.j1.a;
        if (p55Var instanceof t55) {
            t55 t55Var = (t55) p55Var;
            int width = getWidth();
            int height = getHeight();
            t55Var.h = width;
            t55Var.n = height;
        }
        k25Var.j1.f(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // oya
    public final Drawable getNewDrawable() {
        Drawable drawable = this.U.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.U.z0();
    }
}
