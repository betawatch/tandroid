// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rk9 extends sk9 {
    public final mb9 f;
    public final fv8 h;

    public rk9(fs4 fs4Var, wu5 wu5Var, h8a h8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(fs4Var, wu5Var, h8aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((gi0) wu5Var.get(0)).a);
        long j = h8aVar.e;
        mb9 mb9Var = j <= 0 ? null : new mb9(h8aVar.d, j, null);
        this.f = mb9Var;
        this.h = mb9Var == null ? new fv8(new mb9(0L, -1L, null), (byte) 16) : null;
    }

    @Override // sk9
    public final String a() {
        return null;
    }

    @Override // sk9
    public final e93 b() {
        return this.h;
    }

    @Override // sk9
    public final mb9 d() {
        return this.f;
    }
}
