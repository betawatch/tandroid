// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class a43 extends View {
    public final Paint a;
    private final Path b;
    public final RectF c;
    public final /* synthetic */ b43 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a43(b43 b43Var, Context context) {
        super(context);
        this.d = b43Var;
        this.a = new Paint(1);
        this.b = new Path();
        this.c = new RectF();
    }

    private float getContainerHeight() {
        boolean z = getContext() instanceof BubbleActivity;
        t33 t33Var = this.d.h;
        return ((getHeight() - (t33Var.F + (!z ? hl.m : 0))) - t33Var.E) - hl.M(32.0f);
    }

    private float getContainerWidth() {
        return getWidth() - hl.M(32.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int currentWidth;
        int currentHeight;
        boolean z;
        mq6 mq6Var;
        float f;
        float f2;
        float f3;
        float f4;
        b43 b43Var = this.d;
        t33 t33Var = b43Var.h;
        int[] iArr = b43Var.y;
        ffb ffbVar = b43Var.a;
        if (b43Var.b == null) {
            return;
        }
        canvas.save();
        Paint paint = this.a;
        paint.setColor(-16777216);
        paint.setAlpha((int) (b43Var.s * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        if (b43Var.s < 1.0f) {
            this.b.rewind();
            float width = ffbVar.getWidth();
            float height = ffbVar.getHeight();
            RectF rectF = this.c;
            rectF.set(0.0f, 0.0f, width, height);
            int[] iArr2 = b43Var.x;
            rectF.offset(iArr2[0], iArr2[1]);
            RectF rectF2 = hl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
            hl.W1(b43Var.s, rectF, rectF2, rectF);
            float V1 = hl.V1(b43Var.s, hl.M(12.0f), 0);
            this.b.addRoundRect(rectF, V1, V1, Path.Direction.CW);
            canvas.clipPath(this.b);
        }
        float f5 = b43Var.s;
        float f6 = 1.0f - f5;
        int[] iArr3 = b43Var.w;
        canvas.translate((-iArr3[0]) * f6, (-iArr3[1]) * f6);
        if (f6 > 0.0f) {
            if (b43Var.F) {
                b43Var.b.getLocationOnScreen(iArr);
            }
            canvas.translate(iArr[0] * f6, iArr[1] * f6);
            mq6 mq6Var2 = b43Var.b.J0;
            if (mq6Var2 != null) {
                f4 = mq6Var2.e;
                f3 = mq6Var2.f;
            } else {
                f3 = 1.0f;
                f4 = 1.0f;
            }
            float S1 = hl.S1(1.0f, (b43Var.b.getScaleX() * (r9.getWidth() / f4)) / ffbVar.getWidth(), f6);
            canvas.scale(S1, S1);
            canvas.rotate(b43Var.b.getRotation() * f6);
            canvas.translate(((b43Var.b.getContentWidth() * f4) / 2.0f) * f6, ((b43Var.b.getContentHeight() * f3) / 2.0f) * f6);
        }
        canvas.translate(((getContainerWidth() / 2.0f) + hl.M(16.0f)) * f5, (((getContainerHeight() + hl.M(32.0f)) / 2.0f) + t33Var.F + (!(getContext() instanceof BubbleActivity) ? hl.m : 0)) * f5);
        if (f6 > 0.0f) {
            float contentWidth = b43Var.b.getContentWidth();
            float contentHeight = b43Var.b.getContentHeight();
            mq6 mq6Var3 = b43Var.b.J0;
            if (mq6Var3 != null) {
                f2 = mq6Var3.e;
                f = mq6Var3.f;
            } else {
                f = 1.0f;
                f2 = 1.0f;
            }
            float S12 = (hl.S1(1.0f, f2, f6) * contentWidth) / 2.0f;
            float S13 = (hl.S1(1.0f, f, f6) * contentHeight) / 2.0f;
            float S14 = hl.S1(1.0f, 4.0f, f5);
            canvas.clipRect((-S12) * S14, (-S13) * S14, S12 * S14, S13 * S14);
        }
        currentWidth = b43Var.getCurrentWidth();
        f43 f43Var = b43Var.E;
        currentHeight = b43Var.getCurrentHeight();
        int i = f43Var.i;
        if (i == 90 || i == 270) {
            currentHeight = currentWidth;
            currentWidth = currentHeight;
        }
        float A = se4.A(f43Var.l, 1.0f, f6, 1.0f);
        float f7 = currentWidth;
        float containerWidth = getContainerWidth() / f7;
        float f8 = currentHeight;
        if (containerWidth * f8 > getContainerHeight()) {
            containerWidth = getContainerHeight() / f8;
        }
        canvas.translate(f43Var.d * 1.0f, f43Var.e * 1.0f);
        float f9 = (f43Var.f / A) * containerWidth;
        cd8 cd8Var = b43Var.b;
        float S15 = (cd8Var == null || (mq6Var = cd8Var.J0) == null) ? hl.S1(1.0f, f9, f5) : hl.S1(mq6Var.c, f9, f5);
        canvas.scale(S15, S15);
        canvas.translate(f43Var.b * f7 * 1.0f, f43Var.c * f8 * 1.0f);
        float e = b43Var.d.e(false, i) + b43Var.b.getOrientation() + f43Var.g;
        mq6 mq6Var4 = b43Var.b.J0;
        canvas.rotate(mq6Var4 == null ? hl.S1(0.0f, e, b43Var.s) : hl.S1(mq6Var4.d + mq6Var4.k, e, b43Var.s));
        canvas.rotate(b43Var.b.getOrientation());
        mm mmVar = b43Var.c;
        if (b43Var.F) {
            mq6 mq6Var5 = b43Var.b.J0;
            if (mq6Var5 != null && mq6Var5.l) {
                z = true;
            }
            z = false;
        } else {
            k43 k43Var = t33Var.M;
            if (k43Var != null) {
                z = k43Var.j;
            }
            z = false;
        }
        canvas.scale(hl.S1(1.0f, -1.0f, mmVar.d(z)), 1.0f);
        canvas.translate((-b43Var.b.getContentWidth()) / 2.0f, (-b43Var.b.getContentHeight()) / 2.0f);
        cd8 cd8Var2 = b43Var.b;
        Paint paint2 = cd8Var2.H0;
        Bitmap bitmap = cd8Var2.C0;
        if (bitmap != null) {
            paint2.setAlpha(lq7.d4);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
        canvas.restore();
    }
}
