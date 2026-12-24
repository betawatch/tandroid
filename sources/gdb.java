// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gdb extends xf2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ pdb e1;
    public final /* synthetic */ idb f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gdb(idb idbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, pdb pdbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = idbVar;
        this.d1 = zArr;
        this.e1 = pdbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            pdb pdbVar = this.e1;
            if (j41.a(pdbVar)) {
                j41.C(this.f1.a.first_name, pdbVar).j();
            }
        }
    }
}
