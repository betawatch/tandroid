// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tdb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final cyb b;

    public tdb(int i, cyb cybVar) {
        this.a = i;
        this.b = cybVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(gyb.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
