// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class g7b extends hf2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ p7b e1;
    public final /* synthetic */ i7b f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7b(i7b i7bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, p7b p7bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = i7bVar;
        this.d1 = zArr;
        this.e1 = p7bVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            p7b p7bVar = this.e1;
            if (c41.a(p7bVar)) {
                c41.C(this.f1.a.first_name, p7bVar).j();
            }
        }
    }
}
