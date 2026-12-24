// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qz5 extends oc6 {
    public final /* synthetic */ vz5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz5(vz5 vz5Var, Context context, e eVar, ry0 ry0Var, boolean z) {
        super(context, eVar, ry0Var, false, z);
        this.N = vz5Var;
    }

    @Override // oc6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        a06 a06Var = this.N.c;
        iy0 iy0Var = a06Var.c;
        int i = a06.d2;
        b41 Q = new j41(iy0Var, a06Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
