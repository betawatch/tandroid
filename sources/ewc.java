// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
