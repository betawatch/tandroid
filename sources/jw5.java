// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jw5 extends w86 {
    public final /* synthetic */ lw5 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw5(lw5 lw5Var, Context context, e eVar, sy0 sy0Var, boolean z) {
        super(context, eVar, sy0Var, false, z);
        this.Q = lw5Var;
    }

    @Override // w86
    public final void f(SpannableStringBuilder spannableStringBuilder) {
        qw5 qw5Var = this.Q.c;
        jy0 jy0Var = qw5Var.c;
        int i = qw5.g2;
        c41 Q = new j41(jy0Var, qw5Var.K0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
