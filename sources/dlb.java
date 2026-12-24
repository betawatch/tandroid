// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dlb extends di2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ llb h1;
    public final /* synthetic */ flb i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlb(flb flbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, llb llbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = flbVar;
        this.g1 = zArr;
        this.h1 = llbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            llb llbVar = this.h1;
            if (d61.a(llbVar)) {
                d61.C(this.i1.a.first_name, llbVar).j();
            }
        }
    }
}
