// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class th0 extends BasePendingResult implements uh0 {
    public final yo o;
    public final ap p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th0(ap apVar, phd phdVar) {
        super(phdVar);
        l7f.i(phdVar, "GoogleApiClient must not be null");
        l7f.i(apVar, "Api must not be null");
        this.o = apVar.b;
        this.p = apVar;
    }

    public abstract void n(z55 z55Var);

    public final void o(Status status) {
        l7f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
