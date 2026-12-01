// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class b58 extends ClickableSpan {
    public final /* synthetic */ l58 a;

    public b58(l58 l58Var) {
        this.a = l58Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        l58 l58Var = this.a;
        y01.u(l58Var.getParentActivity(), l58Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(gl.o());
    }
}
