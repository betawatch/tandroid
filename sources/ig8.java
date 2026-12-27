// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ig8 extends ClickableSpan {
    public final /* synthetic */ rg8 a;

    public ig8(rg8 rg8Var) {
        this.a = rg8Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        rg8 rg8Var = this.a;
        f31.u(rg8Var.getParentActivity(), rg8Var.H.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(an.o());
    }
}
