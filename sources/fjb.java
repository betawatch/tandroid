// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fjb extends ah2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ njb h1;
    public final /* synthetic */ hjb i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fjb(hjb hjbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, njb njbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = hjbVar;
        this.g1 = zArr;
        this.h1 = njbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            njb njbVar = this.h1;
            if (d51.a(njbVar)) {
                d51.C(this.i1.a.first_name, njbVar).j();
            }
        }
    }
}
