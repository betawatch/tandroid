// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class sv5 extends l86 {
    public final /* synthetic */ xv5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv5(xv5 xv5Var, Context context, e eVar, yx0 yx0Var, boolean z) {
        super(context, eVar, yx0Var, false, z);
        this.N = xv5Var;
    }

    @Override // l86
    public final void e(SpannableStringBuilder spannableStringBuilder) {
        cw5 cw5Var = this.N.c;
        px0 px0Var = cw5Var.c;
        int i = cw5.d2;
        h31 Q = new p31(px0Var, cw5Var.H0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
