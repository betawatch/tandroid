// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a38 extends ClickableSpan {
    public final /* synthetic */ j38 a;

    public a38(j38 j38Var) {
        this.a = j38Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        j38 j38Var = this.a;
        m11.u(j38Var.getParentActivity(), j38Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(hm.o());
    }
}
