// default package

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uz8 extends URLSpan {
    public final /* synthetic */ String a;
    public final /* synthetic */ d09 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz8(d09 d09Var, String str, String str2) {
        super(str);
        this.b = d09Var;
        this.a = str2;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        v11.u(this.b.f.getParentActivity(), this.a);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
