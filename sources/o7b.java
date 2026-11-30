// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o7b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final trb b;

    public o7b(int i, trb trbVar) {
        this.a = i;
        this.b = trbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(xrb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
