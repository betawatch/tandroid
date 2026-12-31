// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hhg implements ac8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ k49 b;

    public hhg(k49 k49Var, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(k49Var);
        this.b = k49Var;
    }

    @Override // ac8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
