// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ci0 extends BasePendingResult implements di0 {
    public final mp o;
    public final op p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci0(op opVar, nfg nfgVar) {
        super(nfgVar);
        c7i.i(nfgVar, "GoogleApiClient must not be null");
        c7i.i(opVar, "Api must not be null");
        this.o = opVar.b;
        this.p = opVar;
    }

    public abstract void n(a35 a35Var);

    public final void o(Status status) {
        c7i.a("Failed result must not be success", !status.b());
        a(d(status));
    }
}
