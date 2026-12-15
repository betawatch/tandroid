// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f98 extends ClickableSpan {
    public final /* synthetic */ o98 a;

    public f98(o98 o98Var) {
        this.a = o98Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        o98 o98Var = this.a;
        v11.u(o98Var.getParentActivity(), o98Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(bm.o());
    }
}
