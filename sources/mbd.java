// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mbd implements a98 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ nmb b;

    public mbd(nmb nmbVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(nmbVar);
        this.b = nmbVar;
    }

    @Override // a98
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
