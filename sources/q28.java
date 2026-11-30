// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q28 extends ClickableSpan {
    public final /* synthetic */ z28 a;

    public q28(z28 z28Var) {
        this.a = z28Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        z28 z28Var = this.a;
        n01.u(z28Var.getParentActivity(), z28Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(gl.o());
    }
}
