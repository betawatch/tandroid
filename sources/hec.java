// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hec extends gec {
    public hec(String str) {
        super(str.replace((char) 8238, ' '), (psb) null);
    }

    @Override // gec, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(ol.o());
        textPaint.setUnderlineText(false);
    }
}
