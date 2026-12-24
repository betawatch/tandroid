// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dlc extends clc {
    public dlc(String str) {
        super(str.replace((char) 8238, ' '), (gzb) null);
    }

    @Override // clc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(bm.o());
        textPaint.setUnderlineText(false);
    }
}
