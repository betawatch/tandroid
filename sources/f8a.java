// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f8a extends jab {
    public final /* synthetic */ i7a I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8a(i7a i7aVar, Context context, int i, nvb nvbVar) {
        super(i, nvbVar, context);
        this.I3 = i7aVar;
    }

    @Override // jab
    public final boolean I1() {
        return wc6.e(16388) || this.I3.G.a0 == 4;
    }

    @Override // jab
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
