// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class aff extends dff {
    public static boolean h = true;
    public final int e;
    public final ute f;

    public aff(String str, int i, ute uteVar) {
        super(str, (ute) null);
        this.e = i;
        this.f = uteVar;
    }

    @Override // dff, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(eve.v0(null, z ? eve.Sc : eve.Qc, false));
            } else {
                textPaint.setColor(eve.v0(null, z ? eve.Rc : eve.Pc, false));
            }
        }
        ute uteVar = this.f;
        if (uteVar != null) {
            uteVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
