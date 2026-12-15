// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class th0 extends BasePendingResult implements uh0 {
    public final yo o;
    public final ap p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th0(ap apVar, ehd ehdVar) {
        super(ehdVar);
        z6f.i(ehdVar, "GoogleApiClient must not be null");
        z6f.i(apVar, "Api must not be null");
        this.o = apVar.b;
        this.p = apVar;
    }

    public abstract void n(w55 w55Var);

    public final void o(Status status) {
        z6f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
