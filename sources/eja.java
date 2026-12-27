// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eja extends bmb {
    public final /* synthetic */ hia K3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eja(hia hiaVar, Context context, int i, krd krdVar) {
        super(i, krdVar, context);
        this.K3 = hiaVar;
    }

    @Override // bmb
    public final boolean K1() {
        return il6.e(16388) || this.K3.J.d0 == 4;
    }

    @Override // bmb
    public final void Q1(int i) {
        super.Q1(i);
        this.K3.d(false);
    }
}
