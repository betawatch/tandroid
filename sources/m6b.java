// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m6b extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final wue b;

    public m6b(int i, wue wueVar) {
        this.a = i;
        this.b = wueVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(ave.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
