// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gjd implements if8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ sgc b;

    public gjd(sgc sgcVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(sgcVar);
        this.b = sgcVar;
    }

    @Override // if8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
