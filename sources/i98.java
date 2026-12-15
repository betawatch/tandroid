// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i98 extends ClickableSpan {
    public final /* synthetic */ r98 a;

    public i98(r98 r98Var) {
        this.a = r98Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        r98 r98Var = this.a;
        v11.u(r98Var.getParentActivity(), r98Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(bm.o());
    }
}
