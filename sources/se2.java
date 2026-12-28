// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class se2 extends om1 {
    public StaticLayout B0;
    public int C0;
    public final RectF D0;

    public se2(wie wieVar, Context context, boolean z) {
        super(wieVar, context, z);
        this.D0 = new RectF();
    }

    public static CharSequence k0(CharSequence charSequence, TextPaint textPaint) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (kz3 kz3Var : (kz3[]) spannable.getSpans(0, spannable.length(), kz3.class)) {
                spannable.removeSpan(kz3Var);
            }
        }
        return nz3.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
    }

    @Override // om1
    public final StaticLayout C(int i, TextPaint textPaint, CharSequence charSequence) {
        this.B0 = null;
        this.C0 = 0;
        if (!this.i0) {
            return super.C(i, textPaint, charSequence);
        }
        CharSequence k0 = k0(charSequence, textPaint);
        StaticLayout staticLayout = new StaticLayout(nz3.n(nm.X2(ki6.M0(2131743815, null)), textPaint.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.B0 = staticLayout;
        this.C0 = nm.M(12.0f) + staticLayout.getHeight();
        return new StaticLayout(k0, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override // om1
    public final void E(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        canvas.save();
        canvas.translate((getLayoutWidth() - this.B0.getWidth()) / 2, getTextY() - this.C0);
        this.B0.draw(canvas);
        canvas.restore();
    }

    @Override // om1
    public final RectF O(int i) {
        if (this.B0 == null) {
            return null;
        }
        float measuredWidth = getMeasuredWidth() / 2;
        float textWidth = (measuredWidth - (getTextWidth() / 2.0f)) - nm.M(17.0f);
        float f = i;
        float textWidth2 = (getTextWidth() / 2.0f) + measuredWidth + nm.M(17.0f);
        float M = nm.M(28.0f) + getTextHeight() + i + this.C0;
        RectF rectF = this.D0;
        rectF.set(textWidth, f, textWidth2, M);
        return rectF;
    }

    @Override // om1
    public final int R(int i) {
        if (this.i0) {
            return Math.min(i - nm.M(this.L ? 28.0f : 82.0f), nm.M(272.0f));
        }
        return i;
    }

    @Override // om1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // om1
    public int getCardExtraHeight() {
        if (this.B0 == null) {
            return 0;
        }
        return nm.M(24.0f) + this.C0;
    }

    @Override // om1, cr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // om1
    public oa7 getCurrentPosition() {
        return null;
    }

    @Override // om1
    public ub2 getItemType() {
        return ub2.O;
    }

    @Override // om1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // om1, cr5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // om1
    public TextPaint getTextLayoutPaint() {
        return this.i0 ? (TextPaint) S("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // om1
    public int getTextTopOffset() {
        if (this.B0 == null) {
            return 0;
        }
        return nm.M(11.0f) + this.C0;
    }
}
