// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h75 extends i6b {
    public final /* synthetic */ m75 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h75(m75 m75Var, Context context) {
        super(context, null);
        this.a0 = m75Var;
    }

    @Override // i6b
    public final boolean H() {
        return false;
    }

    @Override // i6b
    public final boolean I() {
        return false;
    }

    @Override // i6b
    public final void M(Drawable drawable) {
        m75 m75Var = this.a0;
        m75Var.m1.a = m75Var.l1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.P) {
            return super.drawChild(canvas, view, j);
        }
        m75 m75Var = this.a0;
        cb5 cb5Var = m75Var.m1.a;
        if (cb5Var instanceof gb5) {
            gb5 gb5Var = (gb5) cb5Var;
            int width = getWidth();
            int height = getHeight();
            gb5Var.h = width;
            gb5Var.n = height;
        }
        m75Var.m1.h(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // i6b
    public final Drawable getNewDrawable() {
        Drawable drawable = this.a0.w1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a0.z0();
    }
}
