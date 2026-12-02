// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class og9 extends pg9 {
    public final f79 f;
    public final jc9 h;

    public og9(jq4 jq4Var, or5 or5Var, h4a h4aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(jq4Var, or5Var, h4aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((hh0) or5Var.get(0)).a);
        long j = h4aVar.e;
        f79 f79Var = j <= 0 ? null : new f79(h4aVar.d, j, null);
        this.f = f79Var;
        this.h = f79Var == null ? new jc9(new f79(0L, -1L, null), (byte) 12) : null;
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
    public final f79 c() {
        return this.f;
    }
}
