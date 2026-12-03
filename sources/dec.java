// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dec extends gec {
    public static boolean h = true;
    public final int e;
    public final psb f;

    public dec(String str, int i, psb psbVar) {
        super(str, (psb) null);
        this.e = i;
        this.f = psbVar;
    }

    @Override // gec, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(xtb.w0(null, z ? xtb.Yc : xtb.Wc, false));
            } else {
                textPaint.setColor(xtb.w0(null, z ? xtb.Xc : xtb.Vc, false));
            }
        }
        psb psbVar = this.f;
        if (psbVar != null) {
            psbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
