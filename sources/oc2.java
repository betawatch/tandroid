// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oc2 extends pl1 {
    public StaticLayout B0;
    public int C0;
    public final RectF D0;

    public oc2(ave aveVar, Context context, boolean z) {
        super(aveVar, context, z);
        this.D0 = new RectF();
    }

    public static CharSequence i0(CharSequence charSequence, TextPaint textPaint) {
        if (charSequence instanceof Spannable) {
            Spannable spannable = (Spannable) charSequence;
            for (iw3 iw3Var : (iw3[]) spannable.getSpans(0, spannable.length(), iw3.class)) {
                spannable.removeSpan(iw3Var);
            }
        }
        return lw3.n(charSequence, textPaint.getFontMetricsInt(), false, null, 0, 0.85f, 0);
    }

    @Override // pl1
    public final StaticLayout A(int i, TextPaint textPaint, CharSequence charSequence) {
        this.B0 = null;
        this.C0 = 0;
        if (!this.i0) {
            return super.A(i, textPaint, charSequence);
        }
        CharSequence i0 = i0(charSequence, textPaint);
        StaticLayout staticLayout = new StaticLayout(lw3.n(pm.X2(md6.M0(2131743717, null)), textPaint.getFontMetricsInt(), false, null, 0, 1.0f, 0), textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.B0 = staticLayout;
        this.C0 = pm.M(12.0f) + staticLayout.getHeight();
        return new StaticLayout(i0, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override // pl1
    public final void C(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        canvas.save();
        canvas.translate((getLayoutWidth() - this.B0.getWidth()) / 2, getTextY() - this.C0);
        this.B0.draw(canvas);
        canvas.restore();
    }

    @Override // pl1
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

    @Override // pl1
    public final int O(int i) {
        if (this.i0) {
            return Math.min(i - pm.M(this.L ? 28.0f : 82.0f), pm.M(272.0f));
        }
        return i;
    }

    @Override // pl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // pl1
    public int getCardExtraHeight() {
        if (this.B0 == null) {
            return 0;
        }
        return pm.M(24.0f) + this.C0;
    }

    @Override // pl1, am5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // pl1
    public f57 getCurrentPosition() {
        return null;
    }

    @Override // pl1
    public s92 getItemType() {
        return s92.O;
    }

    @Override // pl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // pl1, am5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override // pl1
    public TextPaint getTextLayoutPaint() {
        return this.i0 ? (TextPaint) P("paintChatActionText3") : super.getTextLayoutPaint();
    }

    @Override // pl1
    public int getTextTopOffset() {
        if (this.B0 == null) {
            return 0;
        }
        return pm.M(11.0f) + this.C0;
    }
}
