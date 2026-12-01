// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class og9 extends pg9 {
    public final d79 f;
    public final ic9 h;

    public og9(kq4 kq4Var, pr5 pr5Var, g4a g4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(kq4Var, pr5Var, g4aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((hh0) pr5Var.get(0)).a);
        long j = g4aVar.e;
        d79 d79Var = j <= 0 ? null : new d79(g4aVar.d, j, null);
        this.f = d79Var;
        this.h = d79Var == null ? new ic9(new d79(0L, -1L, null), (byte) 12) : null;
    }

    @Override // pg9
    public final String a() {
        return null;
    }

    @Override // pg9
    public final p73 b() {
        return this.h;
    }

    @Override // pg9
    public final d79 c() {
        return this.f;
    }
}
