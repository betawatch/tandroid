// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n57 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public n57(o57 o57Var) {
        this.a = (byte) 0;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(hm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(brb.w0(null, brb.n6, false));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(brb.T2.getColor());
                break;
            case 2:
                textPaint.setColor(brb.o2.linkColor);
                break;
            case 3:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ n57(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
