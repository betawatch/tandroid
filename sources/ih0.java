// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class ih0 extends BasePendingResult implements jh0 {
    public final lo o;
    public final no p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih0(no noVar, ued uedVar) {
        super(uedVar);
        n4f.i(uedVar, "GoogleApiClient must not be null");
        n4f.i(noVar, "Api must not be null");
        this.o = noVar.b;
        this.p = noVar;
    }

    public abstract void n(w35 w35Var);

    public final void o(Status status) {
        n4f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
