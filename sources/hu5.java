// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hu5 extends s66 {
    public final /* synthetic */ ju5 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu5(ju5 ju5Var, Context context, e eVar, ny0 ny0Var, boolean z) {
        super(context, eVar, ny0Var, false, z);
        this.Q = ju5Var;
    }

    @Override // s66
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        ou5 ou5Var = this.Q.c;
        ey0 ey0Var = ou5Var.c;
        int i = ou5.g2;
        w31 Q = new d41(ey0Var, ou5Var.K0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
