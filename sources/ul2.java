// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ul2 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public ul2(y67 y67Var) {
        this.a = (byte) 2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setAlpha((int) (textPaint.getAlpha() * 0.65f));
                break;
            case 1:
                textPaint.baselineShift = Math.round(textPaint.getTextSize() * 0.0375f) + textPaint.baselineShift;
                break;
            case 2:
                textPaint.setTypeface(pm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(ave.v0(null, ave.h6, false));
                textPaint.setAlpha(alpha);
                break;
            case 3:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(ave.N2.getColor());
                break;
            case 4:
                textPaint.setColor(ave.i2.linkColor);
                break;
            case 5:
                textPaint.setColor(ave.i2.linkColor);
                break;
            case 6:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ ul2(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
