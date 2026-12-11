// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e15 extends bva {
    public final /* synthetic */ j15 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e15(j15 j15Var, Context context) {
        super(context, null);
        this.T = j15Var;
    }

    @Override // bva
    public final boolean H() {
        return false;
    }

    @Override // bva
    public final boolean I() {
        return false;
    }

    @Override // bva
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
        j15Var.j1.P(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // bva
    public final Drawable getNewDrawable() {
        Drawable drawable = this.T.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.T.y0();
    }
}
