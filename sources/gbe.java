// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gbe extends dbe {
    public final int e;
    public final xod f;

    public gbe(String str, int i, xod xodVar) {
        super(str, (xod) null);
        this.e = i;
        this.f = xodVar;
    }

    @Override // dbe, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(fqd.v0(null, fqd.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(fqd.v0(null, fqd.Sc, false));
        } else {
            textPaint.setColor(fqd.v0(null, fqd.Rc, false));
        }
        xod xodVar = this.f;
        if (xodVar != null) {
            xodVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
