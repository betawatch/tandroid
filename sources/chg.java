// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class chg implements i98 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ ubg b;

    public chg(ubg ubgVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(ubgVar);
        this.b = ubgVar;
    }

    @Override // i98
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
