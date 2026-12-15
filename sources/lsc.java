// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lsc extends usc {
    public final /* synthetic */ vsc v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lsc(vsc vscVar, Context context, boolean z, int i, rxb rxbVar) {
        super(i, rxbVar, context, z);
        this.v0 = vscVar;
    }

    @Override // usc
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.v0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
