// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class acb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final ewb b;

    public acb(int i, ewb ewbVar) {
        this.a = i;
        this.b = ewbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(jwb.w0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
