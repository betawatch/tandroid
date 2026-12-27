// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ah2 extends yn1 {
    public StaticLayout B0;
    public int C0;
    public final RectF D0;

    public ah2(bqd bqdVar, Context context, boolean z) {
        super(bqdVar, context, z);
        this.D0 = new RectF();
    }

    public static CharSequence j0(CharSequence charSequence, TextPaint textPaint) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (l24 l24Var : (l24[]) spannable.getSpans(0, spannable.length(), l24.class)) {
                spannable.removeSpan(l24Var);
            }
        }
        return o24.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
    }

    @Override // yn1
    public final StaticLayout A(int i, TextPaint textPaint, CharSequence charSequence) {
        this.B0 = null;
        this.C0 = 0;
        if (!this.i0) {
            return super.A(i, textPaint, charSequence);
        }
        CharSequence j0 = j0(charSequence, textPaint);
        StaticLayout staticLayout = new StaticLayout(o24.n(an.X2(oo6.M0(2131743815, null)), textPaint.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.B0 = staticLayout;
        this.C0 = an.M(12.0f) + staticLayout.getHeight();
        return new StaticLayout(j0, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override // yn1
    public final void C(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        canvas.save();
        canvas.translate((getLayoutWidth() - this.B0.getWidth()) / 2, getTextY() - this.C0);
        this.B0.draw(canvas);
        canvas.restore();
    }

    @Override // yn1
    public final RectF K(int i) {
        if (this.B0 == null) {
            return null;
        }
        float measuredWidth = getMeasuredWidth() / 2;
        float textWidth = (measuredWidth - (getTextWidth() / 2.0f)) - an.M(17.0f);
        float f = i;
        float textWidth2 = (getTextWidth() / 2.0f) + measuredWidth + an.M(17.0f);
        float M = an.M(28.0f) + getTextHeight() + i + this.C0;
        RectF rectF = this.D0;
        rectF.set(textWidth, f, textWidth2, M);
        return rectF;
    }

    @Override // yn1
    public final int O(int i) {
        if (this.i0) {
            return Math.min(i - an.M(this.L ? 28.0f : 82.0f), an.M(272.0f));
        }
        return i;
    }

    @Override // yn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // yn1
    public int getCardExtraHeight() {
        if (this.B0 == null) {
            return 0;
        }
        return an.M(24.0f) + this.C0;
    }

    @Override // yn1, pw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // yn1
    public zg7 getCurrentPosition() {
        return null;
    }

    @Override // yn1
    public wd2 getItemType() {
        return wd2.O;
    }

    @Override // yn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // yn1, pw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // yn1
    public TextPaint getTextLayoutPaint() {
        return this.i0 ? (TextPaint) Q("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // yn1
    public int getTextTopOffset() {
        if (this.B0 == null) {
            return 0;
        }
        return an.M(11.0f) + this.C0;
    }
}
