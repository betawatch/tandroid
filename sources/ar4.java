// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class ar4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final stb d;

    public ar4(int i, stb stbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = stbVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        this.a = xtb.p1(this.c, xtb.v0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public ar4(int i) {
        this(i, null);
    }
}
