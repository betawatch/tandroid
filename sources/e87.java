// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e87 extends CharacterStyle {
    public final /* synthetic */ byte a;

    public e87(f87 f87Var) {
        this.a = (byte) 0;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(ul.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(svb.x0(null, svb.n6, false));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(svb.T2.getColor());
                break;
            case 2:
                textPaint.setColor(svb.o2.linkColor);
                break;
            case 3:
                break;
            default:
                textPaint.setAlpha(128);
                break;
        }
    }

    public /* synthetic */ e87(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
