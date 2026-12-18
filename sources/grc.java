// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class grc extends drc {
    public final int e;
    public final a5c f;

    public grc(String str, int i, a5c a5cVar) {
        super(str, (a5c) null);
        this.e = i;
        this.f = a5cVar;
    }

    @Override // drc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(j6c.v0(null, j6c.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(j6c.v0(null, j6c.Sc, false));
        } else {
            textPaint.setColor(j6c.v0(null, j6c.Rc, false));
        }
        a5c a5cVar = this.f;
        if (a5cVar != null) {
            a5cVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
