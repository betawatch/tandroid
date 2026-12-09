// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a9a extends ebb {
    public final /* synthetic */ c8a I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9a(c8a c8aVar, Context context, int i, iwb iwbVar) {
        super(i, iwbVar, context);
        this.I3 = c8aVar;
    }

    @Override // ebb
    public final boolean I1() {
        return be6.e(16388) || this.I3.G.a0 == 4;
    }

    @Override // ebb
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
