// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ofb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final k0c b;

    public ofb(int i, k0c k0cVar) {
        this.a = i;
        this.b = k0cVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(p0c.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
