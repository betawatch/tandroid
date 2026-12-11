// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class th0 extends BasePendingResult implements uh0 {
    public final xo o;
    public final zo p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th0(zo zoVar, mfd mfdVar) {
        super(mfdVar);
        f5f.i(mfdVar, "GoogleApiClient must not be null");
        f5f.i(zoVar, "Api must not be null");
        this.o = zoVar.b;
        this.p = zoVar;
    }

    public abstract void n(h55 h55Var);

    public final void o(Status status) {
        f5f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
