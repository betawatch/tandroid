// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class gq4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final atb d;

    public gq4(int i, atb atbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = atbVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = etb.p1(this.c, etb.v0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public gq4(int i) {
        this(i, null);
    }
}
