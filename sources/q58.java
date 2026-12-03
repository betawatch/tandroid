// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q58 extends ClickableSpan {
    public final /* synthetic */ a68 a;

    public q58(a68 a68Var) {
        this.a = a68Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        a68 a68Var = this.a;
        k11.u(a68Var.getParentActivity(), a68Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(ol.o());
    }
}
