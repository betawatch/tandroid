// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class hh0 extends BasePendingResult implements ih0 {
    public final ko o;
    public final mo p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh0(mo moVar, gdd gddVar) {
        super(gddVar);
        v2f.i(gddVar, "GoogleApiClient must not be null");
        v2f.i(moVar, "Api must not be null");
        this.o = moVar.b;
        this.p = moVar;
    }

    public abstract void n(n35 n35Var);

    public final void o(Status status) {
        v2f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
