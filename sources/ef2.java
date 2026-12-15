// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ef2 extends lm1 {
    public final RectF A0;
    public StaticLayout y0;
    public int z0;

    public ef2(yxb yxbVar, Context context, boolean z) {
        super(yxbVar, context, z);
        this.A0 = new RectF();
    }

    public static CharSequence j0(CharSequence charSequence, TextPaint textPaint) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (ny3 ny3Var : (ny3[]) spannable.getSpans(0, spannable.length(), ny3.class)) {
                spannable.removeSpan(ny3Var);
            }
        }
        return qy3.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
    }

    @Override // lm1
    public final StaticLayout G(int i, TextPaint textPaint, CharSequence charSequence) {
        this.y0 = null;
        this.z0 = 0;
        if (!this.f0) {
            return super.G(i, textPaint, charSequence);
        }
        CharSequence j0 = j0(charSequence, textPaint);
        StaticLayout staticLayout = new StaticLayout(qy3.n(bm.V2(hi6.M0(2131743922, null)), textPaint.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.y0 = staticLayout;
        this.z0 = bm.M(12.0f) + staticLayout.getHeight();
        return new StaticLayout(j0, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override // lm1
    public final void I(Canvas canvas) {
        if (this.y0 == null) {
            return;
        }
        canvas.save();
        canvas.translate((getLayoutWidth() - this.y0.getWidth()) / 2, getTextY() - this.z0);
        this.y0.draw(canvas);
        canvas.restore();
    }

    @Override // lm1
    public final RectF Q(int i) {
        if (this.y0 == null) {
            return null;
        }
        float measuredWidth = getMeasuredWidth() / 2;
        float textWidth = (measuredWidth - (getTextWidth() / 2.0f)) - bm.M(17.0f);
        float f = i;
        float textWidth2 = (getTextWidth() / 2.0f) + measuredWidth + bm.M(17.0f);
        float M = bm.M(28.0f) + getTextHeight() + i + this.z0;
        RectF rectF = this.A0;
        rectF.set(textWidth, f, textWidth2, M);
        return rectF;
    }

    @Override // lm1
    public final int T(int i) {
        if (this.f0) {
            return Math.min(i - bm.M(this.I ? 28.0f : 82.0f), bm.M(272.0f));
        }
        return i;
    }

    @Override // lm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // lm1
    public int getCardExtraHeight() {
        if (this.y0 == null) {
            return 0;
        }
        return bm.M(24.0f) + this.z0;
    }

    @Override // lm1, yq5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // lm1
    public sa7 getCurrentPosition() {
        return null;
    }

    @Override // lm1
    public bc2 getItemType() {
        return bc2.L;
    }

    @Override // lm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // lm1, yq5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // lm1
    public TextPaint getTextLayoutPaint() {
        return this.f0 ? (TextPaint) U("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // lm1
    public int getTextTopOffset() {
        if (this.y0 == null) {
            return 0;
        }
        return bm.M(11.0f) + this.z0;
    }
}
