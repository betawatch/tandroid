// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b35 extends uwa {
    public final /* synthetic */ ule a0;
    public final /* synthetic */ g35 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b35(g35 g35Var, Context context, ule uleVar) {
        super(context, null);
        this.b0 = g35Var;
        this.a0 = uleVar;
    }

    @Override // uwa
    public final boolean H() {
        return false;
    }

    @Override // uwa
    public final boolean I() {
        return false;
    }

    @Override // uwa
    public final void M(Drawable drawable) {
        g35 g35Var = this.b0;
        v65 c = g35Var.l1.c(drawable);
        g35Var.m1.a = c;
        via M0 = yle.M0(this.a0);
        via viaVar = g35Var.o1;
        viaVar.i(1).c.a(M0.i(1).c.b);
        viaVar.i(2).c.a(M0.i(2).c.b);
        Bitmap bitmap = c instanceof z65 ? ((z65) c).f : null;
        if (bitmap == null) {
            viaVar.h(null, null);
            viaVar.f(1, null, ex7.d4);
            viaVar.f(2, null, ex7.d4);
            return;
        }
        viaVar.h(bitmap, ((z65) c).d);
        if (drawable instanceof w92) {
            drawable = ((w92) drawable).c(false);
        }
        boolean o = yle.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.6f);
        if (drawable instanceof bp7) {
            nm.p2(colorMatrix, o ? 0.97f : 0.92f);
            nm.h(colorMatrix, o ? 0.12f : -0.06f);
        } else {
            nm.p2(colorMatrix, o ? 0.9f : 0.84f);
            nm.h(colorMatrix, o ? -0.04f : 0.06f);
        }
        viaVar.f(1, colorMatrix, ex7.d4);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        nm.i(colorMatrix2, 0.26f);
        nm.p2(colorMatrix2, 0.92f);
        viaVar.f(2, colorMatrix2, ex7.d4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.P) {
            return super.drawChild(canvas, view, j);
        }
        g35 g35Var = this.b0;
        v65 v65Var = g35Var.m1.a;
        if (v65Var instanceof z65) {
            z65 z65Var = (z65) v65Var;
            int width = getWidth();
            int height = getHeight();
            z65Var.h = width;
            z65Var.n = height;
        }
        g35Var.m1.n(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // uwa
    public final Drawable getNewDrawable() {
        Drawable drawable = this.b0.x1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // uwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b0.z0();
    }
}
