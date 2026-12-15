// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kbb extends xf2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ tbb e1;
    public final /* synthetic */ mbb f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kbb(mbb mbbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, tbb tbbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = mbbVar;
        this.d1 = zArr;
        this.e1 = tbbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            tbb tbbVar = this.e1;
            if (m41.a(tbbVar)) {
                m41.C(this.f1.a.first_name, tbbVar).j();
            }
        }
    }
}
