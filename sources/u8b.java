// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
