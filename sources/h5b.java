// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h5b extends zd2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ q5b e1;
    public final /* synthetic */ j5b f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5b(j5b j5bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, q5b q5bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = j5bVar;
        this.d1 = zArr;
        this.e1 = q5bVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            q5b q5bVar = this.e1;
            if (e31.a(q5bVar)) {
                e31.C(this.f1.a.first_name, q5bVar).j();
            }
        }
    }
}
