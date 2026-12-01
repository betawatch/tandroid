// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class odc extends ldc {
    public final int e;
    public final wrb f;

    public odc(String str, int i, wrb wrbVar) {
        super(str, (wrb) null);
        this.e = i;
        this.f = wrbVar;
    }

    @Override // ldc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(etb.w0(null, etb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(etb.w0(null, etb.Yc, false));
        } else {
            textPaint.setColor(etb.w0(null, etb.Xc, false));
        }
        wrb wrbVar = this.f;
        if (wrbVar != null) {
            wrbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
