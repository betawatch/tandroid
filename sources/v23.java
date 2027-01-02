// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class v23 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ w23 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v23(w23 w23Var, Context context) {
        super(context);
        this.d = w23Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        o23 o23Var = this.d.h;
        return ((getHeight() - (o23Var.I + (!z ? pm.m : 0))) - o23Var.H) - pm.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - pm.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        op6 op6Var;
        float f;
        float f2;
        float f3;
        float f4;
        w23 w23Var = this.d;
        o23 o23Var = w23Var.h;
        int[] iArr = w23Var.y;
        u8b u8bVar = w23Var.a;
        if (w23Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (w23Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (w23Var.s < 1.0f) {
            this.b.rewind();
            float width = u8bVar.getWidth();
            float height = u8bVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = w23Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = pm.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            pm.Z1(w23Var.s, rectF, rectF2, rectF);
            float Y1 = pm.Y1(w23Var.s, pm.M(12.0f), 0);
            this.b.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = w23Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = w23Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (w23Var.I) {
                w23Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            op6 op6Var2 = w23Var.b.M0;
            if (op6Var2 != null) {
                f4 = op6Var2.e;
                f3 = op6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float V1 = pm.V1(1.0f, (w23Var.b.getScaleX() * (r9.getWidth() / f4)) / u8bVar.getWidth(), f6);
            canvas.scale(V1, V1);
            canvas.rotate(w23Var.b.getRotation() * f6);
            canvas.translate(((w23Var.b.getContentWidth() * f4) / 2.0f) * f6, ((w23Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + pm.M(16.0f)) * f5, (((getContainerHeight() + pm.M(32.0f)) / 2.0f) + o23Var.I + (!(getContext() instanceof BubbleActivity) ? pm.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = w23Var.b.getContentWidth();
            float contentHeight = w23Var.b.getContentHeight();
            op6 op6Var3 = w23Var.b.M0;
            if (op6Var3 != null) {
                f2 = op6Var3.e;
                f = op6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float V12 = (pm.V1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float V13 = (pm.V1(1.0f, f, f6) * contentHeight) / 2.0f;
            float V14 = pm.V1(1.0f, 4.0f, f5);
            canvas.clipRect((-V12) * V14, (-V13) * V14, V12 * V14, V13 * V14);
        }
        currentWidth = w23Var.getCurrentWidth();
        a33 a33Var = w23Var.H;
        currentHeight = w23Var.getCurrentHeight();
        int i = a33Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = vd4.A(a33Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(a33Var.d * 1.0f, a33Var.e * 1.0f);
        float f9 = (a33Var.f / A) * containerWidth;
        ic8 ic8Var = w23Var.b;
        float V15 = (ic8Var == null || (op6Var = ic8Var.M0) == null) ? pm.V1(1.0f, f9, f5) : pm.V1(op6Var.c, f9, f5);
        canvas.scale(V15, V15);
        canvas.translate(a33Var.b * f7 * 1.0f, a33Var.c * f8 * 1.0f);
        float f10 = w23Var.d.f(false, i) + w23Var.b.getOrientation() + a33Var.g;
        op6 op6Var4 = w23Var.b.M0;
        canvas.rotate(op6Var4 == null ? pm.V1(0.0f, f10, w23Var.s) : pm.V1(op6Var4.d + op6Var4.k, f10, w23Var.s));
        canvas.rotate(w23Var.b.getOrientation());
        un unVar = w23Var.c;
        if (w23Var.I) {
            op6 op6Var5 = w23Var.b.M0;
            if (op6Var5 != null && op6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            f33 f33Var = o23Var.P;
            if (f33Var != null) {
                z = f33Var.j;
            }
            z = false;
        }
        canvas.scale(pm.V1(1.0f, -1.0f, unVar.e(z)), 1.0f);
        canvas.translate((-w23Var.b.getContentWidth()) / 2.0f, (-w23Var.b.getContentHeight()) / 2.0f);
        ic8 ic8Var2 = w23Var.b;
        Paint paint2 = ic8Var2.K0;
        Bitmap bitmap = ic8Var2.F0;
        if (bitmap != null) {
            paint2.setAlpha(jq7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
