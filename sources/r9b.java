// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r9b extends lf2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ z9b h1;
    public final /* synthetic */ t9b i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9b(t9b t9bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, z9b z9bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = t9bVar;
        this.g1 = zArr;
        this.h1 = z9bVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            z9b z9bVar = this.h1;
            if (u41.a(z9bVar)) {
                u41.C(this.i1.a.first_name, z9bVar).j();
            }
        }
    }
}
