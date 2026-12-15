// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gbb extends xf2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ pbb e1;
    public final /* synthetic */ ibb f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gbb(ibb ibbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, pbb pbbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = ibbVar;
        this.d1 = zArr;
        this.e1 = pbbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            pbb pbbVar = this.e1;
            if (m41.a(pbbVar)) {
                m41.C(this.f1.a.first_name, pbbVar).j();
            }
        }
    }
}
