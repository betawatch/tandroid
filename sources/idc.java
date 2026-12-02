// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class idc extends ldc {
    public static boolean h = true;
    public final int e;
    public final wrb f;

    public idc(String str, int i, wrb wrbVar) {
        super(str, (wrb) null);
        this.e = i;
        this.f = wrbVar;
    }

    @Override // ldc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(etb.w0(null, z ? etb.Yc : etb.Wc, false));
            } else {
                textPaint.setColor(etb.w0(null, z ? etb.Xc : etb.Vc, false));
            }
        }
        wrb wrbVar = this.f;
        if (wrbVar != null) {
            wrbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
