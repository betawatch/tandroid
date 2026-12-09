// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class crc extends lrc {
    public final /* synthetic */ mrc u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crc(mrc mrcVar, Context context, boolean z, int i, iwb iwbVar) {
        super(i, iwbVar, context, z);
        this.u0 = mrcVar;
    }

    @Override // lrc
    public final void f(float f, int i, int i2) {
        super.f(f, i, i2);
        this.u0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
