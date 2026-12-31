// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hg9 extends ig9 {
    public final n79 f;
    public final g88 h;

    public hg9(qq4 qq4Var, vr5 vr5Var, o3a o3aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(qq4Var, vr5Var, o3aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((qi0) vr5Var.get(0)).a);
        long j = o3aVar.e;
        n79 n79Var = j <= 0 ? null : new n79(o3aVar.d, j, null);
        this.f = n79Var;
        this.h = n79Var == null ? new g88(new n79(0L, -1L, null), (byte) 27) : null;
    }

    @Override // ig9
    public final String b() {
        return null;
    }

    @Override // ig9
    public final v63 c() {
        return this.h;
    }

    @Override // ig9
    public final n79 d() {
        return this.f;
    }
}
