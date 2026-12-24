// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kh2 extends fo1 {
    public StaticLayout B0;
    public int C0;
    public final RectF D0;

    public kh2(h8c h8cVar, Context context, boolean z) {
        super(h8cVar, context, z);
        this.D0 = new RectF();
    }

    public static CharSequence i0(CharSequence charSequence, TextPaint textPaint) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (r24 r24Var : (r24[]) spannable.getSpans(0, spannable.length(), r24.class)) {
                spannable.removeSpan(r24Var);
            }
        }
        return u24.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
    }

    @Override // fo1
    public final StaticLayout C(int i, TextPaint textPaint, CharSequence charSequence) {
        this.B0 = null;
        this.C0 = 0;
        if (!this.i0) {
            return super.C(i, textPaint, charSequence);
        }
        CharSequence i0 = i0(charSequence, textPaint);
        StaticLayout staticLayout = new StaticLayout(u24.n(cn.W2(xo6.M0(2131743812, null)), textPaint.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.B0 = staticLayout;
        this.C0 = cn.M(12.0f) + staticLayout.getHeight();
        return new StaticLayout(i0, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override // fo1
    public final void E(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        canvas.save();
        canvas.translate((getLayoutWidth() - this.B0.getWidth()) / 2, getTextY() - this.C0);
        this.B0.draw(canvas);
        canvas.restore();
    }

    @Override // fo1
    public final RectF M(int i) {
        if (this.B0 == null) {
            return null;
        }
        float measuredWidth = getMeasuredWidth() / 2;
        float textWidth = (measuredWidth - (getTextWidth() / 2.0f)) - cn.M(17.0f);
        float f = i;
        float textWidth2 = (getTextWidth() / 2.0f) + measuredWidth + cn.M(17.0f);
        float M = cn.M(28.0f) + getTextHeight() + i + this.C0;
        RectF rectF = this.D0;
        rectF.set(textWidth, f, textWidth2, M);
        return rectF;
    }

    @Override // fo1
    public final int P(int i) {
        if (this.i0) {
            return Math.min(i - cn.M(this.L ? 28.0f : 82.0f), cn.M(272.0f));
        }
        return i;
    }

    @Override // fo1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // fo1
    public int getCardExtraHeight() {
        if (this.B0 == null) {
            return 0;
        }
        return cn.M(24.0f) + this.C0;
    }

    @Override // fo1, ax5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fo1
    public xh7 getCurrentPosition() {
        return null;
    }

    @Override // fo1
    public fe2 getItemType() {
        return fe2.O;
    }

    @Override // fo1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // fo1, ax5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // fo1
    public TextPaint getTextLayoutPaint() {
        return this.i0 ? (TextPaint) Q("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // fo1
    public int getTextTopOffset() {
        if (this.B0 == null) {
            return 0;
        }
        return cn.M(11.0f) + this.C0;
    }
}
