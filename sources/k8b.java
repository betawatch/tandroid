// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k8b extends ClickableSpan {
    public final /* synthetic */ dz0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public k8b(dz0[] dz0VarArr, Context context, boolean z) {
        this.a = dz0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        f21.u(this.b, fj6.M0(this.c ? 2131744347 : 2131744344, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
