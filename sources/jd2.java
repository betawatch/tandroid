// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jd2 extends wl1 {
    public StaticLayout B0;
    public int C0;
    public final RectF D0;

    public jd2(wue wueVar, Context context, boolean z) {
        super(wueVar, context, z);
        this.D0 = new RectF();
    }

    public static CharSequence i0(CharSequence charSequence, TextPaint textPaint) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (tx3 tx3Var : (tx3[]) spannable.getSpans(0, spannable.length(), tx3.class)) {
                spannable.removeSpan(tx3Var);
            }
        }
        return wx3.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
    }

    @Override // wl1
    public final StaticLayout A(int i, TextPaint textPaint, CharSequence charSequence) {
        this.B0 = null;
        this.C0 = 0;
        if (!this.i0) {
            return super.A(i, textPaint, charSequence);
        }
        CharSequence i0 = i0(charSequence, textPaint);
        StaticLayout staticLayout = new StaticLayout(wx3.n(pm.X2(rf6.M0(2131743779, null)), textPaint.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.B0 = staticLayout;
        this.C0 = pm.M(12.0f) + staticLayout.getHeight();
        return new StaticLayout(i0, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override // wl1
    public final void C(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        canvas.save();
        canvas.translate((getLayoutWidth() - this.B0.getWidth()) / 2, getTextY() - this.C0);
        this.B0.draw(canvas);
        canvas.restore();
    }

    @Override // wl1
    public final RectF L(int i) {
        if (this.B0 == null) {
            return null;
        }
        float measuredWidth = getMeasuredWidth() / 2;
        float textWidth = (measuredWidth - (getTextWidth() / 2.0f)) - pm.M(17.0f);
        float f = i;
        float textWidth2 = (getTextWidth() / 2.0f) + measuredWidth + pm.M(17.0f);
        float M = pm.M(28.0f) + getTextHeight() + i + this.C0;
        RectF rectF = this.D0;
        rectF.set(textWidth, f, textWidth2, M);
        return rectF;
    }

    @Override // wl1
    public final int O(int i) {
        if (this.i0) {
            return Math.min(i - pm.M(this.L ? 28.0f : 82.0f), pm.M(272.0f));
        }
        return i;
    }

    @Override // wl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // wl1
    public int getCardExtraHeight() {
        if (this.B0 == null) {
            return 0;
        }
        return pm.M(24.0f) + this.C0;
    }

    @Override // wl1, yn5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // wl1
    public r77 getCurrentPosition() {
        return null;
    }

    @Override // wl1
    public na2 getItemType() {
        return na2.O;
    }

    @Override // wl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // wl1, yn5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // wl1
    public TextPaint getTextLayoutPaint() {
        return this.i0 ? (TextPaint) P("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // wl1
    public int getTextTopOffset() {
        if (this.B0 == null) {
            return 0;
        }
        return pm.M(11.0f) + this.C0;
    }
}
