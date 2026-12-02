// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class v43 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ w43 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v43(w43 w43Var, Context context) {
        super(context);
        this.d = w43Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        o43 o43Var = this.d.h;
        return ((getHeight() - (o43Var.F + (!z ? gl.m : 0))) - o43Var.E) - gl.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - gl.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        jr6 jr6Var;
        float f;
        float f2;
        float f3;
        float f4;
        w43 w43Var = this.d;
        o43 o43Var = w43Var.h;
        int[] iArr = w43Var.y;
        kgb kgbVar = w43Var.a;
        if (w43Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (w43Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (w43Var.s < 1.0f) {
            this.b.rewind();
            float width = kgbVar.getWidth();
            float height = kgbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = w43Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = gl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            gl.W1(w43Var.s, rectF, rectF2, rectF);
            float V1 = gl.V1(w43Var.s, gl.M(12.0f), 0);
            this.b.addRoundRect(rectF, V1, V1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = w43Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = w43Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (w43Var.F) {
                w43Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            jr6 jr6Var2 = w43Var.b.J0;
            if (jr6Var2 != null) {
                f4 = jr6Var2.e;
                f3 = jr6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float S1 = gl.S1(1.0f, (w43Var.b.getScaleX() * (r9.getWidth() / f4)) / kgbVar.getWidth(), f6);
            canvas.scale(S1, S1);
            canvas.rotate(w43Var.b.getRotation() * f6);
            canvas.translate(((w43Var.b.getContentWidth() * f4) / 2.0f) * f6, ((w43Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + gl.M(16.0f)) * f5, (((getContainerHeight() + gl.M(32.0f)) / 2.0f) + o43Var.F + (!(getContext() instanceof BubbleActivity) ? gl.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = w43Var.b.getContentWidth();
            float contentHeight = w43Var.b.getContentHeight();
            jr6 jr6Var3 = w43Var.b.J0;
            if (jr6Var3 != null) {
                f2 = jr6Var3.e;
                f = jr6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float S12 = (gl.S1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float S13 = (gl.S1(1.0f, f, f6) * contentHeight) / 2.0f;
            float S14 = gl.S1(1.0f, 4.0f, f5);
            canvas.clipRect((-S12) * S14, (-S13) * S14, S12 * S14, S13 * S14);
        }
        currentWidth = w43Var.getCurrentWidth();
        a53 a53Var = w43Var.E;
        currentHeight = w43Var.getCurrentHeight();
        int i = a53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = nf4.A(a53Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(a53Var.d * 1.0f, a53Var.e * 1.0f);
        float f9 = (a53Var.f / A) * containerWidth;
        ge8 ge8Var = w43Var.b;
        float S15 = (ge8Var == null || (jr6Var = ge8Var.J0) == null) ? gl.S1(1.0f, f9, f5) : gl.S1(jr6Var.c, f9, f5);
        canvas.scale(S15, S15);
        canvas.translate(a53Var.b * f7 * 1.0f, a53Var.c * f8 * 1.0f);
        float e = w43Var.d.e(false, i) + w43Var.b.getOrientation() + a53Var.g;
        jr6 jr6Var4 = w43Var.b.J0;
        canvas.rotate(jr6Var4 == null ? gl.S1(0.0f, e, w43Var.s) : gl.S1(jr6Var4.d + jr6Var4.k, e, w43Var.s));
        canvas.rotate(w43Var.b.getOrientation());
        lm lmVar = w43Var.c;
        if (w43Var.F) {
            jr6 jr6Var5 = w43Var.b.J0;
            if (jr6Var5 != null && jr6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            f53 f53Var = o43Var.M;
            if (f53Var != null) {
                z = f53Var.j;
            }
            z = false;
        }
        canvas.scale(gl.S1(1.0f, -1.0f, lmVar.d(z)), 1.0f);
        canvas.translate((-w43Var.b.getContentWidth()) / 2.0f, (-w43Var.b.getContentHeight()) / 2.0f);
        ge8 ge8Var2 = w43Var.b;
        Paint paint2 = ge8Var2.H0;
        Bitmap bitmap = ge8Var2.C0;
        if (bitmap != null) {
            paint2.setAlpha(or7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
