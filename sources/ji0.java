// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ji0 extends BasePendingResult implements ki0 {
    public final kp o;
    public final mp p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji0(mp mpVar, b8g b8gVar) {
        super(b8gVar);
        ryh.i(b8gVar, "GoogleApiClient must not be null");
        ryh.i(mpVar, "Api must not be null");
        this.o = mpVar.b;
        this.p = mpVar;
    }

    public abstract void n(q75 q75Var);

    public final void o(Status status) {
        ryh.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
