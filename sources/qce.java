// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qce extends pce {
    public qce(String str) {
        super(str.replace((char) 8238, ' '), (gqd) null);
    }

    @Override // pce, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(an.o());
        textPaint.setUnderlineText(false);
    }
}
