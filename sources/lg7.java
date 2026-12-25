// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lg7 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public lg7(mg7 mg7Var) {
        this.a = (byte) 0;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(cn.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(d7c.v0(null, d7c.h6, false));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(d7c.N2.getColor());
                break;
            case 2:
                textPaint.setColor(d7c.i2.linkColor);
                break;
            case 3:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ lg7(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
