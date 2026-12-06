// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lu1 extends hr0 {
    public final /* synthetic */ pu1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu1(pu1 pu1Var, Context context, int i, nvb nvbVar) {
        super(i, nvbVar, context);
        this.M = pu1Var;
    }

    @Override // hr0
    public final int getSideMenuWidth() {
        gw1 gw1Var = this.M.R;
        int i = gw1.Md;
        return gw1Var.n7();
    }
}
