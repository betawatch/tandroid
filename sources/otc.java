// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class otc extends ltc {
    public final int e;
    public final c7c f;

    public otc(String str, int i, c7c c7cVar) {
        super(str, (c7c) null);
        this.e = i;
        this.f = c7cVar;
    }

    @Override // ltc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(l8c.v0(null, l8c.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(l8c.v0(null, l8c.Sc, false));
        } else {
            textPaint.setColor(l8c.v0(null, l8c.Rc, false));
        }
        c7c c7cVar = this.f;
        if (c7cVar != null) {
            c7cVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
