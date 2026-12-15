// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fz5 extends cc6 {
    public final /* synthetic */ jz5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz5(jz5 jz5Var, Context context, e eVar, vy0 vy0Var, boolean z) {
        super(context, eVar, vy0Var, false, z);
        this.N = jz5Var;
    }

    @Override // cc6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        oz5 oz5Var = this.N.c;
        my0 my0Var = oz5Var.c;
        int i = oz5.d2;
        e41 Q = new m41(my0Var, oz5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
