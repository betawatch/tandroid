// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class o53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ p53 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o53(p53 p53Var, Context context) {
        super(context);
        this.d = p53Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        h53 h53Var = this.d.h;
        return ((getHeight() - (h53Var.F + (!z ? pl.m : 0))) - h53Var.E) - pl.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - pl.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        os6 os6Var;
        float f;
        float f2;
        float f3;
        float f4;
        p53 p53Var = this.d;
        h53 h53Var = p53Var.h;
        int[] iArr = p53Var.y;
        qib qibVar = p53Var.a;
        if (p53Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (p53Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (p53Var.s < 1.0f) {
            this.b.rewind();
            float width = qibVar.getWidth();
            float height = qibVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = p53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = pl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            pl.X1(p53Var.s, rectF, rectF2, rectF);
            float W1 = pl.W1(p53Var.s, pl.M(12.0f), 0);
            this.b.addRoundRect(rectF, W1, W1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = p53Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = p53Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (p53Var.F) {
                p53Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            os6 os6Var2 = p53Var.b.J0;
            if (os6Var2 != null) {
                f4 = os6Var2.e;
                f3 = os6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float T1 = pl.T1(1.0f, (p53Var.b.getScaleX() * (r9.getWidth() / f4)) / qibVar.getWidth(), f6);
            canvas.scale(T1, T1);
            canvas.rotate(p53Var.b.getRotation() * f6);
            canvas.translate(((p53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((p53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + pl.M(16.0f)) * f5, (((getContainerHeight() + pl.M(32.0f)) / 2.0f) + h53Var.F + (!(getContext() instanceof BubbleActivity) ? pl.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = p53Var.b.getContentWidth();
            float contentHeight = p53Var.b.getContentHeight();
            os6 os6Var3 = p53Var.b.J0;
            if (os6Var3 != null) {
                f2 = os6Var3.e;
                f = os6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float T12 = (pl.T1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float T13 = (pl.T1(1.0f, f, f6) * contentHeight) / 2.0f;
            float T14 = pl.T1(1.0f, 4.0f, f5);
            canvas.clipRect((-T12) * T14, (-T13) * T14, T12 * T14, T13 * T14);
        }
        currentWidth = p53Var.getCurrentWidth();
        t53 t53Var = p53Var.E;
        currentHeight = p53Var.getCurrentHeight();
        int i = t53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = tg4.A(t53Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(t53Var.d * 1.0f, t53Var.e * 1.0f);
        float f9 = (t53Var.f / A) * containerWidth;
        eg8 eg8Var = p53Var.b;
        float T15 = (eg8Var == null || (os6Var = eg8Var.J0) == null) ? pl.T1(1.0f, f9, f5) : pl.T1(os6Var.c, f9, f5);
        canvas.scale(T15, T15);
        canvas.translate(t53Var.b * f7 * 1.0f, t53Var.c * f8 * 1.0f);
        float e = p53Var.d.e(false, i) + p53Var.b.getOrientation() + t53Var.g;
        os6 os6Var4 = p53Var.b.J0;
        canvas.rotate(os6Var4 == null ? pl.T1(0.0f, e, p53Var.s) : pl.T1(os6Var4.d + os6Var4.k, e, p53Var.s));
        canvas.rotate(p53Var.b.getOrientation());
        um umVar = p53Var.c;
        if (p53Var.F) {
            os6 os6Var5 = p53Var.b.J0;
            if (os6Var5 != null && os6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            y53 y53Var = h53Var.M;
            if (y53Var != null) {
                z = y53Var.j;
            }
            z = false;
        }
        canvas.scale(pl.T1(1.0f, -1.0f, umVar.d(z)), 1.0f);
        canvas.translate((-p53Var.b.getContentWidth()) / 2.0f, (-p53Var.b.getContentHeight()) / 2.0f);
        eg8 eg8Var2 = p53Var.b;
        Paint paint2 = eg8Var2.H0;
        Bitmap bitmap = eg8Var2.C0;
        if (bitmap != null) {
            paint2.setAlpha(rt7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
