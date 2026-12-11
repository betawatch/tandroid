// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ey5 extends bb6 {
    public final /* synthetic */ iy5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey5(iy5 iy5Var, Context context, e eVar, vy0 vy0Var, boolean z) {
        super(context, eVar, vy0Var, false, z);
        this.N = iy5Var;
    }

    @Override // bb6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        ny5 ny5Var = this.N.c;
        my0 my0Var = ny5Var.c;
        int i = ny5.d2;
        e41 Q = new m41(my0Var, ny5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
