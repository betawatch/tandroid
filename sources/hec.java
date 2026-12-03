// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hec extends gec {
    public hec(String str) {
        super(str.replace((char) 8238, ' '), (psb) null);
    }

    @Override // gec, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(pl.o());
        textPaint.setUnderlineText(false);
    }
}
