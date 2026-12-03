// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class f4b extends ClickableSpan {
    public final /* synthetic */ ky0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public f4b(ky0[] ky0VarArr, Context context, boolean z) {
        this.a = ky0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        k11.u(this.b, pf6.M0(this.c ? 2131744570 : 2131744567, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
