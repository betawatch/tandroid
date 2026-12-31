// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l4b extends ce2 {
    public final /* synthetic */ boolean[] g1;
    public final /* synthetic */ t4b h1;
    public final /* synthetic */ n4b i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4b(n4b n4bVar, long j, long j2, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, t4b t4bVar) {
        super(j, j2, jqbVar, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = n4bVar;
        this.g1 = zArr;
        this.h1 = t4bVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            t4b t4bVar = this.h1;
            if (j41.a(t4bVar)) {
                j41.C(this.i1.a.first_name, t4bVar).j();
            }
        }
    }
}
