// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kz4 extends osa {
    public final /* synthetic */ pz4 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz4(pz4 pz4Var, Context context) {
        super(context, null);
        this.q0 = pz4Var;
    }

    @Override // osa
    public final boolean P() {
        return false;
    }

    @Override // osa
    public final boolean Q() {
        return false;
    }

    @Override // osa
    public final void U(Drawable drawable) {
        pz4 pz4Var = this.q0;
        pz4Var.j1.a = pz4Var.i1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        pz4 pz4Var = this.q0;
        v25 v25Var = pz4Var.j1.a;
        if (v25Var instanceof w25) {
            ((w25) v25Var).b(getWidth(), getHeight());
        }
        pz4Var.j1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // osa
    public final Drawable getNewDrawable() {
        Drawable drawable = this.q0.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // osa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.q0.y0();
    }
}
