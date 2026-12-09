// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class e15 extends hva {
    public final /* synthetic */ j15 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e15(j15 j15Var, Context context) {
        super(context, null);
        this.T = j15Var;
    }

    @Override // hva
    public final boolean H() {
        return false;
    }

    @Override // hva
    public final boolean I() {
        return false;
    }

    @Override // hva
    public final void N(Drawable drawable) {
        j15 j15Var = this.T;
        j15Var.j1.a = j15Var.i1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        j15 j15Var = this.T;
        q45 q45Var = j15Var.j1.a;
        if (q45Var instanceof r45) {
            ((r45) q45Var).c(getWidth(), getHeight());
        }
        j15Var.j1.J(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // hva
    public final Drawable getNewDrawable() {
        Drawable drawable = this.T.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // hva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.T.y0();
    }
}
