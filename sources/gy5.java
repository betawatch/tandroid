// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gy5 extends cb6 {
    public final /* synthetic */ ky5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy5(ky5 ky5Var, Context context, e eVar, vy0 vy0Var, boolean z) {
        super(context, eVar, vy0Var, false, z);
        this.N = ky5Var;
    }

    @Override // cb6
    public final void e(SpannableStringBuilder spannableStringBuilder) {
        py5 py5Var = this.N.c;
        my0 my0Var = py5Var.c;
        int i = py5.d2;
        e41 Q = new m41(my0Var, py5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
