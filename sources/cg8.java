// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cg8 extends ClickableSpan {
    public final /* synthetic */ lg8 a;

    public cg8(lg8 lg8Var) {
        this.a = lg8Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        lg8 lg8Var = this.a;
        l21.u(lg8Var.getParentActivity(), lg8Var.H.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(cm.o());
    }
}
