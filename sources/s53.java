// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class s53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ t53 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s53(t53 t53Var, Context context) {
        super(context);
        this.d = t53Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        l53 l53Var = this.d.h;
        return ((getHeight() - (l53Var.F + (!z ? ul.m : 0))) - l53Var.E) - ul.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - ul.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        us6 us6Var;
        float f;
        float f2;
        float f3;
        float f4;
        t53 t53Var = this.d;
        l53 l53Var = t53Var.h;
        int[] iArr = t53Var.y;
        zib zibVar = t53Var.a;
        if (t53Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (t53Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (t53Var.s < 1.0f) {
            this.b.rewind();
            float width = zibVar.getWidth();
            float height = zibVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = t53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = ul.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            ul.X1(t53Var.s, rectF, rectF2, rectF);
            float W1 = ul.W1(t53Var.s, ul.M(12.0f), 0);
            this.b.addRoundRect(rectF, W1, W1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = t53Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = t53Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (t53Var.F) {
                t53Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            us6 us6Var2 = t53Var.b.J0;
            if (us6Var2 != null) {
                f4 = us6Var2.e;
                f3 = us6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float T1 = ul.T1(1.0f, (t53Var.b.getScaleX() * (r9.getWidth() / f4)) / zibVar.getWidth(), f6);
            canvas.scale(T1, T1);
            canvas.rotate(t53Var.b.getRotation() * f6);
            canvas.translate(((t53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((t53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + ul.M(16.0f)) * f5, (((getContainerHeight() + ul.M(32.0f)) / 2.0f) + l53Var.F + (!(getContext() instanceof BubbleActivity) ? ul.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = t53Var.b.getContentWidth();
            float contentHeight = t53Var.b.getContentHeight();
            us6 us6Var3 = t53Var.b.J0;
            if (us6Var3 != null) {
                f2 = us6Var3.e;
                f = us6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float T12 = (ul.T1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float T13 = (ul.T1(1.0f, f, f6) * contentHeight) / 2.0f;
            float T14 = ul.T1(1.0f, 4.0f, f5);
            canvas.clipRect((-T12) * T14, (-T13) * T14, T12 * T14, T13 * T14);
        }
        currentWidth = t53Var.getCurrentWidth();
        x53 x53Var = t53Var.E;
        currentHeight = t53Var.getCurrentHeight();
        int i = x53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = xg4.A(x53Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(x53Var.d * 1.0f, x53Var.e * 1.0f);
        float f9 = (x53Var.f / A) * containerWidth;
        lg8 lg8Var = t53Var.b;
        float T15 = (lg8Var == null || (us6Var = lg8Var.J0) == null) ? ul.T1(1.0f, f9, f5) : ul.T1(us6Var.c, f9, f5);
        canvas.scale(T15, T15);
        canvas.translate(x53Var.b * f7 * 1.0f, x53Var.c * f8 * 1.0f);
        float e = t53Var.d.e(false, i) + t53Var.b.getOrientation() + x53Var.g;
        us6 us6Var4 = t53Var.b.J0;
        canvas.rotate(us6Var4 == null ? ul.T1(0.0f, e, t53Var.s) : ul.T1(us6Var4.d + us6Var4.k, e, t53Var.s));
        canvas.rotate(t53Var.b.getOrientation());
        zm zmVar = t53Var.c;
        if (t53Var.F) {
            us6 us6Var5 = t53Var.b.J0;
            if (us6Var5 != null && us6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            c63 c63Var = l53Var.M;
            if (c63Var != null) {
                z = c63Var.j;
            }
            z = false;
        }
        canvas.scale(ul.T1(1.0f, -1.0f, zmVar.d(z)), 1.0f);
        canvas.translate((-t53Var.b.getContentWidth()) / 2.0f, (-t53Var.b.getContentHeight()) / 2.0f);
        lg8 lg8Var2 = t53Var.b;
        Paint paint2 = lg8Var2.H0;
        Bitmap bitmap = lg8Var2.C0;
        if (bitmap != null) {
            paint2.setAlpha(yt7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
