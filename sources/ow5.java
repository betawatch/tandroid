// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ow5 extends h96 {
    public final /* synthetic */ tw5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow5(tw5 tw5Var, Context context, e eVar, ly0 ly0Var, boolean z) {
        super(context, eVar, ly0Var, false, z);
        this.N = tw5Var;
    }

    @Override // h96
    public final void e(SpannableStringBuilder spannableStringBuilder) {
        yw5 yw5Var = this.N.c;
        cy0 cy0Var = yw5Var.c;
        int i = yw5.d2;
        u31 Q = new c41(cy0Var, yw5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
