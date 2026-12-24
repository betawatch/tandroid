// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class fj0 extends BasePendingResult implements gj0 {
    public final zp o;
    public final bq p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj0(bq bqVar, rud rudVar) {
        super(rudVar);
        zkf.i(rudVar, "GoogleApiClient must not be null");
        zkf.i(bqVar, "Api must not be null");
        this.o = bqVar.b;
        this.p = bqVar;
    }

    public abstract void n(yb5 yb5Var);

    public final void o(Status status) {
        zkf.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
