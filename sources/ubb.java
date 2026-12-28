// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ubb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final wie b;

    public ubb(int i, wie wieVar) {
        this.a = i;
        this.b = wieVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(aje.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
