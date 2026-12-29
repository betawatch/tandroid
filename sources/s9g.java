// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s9g implements wg8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ uk9 b;

    public s9g(uk9 uk9Var, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(uk9Var);
        this.b = uk9Var;
    }

    @Override // wg8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
