// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ew4 extends View implements ypd {
    public Matrix H;
    public hp I;
    public TextPaint a;
    public TextPaint b;
    public Paint c;
    Path d;
    public float[] e;
    public vmd f;
    public vmd h;
    public vmd n;
    public LinearGradient r;
    public LinearGradient s;
    public Paint w;
    public Paint x;
    public Matrix y;

    public static CharSequence a(CharSequence charSequence) {
        return "ALL_CHATS".equals(charSequence.toString()) ? oo6.M0(2131750730, null) : charSequence;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        Paint paint = this.c;
        Matrix matrix = this.H;
        Matrix matrix2 = this.y;
        vmd vmdVar = this.n;
        vmd vmdVar2 = this.f;
        hp hpVar = this.I;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), q28.d4, 31);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        vmd vmdVar3 = this.h;
        if (vmdVar3 != null) {
            canvas.save();
            float f7 = vmdVar3.c;
            CharSequence charSequence = hpVar.i;
            if (charSequence == null || charSequence.length() == 0) {
                f6 = 0.0f;
            } else {
                f6 = hpVar.c() + an.M(15.32f);
            }
            float f8 = f7 + f6;
            f2 = measuredWidth - (f8 / 2.0f);
            f = 15.32f;
            canvas.translate(f2, measuredHeight - (vmdVar3.h() / 2.0f));
            vmdVar3.d(canvas);
            canvas.restore();
            f3 = f8;
        } else {
            f = 15.32f;
            f2 = measuredWidth;
            f3 = 0.0f;
        }
        CharSequence charSequence2 = hpVar.i;
        if (charSequence2 == null || charSequence2.length() == 0) {
            f4 = measuredHeight;
            f5 = 2.0f;
        } else {
            Rect rect = an.Q;
            f5 = 2.0f;
            f4 = measuredHeight;
            rect.set((int) (vmdVar3.c + f2 + an.M(4.66f)), (int) (measuredHeight - an.M(9.0f)), (int) (hpVar.c() + vmdVar3.c + f2 + an.M(f)), (int) (f4 + an.M(9.0f)));
            RectF rectF = an.P;
            rectF.set(rect);
            canvas.drawRoundRect(rectF, an.M(9.0f), an.M(9.0f), paint);
            rect.offset(-an.M(0.33f), -an.M(0.66f));
            hpVar.setBounds(rect);
            hpVar.draw(canvas);
        }
        float M = an.M(30.0f);
        float f9 = (f2 - M) - vmdVar2.c;
        canvas.save();
        canvas.translate(f9, (f4 - (vmdVar2.h() / f5)) + an.M(1.0f));
        vmdVar2.d(canvas);
        canvas.restore();
        float f10 = f2 + f3;
        if (vmdVar != null) {
            canvas.save();
            canvas.translate(f10 + M, (f4 - (vmdVar.h() / f5)) + an.M(1.0f));
            vmdVar.d(canvas);
            canvas.restore();
            f10 += M + vmdVar.c;
        }
        float M2 = an.M(12.0f) + (vmdVar3.h() / f5) + f4;
        canvas.drawRect(0.0f, M2, getMeasuredWidth(), 1.0f + M2, this.a);
        this.d.rewind();
        RectF rectF2 = an.P;
        float f11 = f3 / f5;
        float f12 = measuredWidth + f11;
        rectF2.set((measuredWidth - f11) - an.M(4.0f), M2 - an.M(4.0f), an.M(4.0f) + f12, M2);
        this.d.addRoundRect(rectF2, this.e, Path.Direction.CW);
        canvas.drawPath(this.d, paint);
        canvas.save();
        float max = Math.max(an.M(8.0f), f9);
        matrix2.reset();
        matrix2.postTranslate(Math.min(f2, max + an.M(8.0f)), 0.0f);
        this.r.setLocalMatrix(matrix2);
        float min = Math.min(getMeasuredWidth() - an.M(8.0f), f10);
        matrix.reset();
        matrix.postTranslate(Math.max(f12, min - an.M(88.0f)), 0.0f);
        this.s.setLocalMatrix(matrix);
        canvas.drawRect(0.0f, 0.0f, measuredWidth, getMeasuredHeight(), this.w);
        canvas.drawRect(measuredWidth, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.x);
        canvas.restore();
        canvas.restore();
    }

    @Override // ypd
    public final void updateColors() {
        Paint paint = this.c;
        TextPaint textPaint = this.b;
        TextPaint textPaint2 = this.a;
        if (textPaint2 == null || textPaint == null || paint == null) {
            return;
        }
        int i = fqd.ni;
        textPaint2.setColor(fqd.q1(0.8f, fqd.v0(null, i, false)));
        int i2 = fqd.i6;
        textPaint.setColor(fqd.v0(null, i2, false));
        paint.setColor(fqd.v0(null, fqd.Ci, false));
        try {
            hp hpVar = this.I;
            if (hpVar != null) {
                hpVar.u(fqd.v0(null, fqd.X5, false));
            }
            int q1 = fqd.q1(0.8f, fqd.v0(null, i, false));
            vmd vmdVar = this.f;
            if (vmdVar != null) {
                vmdVar.m(q1);
            }
            vmd vmdVar2 = this.h;
            if (vmdVar2 != null) {
                vmdVar2.m(fqd.v0(null, i2, false));
            }
            vmd vmdVar3 = this.n;
            if (vmdVar3 != null) {
                vmdVar3.m(q1);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
