// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        textPaint.setColor(wtb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
