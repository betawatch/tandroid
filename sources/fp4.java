// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class fp4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final kqb d;

    public fp4(int i, kqb kqbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = kqbVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = pqb.p1(this.c, pqb.v0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public fp4(int i) {
        this(i, null);
    }
}
