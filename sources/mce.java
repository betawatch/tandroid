// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mce extends pce {
    public static boolean h = true;
    public final int e;
    public final gqd f;

    public mce(String str, int i, gqd gqdVar) {
        super(str, (gqd) null);
        this.e = i;
        this.f = gqdVar;
    }

    @Override // pce, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i == 1) {
                textPaint.setColor(ord.v0(null, z ? ord.Sc : ord.Qc, false));
            } else {
                textPaint.setColor(ord.v0(null, z ? ord.Rc : ord.Pc, false));
            }
        }
        gqd gqdVar = this.f;
        if (gqdVar != null) {
            gqdVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
