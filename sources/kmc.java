// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kmc extends tmc {
    public final /* synthetic */ umc u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kmc(umc umcVar, Context context, boolean z, int i, trb trbVar) {
        super(i, trbVar, context, z);
        this.u0 = umcVar;
    }

    @Override // tmc
    public final void f(float f, int i, int i2) {
        super.f(f, i, i2);
        this.u0.A(f <= 0.5f ? i : i2, i < i2);
    }
}
