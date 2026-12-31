// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hff extends eff {
    public final int e;
    public final qte f;

    public hff(String str, int i, qte qteVar) {
        super(str, (qte) null);
        this.e = i;
        this.f = qteVar;
    }

    @Override // eff, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(ave.v0(null, ave.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(ave.v0(null, ave.Sc, false));
        } else {
            textPaint.setColor(ave.v0(null, ave.Rc, false));
        }
        qte qteVar = this.f;
        if (qteVar != null) {
            qteVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
