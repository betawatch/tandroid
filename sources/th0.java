// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class th0 extends BasePendingResult implements uh0 {
    public final yo o;
    public final ap p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th0(ap apVar, bld bldVar) {
        super(bldVar);
        raf.i(bldVar, "GoogleApiClient must not be null");
        raf.i(apVar, "Api must not be null");
        this.o = apVar.b;
        this.p = apVar;
    }

    public abstract void n(k65 k65Var);

    public final void o(Status status) {
        raf.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
