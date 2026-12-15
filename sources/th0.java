// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class th0 extends BasePendingResult implements uh0 {
    public final yo o;
    public final ap p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th0(ap apVar, rhd rhdVar) {
        super(rhdVar);
        n7f.i(rhdVar, "GoogleApiClient must not be null");
        n7f.i(apVar, "Api must not be null");
        this.o = apVar.b;
        this.p = apVar;
    }

    public abstract void n(b65 b65Var);

    public final void o(Status status) {
        n7f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
