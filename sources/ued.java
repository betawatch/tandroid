// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
