// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gjf extends pjf {
    public final /* synthetic */ qjf y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gjf(qjf qjfVar, Context context, boolean z, int i, ule uleVar) {
        super(i, uleVar, context, z);
        this.y0 = qjfVar;
    }

    @Override // pjf
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.y0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
