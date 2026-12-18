// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dgb extends ClickableSpan {
    public final /* synthetic */ jz0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public dgb(jz0[] jz0VarArr, Context context, boolean z) {
        this.a = jz0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        l21.u(this.b, on6.M0(this.c ? 2131744451 : 2131744448, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
