// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class fs4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final k0c d;

    public fs4(int i, k0c k0cVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = k0cVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = p0c.p1(this.c, p0c.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public fs4(int i) {
        this(i, null);
    }
}
