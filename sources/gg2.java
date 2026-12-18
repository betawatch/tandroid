// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gg2 extends hn1 {
    public StaticLayout B0;
    public int C0;
    public final RectF D0;

    public gg2(f6c f6cVar, Context context, boolean z) {
        super(f6cVar, context, z);
        this.D0 = new RectF();
    }

    public static CharSequence j0(CharSequence charSequence, TextPaint textPaint) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (j14 j14Var : (j14[]) spannable.getSpans(0, spannable.length(), j14.class)) {
                spannable.removeSpan(j14Var);
            }
        }
        return m14.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
    }

    @Override // hn1
    public final StaticLayout C(int i, TextPaint textPaint, CharSequence charSequence) {
        this.B0 = null;
        this.C0 = 0;
        if (!this.i0) {
            return super.C(i, textPaint, charSequence);
        }
        CharSequence j0 = j0(charSequence, textPaint);
        StaticLayout staticLayout = new StaticLayout(m14.n(cm.V2(on6.M0(2131743886, null)), textPaint.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.B0 = staticLayout;
        this.C0 = cm.M(12.0f) + staticLayout.getHeight();
        return new StaticLayout(j0, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override // hn1
    public final void G(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        canvas.save();
        canvas.translate((getLayoutWidth() - this.B0.getWidth()) / 2, getTextY() - this.C0);
        this.B0.draw(canvas);
        canvas.restore();
    }

    @Override // hn1
    public final RectF O(int i) {
        if (this.B0 == null) {
            return null;
        }
        float measuredWidth = getMeasuredWidth() / 2;
        float textWidth = (measuredWidth - (getTextWidth() / 2.0f)) - cm.M(17.0f);
        float f = i;
        float textWidth2 = (getTextWidth() / 2.0f) + measuredWidth + cm.M(17.0f);
        float M = cm.M(28.0f) + getTextHeight() + i + this.C0;
        RectF rectF = this.D0;
        rectF.set(textWidth, f, textWidth2, M);
        return rectF;
    }

    @Override // hn1
    public final int R(int i) {
        if (this.i0) {
            return Math.min(i - cm.M(this.L ? 28.0f : 82.0f), cm.M(272.0f));
        }
        return i;
    }

    @Override // hn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // hn1
    public int getCardExtraHeight() {
        if (this.B0 == null) {
            return 0;
        }
        return cm.M(24.0f) + this.C0;
    }

    @Override // hn1, tv5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // hn1
    public mg7 getCurrentPosition() {
        return null;
    }

    @Override // hn1
    public ed2 getItemType() {
        return ed2.O;
    }

    @Override // hn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // hn1, tv5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // hn1
    public TextPaint getTextLayoutPaint() {
        return this.i0 ? (TextPaint) T("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // hn1
    public int getTextTopOffset() {
        if (this.B0 == null) {
            return 0;
        }
        return cm.M(11.0f) + this.C0;
    }
}
