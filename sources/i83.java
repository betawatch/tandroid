// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class i83 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ j83 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i83(j83 j83Var, Context context) {
        super(context);
        this.d = j83Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        b83 b83Var = this.d.h;
        return ((getHeight() - (b83Var.I + (!z ? an.m : 0))) - b83Var.H) - an.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - an.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        l17 l17Var;
        float f;
        float f2;
        float f3;
        float f4;
        j83 j83Var = this.d;
        b83 b83Var = j83Var.h;
        int[] iArr = j83Var.y;
        bvb bvbVar = j83Var.a;
        if (j83Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (j83Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (j83Var.s < 1.0f) {
            this.b.rewind();
            float width = bvbVar.getWidth();
            float height = bvbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = j83Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = an.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            an.Z1(j83Var.s, rectF, rectF2, rectF);
            float Y1 = an.Y1(j83Var.s, an.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = j83Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = j83Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (j83Var.I) {
                j83Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            l17 l17Var2 = j83Var.b.M0;
            if (l17Var2 != null) {
                f4 = l17Var2.e;
                f3 = l17Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V1 = an.V1(1.0f, (j83Var.b.getScaleX() * (r9.getWidth() / f4)) / bvbVar.getWidth(), f6);
            canvas.scale(V1, V1);
            canvas.rotate(j83Var.b.getRotation() * f6);
            canvas.translate(((j83Var.b.getContentWidth() * f4) / 2.0f) * f6, ((j83Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + an.M(16.0f)) * f5, (((getContainerHeight() + an.M(32.0f)) / 2.0f) + b83Var.I + (!(getContext() instanceof BubbleActivity) ? an.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = j83Var.b.getContentWidth();
            float contentHeight = j83Var.b.getContentHeight();
            l17 l17Var3 = j83Var.b.M0;
            if (l17Var3 != null) {
                f2 = l17Var3.e;
                f = l17Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V12 = (an.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V13 = (an.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V14 = an.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V12) * V14, (-V13) * V14, V12 * V14, V13 * V14);
        }
        currentWidth = j83Var.getCurrentWidth();
        n83 n83Var = j83Var.H;
        currentHeight = j83Var.getCurrentHeight();
        int i = n83Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z2 = kl4.z(n83Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(n83Var.d * 1.0f, n83Var.e * 1.0f);
        float f9 = (n83Var.f / z2) * containerWidth;
        nq8 nq8Var = j83Var.b;
        float V15 = (nq8Var == null || (l17Var = nq8Var.M0) == null) ? an.V1(1.0f, f9, f5) : an.V1(l17Var.c, f9, f5);
        canvas.scale(V15, V15);
        canvas.translate(n83Var.b * f7 * 1.0f, n83Var.c * f8 * 1.0f);
        float f10 = j83Var.d.f(false, i) + j83Var.b.getOrientation() + n83Var.g;
        l17 l17Var4 = j83Var.b.M0;
        canvas.rotate(l17Var4 == null ? an.V1(0.0f, f10, j83Var.s) : an.V1(l17Var4.d + l17Var4.k, f10, j83Var.s));
        canvas.rotate(j83Var.b.getOrientation());
        go goVar = j83Var.c;
        if (j83Var.I) {
            l17 l17Var5 = j83Var.b.M0;
            if (l17Var5 != null && l17Var5.l) {
                z = true;
            }
            z = false;
        } else {
            s83 s83Var = b83Var.P;
            if (s83Var != null) {
                z = s83Var.j;
            }
            z = false;
        }
        canvas.scale(an.V1(1.0f, -1.0f, goVar.e(z)), 1.0f);
        canvas.translate((-j83Var.b.getContentWidth()) / 2.0f, (-j83Var.b.getContentHeight()) / 2.0f);
        nq8 nq8Var2 = j83Var.b;
        Paint paint2 = nq8Var2.K0;
        Bitmap bitmap = nq8Var2.F0;
        if (bitmap != null) {
            paint2.setAlpha(e38.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
