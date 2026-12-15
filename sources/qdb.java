// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qdb extends CharacterStyle implements UpdateAppearance {
    public final int a;
    public final yxb b;

    public qdb(int i, yxb yxbVar) {
        this.a = i;
        this.b = yxbVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(cyb.u0(this.a, this.b));
        textPaint.setUnderlineText(true);
    }
}
