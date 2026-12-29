// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uz5 extends jc6 {
    public final /* synthetic */ xz5 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz5(xz5 xz5Var, Context context, e eVar, dz0 dz0Var, boolean z) {
        super(context, eVar, dz0Var, false, z);
        this.Q = xz5Var;
    }

    @Override // jc6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        c06 c06Var = this.Q.c;
        uy0 uy0Var = c06Var.c;
        int i = c06.g2;
        o41 Q = new v41(uy0Var, c06Var.K0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
