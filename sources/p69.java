// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p69 extends ah2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ TLRPC.User h1;
    public final /* synthetic */ ProfileActivity i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p69(ProfileActivity profileActivity, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, TLRPC.User user) {
        super(j, j2, tL_chatAdminRights, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.i1 = profileActivity;
        this.g1 = zArr;
        this.h1 = user;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            ProfileActivity profileActivity = this.i1;
            if (d51.a(profileActivity)) {
                d51.C(this.h1.first_name, profileActivity).j();
            }
        }
    }
}
