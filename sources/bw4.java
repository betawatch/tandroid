// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class bw4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final f6c d;

    public bw4(int i, f6c f6cVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = f6cVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = j6c.p1(this.c, j6c.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public bw4(int i) {
        this(i, null);
    }
}
