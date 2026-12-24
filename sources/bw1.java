// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bw1 extends dt0 {
    public final /* synthetic */ gw1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw1(gw1 gw1Var, Context context, int i, h8c h8cVar) {
        super(i, h8cVar, context);
        this.R = gw1Var;
    }

    @Override // dt0
    public final int getSideMenuWidth() {
        yx1 yx1Var = this.R.U;
        int i = yx1.Xd;
        return yx1Var.u7();
    }
}
