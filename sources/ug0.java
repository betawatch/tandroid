// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ug0 extends BasePendingResult implements vg0 {
    public final wn o;
    public final yn p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug0(yn ynVar, gcd gcdVar) {
        super(gcdVar);
        w1f.i(gcdVar, "GoogleApiClient must not be null");
        w1f.i(ynVar, "Api must not be null");
        this.o = ynVar.b;
        this.p = ynVar;
    }

    public abstract void n(t25 t25Var);

    public final void o(Status status) {
        w1f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
