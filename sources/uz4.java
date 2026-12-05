// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uz4 extends bua {
    public final /* synthetic */ zz4 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz4(zz4 zz4Var, Context context) {
        super(context, null);
        this.q0 = zz4Var;
    }

    @Override // bua
    public final boolean P() {
        return false;
    }

    @Override // bua
    public final boolean Q() {
        return false;
    }

    @Override // bua
    public final void U(Drawable drawable) {
        zz4 zz4Var = this.q0;
        zz4Var.j1.a = zz4Var.i1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        zz4 zz4Var = this.q0;
        f35 f35Var = zz4Var.j1.a;
        if (f35Var instanceof g35) {
            ((g35) f35Var).b(getWidth(), getHeight());
        }
        zz4Var.j1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // bua
    public final Drawable getNewDrawable() {
        Drawable drawable = this.q0.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // bua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.q0.y0();
    }
}
