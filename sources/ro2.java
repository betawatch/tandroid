// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ro2 extends CharacterStyle {
    public final String a;
    public final String b;
    public final float c;
    public final boolean d;

    public ro2(String str, String str2, boolean z) {
        this.d = z;
        this.a = str;
        this.b = str2;
        int length = str2 == null ? 0 : str2.length();
        x39 x39Var = uo2.a;
        this.c = length > 120 ? 5 : length > 50 ? 3 : 2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (this.d) {
            textPaint.setTextSize(an.M(pxa.S0 - this.c));
        }
        textPaint.setColor(ord.v0(null, ord.Pc, false));
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }
}
