// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hu1 extends lp0 {
    public final /* synthetic */ ku1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu1(ku1 ku1Var, Context context, int i, rtb rtbVar) {
        super(i, rtbVar, context);
        this.f = ku1Var;
    }

    @Override // lp0
    public final int getSideMenuWidth() {
        bw1 bw1Var = this.f.R;
        int i = bw1.Ed;
        return bw1Var.n7();
    }
}
