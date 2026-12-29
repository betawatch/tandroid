// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kbb extends mf2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ sbb h1;
    public final /* synthetic */ mbb i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kbb(mbb mbbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, sbb sbbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = mbbVar;
        this.g1 = zArr;
        this.h1 = sbbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            sbb sbbVar = this.h1;
            if (v41.a(sbbVar)) {
                v41.C(this.i1.a.first_name, sbbVar).j();
            }
        }
    }
}
