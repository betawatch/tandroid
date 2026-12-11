// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d88 extends ClickableSpan {
    public final /* synthetic */ m88 a;

    public d88(m88 m88Var) {
        this.a = m88Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        m88 m88Var = this.a;
        v11.u(m88Var.getParentActivity(), m88Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(am.o());
    }
}
