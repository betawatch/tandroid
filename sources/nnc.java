// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nnc extends wnc {
    public final /* synthetic */ xnc u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nnc(xnc xncVar, Context context, boolean z, int i, ysb ysbVar) {
        super(i, ysbVar, context, z);
        this.u0 = xncVar;
    }

    @Override // wnc
    public final void f(float f, int i, int i2) {
        super.f(f, i, i2);
        this.u0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
