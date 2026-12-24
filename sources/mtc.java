// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mtc extends ltc {
    public mtc(String str) {
        super(str.replace((char) 8238, ' '), (c7c) null);
    }

    @Override // ltc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(cn.o());
        textPaint.setUnderlineText(false);
    }
}
