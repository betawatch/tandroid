// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e4d extends n4d {
    public final /* synthetic */ o4d y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4d(o4d o4dVar, Context context, boolean z, int i, z6c z6cVar) {
        super(i, z6cVar, context, z);
        this.y0 = o4dVar;
    }

    @Override // n4d
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.y0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
