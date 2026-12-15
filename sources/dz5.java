// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dz5 extends ac6 {
    public final /* synthetic */ hz5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz5(hz5 hz5Var, Context context, e eVar, vy0 vy0Var, boolean z) {
        super(context, eVar, vy0Var, false, z);
        this.N = hz5Var;
    }

    @Override // ac6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        mz5 mz5Var = this.N.c;
        my0 my0Var = mz5Var.c;
        int i = mz5.d2;
        e41 Q = new m41(my0Var, mz5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
