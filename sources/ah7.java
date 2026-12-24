// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ah7 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public ah7(bh7 bh7Var) {
        this.a = (byte) 0;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(cn.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(l8c.v0(null, l8c.h6, false));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(l8c.N2.getColor());
                break;
            case 2:
                textPaint.setColor(l8c.i2.linkColor);
                break;
            case 3:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ ah7(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
