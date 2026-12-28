// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ak9 extends bk9 {
    public final cb9 f;
    public final ph8 h;

    public ak9(dt4 dt4Var, dv5 dv5Var, u7a u7aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(dt4Var, dv5Var, u7aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((wi0) dv5Var.get(0)).a);
        long j = u7aVar.e;
        cb9 cb9Var = j <= 0 ? null : new cb9(u7aVar.d, j, null);
        this.f = cb9Var;
        this.h = cb9Var == null ? new ph8(new cb9(0L, -1L, null), (byte) 19) : null;
    }

    @Override // bk9
    public final String a() {
        return null;
    }

    @Override // bk9
    public final j83 c() {
        return this.h;
    }

    @Override // bk9
    public final cb9 d() {
        return this.f;
    }
}
