// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rnc extends aoc {
    public final /* synthetic */ boc u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rnc(boc bocVar, Context context, boolean z, int i, atb atbVar) {
        super(i, atbVar, context, z);
        this.u0 = bocVar;
    }

    @Override // aoc
    public final void f(float f, int i, int i2) {
        super.f(f, i, i2);
        this.u0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
