// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m9b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final rtb b;

    public m9b(int i, rtb rtbVar) {
        this.a = i;
        this.b = rtbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(wtb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
