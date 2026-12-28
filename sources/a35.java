// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a35 extends zua {
    public final /* synthetic */ wie a0;
    public final /* synthetic */ f35 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a35(f35 f35Var, Context context, wie wieVar) {
        super(context, null);
        this.b0 = f35Var;
        this.a0 = wieVar;
    }

    @Override // zua
    public final boolean H() {
        return false;
    }

    @Override // zua
    public final boolean I() {
        return false;
    }

    @Override // zua
    public final void M(Drawable drawable) {
        f35 f35Var = this.b0;
        u65 c = f35Var.l1.c(drawable);
        f35Var.m1.a = c;
        bha M0 = aje.M0(this.a0);
        bha bhaVar = f35Var.o1;
        bhaVar.i(1).c.a(M0.i(1).c.b);
        bhaVar.i(2).c.a(M0.i(2).c.b);
        Bitmap bitmap = c instanceof y65 ? ((y65) c).f : null;
        if (bitmap == null) {
            bhaVar.h(null, null);
            bhaVar.f(1, null, yv7.d4);
            bhaVar.f(2, null, yv7.d4);
            return;
        }
        bhaVar.h(bitmap, ((y65) c).d);
        if (drawable instanceof v92) {
            drawable = ((v92) drawable).c(false);
        }
        boolean o = aje.I.o();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.6f);
        if (drawable instanceof wn7) {
            nm.p2(colorMatrix, o ? 0.97f : 0.92f);
            nm.h(colorMatrix, o ? 0.12f : -0.06f);
        } else {
            nm.p2(colorMatrix, o ? 0.9f : 0.84f);
            nm.h(colorMatrix, o ? -0.04f : 0.06f);
        }
        bhaVar.f(1, colorMatrix, yv7.d4);
        ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
        nm.i(colorMatrix2, 0.26f);
        nm.p2(colorMatrix2, 0.92f);
        bhaVar.f(2, colorMatrix2, yv7.d4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.P) {
            return super.drawChild(canvas, view, j);
        }
        f35 f35Var = this.b0;
        u65 u65Var = f35Var.m1.a;
        if (u65Var instanceof y65) {
            y65 y65Var = (y65) u65Var;
            int width = getWidth();
            int height = getHeight();
            y65Var.h = width;
            y65Var.n = height;
        }
        f35Var.m1.n(0.0f, 0.0f, getWidth(), getHeight(), canvas);
        return false;
    }

    @Override // zua
    public final Drawable getNewDrawable() {
        Drawable drawable = this.b0.x1;
        return drawable != null ? drawable : super.getNewDrawable();
    }

    @Override // zua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b0.z0();
    }
}
