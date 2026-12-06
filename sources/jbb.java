// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jbb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final nvb b;

    public jbb(int i, nvb nvbVar) {
        this.a = i;
        this.b = nvbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(svb.w0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
