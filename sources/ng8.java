// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ng8 extends ClickableSpan {
    public final /* synthetic */ wg8 a;

    public ng8(wg8 wg8Var) {
        this.a = wg8Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        wg8 wg8Var = this.a;
        k31.u(wg8Var.getParentActivity(), wg8Var.H.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(cn.o());
    }
}
