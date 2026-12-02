// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qy4 extends wra {
    public final /* synthetic */ vy4 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy4(vy4 vy4Var, Context context) {
        super(context, null);
        this.m0 = vy4Var;
    }

    @Override // wra
    public final boolean O() {
        return false;
    }

    @Override // wra
    public final boolean P() {
        return false;
    }

    @Override // wra
    public final void T(Drawable drawable) {
        if (drawable instanceof tk7) {
            ((tk7) drawable).o();
        }
        vy4 vy4Var = this.m0;
        vy4Var.j1.a = vy4Var.i1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        vy4 vy4Var = this.m0;
        b25 b25Var = vy4Var.j1.a;
        if (b25Var instanceof c25) {
            ((c25) b25Var).b(getWidth(), getHeight());
        }
        vy4Var.j1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // wra
    public final Drawable getNewDrawable() {
        Drawable drawable = this.m0.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // wra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.m0.y0();
    }
}
