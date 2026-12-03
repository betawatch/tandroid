// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ued implements rb8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ qib b;

    public ued(qib qibVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(qibVar);
        this.b = qibVar;
    }

    @Override // rb8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
