// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class dx4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final z6c d;

    public dx4(int i, z6c z6cVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = z6cVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = d7c.q1(this.c, d7c.u0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public dx4(int i) {
        this(i, null);
    }
}
