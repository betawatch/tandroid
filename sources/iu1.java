// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class iu1 extends mp0 {
    public final /* synthetic */ lu1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu1(lu1 lu1Var, Context context, int i, stb stbVar) {
        super(i, stbVar, context);
        this.f = lu1Var;
    }

    @Override // mp0
    public final int getSideMenuWidth() {
        cw1 cw1Var = this.f.R;
        int i = cw1.Hd;
        return cw1Var.n7();
    }
}
