// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e75 extends j5b {
    public final /* synthetic */ z6c a0;
    public final /* synthetic */ j75 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e75(j75 j75Var, Context context, z6c z6cVar) {
        super(context, null);
        this.b0 = j75Var;
        this.a0 = z6cVar;
    }

    @Override // j5b
    public final boolean H() {
        return false;
    }

    @Override // j5b
    public final boolean I() {
        return false;
    }

    @Override // j5b
    public final void M(Drawable drawable) {
        j75 j75Var = this.b0;
        ab5 c = j75Var.l1.c(drawable);
        j75Var.m1.a = c;
        mqa M0 = d7c.M0(this.a0);
        mqa mqaVar = j75Var.o1;
        mqaVar.i(1).c.a(M0.i(1).c.b);
        mqaVar.i(2).c.a(M0.i(2).c.b);
        Bitmap bitmap = c instanceof eb5 ? ((eb5) c).f : null;
        if (bitmap == null) {
            mqaVar.h(null, null);
            mqaVar.f(1, null, v28.d4);
            mqaVar.f(2, null, v28.d4);
            return;
        }
        mqaVar.h(bitmap, ((eb5) c).d);
        if (drawable instanceof dc2) {
            drawable = ((dc2) drawable).c(false);
        }
        boolean o = d7c.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.6f);
        if (drawable instanceof pu7) {
            cn.p2(colorMatrix, o ? 0.97f : 0.92f);
            cn.h(colorMatrix, o ? 0.12f : -0.06f);
        } else {
            cn.p2(colorMatrix, o ? 0.9f : 0.84f);
            cn.h(colorMatrix, o ? -0.04f : 0.06f);
        }
        mqaVar.f(1, colorMatrix, v28.d4);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        cn.i(colorMatrix2, 0.26f);
        cn.p2(colorMatrix2, 0.92f);
        mqaVar.f(2, colorMatrix2, v28.d4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.P) {
            return super.drawChild(canvas, view, j);
        }
        j75 j75Var = this.b0;
        ab5 ab5Var = j75Var.m1.a;
        if (ab5Var instanceof eb5) {
            eb5 eb5Var = (eb5) ab5Var;
            int width = getWidth();
            int height = getHeight();
            eb5Var.h = width;
            eb5Var.n = height;
        }
        j75Var.m1.h(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // j5b
    public final Drawable getNewDrawable() {
        Drawable drawable = this.b0.x1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // j5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b0.z0();
    }
}
