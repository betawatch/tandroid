// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class th0 extends BasePendingResult implements uh0 {
    public final yo o;
    public final ap p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th0(ap apVar, nhd nhdVar) {
        super(nhdVar);
        j7f.i(nhdVar, "GoogleApiClient must not be null");
        j7f.i(apVar, "Api must not be null");
        this.o = apVar.b;
        this.p = apVar;
    }

    public abstract void n(y55 y55Var);

    public final void o(Status status) {
        j7f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
