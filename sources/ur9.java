// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ur9 extends vr9 {
    public final oi9 f;
    public final it8 h;

    public ur9(ew4 ew4Var, uz5 uz5Var, gga ggaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ew4Var, uz5Var, ggaVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((si0) uz5Var.get(0)).a);
        long j = ggaVar.e;
        oi9 oi9Var = j <= 0 ? null : new oi9(ggaVar.d, j, null);
        this.f = oi9Var;
        this.h = oi9Var == null ? new it8(new oi9(0L, -1L, null), (byte) 18) : null;
    }

    @Override // vr9
    public final String a() {
        return null;
    }

    @Override // vr9
    public final ka3 b() {
        return this.h;
    }

    @Override // vr9
    public final oi9 c() {
        return this.f;
    }
}
