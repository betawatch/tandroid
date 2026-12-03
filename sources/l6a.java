// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l6a extends m8b {
    public final /* synthetic */ o5a H3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6a(o5a o5aVar, Context context, int i, rtb rtbVar) {
        super(i, rtbVar, context);
        this.H3 = o5aVar;
    }

    @Override // m8b
    public final boolean I1() {
        return fc6.e(16388) || this.H3.G.a0 == 4;
    }

    @Override // m8b
    public final void O1(int i) {
        super.O1(i);
        this.H3.d(false);
    }
}
