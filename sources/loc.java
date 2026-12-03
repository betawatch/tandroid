// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class loc extends uoc {
    public final /* synthetic */ voc u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public loc(voc vocVar, Context context, boolean z, int i, rtb rtbVar) {
        super(i, rtbVar, context, z);
        this.u0 = vocVar;
    }

    @Override // uoc
    public final void f(float f, int i, int i2) {
        super.f(f, i, i2);
        this.u0.y(f <= 0.5f ? i : i2, i < i2);
    }
}
