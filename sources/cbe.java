// default package

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cbe extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final xod e;

    public cbe(CharSequence charSequence, int i, int i2, byte b, xod xodVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = xodVar;
    }

    public final void a() {
        an.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(an.M(pwa.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(fqd.v0(null, fqd.Qc, false));
        } else {
            textPaint.setColor(fqd.v0(null, fqd.Pc, false));
        }
        xod xodVar = this.e;
        if (xodVar != null) {
            xodVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
            textPaint.setUnderlineText(false);
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(an.M(pwa.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        xod xodVar = this.e;
        if (xodVar != null) {
            xodVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
