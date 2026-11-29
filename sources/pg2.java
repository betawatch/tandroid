// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pg2 extends we2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ long e1;
    public final /* synthetic */ hh2 f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg2(hh2 hh2Var, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, long j3) {
        super(j, j2, tL_chatAdminRights, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.f1 = hh2Var;
        this.d1 = zArr;
        this.e1 = j3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            hh2 hh2Var = this.f1;
            if (d41.a(hh2Var)) {
                long j = this.e1;
                if (j > 0) {
                    TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j));
                    if (Y1 != null) {
                        d41.C(Y1.first_name, hh2Var).j();
                        return;
                    }
                    return;
                }
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
                if (N0 != null) {
                    d41.C(N0.title, hh2Var).j();
                }
            }
        }
    }
}
