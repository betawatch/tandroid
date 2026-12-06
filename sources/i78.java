// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i78 extends ClickableSpan {
    public final /* synthetic */ r78 a;

    public i78(r78 r78Var) {
        this.a = r78Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        r78 r78Var = this.a;
        q11.u(r78Var.getParentActivity(), r78Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(ul.o());
    }
}
