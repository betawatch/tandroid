// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
