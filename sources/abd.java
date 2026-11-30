// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class abd implements p88 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ qkc b;

    public abd(qkc qkcVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(qkcVar);
        this.b = qkcVar;
    }

    @Override // p88
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
