// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kmb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final z6c b;

    public kmb(int i, z6c z6cVar) {
        this.a = i;
        this.b = z6cVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(d7c.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
