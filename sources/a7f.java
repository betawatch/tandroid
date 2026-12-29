// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a7f extends z6f {
    public a7f(String str) {
        super(str.replace((char) 8238, ' '), (oke) null);
    }

    @Override // z6f, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(nm.o());
        textPaint.setUnderlineText(false);
    }
}
