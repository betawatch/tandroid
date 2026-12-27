// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class cj0 extends BasePendingResult implements dj0 {
    public final xp o;
    public final zp p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj0(zp zpVar, xdf xdfVar) {
        super(xdfVar);
        g4h.i(xdfVar, "GoogleApiClient must not be null");
        g4h.i(zpVar, "Api must not be null");
        this.o = zpVar.b;
        this.p = zpVar;
    }

    public abstract void n(sb5 sb5Var);

    public final void o(Status status) {
        g4h.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
