// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class n9b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final stb b;

    public n9b(int i, stb stbVar) {
        this.a = i;
        this.b = stbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(xtb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
