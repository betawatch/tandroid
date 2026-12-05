// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kgd implements zc8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ dkb b;

    public kgd(dkb dkbVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(dkbVar);
        this.b = dkbVar;
    }

    @Override // zc8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
