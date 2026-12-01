// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a58 extends ClickableSpan {
    public final /* synthetic */ j58 a;

    public a58(j58 j58Var) {
        this.a = j58Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        j58 j58Var = this.a;
        y01.u(j58Var.getParentActivity(), j58Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(gl.o());
    }
}
