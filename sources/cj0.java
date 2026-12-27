// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class cj0 extends BasePendingResult implements dj0 {
    public final xp o;
    public final zp p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj0(zp zpVar, icf icfVar) {
        super(icfVar);
        t2h.i(icfVar, "GoogleApiClient must not be null");
        t2h.i(zpVar, "Api must not be null");
        this.o = zpVar.b;
        this.p = zpVar;
    }

    public abstract void n(rb5 rb5Var);

    public final void o(Status status) {
        t2h.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
