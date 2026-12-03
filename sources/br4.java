// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class br4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final stb d;

    public br4(int i, stb stbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = stbVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = wtb.p1(this.c, wtb.v0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public br4(int i) {
        this(i, null);
    }
}
