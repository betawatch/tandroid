// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class f63 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ g63 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f63(g63 g63Var, Context context) {
        super(context);
        this.d = g63Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        y53 y53Var = this.d.h;
        return ((getHeight() - (y53Var.F + (!z ? bm.m : 0))) - y53Var.E) - bm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - bm.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        ov6 ov6Var;
        float f;
        float f2;
        float f3;
        float f4;
        g63 g63Var = this.d;
        y53 y53Var = g63Var.h;
        int[] iArr = g63Var.y;
        nnb nnbVar = g63Var.a;
        if (g63Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (g63Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (g63Var.s < 1.0f) {
            this.b.rewind();
            float width = nnbVar.getWidth();
            float height = nnbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = g63Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            bm.Z1(g63Var.s, rectF, rectF2, rectF);
            float Y1 = bm.Y1(g63Var.s, bm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = g63Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = g63Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (g63Var.F) {
                g63Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            ov6 ov6Var2 = g63Var.b.J0;
            if (ov6Var2 != null) {
                f4 = ov6Var2.e;
                f3 = ov6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V1 = bm.V1(1.0f, (g63Var.b.getScaleX() * (r9.getWidth() / f4)) / nnbVar.getWidth(), f6);
            canvas.scale(V1, V1);
            canvas.rotate(g63Var.b.getRotation() * f6);
            canvas.translate(((g63Var.b.getContentWidth() * f4) / 2.0f) * f6, ((g63Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + bm.M(16.0f)) * f5, (((getContainerHeight() + bm.M(32.0f)) / 2.0f) + y53Var.F + (!(getContext() instanceof BubbleActivity) ? bm.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = g63Var.b.getContentWidth();
            float contentHeight = g63Var.b.getContentHeight();
            ov6 ov6Var3 = g63Var.b.J0;
            if (ov6Var3 != null) {
                f2 = ov6Var3.e;
                f = ov6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V12 = (bm.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V13 = (bm.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V14 = bm.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V12) * V14, (-V13) * V14, V12 * V14, V13 * V14);
        }
        currentWidth = g63Var.getCurrentWidth();
        k63 k63Var = g63Var.E;
        currentHeight = g63Var.getCurrentHeight();
        int i = k63Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float z2 = ho4.z(k63Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(k63Var.d * 1.0f, k63Var.e * 1.0f);
        float f9 = (k63Var.f / z2) * containerWidth;
        dk8 dk8Var = g63Var.b;
        float V15 = (dk8Var == null || (ov6Var = dk8Var.J0) == null) ? bm.V1(1.0f, f9, f5) : bm.V1(ov6Var.c, f9, f5);
        canvas.scale(V15, V15);
        canvas.translate(k63Var.b * f7 * 1.0f, k63Var.c * f8 * 1.0f);
        float f10 = g63Var.d.f(false, i) + g63Var.b.getOrientation() + k63Var.g;
        ov6 ov6Var4 = g63Var.b.J0;
        canvas.rotate(ov6Var4 == null ? bm.V1(0.0f, f10, g63Var.s) : bm.V1(ov6Var4.d + ov6Var4.k, f10, g63Var.s));
        canvas.rotate(g63Var.b.getOrientation());
        gn gnVar = g63Var.c;
        if (g63Var.F) {
            ov6 ov6Var5 = g63Var.b.J0;
            if (ov6Var5 != null && ov6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            p63 p63Var = y53Var.M;
            if (p63Var != null) {
                z = p63Var.j;
            }
            z = false;
        }
        canvas.scale(bm.V1(1.0f, -1.0f, gnVar.e(z)), 1.0f);
        canvas.translate((-g63Var.b.getContentWidth()) / 2.0f, (-g63Var.b.getContentHeight()) / 2.0f);
        dk8 dk8Var2 = g63Var.b;
        Paint paint2 = dk8Var2.H0;
        Bitmap bitmap = dk8Var2.C0;
        if (bitmap != null) {
            paint2.setAlpha(xw7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
