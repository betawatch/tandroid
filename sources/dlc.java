// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
