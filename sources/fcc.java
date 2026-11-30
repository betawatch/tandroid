// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fcc extends ecc {
    public fcc(String str) {
        super(str.replace((char) 8238, ' '), (pqb) null);
    }

    @Override // ecc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(hl.o());
        textPaint.setUnderlineText(false);
    }
}
