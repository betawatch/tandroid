// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p5d extends y5d {
    public final /* synthetic */ z5d y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5d(z5d z5dVar, Context context, boolean z, int i, h8c h8cVar) {
        super(i, h8cVar, context, z);
        this.y0 = z5dVar;
    }

    @Override // y5d
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.y0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
