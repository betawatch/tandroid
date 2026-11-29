// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lbc extends ibc {
    public final int e;
    public final spb f;

    public lbc(String str, int i, spb spbVar) {
        super(str, (spb) null);
        this.e = i;
        this.f = spbVar;
    }

    @Override // ibc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(brb.w0(null, brb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(brb.w0(null, brb.Yc, false));
        } else {
            textPaint.setColor(brb.w0(null, brb.Xc, false));
        }
        spb spbVar = this.f;
        if (spbVar != null) {
            spbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
