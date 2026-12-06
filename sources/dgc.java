// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dgc extends cgc {
    public dgc(String str) {
        super(str.replace((char) 8238, ' '), (jub) null);
    }

    @Override // cgc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(ul.o());
        textPaint.setUnderlineText(false);
    }
}
