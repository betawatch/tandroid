// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jec extends gec {
    public final int e;
    public final psb f;

    public jec(String str, int i, psb psbVar) {
        super(str, (psb) null);
        this.e = i;
        this.f = psbVar;
    }

    @Override // gec, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(xtb.w0(null, xtb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(xtb.w0(null, xtb.Yc, false));
        } else {
            textPaint.setColor(xtb.w0(null, xtb.Xc, false));
        }
        psb psbVar = this.f;
        if (psbVar != null) {
            psbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
