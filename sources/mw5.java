// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mw5 extends f96 {
    public final /* synthetic */ rw5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw5(rw5 rw5Var, Context context, e eVar, ky0 ky0Var, boolean z) {
        super(context, eVar, ky0Var, false, z);
        this.N = rw5Var;
    }

    @Override // f96
    public final void e(SpannableStringBuilder spannableStringBuilder) {
        ww5 ww5Var = this.N.c;
        by0 by0Var = ww5Var.c;
        int i = ww5.d2;
        t31 Q = new b41(by0Var, ww5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
