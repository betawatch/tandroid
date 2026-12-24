// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ewc extends nwc {
    public final /* synthetic */ owc v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ewc(owc owcVar, Context context, boolean z, int i, k0c k0cVar) {
        super(i, k0cVar, context, z);
        this.v0 = owcVar;
    }

    @Override // nwc
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.v0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
