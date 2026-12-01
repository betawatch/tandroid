// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class u8b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final atb b;

    public u8b(int i, atb atbVar) {
        this.a = i;
        this.b = atbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(etb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
