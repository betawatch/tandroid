// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ne9 extends oe9 {
    public final c59 f;
    public final dr8 h;

    public ne9(np4 np4Var, kq5 kq5Var, f2a f2aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(np4Var, kq5Var, f2aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((xh0) kq5Var.get(0)).a);
        long j = f2aVar.e;
        c59 c59Var = j <= 0 ? null : new c59(f2aVar.d, j, null);
        this.f = c59Var;
        this.h = c59Var == null ? new dr8(new c59(0L, -1L, null), (byte) 17) : null;
    }

    @Override // oe9
    public final String a() {
        return null;
    }

    @Override // oe9
    public final r73 b() {
        return this.h;
    }

    @Override // oe9
    public final c59 c() {
        return this.f;
    }
}
