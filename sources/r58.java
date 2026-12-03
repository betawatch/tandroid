// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class r58 extends ClickableSpan {
    public final /* synthetic */ b68 a;

    public r58(b68 b68Var) {
        this.a = b68Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        b68 b68Var = this.a;
        l11.u(b68Var.getParentActivity(), b68Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(pl.o());
    }
}
