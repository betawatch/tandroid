// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Picture;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class dn extends ij6 implements zf4 {
    public final ag4 U0;
    public Picture V0;
    public float W0;
    public int X0;
    public Paint Y0;

    public dn(Context context) {
        super(context);
        this.U0 = new ag4(0, this, c93.h, 320L, 1.0f);
        this.X0 = 0;
    }

    @Override // zf4
    public final void e0(float f, int i) {
        if (f == 1.0f) {
            if (this.V0 != null) {
                this.V0 = null;
                super.setLayerType(this.X0, this.Y0);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public int getLayerType() {
        return this.X0;
    }

    public final void n(Canvas canvas, float f, float f2) {
        if (f >= 1.0f && f2 == 0.0f) {
            super.onDraw(canvas);
            return;
        }
        canvas.save();
        canvas.translate(0.0f, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f));
        super.onDraw(canvas);
        canvas.restore();
        canvas.restore();
    }

    public final boolean o(CharSequence charSequence, boolean z) {
        CharSequence text = getText();
        if (TextUtils.equals(text, charSequence)) {
            return l(charSequence, false);
        }
        ag4 ag4Var = this.U0;
        if (!z || !isAttachedToWindow() || !isLaidOut() || getVisibility() != 0 || getAlpha() <= 0.0f || getWidth() <= 0 || getHeight() <= 0 || TextUtils.isEmpty(text)) {
            ag4Var.c(1.0f);
            if (this.V0 != null) {
                this.V0 = null;
                super.setLayerType(this.X0, this.Y0);
            }
            invalidate();
        } else {
            Picture picture = new Picture();
            n(picture.beginRecording(getWidth(), getHeight()), 1.0f, 0.0f);
            picture.endRecording();
            ag4Var.c(0.0f);
            this.V0 = picture;
            this.W0 = getTranslationX();
            super.setLayerType(0, null);
            ag4Var.a(1.0f);
        }
        invalidate();
        return l(charSequence, false);
    }

    @Override // ij6, j4b, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.V0 == null) {
            super.onDraw(canvas);
            return;
        }
        float f = this.U0.f;
        int M = an.M(6.0f);
        canvas.save();
        canvas.translate(this.W0 - getTranslationX(), (-M) * f);
        float f2 = 1.0f - f;
        canvas.saveLayerAlpha(0.0f, 0.0f, this.V0.getWidth(), this.V0.getHeight(), (int) (255.0f * f2));
        canvas.drawPicture(this.V0);
        canvas.restore();
        canvas.restore();
        n(canvas, f, M * f2);
    }

    @Override // android.view.View
    public final void setLayerType(int i, Paint paint) {
        this.X0 = i;
        this.Y0 = paint;
        if (this.V0 == null) {
            super.setLayerType(i, paint);
        }
    }
}
