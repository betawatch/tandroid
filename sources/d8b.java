// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d8b extends ClickableSpan {
    public final /* synthetic */ vy0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public d8b(vy0[] vy0VarArr, Context context, boolean z) {
        this.a = vy0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        v11.u(this.b, fi6.M0(this.c ? 2131744487 : 2131744484, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
