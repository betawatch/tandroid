// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
