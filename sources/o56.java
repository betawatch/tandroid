// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class o56 extends ni6 {
    public final /* synthetic */ s56 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o56(s56 s56Var, Context context, e eVar, h01 h01Var, boolean z) {
        super(context, eVar, h01Var, false, z);
        this.Q = s56Var;
    }

    @Override // ni6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        x56 x56Var = this.Q.c;
        yz0 yz0Var = x56Var.c;
        int i = x56.g2;
        u51 Q = new b61(yz0Var, x56Var.K0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
