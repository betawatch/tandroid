// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sce extends pce {
    public final int e;
    public final gqd f;

    public sce(String str, int i, gqd gqdVar) {
        super(str, (gqd) null);
        this.e = i;
        this.f = gqdVar;
    }

    @Override // pce, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(ord.v0(null, ord.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(ord.v0(null, ord.Sc, false));
        } else {
            textPaint.setColor(ord.v0(null, ord.Rc, false));
        }
        gqd gqdVar = this.f;
        if (gqdVar != null) {
            gqdVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
