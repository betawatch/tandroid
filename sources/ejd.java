// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ejd implements hf8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ qgc b;

    public ejd(qgc qgcVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(qgcVar);
        this.b = qgcVar;
    }

    @Override // hf8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
