// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tsc extends ctc {
    public final /* synthetic */ dtc v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tsc(dtc dtcVar, Context context, boolean z, int i, yxb yxbVar) {
        super(i, yxbVar, context, z);
        this.v0 = dtcVar;
    }

    @Override // ctc
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.v0.z(f <= 0.5f ? i : i2, i < i2);
    }
}
