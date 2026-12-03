// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class n77 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public n77(o77 o77Var) {
        this.a = (byte) 0;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(ol.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(xtb.w0(null, xtb.n6, false));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(xtb.T2.getColor());
                break;
            case 2:
                textPaint.setColor(xtb.o2.linkColor);
                break;
            case 3:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ n77(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
