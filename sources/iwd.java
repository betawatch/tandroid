// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class iwd implements mn8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ s8b b;

    public iwd(s8b s8bVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(s8bVar);
        this.b = s8bVar;
    }

    @Override // mn8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
