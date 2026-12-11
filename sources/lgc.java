// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lgc extends kgc {
    public lgc(String str) {
        super(str.replace((char) 8238, ' '), (bvb) null);
    }

    @Override // kgc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(am.o());
        textPaint.setUnderlineText(false);
    }
}
