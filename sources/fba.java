// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fba extends mcb {
    public final /* synthetic */ iaa K3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fba(iaa iaaVar, Context context, int i, ule uleVar) {
        super(i, uleVar, context);
        this.K3 = iaaVar;
    }

    @Override // mcb
    public final boolean K1() {
        return tuh.e(16388) || this.K3.J.d0 == 4;
    }

    @Override // mcb
    public final void Q1(int i) {
        super.Q1(i);
        this.K3.d(false);
    }
}
