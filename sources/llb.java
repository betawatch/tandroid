// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class llb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final f6c b;

    public llb(int i, f6c f6cVar) {
        this.a = i;
        this.b = f6cVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(j6c.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
