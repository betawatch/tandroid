// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gff extends dff {
    public final int e;
    public final ute f;

    public gff(String str, int i, ute uteVar) {
        super(str, (ute) null);
        this.e = i;
        this.f = uteVar;
    }

    @Override // dff, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(eve.v0(null, eve.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(eve.v0(null, eve.Sc, false));
        } else {
            textPaint.setColor(eve.v0(null, eve.Rc, false));
        }
        ute uteVar = this.f;
        if (uteVar != null) {
            uteVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
