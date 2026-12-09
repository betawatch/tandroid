// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class sh0 extends BasePendingResult implements th0 {
    public final xo o;
    public final zo p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh0(zo zoVar, tfd tfdVar) {
        super(tfdVar);
        o5f.i(tfdVar, "GoogleApiClient must not be null");
        o5f.i(zoVar, "Api must not be null");
        this.o = zoVar.b;
        this.p = zoVar;
    }

    public abstract void n(h55 h55Var);

    public final void o(Status status) {
        o5f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
