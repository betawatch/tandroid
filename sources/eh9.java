// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class eh9 extends fh9 {
    public final x79 f;
    public final yt8 h;

    public eh9(er4 er4Var, ks5 ks5Var, x4a x4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(er4Var, ks5Var, x4aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((vh0) ks5Var.get(0)).a);
        long j = x4aVar.e;
        x79 x79Var = j <= 0 ? null : new x79(x4aVar.d, j, null);
        this.f = x79Var;
        this.h = x79Var == null ? new yt8(new x79(0L, -1L, null), (byte) 17) : null;
    }

    @Override // fh9
    public final String a() {
        return null;
    }

    @Override // fh9
    public final j83 b() {
        return this.h;
    }

    @Override // fh9
    public final x79 c() {
        return this.f;
    }
}
