// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dsc extends csc {
    public dsc(String str) {
        super(str.replace((char) 8238, ' '), (v5c) null);
    }

    @Override // csc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(cn.o());
        textPaint.setUnderlineText(false);
    }
}
