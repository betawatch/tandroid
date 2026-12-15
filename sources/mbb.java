// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mbb extends xf2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ vbb e1;
    public final /* synthetic */ obb f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mbb(obb obbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, vbb vbbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = obbVar;
        this.d1 = zArr;
        this.e1 = vbbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            vbb vbbVar = this.e1;
            if (m41.a(vbbVar)) {
                m41.C(this.f1.a.first_name, vbbVar).j();
            }
        }
    }
}
