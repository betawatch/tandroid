// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ft9 extends gt9 {
    public final dk9 f;
    public final c89 h;

    public ft9(cx4 cx4Var, t06 t06Var, oha ohaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(cx4Var, t06Var, ohaVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((pj0) t06Var.get(0)).a);
        long j = ohaVar.e;
        dk9 dk9Var = j <= 0 ? null : new dk9(ohaVar.d, j, null);
        this.f = dk9Var;
        this.h = dk9Var == null ? new c89(new dk9(0L, -1L, null), (byte) 16) : null;
    }

    @Override // gt9
    public final String a() {
        return null;
    }

    @Override // gt9
    public final gb3 b() {
        return this.h;
    }

    @Override // gt9
    public final dk9 c() {
        return this.f;
    }
}
