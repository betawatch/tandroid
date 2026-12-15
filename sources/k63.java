// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class k63 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ l63 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k63(l63 l63Var, Context context) {
        super(context);
        this.d = l63Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        d63 d63Var = this.d.h;
        return ((getHeight() - (d63Var.F + (!z ? bm.m : 0))) - d63Var.E) - bm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - bm.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        lu6 lu6Var;
        float f;
        float f2;
        float f3;
        float f4;
        l63 l63Var = this.d;
        d63 d63Var = l63Var.h;
        int[] iArr = l63Var.y;
        mlb mlbVar = l63Var.a;
        if (l63Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (l63Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (l63Var.s < 1.0f) {
            this.b.rewind();
            float width = mlbVar.getWidth();
            float height = mlbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = l63Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            bm.Y1(l63Var.s, rectF, rectF2, rectF);
            float X1 = bm.X1(l63Var.s, bm.M(12.0f), 0);
            this.b.addRoundRect(rectF, X1, X1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = l63Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = l63Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (l63Var.F) {
                l63Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            lu6 lu6Var2 = l63Var.b.J0;
            if (lu6Var2 != null) {
                f4 = lu6Var2.e;
                f3 = lu6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float U1 = bm.U1(1.0f, (l63Var.b.getScaleX() * (r9.getWidth() / f4)) / mlbVar.getWidth(), f6);
            canvas.scale(U1, U1);
            canvas.rotate(l63Var.b.getRotation() * f6);
            canvas.translate(((l63Var.b.getContentWidth() * f4) / 2.0f) * f6, ((l63Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + bm.M(16.0f)) * f5, (((getContainerHeight() + bm.M(32.0f)) / 2.0f) + d63Var.F + (!(getContext() instanceof BubbleActivity) ? bm.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = l63Var.b.getContentWidth();
            float contentHeight = l63Var.b.getContentHeight();
            lu6 lu6Var3 = l63Var.b.J0;
            if (lu6Var3 != null) {
                f2 = lu6Var3.e;
                f = lu6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float U12 = (bm.U1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float U13 = (bm.U1(1.0f, f, f6) * contentHeight) / 2.0f;
            float U14 = bm.U1(1.0f, 4.0f, f5);
            canvas.clipRect((-U12) * U14, (-U13) * U14, U12 * U14, U13 * U14);
        }
        currentWidth = l63Var.getCurrentWidth();
        p63 p63Var = l63Var.E;
        currentHeight = l63Var.getCurrentHeight();
        int i = p63Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z2 = jo4.z(p63Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(p63Var.d * 1.0f, p63Var.e * 1.0f);
        float f9 = (p63Var.f / z2) * containerWidth;
        mi8 mi8Var = l63Var.b;
        float U15 = (mi8Var == null || (lu6Var = mi8Var.J0) == null) ? bm.U1(1.0f, f9, f5) : bm.U1(lu6Var.c, f9, f5);
        canvas.scale(U15, U15);
        canvas.translate(p63Var.b * f7 * 1.0f, p63Var.c * f8 * 1.0f);
        float e = l63Var.d.e(false, i) + l63Var.b.getOrientation() + p63Var.g;
        lu6 lu6Var4 = l63Var.b.J0;
        canvas.rotate(lu6Var4 == null ? bm.U1(0.0f, e, l63Var.s) : bm.U1(lu6Var4.d + lu6Var4.k, e, l63Var.s));
        canvas.rotate(l63Var.b.getOrientation());
        gn gnVar = l63Var.c;
        if (l63Var.F) {
            lu6 lu6Var5 = l63Var.b.J0;
            if (lu6Var5 != null && lu6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            u63 u63Var = d63Var.M;
            if (u63Var != null) {
                z = u63Var.j;
            }
            z = false;
        }
        canvas.scale(bm.U1(1.0f, -1.0f, gnVar.d(z)), 1.0f);
        canvas.translate((-l63Var.b.getContentWidth()) / 2.0f, (-l63Var.b.getContentHeight()) / 2.0f);
        mi8 mi8Var2 = l63Var.b;
        Paint paint2 = mi8Var2.H0;
        Bitmap bitmap = mi8Var2.C0;
        if (bitmap != null) {
            paint2.setAlpha(sv7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
