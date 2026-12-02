// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
