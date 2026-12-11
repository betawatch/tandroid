// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s8a extends abb {
    public final /* synthetic */ v7a I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8a(v7a v7aVar, Context context, int i, ewb ewbVar) {
        super(i, ewbVar, context);
        this.I3 = v7aVar;
    }

    @Override // abb
    public final boolean I1() {
        return ae6.e(16388) || this.I3.G.a0 == 4;
    }

    @Override // abb
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
