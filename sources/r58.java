// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class r58 extends ClickableSpan {
    public final /* synthetic */ b68 a;

    public r58(b68 b68Var) {
        this.a = b68Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        b68 b68Var = this.a;
        k11.u(b68Var.getParentActivity(), b68Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(ol.o());
    }
}
