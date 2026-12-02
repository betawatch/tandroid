// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
