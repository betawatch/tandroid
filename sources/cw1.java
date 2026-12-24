// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cw1 extends nr0 {
    public final /* synthetic */ gw1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw1(gw1 gw1Var, Context context, int i, h8c h8cVar) {
        super(i, h8cVar, context);
        this.f = gw1Var;
    }

    @Override // nr0
    public final int getSideMenuWidth() {
        yx1 yx1Var = this.f.U;
        int i = yx1.Xd;
        return yx1Var.u7();
    }
}
