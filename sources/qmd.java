// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qmd implements yg8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ zob b;

    public qmd(zob zobVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(zobVar);
        this.b = zobVar;
    }

    @Override // yg8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
