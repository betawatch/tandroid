// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a75 extends c5b {
    public final /* synthetic */ bqd a0;
    public final /* synthetic */ f75 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a75(f75 f75Var, Context context, bqd bqdVar) {
        super(context, null);
        this.b0 = f75Var;
        this.a0 = bqdVar;
    }

    @Override // c5b
    public final boolean H() {
        return false;
    }

    @Override // c5b
    public final boolean I() {
        return false;
    }

    @Override // c5b
    public final void M(Drawable drawable) {
        f75 f75Var = this.b0;
        va5 c = f75Var.l1.c(drawable);
        f75Var.m1.a = c;
        fqa M0 = fqd.M0(this.a0);
        fqa fqaVar = f75Var.o1;
        fqaVar.i(1).c.a(M0.i(1).c.b);
        fqaVar.i(2).c.a(M0.i(2).c.b);
        Bitmap bitmap = c instanceof za5 ? ((za5) c).f : null;
        if (bitmap == null) {
            fqaVar.h(null, null);
            fqaVar.f(1, null, q28.d4);
            fqaVar.f(2, null, q28.d4);
            return;
        }
        fqaVar.h(bitmap, ((za5) c).d);
        if (drawable instanceof wb2) {
            drawable = ((wb2) drawable).c(false);
        }
        boolean o = fqd.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.6f);
        if (drawable instanceof lu7) {
            an.p2(colorMatrix, o ? 0.97f : 0.92f);
            an.h(colorMatrix, o ? 0.12f : -0.06f);
        } else {
            an.p2(colorMatrix, o ? 0.9f : 0.84f);
            an.h(colorMatrix, o ? -0.04f : 0.06f);
        }
        fqaVar.f(1, colorMatrix, q28.d4);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        an.i(colorMatrix2, 0.26f);
        an.p2(colorMatrix2, 0.92f);
        fqaVar.f(2, colorMatrix2, q28.d4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.P) {
            return super.drawChild(canvas, view, j);
        }
        f75 f75Var = this.b0;
        va5 va5Var = f75Var.m1.a;
        if (va5Var instanceof za5) {
            za5 za5Var = (za5) va5Var;
            int width = getWidth();
            int height = getHeight();
            za5Var.h = width;
            za5Var.n = height;
        }
        f75Var.m1.h(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // c5b
    public final Drawable getNewDrawable() {
        Drawable drawable = this.b0.x1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b0.z0();
    }
}
