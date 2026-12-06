// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bx5 extends w96 {
    public final /* synthetic */ gx5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx5(gx5 gx5Var, Context context, e eVar, qy0 qy0Var, boolean z) {
        super(context, eVar, qy0Var, false, z);
        this.N = gx5Var;
    }

    @Override // w96
    public final void e(SpannableStringBuilder spannableStringBuilder) {
        lx5 lx5Var = this.N.c;
        hy0 hy0Var = lx5Var.c;
        int i = lx5.d2;
        z31 Q = new h41(hy0Var, lx5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
