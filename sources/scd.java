// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class scd implements w98 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ ylc b;

    public scd(ylc ylcVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(ylcVar);
        this.b = ylcVar;
    }

    @Override // w98
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
