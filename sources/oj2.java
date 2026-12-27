// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oj2 extends th2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ long h1;
    public final /* synthetic */ gk2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj2(gk2 gk2Var, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, long j3) {
        super(j, j2, tL_chatAdminRights, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.i1 = gk2Var;
        this.g1 = zArr;
        this.h1 = j3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            gk2 gk2Var = this.i1;
            if (w51.a(gk2Var)) {
                long j = this.h1;
                if (j > 0) {
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        w51.C(b2.first_name, gk2Var).j();
                        return;
                    }
                    return;
                }
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    w51.C(O0.title, gk2Var).j();
                }
            }
        }
    }
}
