// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class off implements in8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ l8b b;

    public off(l8b l8bVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(l8bVar);
        this.b = l8bVar;
    }

    @Override // in8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
