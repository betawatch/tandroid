// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class jr4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final hvb d;

    public jr4(int i, hvb hvbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = hvbVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = lvb.p1(this.c, lvb.v0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public jr4(int i) {
        this(i, null);
    }
}
