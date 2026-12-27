// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j56 extends ji6 {
    public final /* synthetic */ n56 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j56(n56 n56Var, Context context, e eVar, d01 d01Var, boolean z) {
        super(context, eVar, d01Var, false, z);
        this.Q = n56Var;
    }

    @Override // ji6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        s56 s56Var = this.Q.c;
        uz0 uz0Var = s56Var.c;
        int i = s56.g2;
        q51 Q = new x51(uz0Var, s56Var.K0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
