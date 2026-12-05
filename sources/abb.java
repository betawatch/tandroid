// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class abb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final hvb b;

    public abb(int i, hvb hvbVar) {
        this.a = i;
        this.b = hvbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(lvb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
