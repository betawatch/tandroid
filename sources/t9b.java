// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t9b extends of2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ cab e1;
    public final /* synthetic */ v9b f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9b(v9b v9bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, cab cabVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = v9bVar;
        this.d1 = zArr;
        this.e1 = cabVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            cab cabVar = this.e1;
            if (m41.a(cabVar)) {
                m41.C(this.f1.a.first_name, cabVar).j();
            }
        }
    }
}
