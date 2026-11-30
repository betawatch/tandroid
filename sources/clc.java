// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class clc extends llc {
    public final /* synthetic */ mlc u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public clc(mlc mlcVar, Context context, boolean z, int i, kqb kqbVar) {
        super(i, kqbVar, context, z);
        this.u0 = mlcVar;
    }

    @Override // llc
    public final void f(float f, int i, int i2) {
        super.f(f, i, i2);
        this.u0.A(f <= 0.5f ? i : i2, i < i2);
    }
}
