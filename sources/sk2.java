// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sk2 extends CharacterStyle {
    public final String a;
    public final String b;
    public final float c;
    public final boolean d;

    public sk2(String str, String str2, boolean z) {
        this.d = z;
        this.a = str;
        this.b = str2;
        int length = str2 == null ? 0 : str2.length();
        bp8 bp8Var = vk2.a;
        this.c = length > 120 ? 5 : length > 50 ? 3 : 2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (this.d) {
            textPaint.setTextSize(gl.M(kha.S0 - this.c));
        }
        textPaint.setColor(pqb.w0(null, pqb.Vc, false));
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }
}
