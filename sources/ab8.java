// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ab8 extends ClickableSpan {
    public final /* synthetic */ jb8 a;

    public ab8(jb8 jb8Var) {
        this.a = jb8Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        jb8 jb8Var = this.a;
        s11.u(jb8Var.getParentActivity(), jb8Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(bm.o());
    }
}
