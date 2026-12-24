// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jnb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final h8c b;

    public jnb(int i, h8c h8cVar) {
        this.a = i;
        this.b = h8cVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(l8c.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
