// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class abe extends dbe {
    public static boolean h = true;
    public final int e;
    public final xod f;

    public abe(String str, int i, xod xodVar) {
        super(str, (xod) null);
        this.e = i;
        this.f = xodVar;
    }

    @Override // dbe, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(fqd.v0(null, z ? fqd.Sc : fqd.Qc, false));
            } else {
                textPaint.setColor(fqd.v0(null, z ? fqd.Rc : fqd.Pc, false));
            }
        }
        xod xodVar = this.f;
        if (xodVar != null) {
            xodVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
