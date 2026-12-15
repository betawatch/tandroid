// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ijd implements kf8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ ugc b;

    public ijd(ugc ugcVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(ugcVar);
        this.b = ugcVar;
    }

    @Override // kf8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
