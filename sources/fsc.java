// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fsc extends csc {
    public final int e;
    public final v5c f;

    public fsc(String str, int i, v5c v5cVar) {
        super(str, (v5c) null);
        this.e = i;
        this.f = v5cVar;
    }

    @Override // csc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(d7c.v0(null, d7c.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(d7c.v0(null, d7c.Sc, false));
        } else {
            textPaint.setColor(d7c.v0(null, d7c.Rc, false));
        }
        v5c v5cVar = this.f;
        if (v5cVar != null) {
            v5cVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
