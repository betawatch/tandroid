// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
