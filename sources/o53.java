// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        return ((getHeight() - (h53Var.F + (!z ? ol.m : 0))) - h53Var.E) - ol.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - ol.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        ds6 ds6Var;
        float f;
        float f2;
        float f3;
        float f4;
        p53 p53Var = this.d;
        h53 h53Var = p53Var.h;
        int[] iArr = p53Var.y;
        dhb dhbVar = p53Var.a;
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
            float width = dhbVar.getWidth();
            float height = dhbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = p53Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = ol.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            ol.W1(p53Var.s, rectF, rectF2, rectF);
            float V1 = ol.V1(p53Var.s, ol.M(12.0f), 0);
            this.b.addRoundRect(rectF, V1, V1, Path.Direction.CW);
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
            ds6 ds6Var2 = p53Var.b.J0;
            if (ds6Var2 != null) {
                f4 = ds6Var2.e;
                f3 = ds6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float S1 = ol.S1(1.0f, (p53Var.b.getScaleX() * (r9.getWidth() / f4)) / dhbVar.getWidth(), f6);
            canvas.scale(S1, S1);
            canvas.rotate(p53Var.b.getRotation() * f6);
            canvas.translate(((p53Var.b.getContentWidth() * f4) / 2.0f) * f6, ((p53Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + ol.M(16.0f)) * f5, (((getContainerHeight() + ol.M(32.0f)) / 2.0f) + h53Var.F + (!(getContext() instanceof BubbleActivity) ? ol.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = p53Var.b.getContentWidth();
            float contentHeight = p53Var.b.getContentHeight();
            ds6 ds6Var3 = p53Var.b.J0;
            if (ds6Var3 != null) {
                f2 = ds6Var3.e;
                f = ds6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float S12 = (ol.S1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float S13 = (ol.S1(1.0f, f, f6) * contentHeight) / 2.0f;
            float S14 = ol.S1(1.0f, 4.0f, f5);
            canvas.clipRect((-S12) * S14, (-S13) * S14, S12 * S14, S13 * S14);
        }
        currentWidth = p53Var.getCurrentWidth();
        t53 t53Var = p53Var.E;
        currentHeight = p53Var.getCurrentHeight();
        int i = t53Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = jg4.A(t53Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(t53Var.d * 1.0f, t53Var.e * 1.0f);
        float f9 = (t53Var.f / A) * containerWidth;
        we8 we8Var = p53Var.b;
        float S15 = (we8Var == null || (ds6Var = we8Var.J0) == null) ? ol.S1(1.0f, f9, f5) : ol.S1(ds6Var.c, f9, f5);
        canvas.scale(S15, S15);
        canvas.translate(t53Var.b * f7 * 1.0f, t53Var.c * f8 * 1.0f);
        float e = p53Var.d.e(false, i) + p53Var.b.getOrientation() + t53Var.g;
        ds6 ds6Var4 = p53Var.b.J0;
        canvas.rotate(ds6Var4 == null ? ol.S1(0.0f, e, p53Var.s) : ol.S1(ds6Var4.d + ds6Var4.k, e, p53Var.s));
        canvas.rotate(p53Var.b.getOrientation());
        tm tmVar = p53Var.c;
        if (p53Var.F) {
            ds6 ds6Var5 = p53Var.b.J0;
            if (ds6Var5 != null && ds6Var5.l) {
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
        canvas.scale(ol.S1(1.0f, -1.0f, tmVar.d(z)), 1.0f);
        canvas.translate((-p53Var.b.getContentWidth()) / 2.0f, (-p53Var.b.getContentHeight()) / 2.0f);
        we8 we8Var2 = p53Var.b;
        Paint paint2 = we8Var2.H0;
        Bitmap bitmap = we8Var2.C0;
        if (bitmap != null) {
            paint2.setAlpha(es7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
