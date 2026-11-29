// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p6b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final wqb b;

    public p6b(int i, wqb wqbVar) {
        this.a = i;
        this.b = wqbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(brb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
