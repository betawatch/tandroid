// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class f4b extends ClickableSpan {
    public final /* synthetic */ ly0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public f4b(ly0[] ly0VarArr, Context context, boolean z) {
        this.a = ly0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        l11.u(this.b, qf6.M0(this.c ? 2131744567 : 2131744564, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
