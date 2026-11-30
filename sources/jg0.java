// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class jg0 extends BasePendingResult implements kg0 {
    public final wn o;
    public final yn p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg0(yn ynVar, l9d l9dVar) {
        super(l9dVar);
        vye.i(l9dVar, "GoogleApiClient must not be null");
        vye.i(ynVar, "Api must not be null");
        this.o = ynVar.b;
        this.p = ynVar;
    }

    public abstract void n(a15 a15Var);

    public final void o(Status status) {
        vye.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
