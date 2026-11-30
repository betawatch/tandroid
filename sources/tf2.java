// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tf2 extends zd2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ long e1;
    public final /* synthetic */ lg2 f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf2(lg2 lg2Var, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, long j3) {
        super(j, j2, tL_chatAdminRights, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.f1 = lg2Var;
        this.d1 = zArr;
        this.e1 = j3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            lg2 lg2Var = this.f1;
            if (e31.a(lg2Var)) {
                long j = this.e1;
                if (j > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        e31.C(X1.first_name, lg2Var).j();
                        return;
                    }
                    return;
                }
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                if (M0 != null) {
                    e31.C(M0.title, lg2Var).j();
                }
            }
        }
    }
}
