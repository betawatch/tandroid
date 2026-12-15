// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cz5 extends zb6 {
    public final /* synthetic */ gz5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz5(gz5 gz5Var, Context context, e eVar, vy0 vy0Var, boolean z) {
        super(context, eVar, vy0Var, false, z);
        this.N = gz5Var;
    }

    @Override // zb6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        lz5 lz5Var = this.N.c;
        my0 my0Var = lz5Var.c;
        int i = lz5.d2;
        e41 Q = new m41(my0Var, lz5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
