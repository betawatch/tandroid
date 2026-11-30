// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b4b extends yd2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ k4b e1;
    public final /* synthetic */ d4b f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4b(d4b d4bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, k4b k4bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = d4bVar;
        this.d1 = zArr;
        this.e1 = k4bVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            k4b k4bVar = this.e1;
            if (e31.a(k4bVar)) {
                e31.C(this.f1.a.first_name, k4bVar).j();
            }
        }
    }
}
