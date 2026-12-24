// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nh8 extends ClickableSpan {
    public final /* synthetic */ wh8 a;

    public nh8(wh8 wh8Var) {
        this.a = wh8Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        wh8 wh8Var = this.a;
        m31.u(wh8Var.getParentActivity(), wh8Var.H.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(cn.o());
    }
}
