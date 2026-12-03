// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
