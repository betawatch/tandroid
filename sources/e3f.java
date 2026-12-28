// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e3f extends h3f {
    public static boolean h = true;
    public final int e;
    public final she f;

    public e3f(String str, int i, she sheVar) {
        super(str, (she) null);
        this.e = i;
        this.f = sheVar;
    }

    @Override // h3f, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(aje.v0(null, z ? aje.Sc : aje.Qc, false));
            } else {
                textPaint.setColor(aje.v0(null, z ? aje.Rc : aje.Pc, false));
            }
        }
        she sheVar = this.f;
        if (sheVar != null) {
            sheVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
