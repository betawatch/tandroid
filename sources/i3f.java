// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i3f extends h3f {
    public i3f(String str) {
        super(str.replace((char) 8238, ' '), (she) null);
    }

    @Override // h3f, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(nm.o());
        textPaint.setUnderlineText(false);
    }
}
