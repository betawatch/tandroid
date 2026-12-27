// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ih8 extends ClickableSpan {
    public final /* synthetic */ rh8 a;

    public ih8(rh8 rh8Var) {
        this.a = rh8Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        rh8 rh8Var = this.a;
        g31.u(rh8Var.getParentActivity(), rh8Var.H.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(an.o());
    }
}
