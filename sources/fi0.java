// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class fi0 extends BasePendingResult implements gi0 {
    public final zo o;
    public final bp p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi0(bp bpVar, esd esdVar) {
        super(esdVar);
        mif.i(esdVar, "GoogleApiClient must not be null");
        mif.i(bpVar, "Api must not be null");
        this.o = bpVar.b;
        this.p = bpVar;
    }

    public abstract void n(oa5 oa5Var);

    public final void o(Status status) {
        mif.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
