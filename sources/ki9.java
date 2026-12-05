// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ki9 extends li9 {
    public final g99 f;
    public final vp8 h;

    public ki9(mr4 mr4Var, rs5 rs5Var, f6a f6aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(mr4Var, rs5Var, f6aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((vh0) rs5Var.get(0)).a);
        long j = f6aVar.e;
        g99 g99Var = j <= 0 ? null : new g99(f6aVar.d, j, null);
        this.f = g99Var;
        this.h = g99Var == null ? new vp8(new g99(0L, -1L, null), (byte) 18) : null;
    }

    @Override // li9
    public final String a() {
        return null;
    }

    @Override // li9
    public final i83 b() {
        return this.h;
    }

    @Override // li9
    public final g99 c() {
        return this.f;
    }
}
