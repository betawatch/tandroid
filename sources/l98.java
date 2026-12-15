// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class l98 extends ClickableSpan {
    public final /* synthetic */ u98 a;

    public l98(u98 u98Var) {
        this.a = u98Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        u98 u98Var = this.a;
        v11.u(u98Var.getParentActivity(), u98Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(bm.o());
    }
}
