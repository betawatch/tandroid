// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gz8 extends lf2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ qzc h1;
    public final /* synthetic */ ProfileActivity i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz8(ProfileActivity profileActivity, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, qzc qzcVar) {
        super(j, j2, tL_chatAdminRights, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.i1 = profileActivity;
        this.g1 = zArr;
        this.h1 = qzcVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            ProfileActivity profileActivity = this.i1;
            if (u41.a(profileActivity)) {
                u41.C(this.h1.first_name, profileActivity).j();
            }
        }
    }
}
