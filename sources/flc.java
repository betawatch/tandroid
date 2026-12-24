// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class flc extends clc {
    public final int e;
    public final gzb f;

    public flc(String str, int i, gzb gzbVar) {
        super(str, (gzb) null);
        this.e = i;
        this.f = gzbVar;
    }

    @Override // clc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(p0c.v0(null, p0c.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(p0c.v0(null, p0c.Sc, false));
        } else {
            textPaint.setColor(p0c.v0(null, p0c.Rc, false));
        }
        gzb gzbVar = this.f;
        if (gzbVar != null) {
            gzbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
