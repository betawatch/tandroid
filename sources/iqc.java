// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class iqc extends sqc {
    public final /* synthetic */ tqc u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iqc(tqc tqcVar, Context context, boolean z, int i, nvb nvbVar) {
        super(i, nvbVar, context, z);
        this.u0 = tqcVar;
    }

    @Override // sqc
    public final void f(float f, int i, int i2) {
        super.f(f, i, i2);
        this.u0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
