// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uac extends xac {
    public static boolean h = true;
    public final int e;
    public final hpb f;

    public uac(String str, int i, hpb hpbVar) {
        super(str, (hpb) null);
        this.e = i;
        this.f = hpbVar;
    }

    @Override // xac, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(pqb.w0(null, z ? pqb.Yc : pqb.Wc, false));
            } else {
                textPaint.setColor(pqb.w0(null, z ? pqb.Xc : pqb.Vc, false));
            }
        }
        hpb hpbVar = this.f;
        if (hpbVar != null) {
            hpbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
