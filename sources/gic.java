// default package

import android.text.TextPaint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gic extends dic {
    public final int e;
    public final owb f;

    public gic(String str, int i, owb owbVar) {
        super(str, (owb) null);
        this.e = i;
        this.f = owbVar;
    }

    @Override // dic, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(vxb.v0(null, vxb.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(vxb.v0(null, vxb.Sc, false));
        } else {
            textPaint.setColor(vxb.v0(null, vxb.Rc, false));
        }
        owb owbVar = this.f;
        if (owbVar != null) {
            owbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
