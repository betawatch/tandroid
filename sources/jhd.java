// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jhd implements le8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ vec b;

    public jhd(vec vecVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(vecVar);
        this.b = vecVar;
    }

    @Override // le8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
