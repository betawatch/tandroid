// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class m53 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ n53 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m53(n53 n53Var, Context context) {
        super(context);
        this.d = n53Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        f53 f53Var = this.d.h;
        return ((getHeight() - (f53Var.I + (!z ? nm.m : 0))) - f53Var.H) - nm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - nm.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        nu6 nu6Var;
        float f;
        float f2;
        float f3;
        float f4;
        n53 n53Var = this.d;
        f53 f53Var = n53Var.h;
        int[] iArr = n53Var.y;
        mjb mjbVar = n53Var.a;
        if (n53Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (n53Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (n53Var.s < 1.0f) {
            this.b.rewind();
            float width = mjbVar.getWidth();
            float height = mjbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = n53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = nm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            nm.Z1(n53Var.s, rectF, rectF2, rectF);
            float Y1 = nm.Y1(n53Var.s, nm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = n53Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = n53Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (n53Var.I) {
                n53Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            nu6 nu6Var2 = n53Var.b.M0;
            if (nu6Var2 != null) {
                f4 = nu6Var2.e;
                f3 = nu6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V1 = nm.V1(1.0f, (n53Var.b.getScaleX() * (r9.getWidth() / f4)) / mjbVar.getWidth(), f6);
            canvas.scale(V1, V1);
            canvas.rotate(n53Var.b.getRotation() * f6);
            canvas.translate(((n53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((n53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + nm.M(16.0f)) * f5, (((getContainerHeight() + nm.M(32.0f)) / 2.0f) + f53Var.I + (!(getContext() instanceof BubbleActivity) ? nm.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = n53Var.b.getContentWidth();
            float contentHeight = n53Var.b.getContentHeight();
            nu6 nu6Var3 = n53Var.b.M0;
            if (nu6Var3 != null) {
                f2 = nu6Var3.e;
                f = nu6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V12 = (nm.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V13 = (nm.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V14 = nm.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V12) * V14, (-V13) * V14, V12 * V14, V13 * V14);
        }
        currentWidth = n53Var.getCurrentWidth();
        r53 r53Var = n53Var.H;
        currentHeight = n53Var.getCurrentHeight();
        int i = r53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z2 = rh4.z(r53Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(r53Var.d * 1.0f, r53Var.e * 1.0f);
        float f9 = (r53Var.f / z2) * containerWidth;
        ei8 ei8Var = n53Var.b;
        float V15 = (ei8Var == null || (nu6Var = ei8Var.M0) == null) ? nm.V1(1.0f, f9, f5) : nm.V1(nu6Var.c, f9, f5);
        canvas.scale(V15, V15);
        canvas.translate(r53Var.b * f7 * 1.0f, r53Var.c * f8 * 1.0f);
        float f10 = n53Var.d.f(false, i) + n53Var.b.getOrientation() + r53Var.g;
        nu6 nu6Var4 = n53Var.b.M0;
        canvas.rotate(nu6Var4 == null ? nm.V1(0.0f, f10, n53Var.s) : nm.V1(nu6Var4.d + nu6Var4.k, f10, n53Var.s));
        canvas.rotate(n53Var.b.getOrientation());
        sn snVar = n53Var.c;
        if (n53Var.I) {
            nu6 nu6Var5 = n53Var.b.M0;
            if (nu6Var5 != null && nu6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            w53 w53Var = f53Var.P;
            if (w53Var != null) {
                z = w53Var.j;
            }
            z = false;
        }
        canvas.scale(nm.V1(1.0f, -1.0f, snVar.e(z)), 1.0f);
        canvas.translate((-n53Var.b.getContentWidth()) / 2.0f, (-n53Var.b.getContentHeight()) / 2.0f);
        ei8 ei8Var2 = n53Var.b;
        Paint paint2 = ei8Var2.K0;
        Bitmap bitmap = ei8Var2.F0;
        if (bitmap != null) {
            paint2.setAlpha(yv7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
