// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gdc extends jdc {
    public static boolean h = true;
    public final int e;
    public final urb f;

    public gdc(String str, int i, urb urbVar) {
        super(str, (urb) null);
        this.e = i;
        this.f = urbVar;
    }

    @Override // jdc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(ctb.w0(null, z ? ctb.Yc : ctb.Wc, false));
            } else {
                textPaint.setColor(ctb.w0(null, z ? ctb.Xc : ctb.Vc, false));
            }
        }
        urb urbVar = this.f;
        if (urbVar != null) {
            urbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
