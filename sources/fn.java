// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Picture;
import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class fn extends qj6 implements hg4 {
    public final ig4 U0;
    public Picture V0;
    public float W0;
    public int X0;
    public Paint Y0;

    public fn(Context context) {
        super(context);
        this.U0 = new ig4(0, this, m93.h, 320L, 1.0f);
        this.X0 = 0;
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
        ig4 ig4Var = this.U0;
        if (!z || !isAttachedToWindow() || !isLaidOut() || getVisibility() != 0 || getAlpha() <= 0.0f || getWidth() <= 0 || getHeight() <= 0 || TextUtils.isEmpty(text)) {
            ig4Var.c(1.0f);
            if (this.V0 != null) {
                this.V0 = null;
                super.setLayerType(this.X0, this.Y0);
            }
            invalidate();
        } else {
            Picture picture = new Picture();
            n(picture.beginRecording(getWidth(), getHeight()), 1.0f, 0.0f);
            picture.endRecording();
            ig4Var.c(0.0f);
            this.V0 = picture;
            this.W0 = getTranslationX();
            super.setLayerType(0, null);
            ig4Var.a(1.0f);
        }
        invalidate();
        return l(charSequence, false);
    }

    @Override // qj6, p5b, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.V0 == null) {
            super.onDraw(canvas);
            return;
        }
        float f = this.U0.f;
        int M = cn.M(6.0f);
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

    @Override // hg4
    public final void v0(float f, int i) {
        if (f == 1.0f) {
            if (this.V0 != null) {
                this.V0 = null;
                super.setLayerType(this.X0, this.Y0);
            }
            invalidate();
        }
    }
}
