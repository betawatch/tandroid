// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ebe extends dbe {
    public ebe(String str) {
        super(str.replace((char) 8238, ' '), (xod) null);
    }

    @Override // dbe, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(an.o());
        textPaint.setUnderlineText(false);
    }
}
