// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bcc extends ecc {
    public static boolean h = true;
    public final int e;
    public final pqb f;

    public bcc(String str, int i, pqb pqbVar) {
        super(str, (pqb) null);
        this.e = i;
        this.f = pqbVar;
    }

    @Override // ecc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(xrb.w0(null, z ? xrb.Yc : xrb.Wc, false));
            } else {
                textPaint.setColor(xrb.w0(null, z ? xrb.Xc : xrb.Vc, false));
            }
        }
        pqb pqbVar = this.f;
        if (pqbVar != null) {
            pqbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
