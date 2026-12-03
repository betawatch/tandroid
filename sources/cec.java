// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cec extends fec {
    public static boolean h = true;
    public final int e;
    public final osb f;

    public cec(String str, int i, osb osbVar) {
        super(str, (osb) null);
        this.e = i;
        this.f = osbVar;
    }

    @Override // fec, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(wtb.w0(null, z ? wtb.Yc : wtb.Wc, false));
            } else {
                textPaint.setColor(wtb.w0(null, z ? wtb.Xc : wtb.Vc, false));
            }
        }
        osb osbVar = this.f;
        if (osbVar != null) {
            osbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
