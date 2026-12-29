// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eh2 extends mf2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ long h1;
    public final /* synthetic */ vh2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh2(vh2 vh2Var, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, long j3) {
        super(j, j2, tL_chatAdminRights, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.i1 = vh2Var;
        this.g1 = zArr;
        this.h1 = j3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            vh2 vh2Var = this.i1;
            if (v41.a(vh2Var)) {
                long j = this.h1;
                if (j > 0) {
                    k2d b2 = getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        v41.C(b2.first_name, vh2Var).j();
                        return;
                    }
                    return;
                }
                bxb O0 = getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    v41.C(O0.title, vh2Var).j();
                }
            }
        }
    }
}
