// default package

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j79 extends URLSpan {
    public final /* synthetic */ String a;
    public final /* synthetic */ s79 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j79(s79 s79Var, String str, String str2) {
        super(str);
        this.b = s79Var;
        this.a = str2;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        l21.u(this.b.f.getParentActivity(), this.a);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
