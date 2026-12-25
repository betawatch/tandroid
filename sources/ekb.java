// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ekb extends bi2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ mkb h1;
    public final /* synthetic */ gkb i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ekb(gkb gkbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, mkb mkbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = gkbVar;
        this.g1 = zArr;
        this.h1 = mkbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            mkb mkbVar = this.h1;
            if (b61.a(mkbVar)) {
                b61.C(this.i1.a.first_name, mkbVar).j();
            }
        }
    }
}
