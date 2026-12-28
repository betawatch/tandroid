// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tz5 extends fc6 {
    public final /* synthetic */ wz5 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz5(wz5 wz5Var, Context context, e eVar, dz0 dz0Var, boolean z) {
        super(context, eVar, dz0Var, false, z);
        this.Q = wz5Var;
    }

    @Override // fc6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        b06 b06Var = this.Q.c;
        uy0 uy0Var = b06Var.c;
        int i = b06.g2;
        n41 Q = new u41(uy0Var, b06Var.K0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
