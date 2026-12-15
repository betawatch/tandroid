// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k8b extends ClickableSpan {
    public final /* synthetic */ vy0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public k8b(vy0[] vy0VarArr, Context context, boolean z) {
        this.a = vy0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        v11.u(this.b, ki6.M0(this.c ? 2131744487 : 2131744484, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
