// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class mh0 extends BasePendingResult implements nh0 {
    public final qo o;
    public final so p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh0(so soVar, afd afdVar) {
        super(afdVar);
        r4f.i(afdVar, "GoogleApiClient must not be null");
        r4f.i(soVar, "Api must not be null");
        this.o = soVar.b;
        this.p = soVar;
    }

    public abstract void n(c45 c45Var);

    public final void o(Status status) {
        r4f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
