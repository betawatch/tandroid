// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class m3b extends ClickableSpan {
    public final /* synthetic */ yx0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public m3b(yx0[] yx0VarArr, Context context, boolean z) {
        this.a = yx0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        y01.u(this.b, ue6.M0(this.c ? 2131744571 : 2131744568, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
