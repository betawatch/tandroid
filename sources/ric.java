// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ric extends oic {
    public final int e;
    public final zwb f;

    public ric(String str, int i, zwb zwbVar) {
        super(str, (zwb) null);
        this.e = i;
        this.f = zwbVar;
    }

    @Override // oic, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(gyb.v0(null, gyb.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(gyb.v0(null, gyb.Sc, false));
        } else {
            textPaint.setColor(gyb.v0(null, gyb.Rc, false));
        }
        zwb zwbVar = this.f;
        if (zwbVar != null) {
            zwbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
