// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uj2 extends CharacterStyle {
    public final String a;
    public final String b;
    public final float c;
    public final boolean d;

    public uj2(String str, String str2, boolean z) {
        this.d = z;
        this.a = str;
        this.b = str2;
        int length = str2 == null ? 0 : str2.length();
        cp8 cp8Var = xj2.a;
        this.c = length > 120 ? 5 : length > 50 ? 3 : 2;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (this.d) {
            textPaint.setTextSize(pm.M(yda.S0 - this.c));
        }
        textPaint.setColor(eve.v0(null, eve.Pc, false));
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }
}
