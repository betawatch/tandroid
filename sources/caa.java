// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class caa extends tcb {
    public final /* synthetic */ f9a I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public caa(f9a f9aVar, Context context, int i, cyb cybVar) {
        super(i, cybVar, context);
        this.I3 = f9aVar;
    }

    @Override // tcb
    public final boolean I1() {
        return bf6.e(16388) || this.I3.G.a0 == 4;
    }

    @Override // tcb
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
