// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class erc extends drc {
    public erc(String str) {
        super(str.replace((char) 8238, ' '), (a5c) null);
    }

    @Override // drc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(cm.o());
        textPaint.setUnderlineText(false);
    }
}
