// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ms9 extends ns9 {
    public final ij9 f;
    public final dv8 h;

    public ms9(gx4 gx4Var, x06 x06Var, wga wgaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(gx4Var, x06Var, wgaVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((sj0) x06Var.get(0)).a);
        long j = wgaVar.e;
        ij9 ij9Var = j <= 0 ? null : new ij9(wgaVar.d, j, null);
        this.f = ij9Var;
        this.h = ij9Var == null ? new dv8(new ij9(0L, -1L, null), (byte) 19) : null;
    }

    @Override // ns9
    public final String a() {
        return null;
    }

    @Override // ns9
    public final mb3 b() {
        return this.h;
    }

    @Override // ns9
    public final ij9 c() {
        return this.f;
    }
}
