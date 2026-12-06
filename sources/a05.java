// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a05 extends kua {
    public final /* synthetic */ f05 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a05(f05 f05Var, Context context) {
        super(context, null);
        this.T = f05Var;
    }

    @Override // kua
    public final boolean H() {
        return false;
    }

    @Override // kua
    public final boolean I() {
        return false;
    }

    @Override // kua
    public final void N(Drawable drawable) {
        f05 f05Var = this.T;
        f05Var.j1.a = f05Var.i1.c(drawable);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.M) {
            return super.drawChild(canvas, view, j);
        }
        f05 f05Var = this.T;
        l35 l35Var = f05Var.j1.a;
        if (l35Var instanceof m35) {
            ((m35) l35Var).c(getWidth(), getHeight());
        }
        f05Var.j1.B(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // kua
    public final Drawable getNewDrawable() {
        Drawable drawable = this.T.t1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.T.y0();
    }
}
