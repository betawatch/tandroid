// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eff extends dff {
    public eff(String str) {
        super(str.replace((char) 8238, ' '), (ute) null);
    }

    @Override // dff, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(pm.o());
        textPaint.setUnderlineText(false);
    }
}
