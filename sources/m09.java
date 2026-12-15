// default package

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class m09 extends URLSpan {
    public final /* synthetic */ String a;
    public final /* synthetic */ v09 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m09(v09 v09Var, String str, String str2) {
        super(str);
        this.b = v09Var;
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
