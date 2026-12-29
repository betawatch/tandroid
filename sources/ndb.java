// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ndb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final ule b;

    public ndb(int i, ule uleVar) {
        this.a = i;
        this.b = uleVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(yle.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
