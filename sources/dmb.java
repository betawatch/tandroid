// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dmb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final bqd b;

    public dmb(int i, bqd bqdVar) {
        this.a = i;
        this.b = bqdVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(fqd.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
