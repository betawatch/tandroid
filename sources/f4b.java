// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        l11.u(this.b, qf6.M0(this.c ? 2131744568 : 2131744565, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
