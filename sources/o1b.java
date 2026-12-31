// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o1b extends ClickableSpan {
    public final /* synthetic */ sy0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public o1b(sy0[] sy0VarArr, Context context, boolean z) {
        this.a = sy0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        j4h.u(this.b, rf6.M0(this.c ? 2131744345 : 2131744342, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
