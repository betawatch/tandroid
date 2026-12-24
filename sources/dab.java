// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class dab extends ClickableSpan {
    public final /* synthetic */ ry0[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public dab(ry0[] ry0VarArr, Context context, boolean z) {
        this.a = ry0VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        s11.u(this.b, wi6.M0(this.c ? 2131744408 : 2131744405, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
