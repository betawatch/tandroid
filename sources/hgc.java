// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hgc extends kgc {
    public static boolean h = true;
    public final int e;
    public final bvb f;

    public hgc(String str, int i, bvb bvbVar) {
        super(str, (bvb) null);
        this.e = i;
        this.f = bvbVar;
    }

    @Override // kgc, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(jwb.x0(null, z ? jwb.Yc : jwb.Wc, false));
            } else {
                textPaint.setColor(jwb.x0(null, z ? jwb.Xc : jwb.Vc, false));
            }
        }
        bvb bvbVar = this.f;
        if (bvbVar != null) {
            bvbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
