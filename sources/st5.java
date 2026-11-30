// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class st5 extends l66 {
    public final /* synthetic */ wt5 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st5(wt5 wt5Var, Context context, e eVar, nx0 nx0Var, boolean z) {
        super(context, eVar, nx0Var, false, z);
        this.N = wt5Var;
    }

    @Override // l66
    public final void e(SpannableStringBuilder spannableStringBuilder) {
        bu5 bu5Var = this.N.c;
        ex0 ex0Var = bu5Var.c;
        int i = bu5.h2;
        w21 Q = new e31(ex0Var, bu5Var.J0).Q(R.raw.forward, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }
}
