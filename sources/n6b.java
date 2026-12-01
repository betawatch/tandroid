// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class n6b extends te2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ w6b e1;
    public final /* synthetic */ p6b f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6b(p6b p6bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, w6b w6bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = p6bVar;
        this.d1 = zArr;
        this.e1 = w6bVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            w6b w6bVar = this.e1;
            if (p31.a(w6bVar)) {
                p31.C(this.f1.a.first_name, w6bVar).j();
            }
        }
    }
}
