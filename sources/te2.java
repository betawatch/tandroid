// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class te2 extends pm1 {
    public StaticLayout B0;
    public int C0;
    public final RectF D0;

    public te2(ule uleVar, Context context, boolean z) {
        super(uleVar, context, z);
        this.D0 = new RectF();
    }

    public static CharSequence k0(CharSequence charSequence, TextPaint textPaint) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (lz3 lz3Var : (lz3[]) spannable.getSpans(0, spannable.length(), lz3.class)) {
                spannable.removeSpan(lz3Var);
            }
        }
        return oz3.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
    }

    @Override // pm1
    public final StaticLayout C(int i, TextPaint textPaint, CharSequence charSequence) {
        this.B0 = null;
        this.C0 = 0;
        if (!this.i0) {
            return super.C(i, textPaint, charSequence);
        }
        CharSequence k0 = k0(charSequence, textPaint);
        StaticLayout staticLayout = new StaticLayout(oz3.n(nm.X2(fj6.M0(2131743781, null)), textPaint.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.B0 = staticLayout;
        this.C0 = nm.M(12.0f) + staticLayout.getHeight();
        return new StaticLayout(k0, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override // pm1
    public final void E(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        canvas.save();
        canvas.translate((getLayoutWidth() - this.B0.getWidth()) / 2, getTextY() - this.C0);
        this.B0.draw(canvas);
        canvas.restore();
    }

    @Override // pm1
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

    @Override // pm1
    public final int R(int i) {
        if (this.i0) {
            return Math.min(i - nm.M(this.L ? 28.0f : 82.0f), nm.M(272.0f));
        }
        return i;
    }

    @Override // pm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // pm1
    public int getCardExtraHeight() {
        if (this.B0 == null) {
            return 0;
        }
        return nm.M(24.0f) + this.C0;
    }

    @Override // pm1, er5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // pm1
    public ub7 getCurrentPosition() {
        return null;
    }

    @Override // pm1
    public vb2 getItemType() {
        return vb2.O;
    }

    @Override // pm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // pm1, er5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // pm1
    public TextPaint getTextLayoutPaint() {
        return this.i0 ? (TextPaint) S("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // pm1
    public int getTextTopOffset() {
        if (this.B0 == null) {
            return 0;
        }
        return nm.M(11.0f) + this.C0;
    }
}
