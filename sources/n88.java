// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n88 extends ClickableSpan {
    public final /* synthetic */ w88 a;

    public n88(w88 w88Var) {
        this.a = w88Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        w88 w88Var = this.a;
        v11.u(w88Var.getParentActivity(), w88Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(bm.o());
    }
}
