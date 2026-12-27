// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class b75 extends b6b {
    public final /* synthetic */ krd a0;
    public final /* synthetic */ g75 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b75(g75 g75Var, Context context, krd krdVar) {
        super(context, null);
        this.b0 = g75Var;
        this.a0 = krdVar;
    }

    @Override // b6b
    public final boolean H() {
        return false;
    }

    @Override // b6b
    public final boolean I() {
        return false;
    }

    @Override // b6b
    public final void M(Drawable drawable) {
        g75 g75Var = this.b0;
        wa5 c = g75Var.l1.c(drawable);
        g75Var.m1.a = c;
        era M0 = ord.M0(this.a0);
        era eraVar = g75Var.o1;
        eraVar.i(1).c.a(M0.i(1).c.b);
        eraVar.i(2).c.a(M0.i(2).c.b);
        Bitmap bitmap = c instanceof ab5 ? ((ab5) c).f : null;
        if (bitmap == null) {
            eraVar.h(null, null);
            eraVar.f(1, null, e38.d4);
            eraVar.f(2, null, e38.d4);
            return;
        }
        eraVar.h(bitmap, ((ab5) c).d);
        if (drawable instanceof xb2) {
            drawable = ((xb2) drawable).c(false);
        }
        boolean o = ord.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.6f);
        if (drawable instanceof zu7) {
            an.p2(colorMatrix, o ? 0.97f : 0.92f);
            an.h(colorMatrix, o ? 0.12f : -0.06f);
        } else {
            an.p2(colorMatrix, o ? 0.9f : 0.84f);
            an.h(colorMatrix, o ? -0.04f : 0.06f);
        }
        eraVar.f(1, colorMatrix, e38.d4);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        an.i(colorMatrix2, 0.26f);
        an.p2(colorMatrix2, 0.92f);
        eraVar.f(2, colorMatrix2, e38.d4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.P) {
            return super.drawChild(canvas, view, j);
        }
        g75 g75Var = this.b0;
        wa5 wa5Var = g75Var.m1.a;
        if (wa5Var instanceof ab5) {
            ab5 ab5Var = (ab5) wa5Var;
            int width = getWidth();
            int height = getHeight();
            ab5Var.h = width;
            ab5Var.n = height;
        }
        g75Var.m1.h(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // b6b
    public final Drawable getNewDrawable() {
        Drawable drawable = this.b0.x1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b0.z0();
    }
}
