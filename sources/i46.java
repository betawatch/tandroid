// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i46 extends gh6 {
    public final /* synthetic */ m46 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i46(m46 m46Var, Context context, e eVar, jz0 jz0Var, boolean z) {
        super(context, eVar, jz0Var, false, z);
        this.Q = m46Var;
    }

    @Override // gh6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        r46 r46Var = this.Q.c;
        az0 az0Var = r46Var.c;
        int i = r46.g2;
        w41 Q = new d51(az0Var, r46Var.K0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
