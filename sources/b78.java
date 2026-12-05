// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b78 extends ClickableSpan {
    public final /* synthetic */ k78 a;

    public b78(k78 k78Var) {
        this.a = k78Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        k78 k78Var = this.a;
        l11.u(k78Var.getParentActivity(), k78Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(pl.o());
    }
}
