// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
