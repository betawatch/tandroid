// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h56 extends hi6 {
    public final /* synthetic */ l56 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h56(l56 l56Var, Context context, e eVar, d01 d01Var, boolean z) {
        super(context, eVar, d01Var, false, z);
        this.Q = l56Var;
    }

    @Override // hi6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        q56 q56Var = this.Q.c;
        uz0 uz0Var = q56Var.c;
        int i = q56.g2;
        p51 Q = new w51(uz0Var, q56Var.K0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
