// default package

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class chb extends ClickableSpan {
    public final /* synthetic */ h01[] a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public chb(h01[] h01VarArr, Context context, boolean z) {
        this.a = h01VarArr;
        this.b = context;
        this.c = z;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a[0].dismiss();
        k31.u(this.b, uo6.M0(this.c ? 2131744380 : 2131744377, null));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
