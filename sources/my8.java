// default package

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class my8 extends URLSpan {
    public final /* synthetic */ String a;
    public final /* synthetic */ vy8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my8(vy8 vy8Var, String str, String str2) {
        super(str);
        this.b = vy8Var;
        this.a = str2;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public final void onClick(View view) {
        q11.u(this.b.f.getParentActivity(), this.a);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
