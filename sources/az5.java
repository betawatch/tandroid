// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class az5 extends xb6 {
    public final /* synthetic */ ez5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az5(ez5 ez5Var, Context context, e eVar, vy0 vy0Var, boolean z) {
        super(context, eVar, vy0Var, false, z);
        this.N = ez5Var;
    }

    @Override // xb6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        jz5 jz5Var = this.N.c;
        my0 my0Var = jz5Var.c;
        int i = jz5.d2;
        e41 Q = new m41(my0Var, jz5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
