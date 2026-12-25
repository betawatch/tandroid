// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class fj0 extends BasePendingResult implements gj0 {
    public final zp o;
    public final bq p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj0(bq bqVar, itd itdVar) {
        super(itdVar);
        rjf.i(itdVar, "GoogleApiClient must not be null");
        rjf.i(bqVar, "Api must not be null");
        this.o = bqVar.b;
        this.p = bqVar;
    }

    public abstract void n(vb5 vb5Var);

    public final void o(Status status) {
        rjf.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
