// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nu5 extends g76 {
    public final /* synthetic */ ru5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu5(ru5 ru5Var, Context context, e eVar, my0 my0Var, boolean z) {
        super(context, eVar, my0Var, false, z);
        this.N = ru5Var;
    }

    @Override // g76
    public final void e(SpannableStringBuilder spannableStringBuilder) {
        wu5 wu5Var = this.N.c;
        dy0 dy0Var = wu5Var.c;
        int i = wu5.h2;
        v31 Q = new d41(dy0Var, wu5Var.J0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
