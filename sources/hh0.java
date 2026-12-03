// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class hh0 extends BasePendingResult implements ih0 {
    public final ko o;
    public final mo p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh0(mo moVar, fdd fddVar) {
        super(fddVar);
        u2f.i(fddVar, "GoogleApiClient must not be null");
        u2f.i(moVar, "Api must not be null");
        this.o = moVar.b;
        this.p = moVar;
    }

    public abstract void n(m35 m35Var);

    public final void o(Status status) {
        u2f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
