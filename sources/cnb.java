// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cnb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final krd b;

    public cnb(int i, krd krdVar) {
        this.a = i;
        this.b = krdVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(ord.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
