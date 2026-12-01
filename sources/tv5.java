// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tv5 extends m86 {
    public final /* synthetic */ yv5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv5(yv5 yv5Var, Context context, e eVar, yx0 yx0Var, boolean z) {
        super(context, eVar, yx0Var, false, z);
        this.N = yv5Var;
    }

    @Override // m86
    public final void e(SpannableStringBuilder spannableStringBuilder) {
        dw5 dw5Var = this.N.c;
        px0 px0Var = dw5Var.c;
        int i = dw5.d2;
        h31 Q = new p31(px0Var, dw5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
