// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class krf extends trf {
    public final /* synthetic */ urf y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public krf(urf urfVar, Context context, boolean z, int i, wue wueVar) {
        super(i, wueVar, context, z);
        this.y0 = urfVar;
    }

    @Override // trf
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.y0.x(f <= 0.5f ? i : i2, i < i2);
    }
}
