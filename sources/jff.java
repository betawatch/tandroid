// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jff extends sff {
    public final /* synthetic */ tff y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jff(tff tffVar, Context context, boolean z, int i, wie wieVar) {
        super(i, wieVar, context, z);
        this.y0 = tffVar;
    }

    @Override // sff
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.y0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
