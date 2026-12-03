// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class p53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ q53 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p53(q53 q53Var, Context context) {
        super(context);
        this.d = q53Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        i53 i53Var = this.d.h;
        return ((getHeight() - (i53Var.F + (!z ? pl.m : 0))) - i53Var.E) - pl.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - pl.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        es6 es6Var;
        float f;
        float f2;
        float f3;
        float f4;
        q53 q53Var = this.d;
        i53 i53Var = q53Var.h;
        int[] iArr = q53Var.y;
        dhb dhbVar = q53Var.a;
        if (q53Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (q53Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (q53Var.s < 1.0f) {
            this.b.rewind();
            float width = dhbVar.getWidth();
            float height = dhbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = q53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = pl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            pl.X1(q53Var.s, rectF, rectF2, rectF);
            float W1 = pl.W1(q53Var.s, pl.M(12.0f), 0);
            this.b.addRoundRect(rectF, W1, W1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = q53Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = q53Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (q53Var.F) {
                q53Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            es6 es6Var2 = q53Var.b.J0;
            if (es6Var2 != null) {
                f4 = es6Var2.e;
                f3 = es6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float T1 = pl.T1(1.0f, (q53Var.b.getScaleX() * (r9.getWidth() / f4)) / dhbVar.getWidth(), f6);
            canvas.scale(T1, T1);
            canvas.rotate(q53Var.b.getRotation() * f6);
            canvas.translate(((q53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((q53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + pl.M(16.0f)) * f5, (((getContainerHeight() + pl.M(32.0f)) / 2.0f) + i53Var.F + (!(getContext() instanceof BubbleActivity) ? pl.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = q53Var.b.getContentWidth();
            float contentHeight = q53Var.b.getContentHeight();
            es6 es6Var3 = q53Var.b.J0;
            if (es6Var3 != null) {
                f2 = es6Var3.e;
                f = es6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float T12 = (pl.T1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float T13 = (pl.T1(1.0f, f, f6) * contentHeight) / 2.0f;
            float T14 = pl.T1(1.0f, 4.0f, f5);
            canvas.clipRect((-T12) * T14, (-T13) * T14, T12 * T14, T13 * T14);
        }
        currentWidth = q53Var.getCurrentWidth();
        u53 u53Var = q53Var.E;
        currentHeight = q53Var.getCurrentHeight();
        int i = u53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z2 = en4.z(u53Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(u53Var.d * 1.0f, u53Var.e * 1.0f);
        float f9 = (u53Var.f / z2) * containerWidth;
        we8 we8Var = q53Var.b;
        float T15 = (we8Var == null || (es6Var = we8Var.J0) == null) ? pl.T1(1.0f, f9, f5) : pl.T1(es6Var.c, f9, f5);
        canvas.scale(T15, T15);
        canvas.translate(u53Var.b * f7 * 1.0f, u53Var.c * f8 * 1.0f);
        float e = q53Var.d.e(false, i) + q53Var.b.getOrientation() + u53Var.g;
        es6 es6Var4 = q53Var.b.J0;
        canvas.rotate(es6Var4 == null ? pl.T1(0.0f, e, q53Var.s) : pl.T1(es6Var4.d + es6Var4.k, e, q53Var.s));
        canvas.rotate(q53Var.b.getOrientation());
        um umVar = q53Var.c;
        if (q53Var.F) {
            es6 es6Var5 = q53Var.b.J0;
            if (es6Var5 != null && es6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            z53 z53Var = i53Var.M;
            if (z53Var != null) {
                z = z53Var.j;
            }
            z = false;
        }
        canvas.scale(pl.T1(1.0f, -1.0f, umVar.d(z)), 1.0f);
        canvas.translate((-q53Var.b.getContentWidth()) / 2.0f, (-q53Var.b.getContentHeight()) / 2.0f);
        we8 we8Var2 = q53Var.b;
        Paint paint2 = we8Var2.H0;
        Bitmap bitmap = we8Var2.C0;
        if (bitmap != null) {
            paint2.setAlpha(es7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
