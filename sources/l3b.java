// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l3b extends ClickableSpan {
    public final /* synthetic */ yx0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public l3b(yx0[] yx0VarArr, Context context, boolean z) {
        this.a = yx0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        y01.u(this.b, ve6.M0(this.c ? 2131744576 : 2131744573, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
