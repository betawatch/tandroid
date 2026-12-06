// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c9b extends lf2 {
    public final /* synthetic */ boolean[] d1;
    public final /* synthetic */ l9b e1;
    public final /* synthetic */ e9b f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9b(e9b e9bVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, l9b l9bVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = e9bVar;
        this.d1 = zArr;
        this.e1 = l9bVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            l9b l9bVar = this.e1;
            if (h41.a(l9bVar)) {
                h41.C(this.f1.a.first_name, l9bVar).j();
            }
        }
    }
}
