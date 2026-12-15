// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hic extends kic {
    public static boolean h = true;
    public final int e;
    public final vwb f;

    public hic(String str, int i, vwb vwbVar) {
        super(str, (vwb) null);
        this.e = i;
        this.f = vwbVar;
    }

    @Override // kic, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(cyb.v0(null, z ? cyb.Sc : cyb.Qc, false));
            } else {
                textPaint.setColor(cyb.v0(null, z ? cyb.Rc : cyb.Pc, false));
            }
        }
        vwb vwbVar = this.f;
        if (vwbVar != null) {
            vwbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
