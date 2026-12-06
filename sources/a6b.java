// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a6b extends ClickableSpan {
    public final /* synthetic */ qy0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public a6b(qy0[] qy0VarArr, Context context, boolean z) {
        this.a = qy0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        q11.u(this.b, fg6.M0(this.c ? 2131744526 : 2131744523, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
