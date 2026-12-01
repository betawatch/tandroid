// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t8b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final ysb b;

    public t8b(int i, ysb ysbVar) {
        this.a = i;
        this.b = ysbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(ctb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
