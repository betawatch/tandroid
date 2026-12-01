// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class ug0 extends BasePendingResult implements vg0 {
    public final wn o;
    public final yn p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug0(yn ynVar, hcd hcdVar) {
        super(hcdVar);
        x1f.i(hcdVar, "GoogleApiClient must not be null");
        x1f.i(ynVar, "Api must not be null");
        this.o = ynVar.b;
        this.p = ynVar;
    }

    public abstract void n(s25 s25Var);

    public final void o(Status status) {
        x1f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
