// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hu1 extends mp0 {
    public final /* synthetic */ ku1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu1(ku1 ku1Var, Context context, int i, hvb hvbVar) {
        super(i, hvbVar, context);
        this.f = ku1Var;
    }

    @Override // mp0
    public final int getSideMenuWidth() {
        bw1 bw1Var = this.f.R;
        int i = bw1.Md;
        return bw1Var.n7();
    }
}
