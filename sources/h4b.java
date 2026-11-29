// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h4b extends we2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ q4b e1;
    public final /* synthetic */ j4b f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4b(j4b j4bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, q4b q4bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = j4bVar;
        this.d1 = zArr;
        this.e1 = q4bVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            q4b q4bVar = this.e1;
            if (d41.a(q4bVar)) {
                d41.C(this.f1.a.first_name, q4bVar).j();
            }
        }
    }
}
