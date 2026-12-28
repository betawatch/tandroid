// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r6b extends ClickableSpan {
    public final /* synthetic */ dz0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public r6b(dz0[] dz0VarArr, Context context, boolean z) {
        this.a = dz0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        e21.u(this.b, ki6.M0(this.c ? 2131744380 : 2131744377, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
