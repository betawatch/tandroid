// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t8b extends gf2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ c9b e1;
    public final /* synthetic */ v8b f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8b(v8b v8bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, c9b c9bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = v8bVar;
        this.d1 = zArr;
        this.e1 = c9bVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            c9b c9bVar = this.e1;
            if (c41.a(c9bVar)) {
                c41.C(this.f1.a.first_name, c9bVar).j();
            }
        }
    }
}
