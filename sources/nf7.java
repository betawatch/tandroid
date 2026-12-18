// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nf7 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public nf7(of7 of7Var) {
        this.a = (byte) 0;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(cm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(j6c.v0(null, j6c.h6, false));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(j6c.N2.getColor());
                break;
            case 2:
                textPaint.setColor(j6c.i2.linkColor);
                break;
            case 3:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ nf7(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
