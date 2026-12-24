// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r56 extends pi6 {
    public final /* synthetic */ v56 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r56(v56 v56Var, Context context, e eVar, i01 i01Var, boolean z) {
        super(context, eVar, i01Var, false, z);
        this.Q = v56Var;
    }

    @Override // pi6
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        a66 a66Var = this.Q.c;
        zz0 zz0Var = a66Var.c;
        int i = a66.g2;
        w51 Q = new d61(zz0Var, a66Var.K0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
