// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dec extends gec {
    public static boolean h = true;
    public final int e;
    public final psb f;

    public dec(String str, int i, psb psbVar) {
        super(str, (psb) null);
        this.e = i;
        this.f = psbVar;
    }

    @Override // gec, android.text.style.ClickableSpan, android.text.style.CharacterStyle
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
        psb psbVar = this.f;
        if (psbVar != null) {
            psbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
