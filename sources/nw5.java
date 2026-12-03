// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class nw5 extends g96 {
    public final /* synthetic */ sw5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw5(sw5 sw5Var, Context context, e eVar, ky0 ky0Var, boolean z) {
        super(context, eVar, ky0Var, false, z);
        this.N = sw5Var;
    }

    @Override // g96
    public final void e(SpannableStringBuilder spannableStringBuilder) {
        xw5 xw5Var = this.N.c;
        by0 by0Var = xw5Var.c;
        int i = xw5.d2;
        t31 Q = new b41(by0Var, xw5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
