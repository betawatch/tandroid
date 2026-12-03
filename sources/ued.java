// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ued implements qb8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ pib b;

    public ued(pib pibVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(pibVar);
        this.b = pibVar;
    }

    @Override // qb8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
