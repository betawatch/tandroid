// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class aaa extends rcb {
    public final /* synthetic */ d9a I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aaa(d9a d9aVar, Context context, int i, ayb aybVar) {
        super(i, aybVar, context);
        this.I3 = d9aVar;
    }

    @Override // rcb
    public final boolean I1() {
        return ze6.e(16388) || this.I3.G.a0 == 4;
    }

    @Override // rcb
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
