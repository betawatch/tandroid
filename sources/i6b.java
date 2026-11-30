// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i6b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final kqb b;

    public i6b(int i, kqb kqbVar) {
        this.a = i;
        this.b = kqbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(pqb.v0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
