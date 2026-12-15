// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ndb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final rxb b;

    public ndb(int i, rxb rxbVar) {
        this.a = i;
        this.b = rxbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(vxb.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
