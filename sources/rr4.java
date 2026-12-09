// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class rr4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final iwb d;

    public rr4(int i, iwb iwbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = iwbVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = nwb.r1(this.c, nwb.w0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public rr4(int i) {
        this(i, null);
    }
}
