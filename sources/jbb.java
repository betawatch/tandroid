// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jbb extends xf2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ sbb e1;
    public final /* synthetic */ lbb f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbb(lbb lbbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, sbb sbbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = lbbVar;
        this.d1 = zArr;
        this.e1 = sbbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            sbb sbbVar = this.e1;
            if (m41.a(sbbVar)) {
                m41.C(this.f1.a.first_name, sbbVar).j();
            }
        }
    }
}
