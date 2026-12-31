// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fff extends eff {
    public fff(String str) {
        super(str.replace((char) 8238, ' '), (qte) null);
    }

    @Override // eff, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(pm.o());
        textPaint.setUnderlineText(false);
    }
}
