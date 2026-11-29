// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jbc extends ibc {
    public jbc(String str) {
        super(str.replace((char) 8238, ' '), (spb) null);
    }

    @Override // ibc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(hm.o());
        textPaint.setUnderlineText(false);
    }
}
