// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class kh0 extends BasePendingResult implements lh0 {
    public final yo o;
    public final ap p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh0(ap apVar, x9d x9dVar) {
        super(x9dVar);
        hze.i(x9dVar, "GoogleApiClient must not be null");
        hze.i(apVar, "Api must not be null");
        this.o = apVar.b;
        this.p = apVar;
    }

    public abstract void n(w15 w15Var);

    public final void o(Status status) {
        hze.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
