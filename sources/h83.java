// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class h83 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ i83 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h83(i83 i83Var, Context context) {
        super(context);
        this.d = i83Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        a83 a83Var = this.d.h;
        return ((getHeight() - (a83Var.I + (!z ? an.m : 0))) - a83Var.H) - an.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - an.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        x07 x07Var;
        float f;
        float f2;
        float f3;
        float f4;
        i83 i83Var = this.d;
        a83 a83Var = i83Var.h;
        int[] iArr = i83Var.y;
        cub cubVar = i83Var.a;
        if (i83Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (i83Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (i83Var.s < 1.0f) {
            this.b.rewind();
            float width = cubVar.getWidth();
            float height = cubVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = i83Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = an.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            an.Z1(i83Var.s, rectF, rectF2, rectF);
            float Y1 = an.Y1(i83Var.s, an.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = i83Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = i83Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (i83Var.I) {
                i83Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            x07 x07Var2 = i83Var.b.M0;
            if (x07Var2 != null) {
                f4 = x07Var2.e;
                f3 = x07Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V1 = an.V1(1.0f, (i83Var.b.getScaleX() * (r9.getWidth() / f4)) / cubVar.getWidth(), f6);
            canvas.scale(V1, V1);
            canvas.rotate(i83Var.b.getRotation() * f6);
            canvas.translate(((i83Var.b.getContentWidth() * f4) / 2.0f) * f6, ((i83Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + an.M(16.0f)) * f5, (((getContainerHeight() + an.M(32.0f)) / 2.0f) + a83Var.I + (!(getContext() instanceof BubbleActivity) ? an.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = i83Var.b.getContentWidth();
            float contentHeight = i83Var.b.getContentHeight();
            x07 x07Var3 = i83Var.b.M0;
            if (x07Var3 != null) {
                f2 = x07Var3.e;
                f = x07Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V12 = (an.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V13 = (an.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V14 = an.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V12) * V14, (-V13) * V14, V12 * V14, V13 * V14);
        }
        currentWidth = i83Var.getCurrentWidth();
        m83 m83Var = i83Var.H;
        currentHeight = i83Var.getCurrentHeight();
        int i = m83Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z2 = jl4.z(m83Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(m83Var.d * 1.0f, m83Var.e * 1.0f);
        float f9 = (m83Var.f / z2) * containerWidth;
        np8 np8Var = i83Var.b;
        float V15 = (np8Var == null || (x07Var = np8Var.M0) == null) ? an.V1(1.0f, f9, f5) : an.V1(x07Var.c, f9, f5);
        canvas.scale(V15, V15);
        canvas.translate(m83Var.b * f7 * 1.0f, m83Var.c * f8 * 1.0f);
        float f10 = i83Var.d.f(false, i) + i83Var.b.getOrientation() + m83Var.g;
        x07 x07Var4 = i83Var.b.M0;
        canvas.rotate(x07Var4 == null ? an.V1(0.0f, f10, i83Var.s) : an.V1(x07Var4.d + x07Var4.k, f10, i83Var.s));
        canvas.rotate(i83Var.b.getOrientation());
        go goVar = i83Var.c;
        if (i83Var.I) {
            x07 x07Var5 = i83Var.b.M0;
            if (x07Var5 != null && x07Var5.l) {
                z = true;
            }
            z = false;
        } else {
            r83 r83Var = a83Var.P;
            if (r83Var != null) {
                z = r83Var.j;
            }
            z = false;
        }
        canvas.scale(an.V1(1.0f, -1.0f, goVar.e(z)), 1.0f);
        canvas.translate((-i83Var.b.getContentWidth()) / 2.0f, (-i83Var.b.getContentHeight()) / 2.0f);
        np8 np8Var2 = i83Var.b;
        Paint paint2 = np8Var2.K0;
        Bitmap bitmap = np8Var2.F0;
        if (bitmap != null) {
            paint2.setAlpha(q28.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
