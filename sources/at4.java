// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class at4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final wie d;

    public at4(int i, wie wieVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = wieVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = aje.q1(this.c, aje.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public at4(int i) {
        this(i, null);
    }
}
