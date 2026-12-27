// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gne extends pne {
    public final /* synthetic */ qne y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gne(qne qneVar, Context context, boolean z, int i, bqd bqdVar) {
        super(i, bqdVar, context, z);
        this.y0 = qneVar;
    }

    @Override // pne
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.y0.y(f <= 0.5f ? i : i2, i < i2);
    }
}
