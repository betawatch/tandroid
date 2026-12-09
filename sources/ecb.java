// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ecb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final iwb b;

    public ecb(int i, iwb iwbVar) {
        this.a = i;
        this.b = iwbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(nwb.w0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
