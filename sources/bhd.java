// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bhd implements ce8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ qec b;

    public bhd(qec qecVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(qecVar);
        this.b = qecVar;
    }

    @Override // ce8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
