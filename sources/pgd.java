// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pgd implements gd8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ bec b;

    public pgd(bec becVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(becVar);
        this.b = becVar;
    }

    @Override // gd8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
