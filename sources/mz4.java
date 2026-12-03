// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class mz4 extends psa {
    public final /* synthetic */ rz4 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz4(rz4 rz4Var, Context context) {
        super(context, null);
        this.q0 = rz4Var;
    }

    @Override // psa
    public final boolean P() {
        return false;
    }

    @Override // psa
    public final boolean Q() {
        return false;
    }

    @Override // psa
    public final void U(Drawable drawable) {
        rz4 rz4Var = this.q0;
        rz4Var.j1.a = rz4Var.i1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        rz4 rz4Var = this.q0;
        x25 x25Var = rz4Var.j1.a;
        if (x25Var instanceof y25) {
            ((y25) x25Var).b(getWidth(), getHeight());
        }
        rz4Var.j1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // psa
    public final Drawable getNewDrawable() {
        Drawable drawable = this.q0.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.q0.y0();
    }
}
