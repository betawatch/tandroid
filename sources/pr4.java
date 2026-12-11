// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class pr4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final ewb d;

    public pr4(int i, ewb ewbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = ewbVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = jwb.r1(this.c, jwb.w0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public pr4(int i) {
        this(i, null);
    }
}
