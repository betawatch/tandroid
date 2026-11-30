// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class jg0 extends BasePendingResult implements kg0 {
    public final xn o;
    public final zn p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg0(zn znVar, dbd dbdVar) {
        super(dbdVar);
        r0f.i(dbdVar, "GoogleApiClient must not be null");
        r0f.i(znVar, "Api must not be null");
        this.o = znVar.b;
        this.p = znVar;
    }

    public abstract void n(v15 v15Var);

    public final void o(Status status) {
        r0f.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
